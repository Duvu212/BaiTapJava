package th3;

import java.util.ArrayList;

public interface IManagement extends IAction {
    void menu();
    void input(ArrayList<DuAn> list);
    void add(ArrayList<DuAn> list, DuAn duAn);
    boolean remove(ArrayList<DuAn> list, String maDuAn);
    void print(ArrayList<DuAn> list);
}