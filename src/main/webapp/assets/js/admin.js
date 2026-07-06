/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:29:52
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:29:54
 * @FilePath: \wyt-progect-0706-01\src\main\webapp\assets\js\admin.js
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
/**
 * 管理后台公共 JS
 */

// 管理员认证检查
function checkAdminAuth() {
    const token = localStorage.getItem('token');
    const user = ApiClient.getUser();

    if (!token || !user || user.role !== 'admin') {
        const currentPath = window.location.pathname;
        if (!currentPath.includes('login.html')) {
            window.location.href = '/lost-found/pages/admin/login.html';
        }
        return false;
    }
    return true;
}

// 管理员登录
async function handleAdminLogin(event) {
    event.preventDefault();
    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value;

    if (!username || !password) {
        showToast('请填写用户名和密码', 'warning');
        return;
    }

    const result = await ApiClient.post('/api/admin/login', { username, password });
    if (result && result.code === 200) {
        localStorage.setItem('token', result.data.token);
        localStorage.setItem('user', JSON.stringify(result.data.admin));
        window.location.href = '/lost-found/pages/admin/dashboard.html';
    } else if (result) {
        showToast(result.message || '登录失败', 'error');
    }
}

// 管理员退出
function adminLogout() {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    window.location.href = '/lost-found/pages/admin/login.html';
}

// 初始化管理后台侧边栏
function initAdminSidebar() {
    const currentPath = window.location.pathname;
    const pageName = currentPath.split('/').pop();

    const sidebar = document.getElementById('adminSidebar');
    if (!sidebar) return;

    const links = [
        { href: 'dashboard.html', icon: 'speedometer2', text: '控制面板' },
        { href: 'lost-audit.html', icon: 'clipboard-check', text: '失物审核' },
        { href: 'found-audit.html', icon: 'clipboard-check', text: '招领审核' },
        { href: 'users-manage.html', icon: 'people', text: '用户管理' },
    ];

    const adminUser = ApiClient.getUser();
    sidebar.innerHTML = `
        <div class="sidebar-header">
            <h5><i class="bi bi-shield-lock"></i> 管理后台</h5>
            <small class="text-muted">${adminUser ? adminUser.username : ''}</small>
        </div>
        <nav class="nav flex-column mt-3">
            ${links.map(l => `
                <a class="nav-link ${pageName === l.href ? 'active' : ''}" href="/lost-found/pages/admin/${l.href}">
                    <i class="bi bi-${l.icon}"></i> ${l.text}
                </a>
            `).join('')}
            <hr class="mx-3">
            <a class="nav-link text-danger" href="#" onclick="adminLogout()">
                <i class="bi bi-box-arrow-right"></i> 退出登录
            </a>
        </nav>`;
}