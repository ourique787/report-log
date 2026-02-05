import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogProcessor {

    private static final Pattern BRUTE_FORCE = Pattern.compile("(?<data>\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}).*Failed password for .* from (?<ip>\\d{1,3}(?:\\.\\d{1,3}){3})");
    private static final Pattern SQL_INJECTION = Pattern.compile("(?<data>\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}).*detected: (?<details>.*?) from (?<ip>\\d{1,3}(?:\\.\\d{1,3}){3})");
    private static final Pattern PATH_TRAVERSAL = Pattern.compile("(?<data>\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}).*GET (?<details>.*?\\.\\.\\/.*?)\\s.*from (?<ip>\\d{1,3}(?:\\.\\d{1,3}){3})");


   public List<LogEntry> processar(){
       List<LogEntry> ameacasEncontradas = new ArrayList<>();
       File arquivo = new File("sistema_web.log");

       if (arquivo.exists()){
           System.out.println("Arquivo encontrado!");
           try(BufferedReader br = new BufferedReader(new FileReader(arquivo))){
                String linha;
                while ((linha = br.readLine()) != null){
                    Matcher matcherBrute = BRUTE_FORCE.matcher(linha);
                    Matcher matcherSql = SQL_INJECTION.matcher(linha);
                    Matcher matcherPath = PATH_TRAVERSAL.matcher(linha);

                    if(matcherBrute.find()){
                        ameacasEncontradas.add(new LogEntry(
                                matcherBrute.group("data"),
                                matcherBrute.group("ip"),
                                TipoAmeaca.BRUTE_FORCE,
                                "Tentativa de Login Falha"
                        ));
                    } else if(matcherSql.find()){
                        ameacasEncontradas.add(new LogEntry(
                                matcherSql.group("data"),
                                matcherSql.group("ip"),
                                TipoAmeaca.SQL_INJECTION,
                                matcherSql.group("details")
                        ));
                    } else if(matcherPath.find()){
                        ameacasEncontradas.add(new LogEntry(
                                matcherPath.group("data"),
                                matcherPath.group("ip"),
                                TipoAmeaca.PATH_TRAVERSAL,
                                matcherPath.group("details")
                        ));
                    }

                }
           }catch (IOException e){
               e.printStackTrace();
           }
       } else{
           System.out.println("Arquivo não encontrado!");
       }
       return ameacasEncontradas;
   }

}
