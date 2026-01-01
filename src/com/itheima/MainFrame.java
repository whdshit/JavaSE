package com.itheima;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class MainFrame extends JFrame implements KeyListener, ActionListener {
    int[][] datas = new int[4][4];

    // 是否展示失败图片的开关 :  1不展示  2展示
    int loseFlag = 1;

    // 得分
    int score = 0;

    public MainFrame() {
        //初始化窗体
        initFrame();
        //初始化数据
        initDate();
        //绘制界面
        paintView();
        //添加键盘监听
        this.addKeyListener(this);
        //设置窗体可见
        setVisible(true);
    }

    /**
     * 此方法用于绘制游戏界面
     */
    public void paintView() {
        //消除界面所有内容
        getContentPane().removeAll();

        if(loseFlag == 2){
            JLabel loseLabel = new JLabel(new ImageIcon("resource/image/gameOver.png"));
            loseLabel.setBounds(90,100,334,228);
            getContentPane().add(loseLabel);
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                JLabel image = new JLabel(new ImageIcon("resource/image/" + datas[i][j] + ".png"));
                image.setBounds(50 + 100 * j,50 + 100 * i,100,100);
                getContentPane().add(image);
            }
        }

        //加入背景图片
        JLabel background = new JLabel(new ImageIcon("resource/image/background.png"));
        background.setBounds(40,40,420,420);
        getContentPane().add(background);

        //加入得分
        JLabel scoreLabel = new JLabel("得分"+score);
        scoreLabel.setBounds(50,20,100,20);
        getContentPane().add(scoreLabel);

        //刷新
        getContentPane().repaint();
    }

    /**
     * 该方法用于初始化数据 -- datas数组进行初始化
     */
    public void initDate() {
        generatorNum();
        generatorNum();
    }

    /**
    * 在无数字处随机取一个方块赋值为2
    * */
    public void generatorNum() {
        int[] array1 = {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,};
        int[] array2 = {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,};
        int w = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (datas[i][j] == 0) {
                    array1[w] = i;
                    array2[w] = j;
                    w++;
                }
            }
        }
        if (w != 0){
            Random random = new Random();
            int a = random.nextInt(w);
            datas[array1[a]][array2[a]] = 2;
        }
    }

    /**
     * 此方法用于初始化窗体, 所有窗体的相关设置都在这个方法中完成
     */
    public void initFrame() {
        //设置宽高
        setSize(514,538);
        //设置窗体居中
        setLocationRelativeTo(null);
        //设置窗体置顶
        setAlwaysOnTop(true);
        //设置关闭模式
        setDefaultCloseOperation(3);
        //设置窗体标题
        setTitle("2048");
        //取消默认布局
        setLayout(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    /**
     * 此方法无法监听到上下左右按键, 无需关注
     */
    @Override
    public void keyTyped(KeyEvent e) {

    }

    /**
    * 此方法重写键盘被按下的操作
    * */
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == 37) {
            // 调用左移动的方法.
            moveToLeft();
            generatorNum();
        } else if (key == 38) {
            // 上移动
            moveToTop();
            generatorNum();
        } else if (key == 39) {
            // 调用右移动的方法
            moveToRight();
            generatorNum();
        } else if (key == 40) {
            // 调用下移动的方法
            moveToBottom();
            generatorNum();
        }

        // 每一次移动的逻辑执行完, 都要去调用check方法, 检查游戏是否是失败的状态.
        check();

        // 每一次移动完成, 重新绘制界面
        paintView();
    }

    /**
     * 此方法用于整合四个移动的判定
     */
    public void check() {
        if (checkLeft() == false && checkRight() == false && checkTop() == false && checkBottom() == false) {
            // 失败的状态.
            loseFlag = 2;
        }
    }

    /**
    * 此方法测试下移动是否有变化
    * */
    public boolean checkBottom() {
        //创建新数组, 用于备份原数组数据.
        int[][] newArray = new int[4][4];

        //将原数组数据, 拷贝到新数组中.
        copyArr(datas,newArray);

        moveToBottom();

        //判断是否有相等的
        boolean flag = isTure(newArray);

        //确定信息后, 恢复原数组数据(再做一次拷贝)
        copyArr(newArray,datas);

        return flag;
    }

    /**
     * 此方法测试上移动是否有变化
     * */
    public boolean checkTop() {
        //创建新数组, 用于备份原数组数据.
        int[][] newArray = new int[4][4];

        //将原数组数据, 拷贝到新数组中.
        copyArr(datas,newArray);

        moveToTop();

        //判断是否有相等的
        boolean flag = isTure(newArray);

        //确定信息后, 恢复原数组数据(再做一次拷贝)
        copyArr(newArray,datas);

        return flag;
    }

    /**
     * 此方法测试右移动是否有变化
     * */
    public boolean checkRight() {
        //创建新数组, 用于备份原数组数据.
        int[][] newArray = new int[4][4];

        //将原数组数据, 拷贝到新数组中.
        copyArr(datas,newArray);

        moveToRight();

        //判断是否有相等的
        boolean flag = isTure(newArray);

        //确定信息后, 恢复原数组数据(再做一次拷贝)
        copyArr(newArray,datas);

        return flag;
    }

    /**
    * 此方法判断新数组与旧数组是否相等
    * */
    public boolean isTure(int[][] newArr) {

        // 使用移动后的数据, 和备份的数据逐个进行比对, 并使用flag变量进行记录.
        // 设计思路:
        // true : 可以移动
        // false : 不可以移动.
        boolean flag = false;
        lo:
        for (int i = 0; i < datas.length; i++) {
            for (int j = 0; j < datas[i].length; j++) {
                if(datas[i][j] != newArr[i][j]){
                    // 主要元素有一个是不相同的, 就代表数据可以变化, 数据可以移动.
                    flag = true;
                    break lo;
                }
            }
        }
        return flag;
    }

    /**
     * 此方法测试左移动是否有变化
     * */
    public boolean checkLeft() {
        //创建新数组, 用于备份原数组数据.
        int[][] newArray = new int[4][4];

        //将原数组数据, 拷贝到新数组中.
        copyArr(datas,newArray);

        moveToLeft();

        //判断是否有相等的
        boolean flag = isTure(newArray);

        //确定信息后, 恢复原数组数据(再做一次拷贝)
        copyArr(newArray,datas);

        return flag;
    }

    /**
    * 将src数组赋值给newArray
    * */
    public void copyArr(int[][] src, int[][] newArray) {
        for (int i = 0; i < src.length; i++) {
            for (int j = 0; j < newArray.length; j++) {
                newArray[i][j] = src[i][j];
            }
        }
    }

    /**
     * 此方法用于数据的右移动
     */
    public void moveToRight() {
        // 反转数组
        horizontalSwap();
        // 左移动
        moveToLeft();
        // 反转数组
        horizontalSwap();
    }

    /**
    * 此方法对二维数组进行反转
    * */
    public void horizontalSwap() {
        for (int i = 0; i < datas.length; i++) {
            // 调用reverseArrays方法, 对每一个一维数组进行反转.
            reverseArray(datas[i]);
        }
    }

    /**
     * 此方法对一维数组进行反转
     * */
    public void reverseArray(int[] data) {
        for(int left = 0,right = data.length-1;left<right;left++,right--) {
            int temp = data[left];
            data[left] = data[right];
            data[right] = temp;
        }
    }

    /**
     * 此方法用于数据的下移动
     */
    public void moveToBottom() {
        // 调用顺时针旋转的方法
        clockwise();
        // 左移动
        moveToLeft();
        // 调用逆时针旋转的方法
        anticlockwise();
    }

    /**
     * 此方法用于数据的上移动
     */
    public void moveToTop() {
        // 调用逆时针旋转的方法
        anticlockwise();
        // 左移动
        moveToLeft();
        // 调用顺时针旋转的方法
        clockwise();
    }

    /**
    * 此方法对数组顺时针旋转
    * */
    public void clockwise() {
        int[][] newArray = new int[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                newArray[j][3-i] = datas[i][j];
            }
        }
        datas = newArray;
    }

    /**
     * 此方法对数组逆时针旋转
     * */
    public void anticlockwise() {
        int[][] newArray = new int[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                newArray[3-j][i] = datas[i][j];
            }
        }
        datas = newArray;
    }

    /**
     * 此方法用于数据的左移动
     */
    public void moveToLeft() {
        for (int i = 0; i < datas.length; i++) {
            //后置0
            int[] newArray = new int[4];
            int index = 0;
            for (int j = 0; j < datas[i].length; j++) {
                if (datas[i][j] != 0) {
                    newArray[index] = datas[i][j];
                    index++;
                }
            }
            datas[i] = newArray;

            //合并相同元素，并将后续元素前移且末尾补0
            for (int x = 0; x < 3; x++) {
                if (datas[i][x] == datas[i][x+1]) {
                    datas[i][x] *=2;
                    score += datas[i][x];
                    for (int j = x+1; j < 3; j++) {
                    datas[i][j] =  datas[i][j+1];
                    }
                    datas[i][3] = 0;
                }
            }
        }
    }

    /**
    * 此方法在键盘被松开时候, 所触发的方法
    * */
    @Override
    public void keyReleased(KeyEvent e) {

    }
}
