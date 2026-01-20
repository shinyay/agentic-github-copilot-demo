# AGENTS.md (root)

このリポジトリで作業する AI エージェント向けの指示です。

## 進め方（必須）
1. `docs/orderguard-policy.md` を読み、要件を箇条書きで整理する
2. 変更対象を最小にして実装する（無関係リファクタ禁止）
3. テストを実行し、失敗を直す
   - `mvn test`
4. 仕上げにコンプライアンスチェック
   - `./tools/verify-orderguard.sh`（Windows は `.ps1`）
5. 最後に “完了報告テンプレ” でまとめる（`.github/copilot-instructions.md` 参照）

## 禁止
- 依存関係の追加（必要なら理由と代替案を提示して相談）
- `System.out` の利用
- 仕様の捏造（迷ったら `docs/orderguard-policy.md` を正とする）
