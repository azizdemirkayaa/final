package edu.yeditepe.acm431.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.yeditepe.acm431.taskmanager.ui.TaskScreen
import edu.yeditepe.acm431.taskmanager.ui.theme.TaskManagerTheme
import edu.yeditepe.acm431.taskmanager.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskManagerTheme {
                val taskViewModel: TaskViewModel = viewModel()
                TaskScreen(viewModel = taskViewModel)
            }
        }
    }
}
