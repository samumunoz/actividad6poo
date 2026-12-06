package Contactos;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class GestorContactos {
    private final String nombreArchivo = "friendsContact.txt";

    private File obtenerArchivo() throws IOException {
        File file = new File(nombreArchivo);
        if (!file.exists()) {
            file.createNewFile();
        }
        return file;
    }

    // CREATE
    public String crearContacto(String newName, long newNumber) throws IOException {
        File file = obtenerArchivo();
        RandomAccessFile raf = new RandomAccessFile(file, "rw");
        boolean found = false;

        while (raf.getFilePointer() < raf.length()) {
            String nameNumberString = raf.readLine();
            if (nameNumberString == null || !nameNumberString.contains("!")) {
                continue;
            }
            String[] lineSplit = nameNumberString.split("!");
            String name = lineSplit[0];
            long number = Long.parseLong(lineSplit[1]);

            if (name.equalsIgnoreCase(newName) || number == newNumber) {
                found = true;
                break;
            }
        }

        if (!found) {
            String nameNumberString = newName + "!" + newNumber;
            raf.writeBytes(nameNumberString);
            raf.writeBytes(System.lineSeparator());
            raf.close();
            return "Contacto agregado correctamente.";
        } else {
            raf.close();
            return "El contacto o número ya existe en el archivo.";
        }
    }

    // READ (busca por nombre y devuelve el contacto encontrado)
    public Contacto leerContacto(String searchName) throws IOException {
        File file = obtenerArchivo();
        RandomAccessFile raf = new RandomAccessFile(file, "rw");

        while (raf.getFilePointer() < raf.length()) {
            String nameNumberString = raf.readLine();
            if (nameNumberString == null || !nameNumberString.contains("!")) {
                continue;
            }
            String[] lineSplit = nameNumberString.split("!");
            String name = lineSplit[0];
            long number = Long.parseLong(lineSplit[1]);

            if (name.equalsIgnoreCase(searchName)) {
                raf.close();
                return new Contacto(name, number);
            }
        }
        raf.close();
        return null;
    }

    // UPDATE
    public String actualizarContacto(String newName, long newNumber) throws IOException {
        File file = obtenerArchivo();
        RandomAccessFile raf = new RandomAccessFile(file, "rw");
        boolean found = false;

        while (raf.getFilePointer() < raf.length()) {
            String nameNumberString = raf.readLine();
            if (nameNumberString == null || !nameNumberString.contains("!")) {
                continue;
            }
            String[] lineSplit = nameNumberString.split("!");
            if (lineSplit[0].equalsIgnoreCase(newName)) {
                found = true;
                break;
            }
        }

        if (found) {
            File tmpFile = new File("temp.txt");
            RandomAccessFile tmpraf = new RandomAccessFile(tmpFile, "rw");
            raf.seek(0);

            while (raf.getFilePointer() < raf.length()) {
                String nameNumberString = raf.readLine();
                if (nameNumberString == null || !nameNumberString.contains("!")) {
                    continue;
                }
                int index = nameNumberString.indexOf('!');
                String name = nameNumberString.substring(0, index);

                if (name.equalsIgnoreCase(newName)) {
                    nameNumberString = newName + "!" + newNumber;
                }
                tmpraf.writeBytes(nameNumberString);
                tmpraf.writeBytes(System.lineSeparator());
            }

            raf.seek(0);
            tmpraf.seek(0);
            while (tmpraf.getFilePointer() < tmpraf.length()) {
                raf.writeBytes(tmpraf.readLine());
                raf.writeBytes(System.lineSeparator());
            }
            raf.setLength(tmpraf.length());
            tmpraf.close();
            raf.close();
            tmpFile.delete();
            return "Contacto actualizado correctamente.";
        } else {
            raf.close();
            return "El contacto no existe en el archivo.";
        }
    }

    // DELETE
    public String eliminarContacto(String deleteName) throws IOException {
        File file = obtenerArchivo();
        RandomAccessFile raf = new RandomAccessFile(file, "rw");
        boolean found = false;

        while (raf.getFilePointer() < raf.length()) {
            String nameNumberString = raf.readLine();
            if (nameNumberString == null || !nameNumberString.contains("!")) {
                continue;
            }
            String[] lineSplit = nameNumberString.split("!");
            if (lineSplit[0].equalsIgnoreCase(deleteName)) {
                found = true;
                break;
            }
        }

        if (found) {
            File tmpFile = new File("temp.txt");
            RandomAccessFile tmpraf = new RandomAccessFile(tmpFile, "rw");
            raf.seek(0);

            while (raf.getFilePointer() < raf.length()) {
                String nameNumberString = raf.readLine();
                if (nameNumberString == null || !nameNumberString.contains("!")) {
                    continue;
                }
                int index = nameNumberString.indexOf('!');
                String name = nameNumberString.substring(0, index);

                if (name.equalsIgnoreCase(deleteName)) {
                    continue;
                }
                tmpraf.writeBytes(nameNumberString);
                tmpraf.writeBytes(System.lineSeparator());
            }

            raf.seek(0);
            tmpraf.seek(0);
            while (tmpraf.getFilePointer() < tmpraf.length()) {
                raf.writeBytes(tmpraf.readLine());
                raf.writeBytes(System.lineSeparator());
            }
            raf.setLength(tmpraf.length());
            tmpraf.close();
            raf.close();
            tmpFile.delete();
            return "Contacto eliminado correctamente.";
        } else {
            raf.close();
            return "El contacto no existe en el archivo.";
        }
    }
}
