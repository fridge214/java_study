package studyCallBack.haveCallBack;

public class GithubC {

    public void push(ProgrammerC p) {
        System.out.println("Push the code to Github.");  // 1. 提交代码

        p.recordToday();  // 2. GithubC反而调用ProgrammerC提交成果
    }
}
