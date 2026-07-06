/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:29:09
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:29:12
 * @FilePath: \wyt-progect-0706-01\src\main\webapp\assets\js\auth.js
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
/**
 * 认证相关功能
 */

// 登录处理
async function handleLogin(event) {
    event.preventDefault();
    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value;

    if (!username || !password) {
        showToast('请填写用户名和密码', 'warning');
        return;
    }

    const result = await ApiClient.post('/api/user/login', { username, password });
    if (result && result.code === 200) {
        localStorage.setItem('token', result.data.token);
        localStorage.setItem('user', JSON.stringify(result.data.user));

        const redirect = getUrlParam('redirect');
        window.location.href = redirect || '/lost-found/index.html';
    } else if (result) {
        showToast(result.message || '登录失败', 'error');
    }
}

// 注册处理
async function handleRegister(event) {
    event.preventDefault();
    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value;
    const confirmPassword = document.getElementById('confirmPassword').value;
    const email = document.getElementById('email').value.trim();

    if (!username || !password || !confirmPassword) {
        showToast('请填写必填字段', 'warning');
        return;
    }
    if (password.length < 6) {
        showToast('密码长度不能少于6位', 'warning');
        return;
    }
    if (password !== confirmPassword) {
        showToast('两次输入的密码不一致', 'warning');
        return;
    }

    const result = await ApiClient.post('/api/user/register', {
        username, password, confirmPassword, email
    });
    if (result && result.code === 200) {
        showToast('注册成功，请登录', 'success');
        setTimeout(() => {
            window.location.href = '/lost-found/pages/login.html';
        }, 1500);
    } else if (result) {
        showToast(result.message || '注册失败', 'error');
    }
}

// 检查用户名
async function checkUsername(username) {
    if (!username) return;
    const result = await ApiClient.get('/api/user/check-username', { username });
    const hint = document.getElementById('usernameHint');
    if (result && result.data && result.data.exists) {
        if (hint) {
            hint.textContent = '用户名已被占用';
            hint.className = 'text-danger';
        }
    } else if (hint) {
        hint.textContent = '用户名可用';
        hint.className = 'text-success';
    }
}