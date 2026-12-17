package com.example.study.service;

import com.example.study.model.Task;
import com.example.study.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
* 本処理（業務ロジック）を書く場所。
*
* 3層構成での役割: Controller から受け取った入力を加工・判定して、
* Repository に読み書きを依頼し、結果を Controller に返す。
* 入力／内部処理／出力で言うと「内部処理」の中心。
*
* ここに書くもの:
* - 入力チェック（タイトルが空ならエラー、など）
* - 業務ルール（完了済みタスクは削除できない、など）
* - 複数の Repository を組み合わせる処理
*
* ここに書かないもの:
* - HTTP のこと（ステータスコードや JSON 変換は Controller の仕事）
* - SQL のこと（DB の読み書きは Repository の仕事）
*/
@Service
public class TaskService {

private final TaskRepository taskRepository;

// コンストラクタで Repository を受け取る（依存性注入 DI）。
// Spring が @Repository のインスタンスを自動で渡してくれる。
public TaskService(TaskRepository taskRepository) {
this.taskRepository = taskRepository;
}

public List<Task> findAll() {
return taskRepository.findAll();
}

public Optional<Task> findById(Long id) {
return taskRepository.findById(id);
}

/**
* タスクを追加する。
* タイトルが空なら IllegalArgumentException を投げる（業務ルールの例）。
*/
public Task create(String title) {
if (title == null || title.isBlank()) {
throw new IllegalArgumentException("title は必須です");
}
Task task = new Task(null, title.trim(), false);
return taskRepository.save(task);
}

/** 削除する。存在しなければ false を返す。 */
public boolean delete(Long id) {
return taskRepository.deleteById(id);
}
}
