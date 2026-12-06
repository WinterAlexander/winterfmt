# clang-format source

This directory contains the clang-format sources used by winterfmt.

They were imported from the LLVM `llvmorg-23.1.7` release tag
(commit `6532c21545b74e8dbc62183785d397da73e2442e`). Only the
`clang/lib/Format` library and the `clang-format` driver are kept; the
upstream tests, editor integrations and documentation are not part of the
reduced tree.

The clang-format sources in this directory are unchanged between LLVM 23.1.5
and 23.1.7, so CI can link them against the latest LLVM 23.x development
packages available for the runner.

See `LICENSE.TXT` for the LLVM license.