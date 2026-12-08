# winterfmt

A fork of LLVM `clang-format` for someone with very specific Java formatting
preferences. Some say it is best to stick to a popular standard, but the
available Java formatters did not match the style used by MakerKing.

The fork is based on the `llvmorg-23.1.7` release of LLVM. It keeps only the
clang-format library and driver; the upstream tests, editor integrations and
documentation are not vendored.

## Changes from upstream

- A Java lambda parameter stays on the same line as its `->` when arguments
  after the lambda have to wrap.
- A Java lambda body can stay inline in the middle of a wrapped call chain, for
  example `.except(LevelNotFoundException.class, ex -> { ... }, wrapper)`.
- Empty Java `catch` blocks are kept on one line as `{}` instead of being
  expanded to two lines.
- The winterfmt `.clang-format` settings are compiled into the binary as the
  default Java style. A project `.clang-format` can still override individual
  settings, but the IDE plugin no longer needs a style-file wrapper.

## Building

You need CMake 3.20 or newer, a C++17 compiler, and the LLVM/Clang 23
development packages.

```bash
cmake -S . -B build -DCMAKE_BUILD_TYPE=Release
cmake --build build --parallel

./build/clang-format --version
./tests/run.sh build/clang-format
```

If LLVM/Clang are not in a standard location, point CMake at them:

```bash
cmake -S . -B build \
	-DLLVM_DIR=/usr/lib/llvm-23/lib/cmake/llvm \
	-DClang_DIR=/usr/lib/llvm-23/lib/cmake/clang
```

## Using it

The `init.sh` script defines a small `winterfmt` helper:

```bash
source init.sh
winterfmt            # format all Java files below the current directory
winterfmt check      # check formatting without modifying files
winterfmt -i Foo.java
```

It uses `build/clang-format` when present, the release archive's `clang-format`
when sourced from an extracted release, or `clang-format` from `PATH`. Set
`WINTERFMT_CLANG_FORMAT` to use a different binary.

The binary itself already embeds the winterfmt Java defaults, so IDE plugins
that invoke clang-format directly can use it without a style path. The script
still passes the repository `.clang-format` explicitly for CLI use.

Packaged archives contain the binary, `.clang-format` and `init.sh`, so they
can be used without checking out this repository:

```bash
tar -xzf winterfmt-clang-format-linux-x86_64.tar.gz
cd ../your-project
source ../winterfmt-clang-format-linux-x86_64/init.sh
winterfmt
```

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