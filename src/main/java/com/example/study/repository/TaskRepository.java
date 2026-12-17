package com.example.study.repository;

import com.example.study.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
* データの読み書き専用。
*
* 3層構成での役割: 「保存先」とのやり取りだけを担当する。
* 入力／内部処理／出力で言うと、出力先（保存先）であり、
* 読み取り時は入力の供給元でもある。
*
* 本物の業務ではここが DB（MySQL、PostgreSQL、Oracle など）への
* SQL 発行になる（MyBatis や Spring Data JPA を使うことが多い）。
* この勉強用プロジェクトでは DB のセットアップを省くため、
* メモリ内のリストで代用している。違いは次の通り。
*
* - アプリを止めるとデータが消える（DB なら残る）
* - 複数のサーバでデータを共有できない（DB なら共有できる）
* - 検索や並び替えは自分でコードを書く（DB なら SQL で書く）
*
* ただし「Service から見た使い方（findAll / save / deleteById）」は
* 本物の Repository と同じ形にしてあるので、後で DB に差し替えても
* Service 側はほぼ変更なしで済む。これが層を分ける利点。
*/
@Repository
public class TaskRepository {

private final List<Task> tasks = new ArrayList<>();
private final AtomicLong nextId = new AtomicLong(1);

public TaskRepository() {
// 動作確認しやすいよう、初期データを2件入れておく
save(new Task(null, "サンプルタスク1", false));
save(new Task(null, "サンプルタスク2", true));
}

/** 全件取得する。本物なら SELECT * FROM task に相当。 */
public List<Task> findAll() {
return new ArrayList<>(tasks);
}

/** id で1件取得する。無ければ Optional.empty()。本物なら WHERE id =? に相当。 */
public Optional<Task> findById(Long id) {
return tasks.stream()
.filter(task -> task.getId().equals(id))
.findFirst();
}

/** 保存する。id が無ければ採番して追加する。本物なら INSERT に相当。 */
public Task save(Task task) {
if (task.getId() == null) {
task.setId(nextId.getAndIncrement());
tasks.add(task);
}
return task;
}

/** id で削除する。削除できたら true。本物なら DELETE WHERE id =? に相当。 */
public boolean deleteById(Long id) {
return tasks.removeIf(task -> task.getId().equals(id));
}
}
