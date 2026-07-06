/**
 * 校园失物招领系统 - 公共 JS 工具库
 * API 请求封装 + 工具函数 + 导航栏管理
 */

// ========== API 客户端 ==========
const ApiClient = {
    BASE_URL: '/lost-found',

    getToken() {
        return localStorage.getItem('token') || '';
    },

    getUser() {
        try {
            return JSON.parse(localStorage.getItem('user') || 'null');
        } catch (e) {
            return null;
        }
    },

    async request(url, options = {}) {
        const headers = {
            'Content-Type': 'application/json',
            'Authorization': 'Bearer ' + this.getToken(),
            ...options.headers
        };

        if (options.body instanceof FormData) {
            delete headers['Content-Type'];
        }

        try {
            const response = await fetch(this.BASE_URL + url, { ...options, headers });

            if (response.status === 401) {
                localStorage.removeItem('token');
                localStorage.removeItem('user');
                const currentPath = window.location.pathname;
                if (!currentPath.includes('/admin/')) {
                    window.location.href = '/lost-found/pages/login.html';
                }
                return null;
            }

            if (response.status === 403) {
                showToast('权限不足，请联系管理员', 'error');
                return null;
            }

            const result = await response.json();
            return result;
        } catch (error) {
            console.error('API Error:', error);
            showToast('网络请求失败，请检查网络连接', 'error');
            return null;
        }
    },

    get(url, params = {}) {
        const query = new URLSearchParams();
        Object.keys(params).forEach(key => {
            if (params[key] !== null && params[key] !== undefined && params[key] !== '') {
                query.append(key, params[key]);
            }
        });
        const qs = query.toString();
        return this.request(url + (qs ? '?' + qs : ''), { method: 'GET' });
    },

    post(url, data) {
        return this.request(url, {
            method: 'POST',
            body: JSON.stringify(data)
        });
    },

    put(url, data) {
        return this.request(url, {
            method: 'PUT',
            body: JSON.stringify(data)
        });
    },

    delete(url) {
        return this.request(url, { method: 'DELETE' });
    },

    upload(url, formData) {
        return this.request(url, {
            method: 'POST',
            body: formData
        });
    }
};

// ========== Toast 通知 ==========
function showToast(message, type = 'success') {
    let container = document.querySelector('.toast-container');
    if (!container) {
        container = document.createElement('div');
        container.className = 'toast-container';
        document.body.appendChild(container);
    }

    const bgClass = type === 'success' ? 'bg-success' : type === 'error' ? 'bg-danger' : type === 'warning' ? 'bg-warning' : 'bg-info';
    const icon = type === 'success' ? 'check-circle' : type === 'error' ? 'x-circle' : 'info-circle';

    const toastEl = document.createElement('div');
    toastEl.className = `toast align-items-center text-white ${bgClass} border-0`;
    toastEl.setAttribute('role', 'alert');
    toastEl.innerHTML = `
        <div class="d-flex">
            <div class="toast-body"><i class="bi bi-${icon} me-2"></i>${message}</div>
            <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast"></button>
        </div>`;
    container.appendChild(toastEl);

    const toast = new bootstrap.Toast(toastEl, { delay: 3000 });
    toast.show();
    toastEl.addEventListener('hidden.bs.toast', () => toastEl.remove());
}

