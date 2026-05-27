package LLD.CreationalPatterns.singleton;

public class Logger {
    private static Logger instance;
    private Logger(){

    }

    static{
        instance = new Logger();
    }

    public static Logger getInstance(){
        return instance;
    }
}
