import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

import java.io.IOException;
import java.nio.file.Paths;

public class Generador_QRcode {
    public static void main(String[] args) throws WriterException, IOException {

        String data = "https://www.google.com/search?sxsrf=APpeQnsrDLyOzQU6bqSIrPyl0GmofyDQkQ:1793038791144&udm=2&q=pitos#sv=CAMSUxoyKhBlLW5SbnJ1QnRSbThqM09NMg5uUm5ydUJ0Um04ajNPTToOQnI5czlfN2c3TE41R00gBCoXCgFzEhBlLW5SbnJ1QnRSbThqM09NGAEwAVACGAcg6LXo5gJKCBACGAEgAigB";
        String path = "C:/Users/DANIEL LEON/Documents/Proyectos/Java/QRcode/QR.jpg";


        BitMatrix matrix = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, 500, 500);

        MatrixToImageWriter.writeToPath(matrix, "JPG", Paths.get(path));

        System.out.println("Codigo QR generado correctamente");
    }

}
