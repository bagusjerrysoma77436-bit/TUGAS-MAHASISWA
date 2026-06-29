/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import model.KRS;


public interface KrsDAOInterface {
    boolean insert(KRS krs);
    boolean update(KRS krs);
    boolean delete(int id);
    List<KRS> getAll();
    List<KRS> search(String keyword);
}
