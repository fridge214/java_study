package studyCallBack.haveCallBack;

public class ProgrammerC {

    public void code() {
        // 1. 写代码
        System.out.println("I'm coding all day.");
        // 2. 提交代码
        new GithubC().push(this);
        // 3. 不需要让程序员自己提交成果，将其交给Github进行，在上传之后，反过来再次调用程序员的 recordToday 函数。
    }

    public void recordToday() {
        System.out.println("I'm done.");
    }
}
