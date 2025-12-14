package threads;

public class mythread {
 
  public static void main(String[] args)
    {
        int n = 10; // Number of threads
        for (int i = 0; i < n; i++) {
            Thread m_th
                = new Thread(new multithread());
            m_th.start();
        }
    }  
}