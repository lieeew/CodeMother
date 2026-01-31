// 任务管理应用
class TaskManager {
    constructor() {
        this.tasks = this.loadTasks();
        this.currentFilter = 'all';
        this.searchTerm = '';
        this.init();
    }
    
    // 初始化应用
    init() {
        this.renderTasks();
        this.setupEventListeners();
        this.updateStats();
    }
    
    // 从本地存储加载任务
    loadTasks() {
        const tasksJSON = localStorage.getItem('tasks');
        return tasksJSON ? JSON.parse(tasksJSON) : [];
    }
    
    // 保存任务到本地存储
    saveTasks() {
        localStorage.setItem('tasks', JSON.stringify(this.tasks));
    }
    
    // 添加新任务
    addTask(taskData) {
        const newTask = {
            id: Date.now(), // 使用时间戳作为唯一ID
            title: taskData.title,
            description: taskData.description,
            priority: taskData.priority,
            dueDate: taskData.dueDate,
            completed: false,
            createdAt: new Date().toISOString()
        };
        
        this.tasks.push(newTask);
        this.saveTasks();
        this.renderTasks();
        this.updateStats();
    }
    
    // 删除任务
    deleteTask(taskId) {
        this.tasks = this.tasks.filter(task => task.id !== taskId);
        this.saveTasks();
        this.renderTasks();
        this.updateStats();
    }
    
    // 切换任务完成状态
    toggleTaskCompletion(taskId) {
        this.tasks = this.tasks.map(task => {
            if (task.id === taskId) {
                return { ...task, completed: !task.completed };
            }
            return task;
        });
        
        this.saveTasks();
        this.renderTasks();
        this.updateStats();
    }
    
    // 编辑任务
    editTask(taskId, updatedData) {
        this.tasks = this.tasks.map(task => {
            if (task.id === taskId) {
                return { ...task, ...updatedData };
            }
            return task;
        });
        
        this.saveTasks();
        this.renderTasks();
        this.updateStats();
    }
    
    // 获取过滤后的任务列表
    getFilteredTasks() {
        let filteredTasks = this.tasks;
        
        // 应用筛选器
        if (this.currentFilter === 'pending') {
            filteredTasks = filteredTasks.filter(task => !task.completed);
        } else if (this.currentFilter === 'completed') {
            filteredTasks = filteredTasks.filter(task => task.completed);
        } else if (this.currentFilter === 'high') {
            filteredTasks = filteredTasks.filter(task => task.priority === 'high');
        }
        
        // 应用搜索
        if (this.searchTerm) {
            const term = this.searchTerm.toLowerCase();
            filteredTasks = filteredTasks.filter(task => 
                task.title.toLowerCase().includes(term) || 
                task.description.toLowerCase().includes(term)
            );
        }
        
        return filteredTasks;
    }
    
    // 渲染任务列表
    renderTasks() {
        const taskListElement = document.getElementById('taskList');
        const filteredTasks = this.getFilteredTasks();
        
        if (filteredTasks.length === 0) {
            taskListElement.innerHTML = `
                <div class="no-tasks">
                    <i class="fas fa-clipboard-list"></i>
                    <p>${this.tasks.length === 0 ? '暂无任务，请添加您的第一个任务！' : '没有找到匹配的任务'}</p>
                </div>
            `;
            return;
        }
        
        // 按优先级排序：高 > 中 > 低，未完成的任务在前
        const sortedTasks = filteredTasks.sort((a, b) => {
            // 先按完成状态排序（未完成的在前）
            if (a.completed !== b.completed) {
                return a.completed ? 1 : -1;
            }
            
            // 再按优先级排序
            const priorityOrder = { high: 3, medium: 2, low: 1 };
            return priorityOrder[b.priority] - priorityOrder[a.priority];
        });
        
        taskListElement.innerHTML = sortedTasks.map(task => this.createTaskElement(task)).join('');
    }
    
