#!/bin/sh
set -e

echo "clang-format: formatting c and cpp files"

find . \( -name "*.c" -o -name "*.cpp" -o -name "*.h" -o -name "*.hpp" \) -exec clang-format -i {} \;

echo "shfmt: formatting shell scripts"

find . -name "*.sh" -exec shfmt -w {} \;

echo "formatter done"
