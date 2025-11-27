    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package org.uv.tcswpractica04;

    import java.util.List;
    import javax.persistence.CascadeType;
    import javax.persistence.Column;
    import javax.persistence.Entity;
    import javax.persistence.FetchType;
    import javax.persistence.GeneratedValue;
    import javax.persistence.GenerationType;
    import javax.persistence.Id;
    import javax.persistence.OneToMany;
    import javax.persistence.SequenceGenerator;
    import javax.persistence.Table;

    /**
     *
     * @author luisg
     */
    @Entity
    public class Departamentos {
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE,
                generator = "departamentos_clave_seq")
        @SequenceGenerator(name = "departamentos_clave_seq",
                sequenceName = "departamentos_clave_seq",
                initialValue = 1,
                allocationSize = 1)
        @Column
        private Long departamentoId;

        @Column
        private String nombre;



        @OneToMany(mappedBy = "depto",
                cascade = CascadeType.ALL,
                fetch = FetchType.LAZY)
        private List<Empleados> lstEmpleados;

        public List<Empleados> getLstEmpleados() {
            return lstEmpleados;
        }

        public void setLstEmpleados(List<Empleados> lstEmpleados) {
            this.lstEmpleados = lstEmpleados;
        }

    public Long getDepartamentoId() {
        return departamentoId;
    }

    public void setDepartamentoId(Long departamentoId) {
        this.departamentoId = departamentoId;
    }

        


        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }



    }
