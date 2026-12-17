package com.example.study.controller;

import com.example.study.model.Task;
import com.example.study.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
* HTTP の入口。
*
* 3層構成での役割: リクエスト（電文）を受け取り、Service を呼び、
* 結果をレスポンス（電文）として返す。入力と出力の両端を担当する。
*
* - 入力: URL、クエリパラメータ、リクエストボディの JSON を受け取る
* - 出力: 戻り値のオブジェクトが自動で JSON に変換されて返る
* - 本処理は書かない。判定や加工は Service に任せる
*
* @RestController を付けると、戻り値がそのまま JSON レスポンスになる。
* @RequestMapping("/tasks") で、このクラスの URL の先頭が /tasks になる。
*/
@RestController
@RequestMapping("/tasks")
public class TaskController {

private final TaskService taskService;

public TaskController(TaskService taskService) {
this.taskService = taskService;
}

/** GET /tasks — タスク一覧を返す。 */
@GetMapping
public List<Task> list() {
return taskService.findAll();
}

/**
* GET /tasks/{id} — id 指定で1件返す。
* {id} の部分が @PathVariable で引数に入る。
* 無ければ 404 Not Found を返す。
*/
@GetMapping("/{id}")
public ResponseEntity<Task> get(@PathVariable Long id) {
return taskService.findById(id)
.map(ResponseEntity::ok)
.orElse(ResponseEntity.notFound().build());
}

/**
* POST /tasks — タスクを追加する。
* リクエストボディの JSON（例: {"title":"牛乳を買う"}）が
* @RequestBody で Map に変換されて入ってくる。
* 成功したら 201 Created と、作られたタスクを返す。
*/
@PostMapping
public ResponseEntity<?> create(@RequestBody Map<String, String> body) {
try {
Task created = taskService.create(body.get("title"));
return ResponseEntity.status(HttpStatus.CREATED).body(created);
} catch (IllegalArgumentException e) {
// Service の入力チェックに引っかかったら 400 Bad Request
return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
}
}

/**
* DELETE /tasks/{id} — id 指定で削除する。
* 成功したら 204 No Content（本文なし）、無ければ 404。
*/
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
if (taskService.delete(id)) {
return ResponseEntity.noContent().build();
}
return ResponseEntity.notFound().build();
}
}
