package com.example.baitap11

import android.os.Bundle
import android.widget.EditText
import android.widget.SimpleCursorAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.baitap11.R
import com.example.baitap11.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: SimpleCursorAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        binding.viewModel = viewModel
        binding.lifecycleOwner = this

        viewModel.username = intent.getStringExtra("username")

        adapter = SimpleCursorAdapter(
            this,
            android.R.layout.simple_list_item_1,
            null,
            arrayOf("task"),
            intArrayOf(android.R.id.text1),
            0
        )
        binding.listViewTasks.adapter = adapter

        viewModel.loadTasks()

        viewModel.tasks.observe(this) { cursor ->
            adapter.changeCursor(cursor)
        }

        viewModel.message.observe(this) { message ->
            if (message.isNotEmpty()) {
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }
        }

        binding.listViewTasks.setOnItemLongClickListener { _, _, _, id ->
            val taskId = id.toString()
            AlertDialog.Builder(this)
                .setTitle("Tùy chọn")
                .setItems(arrayOf("Sửa", "Xóa")) { _, which ->
                    when (which) {
                        0 -> showEditDialog(taskId) // Sửa
                        1 -> showDeleteDialog(taskId) // Xóa
                    }
                }.show()
            true
        }
    }

    private fun showEditDialog(taskId: String) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Sửa công việc")

        val input = EditText(this)
        builder.setView(input)

        builder.setPositiveButton("Lưu") { _, _ ->
            val updatedTask = input.text.toString()
            viewModel.updateTask(taskId, updatedTask)
        }
        builder.setNegativeButton("Hủy") { dialog, _ ->
            dialog.cancel()
        }

        builder.show()
    }

    private fun showDeleteDialog(taskId: String) {
        AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc chắn muốn xóa công việc này?")
            .setPositiveButton("Xóa") { _, _ ->
                viewModel.deleteTask(taskId)
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}
