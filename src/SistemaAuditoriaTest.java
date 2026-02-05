import java.util.List;

public class SistemaAuditoriaTest {
    public static void main(String[] args) {

        LogProcessor processor = new LogProcessor();
        ReportGenerator generator = new ReportGenerator();

        List<LogEntry> resultado = processor.processar();

        generator.gerarRelatorio(resultado, "auditoria.txt");

        System.out.println("Auditoria finalizada.");

    }
}