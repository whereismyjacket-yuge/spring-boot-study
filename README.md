# Spring Boot × Git 勉強用プロジェクト

タスク管理 API を題材に、Spring Boot の3層構成と Git / GitHub の基本操作を
**合計約60分**で一通り体験するためのプロジェクト。

前提: Java 21（JDK 21）がインストール済みであること（`java -version` で確認）。
Maven の個別インストールは不要。Maven Wrapper（mvnw）を同梱しているので、
Mac/Linux は `./mvnw`、Windows は `mvnw.cmd` を使う（初回だけ自動でダウンロードされる）。

## プロジェクト構成と3層の説明

```
spring-boot-study/
├── pom.xml Maven の設定（使うライブラリ、Java のバージョン）
├── README.md このファイル
└── src/
├── main/
│ ├── java/com/example/study/
│ │ ├── StudyApplication.java アプリの入口（main）
│ │ ├── controller/TaskController.java HTTP の受け口
│ │ ├── service/TaskService.java 業務ロジック
│ │ ├── repository/TaskRepository.java データ読み書き専用
│ │ └── model/Task.java データの形（id, title, done）
│ └── resources/application.properties ポート番号などの設定
└── test/java/com/example/study/service/TaskServiceTest.java 単体テスト
```

3層は「入力／内部処理／出力」に対応する。

| 層 | 役割 | 入力／処理／出力 |
|---|---|---|
| Controller | リクエスト（電文）を受け取り、レスポンス（電文）を返す | 入力と出力の両端 |
| Service | 入力チェック、業務ルール、処理の組み立て | 内部処理 |
| Repository | データの読み書きだけ（本物は DB、ここはメモリ内リスト） | 保存先 |

電文の流れ（POST /tasks の例）:

```
curl / ブラウザ
→ JSON電文 {"title":"牛乳を買う"}
→ TaskController.create() JSON を受け取る（入力）
→ TaskService.create() 空チェックなどの判定（内部処理）
→ TaskRepository.save() 保存する（保存先）
→ Task オブジェクトが JSON に変換されて返る（出力）
→ レスポンス電文 {"id":3,"title":"牛乳を買う","done":false}
```

API 一覧:

| メソッド | URL | 内容 |
|---|---|---|
| GET | `/tasks` | 一覧 |
| POST | `/tasks` | 追加（ボディ: `{"title":"..."}`） |
| GET | `/tasks/{id}` | 1件取得 |
| DELETE | `/tasks/{id}` | 削除 |

## 起動方法と動作確認

```bash
./mvnw spring-boot:run
```

起動したら別ターミナルで:

```bash
curl http://localhost:8080/tasks
curl -X POST http://localhost:8080/tasks -H "Content-Type: application/json" -d '{"title":"牛乳を買う"}'
curl http://localhost:8080/tasks/1
curl -X DELETE http://localhost:8080/tasks/1
```

テスト: `./mvnw test`（Windows は `mvnw.cmd test`）

---

## 60分カリキュラム

タイマーを置いて、上から順にやる。各ステップの最後に
「業務でどう使うか」を1行付けた。

### 0〜10分: clone して起動、API 確認

**VS Code 操作**

1. VS Code を開く → 左下の「><」またはコマンドパレット（Ctrl+Shift+P）→「Git: Clone」
2. GitHub のリポジトリ URL を貼る → 保存先フォルダを選ぶ
3. 「開きますか？」で「開く」
4. ターミナル（Ctrl+@）で `./mvnw spring-boot:run` を実行
5. ブラウザで http://localhost:8080/tasks を開く

**コマンドの場合**

```bash
git clone https://github.com/<ユーザー名>/spring-boot-study.git
cd spring-boot-study
./mvnw spring-boot:run
# 別ターミナルで
curl http://localhost:8080/tasks
curl -X POST http://localhost:8080/tasks -H "Content-Type: application/json" -d '{"title":"牛乳を買う"}'
```

確認ポイント: 一覧が JSON で返る。POST すると id が採番されて増える。

> 業務でどう使うか: 参画初日に現場のリポジトリを clone してローカルで起動できることが、最初の仕事になる。

### 10〜25分: 3層のコードを追う

**VS Code 操作**

1. `TaskController.java` を開き、`create` メソッドの `taskService.create(...)` にカーソルを置く
2. F12（定義へ移動）で `TaskService.create` へ飛ぶ
3. さらに `taskRepository.save(...)` で F12 → `TaskRepository.save` へ飛ぶ
4. Alt+← で戻る

**コマンドの場合**（grep で追う）

```bash
grep -rn "create" src/main/java/
grep -rn "class Task" src/main/java/
```

読む順番と確認ポイント:

1. `TaskController` — `@PostMapping`、`@RequestBody` で JSON 電文が入ってくる場所
2. `TaskService` — 空タイトルを弾く判定。ここが業務ロジック
3. `TaskRepository` — 保存先。本物なら SQL、ここはリスト。コメントに違いが書いてある
4. `Task` — JSON の形（id / title / done）と対応している

