#!/usr/bin/env bash
set -euo pipefail

repo_dir=$(CDPATH= cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
formatter=${1:-"$repo_dir/build/clang-format"}
fixtures="$repo_dir/tests/fixtures"

if [ ! -x "$formatter" ]; then
	echo "clang-format not found at $formatter" >&2
	exit 2
fi

tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT

failed=0
for name in lambda lambda-expression async-qualified async-return async-inline empty-catch array implements chain chain-break break-priorities cast-conditional-break declaration-chain expression-chain lambda-chain lambda-parameters lambda-signature lambda-string-split lambda-unary method-reference nested-chain nested-parameter-chain reload-assets-chain static-call string-concat-call single-string-call long-string-call template-call; do
	input="$fixtures/$name.input.java"
	expected="$fixtures/$name.expected.java"
	actual="$tmp/$name.java"
	formatted="$tmp/$name.formatted.java"

	cp "$input" "$actual"
	"$formatter" --style=file:"$repo_dir/.clang-format" "$actual" > "$formatted"

	if ! diff -u "$expected" "$formatted"; then
		echo "FAILED: $name" >&2
		failed=1
	fi

	"$formatter" --style=file:"$repo_dir/.clang-format" "$formatted" > "$tmp/$name.twice.java"
	if ! diff -u "$formatted" "$tmp/$name.twice.java"; then
		echo "FAILED: $name is not idempotent" >&2
		failed=1
	fi
done

# The embedded default style must work without a .clang-format file and with a
# project marker file that contains no settings.
for mode in default marker; do
	dir="$tmp/$mode"
	mkdir -p "$dir"
	cp "$fixtures/lambda.input.java" "$dir/Test.java"
	if [ "$mode" = "marker" ]; then
		printf '# marker only\n' > "$dir/.clang-format"
	fi

	"$formatter" "$dir/Test.java" > "$tmp/$mode.out"
	if ! diff -u "$fixtures/lambda.expected.java" "$tmp/$mode.out"; then
		echo "FAILED: embedded default style ($mode)" >&2
		failed=1
	fi
done

if [ "$failed" -ne 0 ]; then
	exit 1
fi

echo "All formatting tests passed."