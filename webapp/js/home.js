/*
 * 首页轮播：图片和小圆点由同一段定时逻辑切换，
 * 不再用 CSS 动画自动播放，避免图和点各自跑、对不上。
 */
(function () {
    'use strict';

    /**
     * @param items  参与轮播的元素（.banner_list 或 .dog_banner a）
     * @param dots   对应的小圆点 / 数字
     * @param active 激活时加在点上的类名
     * @param gap    切换间隔（毫秒）
     */
    function carousel(items, dots, active, gap) {
        if (!items.length) {
            return;
        }
        var index = 0;

        function show(n) {
            for (var i = 0; i < items.length; i++) {
                items[i].classList.remove('show');
                if (dots[i]) {
                    dots[i].classList.remove(active);
                }
            }
            items[n].classList.add('show');
            if (dots[n]) {
                dots[n].classList.add(active);
            }
            index = n;
        }

        show(0);
        if (items.length < 2) {
            return;
        }
        window.setInterval(function () {
            show((index + 1) % items.length);
        }, gap);
    }

    carousel(
        document.querySelectorAll('#banner .banner_list'),
        document.querySelectorAll('#banner .banner_num span'),
        'current',
        4000
    );

    var floors = document.querySelectorAll('.dog_banner');
    for (var i = 0; i < floors.length; i++) {
        carousel(
            floors[i].querySelectorAll('a'),
            floors[i].querySelectorAll('.dog_num span'),
            'on',
            4000
        );
    }
})();
