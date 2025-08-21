package studyCallBack.anonymousClassAndLambda;

public abstract class AbstractProgrammerAL {

    public abstract void reportToday();

    public void code() {
        System.out.println("I'm coding all day.");
        new GithubAL().push(this);
    }
}
