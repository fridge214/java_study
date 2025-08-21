package studyCallBack.callBackInterface;

public class GithubI {

    public void push(ReportInterface reportInterface) {
        System.out.println("Push the code to Github");
        reportInterface.reportToday();
    }
}
