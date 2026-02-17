import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class P2 {
	// pozitii posibile
	// sus (-1, 0), jos (1, 0), stanga (0, -1) si dreapta (0, 1)
	static final int[] dx = {-1, 1, 0, 0};
	static final int[] dy = {0, 0, -1, 1};

	public static void main(String[] args) throws IOException {
		var in = new P2.MyScanner(new FileReader("p2.in"));
		try (var out = new PrintStream("p2.out")) {
			int N = in.nextInt();

			int M = in.nextInt();

			int K = in.nextInt();

			int[][] C = new int[N][M];
			List<Integer> c = new ArrayList<>(N * M);

			// citesc matricea si adaug valorile intr-o lista
			for (int i = 0; i < N; i++) {
				for (int j = 0; j < M; j++) {
					C[i][j] = in.nextInt();
					c.add(C[i][j]);
				}
			}

			// elimin valorile duplicate si le sortez
			c = new ArrayList<>(new HashSet<>(c));
			Collections.sort(c);

			boolean[][] visited = new boolean[N][M];

			int best = 0;

			// 2 vectori de pozitie pentru lista de valori
			int maxi = 0;

			// pentru fiecare valoare din lista, verific intervalul ce poate fi creat
			for (int mini = 0; mini < c.size(); mini++) {

				// cat timp c[maxi] - c[mini] <= K, maresc intervalul, adica maresc maxi
				while (maxi < c.size() && c.get(maxi) - c.get(mini) <= K) {
					maxi++;
				}

				// resetez vizitele
				for (int i = 0; i < N; i++) {
					Arrays.fill(visited[i], false);
				}

				// intervalul [low, high] cu high - low <= K
				int low = c.get(mini);
				int high = c.get(maxi - 1);

				// pentru fiecare casuta nevizitata care se afla in
				// intervalul [low, high], aplic bfs
				for (int i = 0; i < N; i++) {
					for (int j = 0; j < M; j++) {
						if (!visited[i][j] && low <= C[i][j] && C[i][j] <= high) {
							// salvez in best valoarea maxima gasita pana la bfs-ul curent
							best = Math.max(best, bfs(N, M, C, visited, i, j, low, high));
						}
					}
				}
			}

			out.println(best);
		}
	}

	private static int bfs(int N, int M, int[][] C, boolean[][] visited,
								int sX, int sY, int low, int high) {

		Queue<int[]> queue = new LinkedList<>();
		// adaug in coada pozitia de start [sX][sY] si o marchez ca vizitata
		queue.add(new int[]{sX, sY});
		visited[sX][sY] = true;

		// numarul de casute vizitate
		int area = 0;

		// cat timp sunt valori in coada, extrag tuplurile
		while (!queue.isEmpty()) {
			int[] c = queue.poll();
			// coordonata x
			int x = c[0];
			// coordonata y
			int y = c[1];
			// suprafata creste odata cu fiecare casuta vizitata
			area++;

			// verific fiecare directie
			for (int d = 0; d < 4; d++) {
				int nx = x + dx[d];
				int ny = y + dy[d];

				// verific daca se incadreaza in matrice si daca nu a fost vizitata
				if (nx >= 0 && nx < N && ny >= 0 && ny < M && !visited[nx][ny]
						&& C[nx][ny] >= low && C[nx][ny] <= high) {
					// marchez casuta ca vizitata si o adaug in coada
					visited[nx][ny] = true;
					queue.add(new int[]{nx, ny});
				}
			}
		}

		return area;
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
	}
}
