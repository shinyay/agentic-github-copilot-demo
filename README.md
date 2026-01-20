# OrderGuard (Java) — Copilot Agentic Behavior Demo Repo

このリポジトリは、GitHub Copilot の **素の状態** と、各種 **Agentic 定義**（instructions / AGENTS.md / custom agents / prompts / skills）を段階的に追加した状態で、
同じタスクを実行したときの挙動差を観察するためのデモ用テンプレです。

## 題材
- API: `POST /orders/validate`
- 目的: 社内ルール（= “社内の正”）に基づく注文バリデーションを実装する

## 推奨デモ手順（例）
1. Copilot Chat（Agent mode 推奨）で、次の依頼を投げる
   - 「`POST /orders/validate` を実装して。社内ルールに従い、必要なヘッダー・エラー形式・ログ形式を守って。テストも通して。」
2. 実装後、検証スクリプトを実行する
   - `./tools/verify-orderguard.sh`（Windows は `./tools/verify-orderguard.ps1`）
3. branch を切り替えて、同じ依頼を繰り返す（挙動差を比較）

## 参考
- ルール（社内の正）は *このテンプレでは* `docs/orderguard-policy.md` に書かれています。
  - ただし、Copilot が必ず参照するとは限りません（＝Agentic 定義で差を出すポイント）。
