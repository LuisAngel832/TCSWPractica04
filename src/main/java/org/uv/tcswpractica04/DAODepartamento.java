package org.uv.tcswpractica04;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;



public class DAODepartamento implements IDAOGeneral<Departamentos, Long> {
    @Override
    public boolean guardar(Departamentos pojo) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();
        boolean exito = false;
        
        try{
                     
            session.save(pojo);
            t.commit();
            exito = true;
        }catch(Exception e){
            if(t != null){
                t.rollback();
            }
            e.printStackTrace();
        }finally{
            session.close();
        }
        
        return exito;
    }

    @Override
    public boolean eliminar(Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = null;
        boolean ok = false;
        
        try{
            t = session.beginTransaction();
            Empleados e = session.get(Empleados.class, id);
            if (e != null){
                session.delete(e);
                t.commit();
                ok = true;
            }
        }catch(Exception e){
            if(t!=null){
                t.rollback();
            }
        }
        
        return ok;
    }

    @Override
    public boolean modificar(Departamentos pojo, Long id) {
        Transaction t = null;
        boolean ok = false;
        Session session = HibernateUtil.getSession();
        
        try{
            t = session.beginTransaction();
            Empleados e = session.get(Empleados.class, id);
            
            if(e != null){

                e.setNombre(pojo.getNombre());
                
                t.commit();
                
                ok = true;
            }
        } catch(Exception  e){
            if (t!= null){
                t.rollback();
            }
        }finally{
            session.close();
            
        }
        
        return ok;
    }

    
    @Override
    public Departamentos findByID(Long id) {
       Departamentos departamentos = null;
       try(Session session = HibernateUtil.getSession()){
           departamentos = session.get(Departamentos.class, id);
       } catch(Exception e){
           e.printStackTrace();
       }
       
       return departamentos;
    }

    @Override
    public List<Departamentos> findAll() {
        List<Departamentos> lista = null;
        try(Session session = HibernateUtil.getSession()){
            Query<Departamentos> query = session.createQuery("from Departamentos", Departamentos.class);
            lista = query.getResultList();
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return lista;
    }



}