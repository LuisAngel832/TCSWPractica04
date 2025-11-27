/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.uv.tcswpractica04;

import javax.swing.JOptionPane;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author luisg
 */
public class TCSWPractica04 {

    public static void main(String[] args) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();
        
        Departamentos dep = new Departamentos();
        dep.setDepartamentoId(1L);
        session.save(dep);
        
        Empleados emp = new Empleados();
        emp.setNombre("wikidios");
        emp.setDireccion("av santiago");
        emp.setTelefono("7777777");
        emp.setDepto(dep);
        
        
        
        
        session.save(emp);
        
        t.commit();
        
        JOptionPane.showMessageDialog(null, "Se guardo");
    
    }
}