    // 创建任务DOM元素
    createTaskElement(task) {
        const priorityText = {
            high: '高',
            medium: '中',
            low: '低'
        };
        
        const priorityClass = {
            high: 'priority-high',
            medium: 'priority-medium',
            low: 'priority-low'
        };
        
        const dueDate = task.dueDate ? new Date(task.dueDate).toLocaleDateString('zh-CN') : '未设置';
        
        return `
            <div class="task-item ${task.priority}-priority ${task.completed ? 'completed' : ''}" data-id="${task.id}">
                <div class="task-content">
                    <div class="task-header">
                        <h3 class="task-title">${task.title}</h3>
                        <span class="task-priority ${priorityClass[task.priority]}">${priorityText[task.priority]}优先级</span>
                    </div>
                    <p class="task-description">${task.description || '无描述'}</p>
                    <div class="task-footer">
                        <div class="task-due-date">
                            <i class="far fa-calendar-alt"></i>
                            <span>截止日期: ${dueDate}</span>
                        </div>
                        <div class="task-actions">
                            <button class="complete-btn" data-action="complete">
                                <i class="fas ${task.completed ? 'fa-undo' : 'fa-check'}"></i>
                                ${task.completed ? '标记为未完成' : '标记为完成'}
                            </button>
                            <button class="edit-btn" data-action="edit">
                                <i class="fas fa-edit"></i> 编辑
                            </button>
                            <button class="delete-btn" data-action="delete">
                                <i class="fas fa-trash"></i> 删除
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        `;
    }
    
    // 更新任务统计
    updateStats() {
        const totalTasks = this.tasks.length;
        const pendingTasks = this.tasks.filter(task => !task.completed).length;
        const completedTasks = this.tasks.filter(task => task.completed).length;
        
        document.getElementById('totalTasks').textContent = totalTasks;
        document.getElementById('pendingTasks').textContent = pendingTasks;
        document.getElementById('completedTasks').textContent = completedTasks;
    }
    
    // 设置事件监听器
    setupEventListeners() {
        // 表单提交事件
        const taskForm = document.getElementById('taskForm');
        taskForm.addEventListener('submit', (e) => {
            e.preventDefault();
            
            const title = document.getElementById('taskTitle').value.trim();
            const description = document.getElementById('taskDescription').value.trim();
            const priority = document.getElementById('taskPriority').value;
            const dueDate = document.getElementById('taskDueDate').value;
            
            if (!title) {
                alert('请输入任务标题');
                return;
            }
            
            this.addTask({ title, description, priority, dueDate });
            
            // 重置表单
            taskForm.reset();
            document.getElementById('taskPriority').value = 'medium';
        });
        
        // 筛选按钮事件
        const filterButtons = document.querySelectorAll('.filter-btn');
        filterButtons.forEach(button => {
            button.addEventListener('click', () => {
                // 移除所有按钮的active类
                filterButtons.forEach(btn => btn.classList.remove('active'));
                // 为当前按钮添加active类
                button.classList.add('active');
                // 更新当前筛选器
                this.currentFilter = button.dataset.filter;
                this.renderTasks();
            });
        });
        
        // 搜索功能
        const searchInput = document.getElementById('searchInput');
        const searchBtn = document.getElementById('searchBtn');
        
        searchBtn.addEventListener('click', () => {
            this.searchTerm = searchInput.value.trim();
            this.renderTasks();
        });
        
        searchInput.addEventListener('keyup', (e) => {
            if (e.key === 'Enter') {
                this.searchTerm = searchInput.value.trim();
                this.renderTasks();
            }
        });
        
        // 任务列表事件委托
        const taskList = document.getElementById('taskList');
        taskList.addEventListener('click', (e) => {
            const taskItem = e.target.closest('.task-item');
            if (!taskItem) return;
            
            const taskId = parseInt(taskItem.dataset.id);
            const action = e.target.closest('button')?.dataset.action;
            
            if (action === 'complete') {
                this.toggleTaskCompletion(taskId);
            } else if (action === 'delete') {
                if (confirm('确定要删除这个任务吗？')) {
                    this.deleteTask(taskId);
                }
            } else if (action === 'edit') {
                this.handleEditTask(taskId);
            }
        });
    }
    
    // 处理任务编辑
    handleEditTask(taskId) {
        const task = this.tasks.find(t => t.id === taskId);
        if (!task) return;
        
        const newTitle = prompt('请输入新的任务标题：', task.title);
        if (newTitle === null) return; // 用户取消了编辑
        
        const newDescription = prompt('请输入新的任务描述：', task.description || '');
        if (newDescription === null) return;
        
        const newPriority = prompt('请输入新的优先级 (high/medium/low)：', task.priority);
        if (newPriority === null) return;
        
        // 验证优先级输入
        if (!['high', 'medium', 'low'].includes(newPriority)) {
            alert('优先级必须是 high, medium 或 low');
            return;
        }
        
        this.editTask(taskId, {
            title: newTitle.trim(),
            description: newDescription.trim(),
            priority: newPriority
        });
    }
}

// 当DOM加载完成后初始化应用
document.addEventListener('DOMContentLoaded', () => {
    const taskManager = new TaskManager();
});