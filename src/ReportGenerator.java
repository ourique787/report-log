import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportGenerator {

    public void gerarRelatorio(List<LogEntry> ameacas, String relatorioArquivo){
        File arquivoRelatorio = new File(relatorioArquivo);

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(arquivoRelatorio))){
            bw.write("Resultado da Auditoria: ");
            bw.newLine();

            for(LogEntry entry : ameacas){
                bw.write(entry.toString());
                bw.newLine();
            }

            System.out.println("Relatório gerado em: " + arquivoRelatorio.getAbsolutePath());

        } catch (IOException e){
            e.printStackTrace();
        }

    }



}
