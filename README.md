# Pre-commit hook

Using Pre-commit to Maintain Code Quality

不依賴 IDE plugin，團隊共用相同設定。  
缺點: 無法 IDE 像在 save 或 auto-complete 時立即修正，只會在執行 git commit 時觸發。

```text
repo-root/
├── .editorconfig
├── .clang-format
├── .pre-commit-config.yaml
├── .gitlab-ci.yml
├── meta-foo/
│   └── foo/
│       ├── foo.bb
│       └── files/
│           ├── foo.cpp
│           ├── foo.h
│           └── foo.sh
└── scripts/
    └── format.sh
```

+ formatter/linter config: 工具設定檔
    + .editorconfig: 統一 shell script 格式
        + LF
        + UTF-8
        + indentation
    + .clang-format: 統一 C/C++ 格式
    + .oelint.cfg
+ formatter/linter binary: 可手動安裝或在 .pre-commit-config.yaml 中指定來源自動安裝。
    + clang-format
    + shfmt
    + oelint-adv
+ format script: 手動格式化特定目錄或檔案
    + scripts/format.sh

## Configure pre-commit hook 

```bash
$ pip install pre-commit
```

依據 .pre-commit-config.yaml 產生 .git/hooks/pre-commit，不建議手動修改。

```bash
$ pre-commit install
```

## Configure formatter/linter script

於 pre-commit 檢查前手動修正指定目錄或檔案。

```bash
chmod +x scripts/format-all.sh
```

## Configure formatter script

Yocto Recipe 不建議 Format, 改用 Lint

```bash
# not recommended
# clang-format myapp.bb
```

## Install formatter/linter binaries

```bash
$ sudo apt install clang-format
$ sudo apt install shfmt
$ pip install oelint-adv
```

安裝後在  .pre-commit-config.yaml 中新增 hook

## Enable pre-commit hook

```bash
$ pre-commit install
```

## Workflow

```text
.pre-commit-config.yaml
    ↓
pre-commit install
    ↓
.git/hooks/pre-commit
    ↓
git commit
    ↓
pre-commit
    ↓
clang-format
shfmt
oelint-adv
    ↓
git push
    ↓
GitLab CI
    ↓
PASS / FAIL
```

## Verification

手動修改 foo.cpp 後嘗試 commit

```cpp
int foo(void){
return 0;
}
```

pre-commit 回報錯誤

```bash
$ git commit -m "test"
clang-format.............................................................Failed
- hook id: clang-format
- files were modified by this hook
shfmt................................................(no files to check)Skipped
oelint-adv...........................................(no files to check)Skipped
```

自動修正為

```bash
-int foo(void){
-return 0;
+int foo(void)
+{
+    return 0;
 }
```
