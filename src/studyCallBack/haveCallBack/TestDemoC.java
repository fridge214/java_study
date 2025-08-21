package studyCallBack.haveCallBack;

public class TestDemoC {

    public static void main(String[] args) {
        // 过程为 ProgrammerC 调用 GithubC 的 push 函数，而 push 函数又反过来调用 ProgrammerC 的 recordToday 函数，形成回调
        // 但此时，p.code() 的过程，仍然是同步的？如何实现异步？
        ProgrammerC p = new ProgrammerC();
        p.code();
    }
}
