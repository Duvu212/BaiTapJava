package th3;

import java.io.IOException;
import java.util.ArrayList;

public interface IAction {
    void save(ArrayList<DuAn> list, String fileName, boolean isText) throws IOException;
    void load(ArrayList<DuAn> list, String fileName, boolean isText) throws IOException;
}