> 業務でどう使うか: 調査は「入口（Controller）→ 本処理（Service）→ 保存先（Repository）」の順に辿るのが基本形。クラス名 grep もこの順で絞れる。

### 25〜40分: feature ブランチ → 変更 → add / commit / push

やること: `feature/add-my-name` ブランチを切って、この README の末尾に
自分の名前を1行追記し、コミットして push する。

**VS Code 操作**

1. 左下のブランチ名（main）をクリック →「新しいブランチを作成」→ `feature/add-my-name` と入力
2. README.md の末尾に名前を追記して保存（Ctrl+S）
3. 左側の「ソース管理」アイコン（枝のマーク）を開く。変更ファイルに「+」（変更をステージ）= add
4. 上の入力欄にコミットメッセージ（例: `READMEに名前を追記`）を書いて ✓（コミット）
5. 「変更の同期」または「…」→「プッシュ」= push

**コマンドの場合**

```bash
git switch -c feature/add-my-name # ブランチを作って切り替え（古い書き方は git checkout -b）
# README.md を編集して保存
git status # 何が変わったか確認
git add README.md # ステージに載せる（コミット候補にする）
git commit -m "READMEに名前を追記" # ローカルに記録する
git push -u origin feature/add-my-name # GitHub へ送る（初回は -u で追跡設定）
```

用語の整理:

- **add（ステージング）**: 次のコミットに入れる変更を選ぶ。全部入れるなら `git add.`
- **commit**: ローカルの履歴に記録する。まだ GitHub には送られていない
- **push**: ローカルのコミットを GitHub（リモート）へ送る
- **pull**: GitHub の最新をローカルに取り込む（`git pull`）

> 業務でどう使うか: 作業は必ず feature ブランチでやる。main に直接コミットしないのが現場の鉄則。

### 40〜50分: プルリクエスト作成とマージ

**GitHub 上の操作**

1. GitHub のリポジトリページを開く。「Compare & pull request」ボタンが出ているので押す
2. タイトルと説明を書く（何を変えたか、なぜか）
3. 「Create pull request」
4. 差分（Files changed）を確認して「Merge pull request」→「Confirm merge」
5. マージできたらブランチは削除してよい（Delete branch）

**ローカルに戻って後片付け**

```bash
git switch main
git pull # マージ結果をローカルに取り込む
git branch -d feature/add-my-name # 使い終わったローカルブランチを消す
```

VS Code の場合: 左下のブランチ名をクリックして main に切り替え →
ソース管理の「…」→「プル」。ブランチ削除はコマンドが確実。

> 業務でどう使うか: プルリクエスト（PR）はレビューの入口。差分を見てもらって承認されてからマージする、が現場の流れ。

### 50〜60分: develop ブランチの意味と業務の流れ、コンフリクトの入口

ブランチ戦略（Git Flow の簡略版）:

```
main 本番に出ているもの。直接コミット禁止。リリースの節目だけ更新
↑
develop 開発の本線。完成した feature がここに集まる
↑
feature/* 機能ごとの作業ブランチ。1タスク1ブランチ
```

業務の流れ:

1. `develop` から `feature/xxx` を切る
2. 作業して add / commit / push
3. `feature/xxx` → `develop` へプルリクエスト。レビュー後にマージ
4. リリースのタイミングで `develop` → `main` へマージ

現場によっては develop が無く、`feature/*` → `main` に直接 PR する
（GitHub Flow）ことも多い。どちらかは現場のルールに従う。

**コンフリクトの入口**（時間が余ったら体験する）

コンフリクトは「同じ行を別々のブランチで変えた」ときに起きる。

```bash
git switch -c feature/conflict-a
# README の1行目を書き換えて commit
git switch main
# 同じ1行目を別の内容に書き換えて commit
git merge feature/conflict-a # ← ここでコンフリクト発生
```

ファイルに `<<<<<<<` `=======` `>>>>>>>` の印が入るので、
残したい内容に書き直して印を消し、`git add` → `git commit` で解消。
VS Code ではコンフリクト箇所に「現在の変更を取り込む」などのボタンが出る。

> 業務でどう使うか: コンフリクトは日常茶飯事。慌てず「どちらの変更を残すか」を確認して解消する。分からなければ書いた本人に聞くのが正解。

---

## 60分で身につくこと

- clone して Spring Boot を起動し、API を叩ける
- Controller → Service → Repository の流れと JSON 電文の出入りが読める
- feature ブランチを切って add / commit / push できる
- プルリクエストを作ってマージできる
- main / develop / feature の役割と、コンフリクトの起き方が分かる

## 名前を追記する場所

<!-- 課題: ここに自分の名前を1行追記して、feature ブランチから PR を出す -->
-- yuge
