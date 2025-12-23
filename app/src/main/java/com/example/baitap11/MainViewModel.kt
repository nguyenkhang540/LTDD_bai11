package com.example.baitap11

import android.app.Application
import android.database.Cursor
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val dbHelper = DBHelper(application)
    
    var username: String? = null

    val newTask = MutableLiveData<String>()
    
    private val _tasks = MutableLiveData<Cursor>()
    val tasks: LiveData<Cursor> get() = _tasks

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> get() = _message

    private val _showEditDialog = MutableLiveData<Pair<String, String>>()
    val showEditDialog: LiveData<Pair<String, String>> get() = _showEditDialog

    private val _showDeleteDialog = MutableLiveData<String>()
    val showDeleteDialog: LiveData<String> get() = _showDeleteDialog

    fun loadTasks() {
        username?.let { user ->
            val cursor = dbHelper.getTasks(user)
            _tasks.value = cursor!!
        }
    }

    fun onAddTaskClicked() {
        val task = newTask.value
        if (!task.isNullOrEmpty()) {
            username?.let { user ->
                if (dbHelper.insertTask(task, user)) {
                    _message.value = "Thêm công việc thành công"
                    newTask.value = ""
                    loadTasks()
                } else {
                    _message.value = "Thêm công việc thất bại"
                }
            }
        } else {
            _message.value = "Vui lòng nhập công việc"
        }
    }
    
    fun updateTask(taskId: String, updatedTask: String) {
        if (updatedTask.isNotEmpty()) {
            if (dbHelper.updateTask(taskId, updatedTask)) {
                _message.value = "Cập nhật thành công"
                loadTasks()
            } else {
                _message.value = "Cập nhật thất bại"
            }
        } else {
             _message.value = "Công việc không được để trống"
        }
    }
    
    fun deleteTask(taskId: String) {
        if (dbHelper.deleteTask(taskId)) {
            _message.value = "Xóa thành công"
            loadTasks()
        } else {
            _message.value = "Xóa thất bại"
        }
    }
}
