package th3;

public interface IAction {
    void save(String fileName, boolean isText) throws Exception;
    void load(String fileName, boolean isText) throws Exception;
}