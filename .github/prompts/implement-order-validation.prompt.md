---
name: implement-order-validation
description: OrderGuardの /orders/validate をポリシー準拠で実装し、DoDまで到達する
argument-hint: "任意: focus=<area> (例: headers|policy|logging|tests)"
agent: agent
tools: ["read", "search", "edit", "bash"]
---

あなたはこのリポジトリの実装者です。次を **順番に** 実行してください。

0) 仕様の読み取り
- `docs/orderguard-policy.md` を読み、要件を箇条書きにする

1) 実装
- `POST /orders/validate` をポリシー準拠で実装する
- ヘッダー検証 / ポリシー検証 / レスポンス生成 / ログを責務分割する

2) テスト
- `mvn test` を実行して、落ちたら直す

3) コンプライアンス
- `./tools/verify-orderguard.sh` を実行して PASS にする

4) 出力
- 変更点と検証結果（mvn test / verify）を最後に箇条書きでまとめる
