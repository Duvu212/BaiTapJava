package th3;

import java.util.ArrayList;

public interface IManagement {
    void menu();
    void input(ArrayList<DuAn> list) throws Exception;
    void add(ArrayList<DuAn> list, DuAn duAn) throws Exception;
    boolean remove(ArrayList<DuAn> list, String maDuAn) throws Exception;
    void print(ArrayList<DuAn> list);
    void save(ArrayList<DuAn> list, String fileName, boolean isText) throws Exception;
    void load(ArrayList<DuAn> list, String fileName, boolean isText) throws Exception;
}