import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.io.IOException; 

public class Main {
	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st = new StringTokenizer("");
		int num = Integer.parseInt(br.readLine());

		for (int i = 0; i < num; i++) {
			Long n = Long.parseLong(br.readLine());
			for (long j = n; true; j++) {
				if (isPrime(j)) {
					bw.write(j+ "\n");
					break;
				}	
			}
		}
		bw.flush();
		bw.close();
		return;
	}
	
	public static boolean isPrime(double a) {
		double num = Math.sqrt(a);
		boolean isPrime = true;
        if (a == 0  || a == 1) {
			return false;
		}
		for (int i = 2; i <= num; i++) {
			if (a % i == 0) {
				isPrime = false;
				return isPrime;
			}
		}
		return isPrime;

	}
    

}
