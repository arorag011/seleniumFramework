package uzio.phix.mailUtility;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;


/**
 * @author Anil
 * @description : In this class Basically I have created methods to create Report folders
 *                 as zip file which is Report.zip and that will send by email to everyone.
 *
 */

public class ZipUtils {

    public List <String> fileList;
    public static final String OUTPUT_ZIP_FILE = "\\AutomationResultReports\\report.zip";
    public static final String SOURCE_FOLDER = "\\AutomationResultReports"; 

    public ZipUtils() {
        fileList = new ArrayList <String> ();
    }


    public void zipIt(String zipFile) {
    	String rootPath=System.getProperty("user.dir");
        byte[] buffer = new byte[1024];
        String source = new File(rootPath+SOURCE_FOLDER).getName();
        FileOutputStream fos = null;
        ZipOutputStream zos = null;
        try {
            fos = new FileOutputStream(zipFile);
            zos = new ZipOutputStream(fos);

            System.out.println("Output to Zip : " + zipFile);
            FileInputStream in = null;

            for (String file: this.fileList) {
                System.out.println("File Added : " + file);
                ZipEntry ze = new ZipEntry(source + File.separator + file);
                zos.putNextEntry(ze);
                try {
                    in = new FileInputStream(rootPath+SOURCE_FOLDER + File.separator + file);
                    int len;
                    while ((len = in .read(buffer)) > 0) {
                        zos.write(buffer, 0, len);
                    }
                } finally {
                    in.close();
                }
            }

            zos.closeEntry();
            System.out.println("Folder successfully compressed");

        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            try {
                zos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void generateFileList(File node) {
        // add file only
        if (node.isFile()) {
            fileList.add(generateZipEntry(node.toString()));
        }

        if (node.isDirectory()) {
            String[] subNote = node.list();
            for (String filename: subNote) {
                generateFileList(new File(node, filename));
            }
        }
    }

    private String generateZipEntry(String file) {
    	String rootPath=System.getProperty("user.dir");
        String mainFilePath=rootPath+SOURCE_FOLDER;
        System.out.println(mainFilePath);
        return file.substring(mainFilePath.length() + 1, file.length());
    }
}
