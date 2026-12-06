# winterfmt

A fork of LLVM `clang-format` for someone with very specific Java formatting
preferences. Some say it is best to stick to a popular standard, but the
available Java formatters did not match the style used by MakerKing.

The fork is based on the `llvmorg-23.1.7` release of LLVM. It keeps only the
clang-format library and driver; the upstream tests, editor integrations and
documentation are not vendored.

## Building

You need CMake 3.20 or newer, a C++17 compiler, and the LLVM/Clang 23
development packages.

```bash
cmake -S . -B build -DCMAKE_BUILD_TYPE=Release
cmake --build build --parallel

./build/clang-format --version
```

If LLVM/Clang are not in a standard location, point CMake at them:

```bash
cmake -S . -B build \
	-DLLVM_DIR=/usr/lib/llvm-23/lib/cmake/llvm \
	-DClang_DIR=/usr/lib/llvm-23/lib/cmake/clang
```

## Using it

The `init.sh` script defines the `winterfmt` shell function. It uses
`build/clang-format` when it exists; set `WINTERFMT_CLANG_FORMAT` to use a
different binary.

```bash
source init.sh
winterfmt            # format all Java files below the current directory
winterfmt check      # check without modifying files
```

`build_winterfmt_ide` builds a small executable wrapper for IDE integrations
that expect an executable rather than a shell function.

## CI artifact

GitHub Actions builds a Linux x86_64 archive containing the patched
clang-format binary and the required LLVM/Clang shared libraries. Download the
`winterfmt-clang-format-linux-x86_64` artifact from a workflow run and use the
top-level `clang-format` wrapper, or `bin/clang-format` directly. Tagged
builds also attach the archive to the corresponding GitHub release.

To build the archive locally:

```bash
scripts/package.sh build dist
```

## License

The vendored clang-format sources are covered by `llvm-project/LICENSE.TXT`.