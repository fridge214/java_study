package studyCallBack.noCallBack;

public class Programmer {

    public void code() {
        System.out.println("I'm coding all the time.");  // 1. 写代码
        new Github().push();  // 2. 提交到Github
        recordToday();  // 3. 记录今天的成果
    }

    public void recordToday() {
        System.out.println("I'm done.");
    }
}
