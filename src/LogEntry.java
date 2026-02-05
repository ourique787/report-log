public class LogEntry {
    private String data;
    private String ip;
    private TipoAmeaca tipoameaca;
    private String details;


    public LogEntry(String data, String ip, TipoAmeaca tipoameaca, String details) {
        this.data = data;
        this.ip = ip;
        this.tipoameaca = tipoameaca;
        this.details = details;
    }

    @Override
    public String toString() {
        return "LogEntry{" +
                "data='" + data + '\'' +
                ", ip='" + ip + '\'' +
                ", tipoameaca=" + tipoameaca +
                ", details='" + details + '\'' +
                '}';
    }

    public String getData() {
        return data;
    }

    public String getIp() {
        return ip;
    }

    public TipoAmeaca getTipoameaca() {
        return tipoameaca;
    }

    public String getDetails() {
        return details;
    }


}
