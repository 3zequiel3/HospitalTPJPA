// Main.java
import Hospital.*;
import Services.*;
import DTO.*;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PacienteService pacienteService = new PacienteService();
        MedicoService medicoService = new MedicoService();
        ConsultaService consultaService = new ConsultaService();

        // 1. Persistir pacientes
        Paciente p1 = Paciente.builder().nombre("Juan").apellido("Perez").edad(35).DNI(12345).obraSocial("OSDE").fechaNacimiento(LocalDate.of(1989, 1, 1)).sexo('M').build();
        Paciente p2 = Paciente.builder().nombre("Ana").apellido("Gomez").edad(28).DNI(23456).obraSocial("Swiss Medical").fechaNacimiento(LocalDate.of(1996, 2, 2)).sexo('F').build();
        Paciente p3 = Paciente.builder().nombre("Luis").apellido("Lopez").edad(42).DNI(34567).obraSocial("OSDE").fechaNacimiento(LocalDate.of(1982, 3, 3)).sexo('M').build();
        pacienteService.guardarPaciente(p1);
        pacienteService.guardarPaciente(p2);
        pacienteService.guardarPaciente(p3);

        // 2. Persistir médicos
        Medico m1 = Medico.builder().nombre("Carlos").apellido("Sanchez").edad(50).especialidad("Cardiología").matricula("A123").build();
        Medico m2 = Medico.builder().nombre("Maria").apellido("Ruiz").edad(45).especialidad("Pediatría").matricula("B456").build();
        medicoService.guardarMedico(m1);
        medicoService.guardarMedico(m2);

        // 3. Persistir medicamentos
        Medicamento med1 = Medicamento.builder().nombre("Ibuprofeno").droga("Ibuprofeno").pesoEnGramos(500).build();
        Medicamento med2 = Medicamento.builder().nombre("Paracetamol").droga("Paracetamol").pesoEnGramos(650).build();
        Medicamento med3 = Medicamento.builder().nombre("Amoxicilina").droga("Amoxicilina").pesoEnGramos(250).build();
        // Asociar medicamentos a pacientes
        p1.addMedicamento(med1);
        p1.addMedicamento(med2);
        p2.addMedicamento(med3);
        pacienteService.actualizarPaciente(p1);
        pacienteService.actualizarPaciente(p2);

        // 4. Persistir historiales clínicos
        HistoriaClinica hc1 = HistoriaClinica.builder().descripcion("Paciente con antecedentes cardíacos").paciente(p1).build();
        HistoriaClinica hc2 = HistoriaClinica.builder().descripcion("Paciente pediátrico sano").paciente(p2).build();
        p1.setHistoriaClinica(hc1);
        p2.setHistoriaClinica(hc2);
        pacienteService.actualizarPaciente(p1);
        pacienteService.actualizarPaciente(p2);

        // 5. Persistir consultas
        Consulta c1 = Consulta.builder().fecha(LocalDate.of(2024, 6, 1)).diagnostico("Hipertensión").medico(m1).paciente(p1).build();
        Consulta c2 = Consulta.builder().fecha(LocalDate.of(2024, 6, 2)).diagnostico("Resfrío").medico(m2).paciente(p2).build();
        Consulta c3 = Consulta.builder().fecha(LocalDate.of(2024, 6, 3)).diagnostico("Dolor de cabeza").medico(m1).paciente(p3).build();
        Consulta c4 = Consulta.builder().fecha(LocalDate.of(2024, 6, 4)).diagnostico("Alergia").medico(m2).paciente(p1).build();
        consultaService.guardarConsulta(c1);
        consultaService.guardarConsulta(c2);
        consultaService.guardarConsulta(c3);
        consultaService.guardarConsulta(c4);

        // 6. Listar pacientes mayores de 30 años
        System.out.println("Pacientes mayores de 30 años:");
        pacienteService.buscarPacientesMayoresA30().forEach(System.out::println);

        // 7. Consultas realizadas por un médico específico (ejemplo: m1)
        System.out.println("\nConsultas realizadas por el médico " + m1.getNombre() + ":");
        consultaService.buscarConsultasDeUnMedico(m1.getId()).forEach(System.out::println);

        // 8. Mostrar medicamentos asociados a un paciente (ejemplo: p1)
        System.out.println("\nMedicamentos de " + p1.getNombre() + ":");
        System.out.println(PacienteDTO.toStringMedicamentos(p1));

        // 9. Listar consultas con diagnóstico y nombre del paciente
        System.out.println("\nConsultas con diagnóstico y paciente:");
        consultaService.listarConsultas().forEach(c -> System.out.println(ConsultaDTO.toStringPacienteConsulta(c)));

        // 10. Calcular promedio de edad de los pacientes
        System.out.println("\nPromedio de edad de los pacientes:");
        System.out.println(pacienteService.calcularPromedioEdadPacientes());

        // 11. Listar pacientes con obra social específica ("OSDE")
        System.out.println("\nPacientes con obra social OSDE:");
        List<PacienteDTO> pacientesOSDE = pacienteService.listarPacientesMismaObraSocial("OSDE");
        if (pacientesOSDE != null) pacientesOSDE.forEach(System.out::println);

        // 12. Mostrar médicos y cantidad de consultas
        System.out.println("\nMédicos y cantidad de consultas:");
        medicoService.buscarMedicos().forEach(m -> System.out.println(MedicoDTO.toStringConsultas(medicoService.buscarMedicoPorId(m.id()))));

        // 13. Pacientes con descripción de historia clínica
        System.out.println("\nPacientes y su historia clínica:");
        pacienteService.buscarPacientes().forEach(p -> System.out.println(PacienteDTO.toStringConsultas(pacienteService.buscarPacientePorId(p.id()))));
    }
}
