import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class P1 {

	public static void main(String[] args) throws IOException {
		var in = new MyScanner(new FileReader("p1.in"));
		try (var out = new PrintStream("p1.out")) {
			int N = in.nextInt();

			int[] V = new int[N + 1];
			for (int i = 1; i <= N; i++) {
				V[i] = in.nextInt();
			}

			ArrayList<Integer> edges = getEdges(N, V);

			// daca lista de muchii a ramas goala,
			// adica nu s-a putut construi un graf valid, se afiseaza -1
			if (edges.isEmpty()) {
				out.println("-1");
			} else { // altfel, printez numarul de muchii folosite
				out.println(edges.size() / 2);
				// parcurg din 2 in 2 perechile de noduri si le afisez in formatul cerut
				for (int i = 0; i < edges.size(); i += 2) {
					out.println(edges.get(i) + " " + edges.get(i + 1));
				}
			}
		}
	}

	private static ArrayList<Integer> getEdges(int N, int[] V) {
		// lista ce contine elemente, care luate cate 2 reprezinta o muchie
		// de aceea, numarul total de muchii este de fapt edges.size() / 2
		ArrayList<Integer> edges = new ArrayList<>();
		// lista cu nodurile pe diferite nivele
		List<Integer>[] levelNodes = new ArrayList[N + 1];

		for (int i = 0; i <= N; i++) {
			levelNodes[i] = new ArrayList<>();
		}

		// grupez nodurile pe nivele, in functie de distanta de la sursa V[1]
		for (int i = 1; i <= N; i++) {
			if (V[i] >= N) {
				return new ArrayList<>();
			}
			levelNodes[V[i]].add(i);
		}

		// daca sunt mai multe noduri sursa sau V[1] nu este nod sursa, nu se poate construi graful
		if (levelNodes[0].size() != 1 || V[1] != 0) {
			return new ArrayList<>();
		}

		int edgeCount = 0;

		for (int dist = 0; dist < N; dist++) {

			// daca nu exista noduri pe nivelul urmator,
			// pentru care nodurile de pe nivelul curent sa le fie parinti
			if (levelNodes[dist + 1].isEmpty()) {
				continue;
			}

			// iterator pentru nodurile parinte
			int parentIndex = 0;
			int parentCount = levelNodes[dist].size();

			for (int node : levelNodes[dist + 1]) {
				// daca nu mai sunt parinti pe nivelul curent, nu e posibil sa se faca un graf valid
				if (parentIndex >= parentCount) {
					return new ArrayList<>();
				}

				// adaug in lista de muchii, cele 2 noduri conectate
				edges.add(levelNodes[dist].get(parentIndex));
				edges.add(node);
				edgeCount++;

				// verific ca numarul de muchii sa nu depaseasca 10^6
				if (edgeCount > 1000000) {
					return new ArrayList<>();
				}

				// cresc indexul parintelui
				parentIndex++;

				// verific daca am ajuns la finalul listei de noduri de la nivelul dist,
				// adica daca nu mai exista noduri parinte pentru nivelul dist+1 si resetez indexul
				// pentru a trece la nodurile de pe nivelul urmator
				if (parentIndex >= parentCount) {
					parentIndex = 0;
				}
			}
		}

		return edges;
	}

	private static class MyScanner {
		private BufferedReader br;
		private StringTokenizer st;

		public MyScanner(Reader reader) {
			br = new BufferedReader(reader);
		}

		public String next() {
			while (st == null || !st.hasMoreElements()) {
				try {
					st = new StringTokenizer(br.readLine());
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			return st.nextToken();
		}

		public int nextInt() {
			return Integer.parseInt(next());
		}

		public long nextLong() {
			return Long.parseLong(next());
		}

		public double nextDouble() {
			return Double.parseDouble(next());
		}

		public String nextLine() {
			String str = "";
			try {
				str = br.readLine();
			} catch (IOException e) {
				e.printStackTrace();
			}
			return str;
		}
	}
}
