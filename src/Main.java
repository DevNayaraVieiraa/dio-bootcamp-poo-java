import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Fundamentos da linguagem Java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso Testes Automatizados");
        curso2.setDescricao("Testes unitários com JUnit");
        curso2.setCargaHoraria(4);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria de Java e QA");
        mentoria.setDescricao("Carreira em desenvolvimento e qualidade");
        mentoria.setData(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java & QA Developer");
        bootcamp.setDescricao("Formação em Java e Qualidade de Software");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev nayara = new Dev();
        nayara.setNome("Nayara");
        nayara.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos Nayara: " + nayara.getConteudosInscritos());
        nayara.progredir();
        nayara.progredir();
        System.out.println("-");
        System.out.println("Conteúdos inscritos Nayara: " + nayara.getConteudosInscritos());
        System.out.println("Conteúdos concluídos Nayara: " + nayara.getConteudosConcluidos());
        System.out.println("XP: " + nayara.calcularTotalXp());

        System.out.println("-------");

        Dev joao = new Dev();
        joao.setNome("João");
        joao.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos João: " + joao.getConteudosInscritos());
        joao.progredir();
        joao.progredir();
        joao.progredir();
        System.out.println("-");
        System.out.println("Conteúdos inscritos João: " + joao.getConteudosInscritos());
        System.out.println("Conteúdos concluídos João: " + joao.getConteudosConcluidos());
        System.out.println("XP: " + joao.calcularTotalXp());
    }
}
