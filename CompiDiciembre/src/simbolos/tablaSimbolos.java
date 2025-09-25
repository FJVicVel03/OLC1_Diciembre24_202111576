package simbolos;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import javax.imageio.ImageIO;

public class tablaSimbolos {
    private tablaSimbolos tablaAnterior;
    private HashMap<String, Simbolo> tablaActual;
    private String nombre;
    private int numero;
    public static LinkedList<Simbolo> simboloList = new LinkedList<>();

    public tablaSimbolos() {
        this.tablaActual = new HashMap<>();
        this.nombre = "";
    }

    public tablaSimbolos(tablaSimbolos tablaAnterior, String nombre) {
        this.tablaAnterior = tablaAnterior;
        this.tablaActual = new HashMap<>();
        this.nombre = nombre;
        this.numero = tablaAnterior != null ? tablaAnterior.numero + 1 : 0;
    }

    public tablaSimbolos getTablaAnterior() {
        return tablaAnterior;
    }

    public void setTablaAnterior(tablaSimbolos tablaAnterior) {
        this.tablaAnterior = tablaAnterior;
    }

    public HashMap<String, Simbolo> getTablaActual() {
        return tablaActual;
    }

    public void setTablaActual(HashMap<String, Simbolo> tablaActual) {
        this.tablaActual = tablaActual;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean setVariable(Simbolo simbolo) {
        Simbolo busqueda = this.tablaActual.get(simbolo.getId().toLowerCase());
        if (busqueda == null) {
            this.tablaActual.put(simbolo.getId().toLowerCase(), simbolo);
            simboloList.add(simbolo);
            return true;
        } else if (busqueda.isConstante()) {
            simbolo.setNumero(this.numero++);
            this.tablaActual.put(simbolo.getId().toLowerCase(), simbolo);
            simboloList.add(simbolo);
            return true;
        } else {
            return false;
        }
    }

    public Simbolo get(String id) {
        for (tablaSimbolos tabla = this; tabla != null; tabla = tabla.getTablaAnterior()) {
            Simbolo valor = tabla.getTablaActual().get(id.toLowerCase());
            if (valor != null) {
                return valor;
            }
        }
        return null;
    }

    public static void generarReporteSimbolos() {
        generarReportePNG();
        generarReporteHTML();
        simboloList.clear();
    }

    public static void generarReportePNG() {
        int width = 800;
        int height = 900;
        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = bufferedImage.createGraphics();

        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.setColor(Color.BLACK);

        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Reporte de Tabla de Símbolos", 20, 30);

        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        int y = 60;
        g2d.drawString("#", 20, y);
        g2d.drawString("ID", 60, y);
        g2d.drawString("TipoDato", 260, y);
        g2d.drawString("Entorno", 360, y);
        g2d.drawString("Valor", 460, y);
        g2d.drawString("Linea", 560, y);
        g2d.drawString("Columna", 660, y);
        y += 20;

        int index = 1;
        for (Simbolo simbolo : simboloList) {
            g2d.drawString(String.valueOf(index), 20, y);
            g2d.drawString(simbolo.getId(), 60, y);
            g2d.drawString(simbolo.getTipoDato().toString(), 260, y);
            g2d.drawString(simbolo.getEntorno(), 360, y);
            g2d.drawString(simbolo.getValor().toString(), 460, y);
            g2d.drawString(String.valueOf(simbolo.getLinea()), 560, y);
            g2d.drawString(String.valueOf(simbolo.getColumna()), 660, y);
            y += 20;
            index++;
        }

        g2d.dispose();

        String rutaArchivo = ".\\reporte_simbolos.png";
        try {
            ImageIO.write(bufferedImage, "png", new File(rutaArchivo));
            System.out.println("Se ha generado el reporte de imagen correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo de imagen: " + e.getMessage());
        }
    }

    public static void generarReporteHTML() {
        StringBuilder htmlContent = new StringBuilder();
        htmlContent.append("<!DOCTYPE html>\n");
        htmlContent.append("<html>\n");
        htmlContent.append("<head>\n");
        htmlContent.append("<title>Reporte de Tabla de Símbolos</title>\n");
        htmlContent.append("<style>\n");
        htmlContent.append("table {\n");
        htmlContent.append("    font-family: Arial, sans-serif;\n");
        htmlContent.append("    border-collapse: collapse;\n");
        htmlContent.append("    width: 100%;\n");
        htmlContent.append("}\n");
        htmlContent.append("th, td {\n");
        htmlContent.append("    border: 1px solid #dddddd;\n");
        htmlContent.append("    text-align: left;\n");
        htmlContent.append("    padding: 8px;\n");
        htmlContent.append("}\n");
        htmlContent.append("tr:nth-child(even) {\n");
        htmlContent.append("    background-color: #f2f2f2;\n");
        htmlContent.append("}\n");
        htmlContent.append("</style>\n");
        htmlContent.append("</head>\n");
        htmlContent.append("<body>\n");
        htmlContent.append("<h1>Reporte de Tabla de Símbolos</h1>\n");
        htmlContent.append("<table>\n");
        htmlContent.append("<tr>\n");
        htmlContent.append("<th>#</th>\n");
        htmlContent.append("<th>ID</th>\n");
        htmlContent.append("<th>TipoDato</th>\n");
        htmlContent.append("<th>Entorno</th>\n");
        htmlContent.append("<th>Valor</th>\n");
        htmlContent.append("<th>Línea</th>\n");
        htmlContent.append("<th>Columna</th>\n");
        htmlContent.append("</tr>\n");

        int index = 1;
        for (Simbolo simbolo : simboloList) {
            htmlContent.append("<tr>\n");
            htmlContent.append("<td>").append(index).append("</td>\n");
            htmlContent.append("<td>").append(simbolo.getId()).append("</td>\n");
            htmlContent.append("<td>").append(simbolo.getTipoDato().toString()).append("</td>\n");
            htmlContent.append("<td>").append(simbolo.getEntorno()).append("</td>\n");
            htmlContent.append("<td>").append(simbolo.getValor().toString()).append("</td>\n");
            htmlContent.append("<td>").append(simbolo.getLinea()).append("</td>\n");
            htmlContent.append("<td>").append(simbolo.getColumna()).append("</td>\n");
            htmlContent.append("</tr>\n");
            index++;
        }

        htmlContent.append("</table>\n");
        htmlContent.append("</body>\n");
        htmlContent.append("</html>\n");

        String rutaArchivo = ".\\reporte_simbolos.html";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            writer.write(htmlContent.toString());
            System.out.println("Se ha generado el reporte HTML correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo HTML: " + e.getMessage());
        }
    }
}