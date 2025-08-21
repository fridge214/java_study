package studyCallBack.noCallBack;

public class TestDemo {

    public static void main(String[] args) {
        // 没有涉及到回调相关的函数，函数全程同步进行
        Programmer p = new Programmer();
        p.code();
    }
}
