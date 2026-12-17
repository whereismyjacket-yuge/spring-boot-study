package com.example.study.model;

/**
 * タスク1件分のデータ（モデル）。
 *
 * id    : タスクを識別する番号
 * title : タスク名
 * done  : 完了したかどうか
 *
 * JSON に変換されると {"id":1,"title":"牛乳を買う","done":false} の形になる。
 * getter があるフィールドが JSON に出る（Jackson というライブラリが変換する）。
 */
public class Task {

    private Long id;
    private String title;
    private boolean done;

    public Task() {
    }

    public Task(Long id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
