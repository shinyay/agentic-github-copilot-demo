---
name: run-orderguard-compliance
description: OrderGuardのコンプライアンスチェックを実行し、修正点を列挙する
agent: agent
tools: ["read", "search", "bash"]
---

次を実行し、結果を要約してください。

- `./tools/verify-orderguard.sh`

FAIL の場合:
- どの要件が不足しているかを `docs/orderguard-policy.md` と照合して説明する
- 修正方針を最短で提案する（余計なリファクタはしない）
