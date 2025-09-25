package excepciones;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;

import static analisis.parser.erroresSintacticos;
import static analisis.scanner.erroresLexicos;

public class Errores {
    String tipo;
    String desc;
    private int linea;
    private int columna;
    public static LinkedList<Errores> errorList = new LinkedList<>();



    public Errores(String tipo, String desc, int linea, int columna) {
        this.tipo = tipo;
        this.desc = desc;
        this.linea = linea;
        this.columna = columna;
    }

    public Object[] getError(){
        return new Object[]{0, this.tipo, this.desc, this.linea, this.columna};
    }
    @Override
    public String toString(){
        return "Error " + tipo + " en la linea " + linea + " y columna " + columna + ": " + desc;
    }
    public static void generarReporteErrores() {
        //vaciar la lista cada vez que se genere el reporte


        generarReporteErroresPNG();
        generarReporteErroresHTML();

        errorList.clear();
        erroresLexicos.clear();
        erroresSintacticos.clear();
    }

    public static void generarReporteErroresPNG() {
        int width = 800;
        int height = 600;
        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = bufferedImage.createGraphics();

        // Fondo blanco
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        // Configurar fuente y color
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.setColor(Color.BLACK);

        // Título
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Reporte de Errores", 20, 30);

        // Tabla
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        int y = 60;
        g2d.drawString("Tipo", 20, y);
        g2d.drawString("Descripción", 120, y);
        g2d.drawString("Línea", 320, y);
        g2d.drawString("Columna", 420, y);
        y += 20;

        for (Errores error : errorList) {
            g2d.drawString(error.tipo, 20, y);
            g2d.drawString(error.desc, 120, y);
            g2d.drawString(String.valueOf(error.linea), 320, y);
            g2d.drawString(String.valueOf(error.columna), 420, y);
            y += 20;
        }
        for (Errores error : erroresLexicos){
            g2d.drawString(error.tipo, 20, y);
            g2d.drawString(error.desc, 120, y);
            g2d.drawString(String.valueOf(error.linea), 320, y);
            g2d.drawString(String.valueOf(error.columna), 420, y);
            y += 20;
        }
        for (Errores error : erroresSintacticos){
            g2d.drawString(error.tipo, 20, y);
            g2d.drawString(error.desc, 120, y);
            g2d.drawString(String.valueOf(error.linea), 320, y);
            g2d.drawString(String.valueOf(error.columna), 420, y);
            y += 20;
        }

        g2d.dispose();

        String rutaArchivo = ".\\reporte_errores.png";
        try {
            ImageIO.write(bufferedImage, "png", new File(rutaArchivo));
            System.out.println("Se ha generado el reporte de errores correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo de imagen: " + e.getMessage());
        }
    }

    public static void generarReporteErroresHTML() {
        StringBuilder htmlContent = new StringBuilder();
        htmlContent.append("<!DOCTYPE html>\n");
        htmlContent.append("<html>\n");
        htmlContent.append("<head>\n");
        htmlContent.append("<title>Reporte de Errores</title>\n");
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
        htmlContent.append("<h1>Reporte de Errores</h1>\n");
        htmlContent.append("<table>\n");
        htmlContent.append("<tr>\n");
        htmlContent.append("<th>Tipo</th>\n");
        htmlContent.append("<th>Descripción</th>\n");
        htmlContent.append("<th>Línea</th>\n");
        htmlContent.append("<th>Columna</th>\n");
        htmlContent.append("</tr>\n");


        for (Errores error : errorList) {
            htmlContent.append("<tr>\n");
            htmlContent.append("<td>").append(error.tipo).append("</td>\n");
            htmlContent.append("<td>").append(error.desc).append("</td>\n");
            htmlContent.append("<td>").append(error.linea).append("</td>\n");
            htmlContent.append("<td>").append(error.columna).append("</td>\n");
            htmlContent.append("</tr>\n");
        }
        for (Errores error : erroresLexicos){
            htmlContent.append("<tr>\n");
            htmlContent.append("<td>").append(error.tipo).append("</td>\n");
            htmlContent.append("<td>").append(error.desc).append("</td>\n");
            htmlContent.append("<td>").append(error.linea).append("</td>\n");
            htmlContent.append("<td>").append(error.columna).append("</td>\n");
            htmlContent.append("</tr>\n");
        }
        for (Errores error : erroresSintacticos){
            htmlContent.append("<tr>\n");
            htmlContent.append("<td>").append(error.tipo).append("</td>\n");
            htmlContent.append("<td>").append(error.desc).append("</td>\n");
            htmlContent.append("<td>").append(error.linea).append("</td>\n");
            htmlContent.append("<td>").append(error.columna).append("</td>\n");
            htmlContent.append("</tr>\n");
        }

        htmlContent.append("</table>\n");
        htmlContent.append("</body>\n");
        htmlContent.append("</html>\n");

        String rutaArchivo = ".\\reporte_errores.html";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            writer.write(htmlContent.toString());
            System.out.println("Se ha generado el reporte HTML correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo HTML: " + e.getMessage());
        }
    }

}