// ========== 导航栏管理 ==========
function initNavbar() {
    const navbarNav = document.querySelector('#navbarNav .navbar-nav');
    if (!navbarNav) return;

    const user = ApiClient.getUser();
    const isLoggedIn = !!user;
    const isAdmin = user && user.role === 'admin';

    const guestLinks = `
        <li class="nav-item"><a class="nav-link" href="/lost-found/pages/lost-list.html"><i class="bi bi-search"></i> 失物列表</a></li>
        <li class="nav-item"><a class="nav-link" href="/lost-found/pages/found-list.html"><i class="bi bi-box"></i> 招领列表</a></li>
        <li class="nav-item"><a class="nav-link" href="/lost-found/pages/login.html"><i class="bi bi-person"></i> 登录</a></li>
        <li class="nav-item"><a class="nav-link" href="/lost-found/pages/register.html"><i class="bi bi-pencil-square"></i> 注册</a></li>`;

    const userLinks = `
        <li class="nav-item"><a class="nav-link" href="/lost-found/pages/lost-list.html"><i class="bi bi-search"></i> 失物列表</a></li>
        <li class="nav-item"><a class="nav-link" href="/lost-found/pages/found-list.html"><i class="bi bi-box"></i> 招领列表</a></li>
        <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                <i class="bi bi-plus-circle"></i> 发布信息
            </a>
            <ul class="dropdown-menu">
                <li><a class="dropdown-item" href="/lost-found/pages/publish-lost.html"><i class="bi bi-question-circle"></i> 发布失物</a></li>
                <li><a class="dropdown-item" href="/lost-found/pages/publish-found.html"><i class="bi bi-check-circle"></i> 发布招领</a></li>
            </ul>
        </li>
        ${isAdmin ? `
        <li class="nav-item"><a class="nav-link" href="/lost-found/pages/admin/dashboard.html"><i class="bi bi-shield-lock"></i> 管理后台</a></li>
        ` : ''}
        <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                <i class="bi bi-person-circle"></i> ${user ? user.username : '用户'}
            </a>
            <ul class="dropdown-menu dropdown-menu-end">
                <li><a class="dropdown-item" href="/lost-found/pages/profile.html"><i class="bi bi-gear"></i> 个人中心</a></li>
                <li><hr class="dropdown-divider"></li>
                <li><a class="dropdown-item" href="#" onclick="logout()"><i class="bi bi-box-arrow-right"></i> 退出登录</a></li>
            </ul>
        </li>`;

    navbarNav.innerHTML = isLoggedIn ? userLinks : guestLinks;
}

function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    window.location.href = '/lost-found/index.html';
}

// ========== 认证检查 ==========
function checkAuth() {
    const token = localStorage.getItem('token');
    const user = ApiClient.getUser();
    const currentPath = window.location.pathname;

    const authPages = ['profile.html', 'change-password.html', 'publish-lost.html', 'publish-found.html', 'match-results.html'];

    const pageName = currentPath.split('/').pop();

    if (authPages.includes(pageName) && !token) {
        window.location.href = '/lost-found/pages/login.html?redirect=' + encodeURIComponent(currentPath);
        return false;
    }

    if (currentPath.includes('/admin/') && pageName !== 'login.html') {
        if (!token || !user || user.role !== 'admin') {
            window.location.href = '/lost-found/pages/admin/login.html';
            return false;
        }
    }

    return true;
}

// ========== 日期格式化 ==========
function formatDate(dateStr) {
    if (!dateStr) return '';
    const d = new Date(dateStr);
    const year = d.getFullYear();
    const month = String(d.getMonth() + 1).padStart(2, '0');
    const day = String(d.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
}

function formatDateTime(dateStr) {
    if (!dateStr) return '';
    const d = new Date(dateStr);
    return formatDate(dateStr) + ' ' +
        String(d.getHours()).padStart(2, '0') + ':' +
        String(d.getMinutes()).padStart(2, '0');
}

// ========== 状态映射 ==========
function getStatusText(status) {
    const map = { 0: '待审核', 1: '已发布', 2: '已完成', 3: '已拒绝' };
    return map[status] || '未知';
}

function getStatusClass(status) {
    const map = { 0: 'status-pending', 1: 'status-published', 2: 'status-resolved', 3: 'status-rejected' };
    return map[status] || '';
}

// ========== 获取 URL 参数 ==========
function getUrlParam(name) {
    const search = window.location.search;
    const params = new URLSearchParams(search);
    return params.get(name);
}

// ========== 页面初始化 ==========
document.addEventListener('DOMContentLoaded', function() {
    initNavbar();

    // 初始化 tooltip
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.map(function (el) {
        return new bootstrap.Tooltip(el);
    });

    // 初始化 popover
    const popoverTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="popover"]'));
    popoverTriggerList.map(function (el) {
        return new bootstrap.Popover(el);
    });
});