// 任务记录管理器 - JavaScript

// 获取DOM元素
const taskInput = document.getElementById('taskInput');
const prioritySelect = document.getElementById('prioritySelect');
const addTaskBtn = document.getElementById('addTaskBtn');
const taskList = document.getElementById('taskList');
const filterBtns = document.querySelectorAll('.filter-btn');
const totalTasksEl = document.getElementById('totalTasks');
const pendingTasksEl = document.getElementById('pendingTasks');
const completedTasksEl = document.getElementById('completedTasks');
const currentYearEl = document.getElementById('currentYear');

// 任务数组
let tasks = JSON.parse(localStorage.getItem('tasks')) || [];
let currentFilter = 'all';

// 初始化应用
function initApp() {
    // 设置当前年份
    currentYearEl.textContent = new Date().getFullYear();
    
    // 加载任务
    loadTasks();
    
    // 更新统计信息
    updateStats();
    
    // 设置事件监听器
    setupEventListeners();
}

// 设置事件监听器
function setupEventListeners() {
    // 添加任务按钮点击事件
    addTaskBtn.addEventListener('click', addTask);
    
    // 输入框回车键添加任务
    taskInput.addEventListener('keypress', function(e) {
        if (e.key === 'Enter') {
            addTask();
        }
    });
    
    // 筛选按钮点击事件
    filterBtns.forEach(btn => {
        btn.addEventListener('click', function() {
            // 移除所有按钮的active类
            filterBtns.forEach(b => b.classList.remove('active'));
            // 为当前按钮添加active类
            this.classList.add('active');
            // 更新筛选器
            currentFilter = this.getAttribute('data-filter');
            // 重新加载任务
            loadTasks();
        });
    });
}

// 添加新任务
function addTask() {
    const title = taskInput.value.trim();
    const priority = prioritySelect.value;
    
    if (title === '') {
        alert('请输入任务内容');
        taskInput.focus();
        return;
    }
    
    // 创建新任务对象
    const newTask = {
        id: Date.now(),
        title: title,
        priority: priority,
        completed: false,
        createdAt: new Date().toISOString()
    };
    
    // 添加到任务数组
    tasks.push(newTask);
    
    // 保存到本地存储
    saveTasks();
    
    // 清空输入框
    taskInput.value = '';
    taskInput.focus();
    
    // 重新加载任务列表
    loadTasks();
    
    // 更新统计信息
    updateStats();
}

// 保存任务到本地存储
function saveTasks() {
    localStorage.setItem('tasks', JSON.stringify(tasks));
}

// 加载任务列表
function loadTasks() {
    // 清空任务列表
    taskList.innerHTML = '';
    
    // 根据筛选器过滤任务
    let filteredTasks = tasks;
    
    if (currentFilter === 'pending') {
        filteredTasks = tasks.filter(task => !task.completed);
    } else if (currentFilter === 'completed') {
        filteredTasks = tasks.filter(task => task.completed);
    }
    
    // 如果没有任务，显示空状态
    if (filteredTasks.length === 0) {
        const emptyState = document.createElement('div');
        emptyState.className = 'empty-state';
        emptyState.innerHTML = `
            <i class="fas fa-clipboard-list"></i>
            <p>${getEmptyStateMessage()}</p>
        `;
        taskList.appendChild(emptyState);
        return;
    }
    
    // 按创建时间倒序排列
    filteredTasks.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt));
    
    // 添加每个任务到列表
    filteredTasks.forEach(task => {
        const taskElement = createTaskElement(task);
        taskList.appendChild(taskElement);
    });
}

// 根据筛选器获取空状态消息
function getEmptyStateMessage() {
    switch(currentFilter) {
        case 'pending':
            return '暂无待完成任务';
        case 'completed':
            return '暂无已完成任务';
        default:
            return '暂无任务，请添加您的第一个任务';
    }
}

// 创建任务元素
function createTaskElement(task) {
    const taskEl = document.createElement('div');
    taskEl.className = `task-item ${task.completed ? 'completed' : ''}`;
    taskEl.setAttribute('data-id', task.id);
    
    // 格式化日期
    const date = new Date(task.createdAt);
    const formattedDate = `${date.getFullYear()}-${(date.getMonth()+1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}`;
    
    // 获取优先级文本和类名
    const priorityText = getPriorityText(task.priority);
    const priorityClass = `priority-${task.priority}`;
    
    taskEl.innerHTML = `
        <input type="checkbox" class="task-checkbox" ${task.completed ? 'checked' : ''}>
        <div class="task-content">
            <h3 class="task-title">${task.title}</h3>
            <div class="task-meta">
                <span class="priority-badge ${priorityClass}">${priorityText}</span>
                <span class="task-date">
                    <i class="far fa-calendar"></i> ${formattedDate}
                </span>
            </div>
        </div>
        <div class="task-actions">
            <button class="delete-btn" title="删除任务">
                <i class="fas fa-trash"></i>
            </button>
        </div>
    `;
    
    // 添加事件监听器
    const checkbox = taskEl.querySelector('.task-checkbox');
    const deleteBtn = taskEl.querySelector('.delete-btn');
    
    checkbox.addEventListener('change', function() {
        toggleTaskCompletion(task.id);
    });
    
    deleteBtn.addEventListener('click', function() {
        deleteTask(task.id);
    });
    
    return taskEl;
}

// 获取优先级文本
function getPriorityText(priority) {
    switch(priority) {
        case 'low':
            return '低优先级';
        case 'medium':
            return '中优先级';
        case 'high':
            return '高优先级';
        default:
            return '中优先级';
    }
}

// 切换任务完成状态
function toggleTaskCompletion(taskId) {
    const taskIndex = tasks.findIndex(task => task.id === taskId);
    
    if (taskIndex !== -1) {
        tasks[taskIndex].completed = !tasks[taskIndex].completed;
        saveTasks();
        loadTasks();
        updateStats();
    }
}

// 删除任务
function deleteTask(taskId) {
    if (confirm('确定要删除这个任务吗？')) {
        tasks = tasks.filter(task => task.id !== taskId);
        saveTasks();
        loadTasks();
        updateStats();
    }
}

// 更新统计信息
function updateStats() {
    const total = tasks.length;
    const completed = tasks.filter(task => task.completed).length;
    const pending = total - completed;
    
    totalTasksEl.textContent = total;
    completedTasksEl.textContent = completed;
    pendingTasksEl.textContent = pending;
}

// 初始化应用
document.addEventListener('DOMContentLoaded', initApp);