package com.example.study.service;

import com.example.study.model.Task;
import com.example.study.repository.TaskRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * TaskService の単体テスト。
 * 実行方法: mvn test
 *
 * Spring を起動せず、Repository と Service を直接 new して確かめる。
 * これが「単体テスト」で、業務でもまず Service のロジックをこうやって守る。
 */
class TaskServiceTest {

    @Test
    void タスクを追加するとidが採番されて一覧に増える() {
        TaskService service = new TaskService(new TaskRepository());
        int before = service.findAll().size();

        Task created = service.create("テストタスク");

        assertEquals(before + 1, service.findAll().size());
        assertEquals("テストタスク", created.getTitle());
        assertFalse(created.isDone());
        assertTrue(created.getId() != null);
    }

    @Test
    void タイトルが空なら例外になる() {
        TaskService service = new TaskService(new TaskRepository());

        assertThrows(IllegalArgumentException.class, () -> service.create(""));
        assertThrows(IllegalArgumentException.class, () -> service.create(null));
    }
}
