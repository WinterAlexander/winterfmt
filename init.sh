#!/bin/bash

# Locate this script and the winterfmt style file next to it.
if [ -z ${ZSH_VERSION+check} ]; then
	_winterfmt_source="${BASH_SOURCE[0]}"
else
	_winterfmt_source="${(%):-%x}"
fi
WINTERFMT_DIR="$(cd -- "$(dirname -- "$_winterfmt_source")" &> /dev/null && pwd)"
export WINTERFMT_FILE="$WINTERFMT_DIR/.clang-format"
unset _winterfmt_source

#
# Prints the clang-format executable used by winterfmt. Uses
# WINTERFMT_CLANG_FORMAT when set, then the local build, then the release
# archive next to this script, then PATH.
#
function _winterfmt_clang_format() {(
	if [ -n "${WINTERFMT_CLANG_FORMAT:-}" ]; then
		echo "$WINTERFMT_CLANG_FORMAT"
	elif [ -x "$WINTERFMT_DIR/build/clang-format" ]; then
		echo "$WINTERFMT_DIR/build/clang-format"
	elif [ -x "$WINTERFMT_DIR/clang-format" ]; then
		echo "$WINTERFMT_DIR/clang-format"
	else
		echo clang-format
	fi
)}

#
# Formats all Java files below the current directory with the winterfmt style.
# With no arguments, files are formatted in place. The convenience argument
# 'check' performs a dry run instead. Any other arguments are passed through to
# clang-format.
#
function winterfmt() {(
	clang_format=$(_winterfmt_clang_format)

	if [ "$#" -eq 0 ]; then
		if [ -z "$(find . -type f -name '*.java' -print -quit)" ]; then
			echo "No .java file found in subdirectories" >&2
			return 2
		fi

		find . -type f -name '*.java' \
			-exec "$clang_format" --style=file:"$WINTERFMT_FILE" -i {} +
		return $?
	fi

	if [ "$#" -eq 1 ] && [ "$1" = "check" ]; then
		if [ -z "$(find . -type f -name '*.java' -print -quit)" ]; then
			echo "No .java file found in subdirectories" >&2
			return 2
		fi

		find . -type f -name '*.java' \
			-exec "$clang_format" --style=file:"$WINTERFMT_FILE" -n -Werror {} +
		return $?
	fi

	"$clang_format" --style=file:"$WINTERFMT_FILE" "$@"
)}