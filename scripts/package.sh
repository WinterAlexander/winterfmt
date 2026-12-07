#!/usr/bin/env bash
set -euo pipefail

repo_dir=$(CDPATH= cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
build_dir=${1:-build}
dist_dir=${2:-dist}
name=${3:-winterfmt-clang-format-linux-x86_64}

case "$build_dir" in
	/*) build_path=$build_dir ;;
	*) build_path="$repo_dir/$build_dir" ;;
esac

case "$dist_dir" in
	/*) dist_path=$dist_dir ;;
	*) dist_path="$repo_dir/$dist_dir" ;;
esac

stage="$dist_path/$name"

rm -rf "$stage"
mkdir -p "$stage"

cmake --install "$build_path" --prefix "$stage"

# Bundle the LLVM/Clang shared libraries so the artifact does not depend on
# the LLVM installation of the machine that downloads it.
mkdir -p "$stage/lib"
ldd "$stage/bin/clang-format" | while read -r line; do
	lib=$(awk '{for (i = 1; i <= NF; i++) if ($i == "=>") { print $(i + 1); exit }}' <<< "$line")
	[ -n "$lib" ] && [ -f "$lib" ] || continue

	case "$(basename -- "$lib")" in
		libc.so.* | libm.so.* | libdl.so.* | libpthread.so.* | librt.so.* | \
			libstdc++.so.* | libgcc_s.so.* | ld-linux*) continue ;;
	esac

	cp -L -- "$lib" "$stage/lib/"
done

cat > "$stage/clang-format" <<'EOF'
#!/bin/sh
dir=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
LD_LIBRARY_PATH="$dir/lib${LD_LIBRARY_PATH:+:$LD_LIBRARY_PATH}" \
	exec "$dir/bin/clang-format" "$@"
EOF
chmod +x "$stage/clang-format"

cp "$repo_dir/llvm-project/LICENSE.TXT" "$stage/LICENSE.TXT"
cp "$repo_dir/.clang-format" "$stage/.clang-format"
cp "$repo_dir/init.sh" "$stage/init.sh"

tar -C "$dist_path" -czf "$dist_path/$name.tar.gz" "$name"

echo "$dist_path/$name.tar.gz"