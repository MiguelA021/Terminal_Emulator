package org.example.Process;

import java.io.*;

public class ProcessConnector {

    private Process process;
    private BufferedWriter writer;
    private Thread readerThread;

    private ProcessOutputListener listener;

    public interface ProcessOutputListener {
        void onOutput(char ch);
    }

    public void setListener(ProcessOutputListener listener) {
        this.listener = listener;
    }

    public void start(String workingDir) {
        try {

            String shell = System.getProperty("os.name").toLowerCase().contains("win")
                    ? "cmd"
                    : "bash";

            ProcessBuilder builder = new ProcessBuilder(shell);
            builder.directory(new File(workingDir));
            process = Runtime.getRuntime().exec("ls ");


            writer = new BufferedWriter(
                    new OutputStreamWriter(process.getOutputStream())
            );

            readerThread = new Thread(() -> {
                try (BufferedReader reader =
                             new BufferedReader(
                                     new InputStreamReader(process.getInputStream()))) {

                    int ch;
                    while ((ch = reader.read()) != -1) {
                        System.out.println((char) ch);
                        if (listener != null) {
                            listener.onOutput((char) ch);
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            readerThread.start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void write(String text) {
        try {
            writer.write(text);
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void destroy() {
        if (process != null) {
            process.destroy();
        }
    }
}