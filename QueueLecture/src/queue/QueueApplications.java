package queue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class QueueApplications {

    // 1. PALINDROME

    public static boolean isPalindrome(String str) {

        Queue<Character> queue = new LinkedListQueue<>();

        Deque<Character> stack = new ArrayDeque<>();

        for (char c : str.toCharArray()) {

            if (Character.isLetterOrDigit(c)) {

                char ch = Character.toLowerCase(c);

                queue.enqueue(ch);

                stack.push(ch);

            }

        }

        while (!queue.isEmpty()) {

            if (!queue.dequeue().equals(stack.pop())) {

                return false;

            }

        }

        return true;
    }


    // 2. JOSEPHUS

    public static int josephus(int n, int k) {

        Queue<Integer> q = new CircularArrayQueue<>();

        for (int i = 1; i <= n; i++) {

            q.enqueue(i);

        }

        while (q.size() > 1) {

            for (int i = 1; i <= k - 1; i++) {

                q.enqueue(q.dequeue());

            }

            q.dequeue();

        }

        return q.dequeue();
    }


    // JOSEPHUS K = 2

    public static int josephusK2(int n) {

        int p = 1;

        while (p * 2 <= n) {

            p *= 2;

        }

        return 2 * (n - p) + 1;
    }


    // 3. BINARY NUMBERS

    public static List<String> binaryNumbers(int n) {

        List<String> result = new ArrayList<>();

        Queue<String> q = new LinkedListQueue<>();

        q.enqueue("1");

        while (result.size() < n) {

            String x = q.dequeue();

            result.add(x);

            q.enqueue(x + "0");

            q.enqueue(x + "1");

        }

        return result;
    }


    // 4. ROUND ROBIN

    static class Job {

        String name;

        int remaining;

        Job(String name, int remaining) {

            this.name = name;

            this.remaining = remaining;

        }

    }

    public static void roundRobin(Job[] jobs, int quantum) {

        Queue<Job> ready = new LinkedListQueue<>();

        for (Job job : jobs) {

            ready.enqueue(job);

        }

        int clock = 0;

        while (!ready.isEmpty()) {

            Job job = ready.dequeue();

            int slice = Math.min(quantum, job.remaining);

            clock += slice;

            job.remaining -= slice;

            System.out.println(
                job.name + " çalıştı. Zaman: " + clock
            );

            if (job.remaining > 0) {

                ready.enqueue(job);

            } else {

                System.out.println(job.name + " tamamlandı.");

            }

        }

    }


    // 5. BFS - SHORTEST PATH

    public static int shortestPath(char[][] maze) {

        int rows = maze.length;

        int cols = maze[0].length;

        int[][] dist = new int[rows][cols];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                dist[i][j] = -1;

            }

        }

        int startRow = -1;
        int startCol = -1;

        int endRow = -1;
        int endCol = -1;

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                if (maze[i][j] == 'S') {

                    startRow = i;
                    startCol = j;

                }

                if (maze[i][j] == 'E') {

                    endRow = i;
                    endCol = j;

                }

            }

        }

        if (startRow == -1 || endRow == -1) {

            return -1;

        }

        Queue<int[]> q = new LinkedListQueue<>();

        dist[startRow][startCol] = 0;

        q.enqueue(new int[]{startRow, startCol});

        int[] dr = {-1, 1, 0, 0};

        int[] dc = {0, 0, -1, 1};

        while (!q.isEmpty()) {

            int[] cell = q.dequeue();

            int r = cell[0];

            int c = cell[1];

            if (r == endRow && c == endCol) {

                return dist[r][c];

            }

            for (int i = 0; i < 4; i++) {

                int nr = r + dr[i];

                int nc = c + dc[i];

                if (nr >= 0 && nr < rows &&
                    nc >= 0 && nc < cols &&
                    maze[nr][nc] != '#' &&
                    dist[nr][nc] == -1) {

                    dist[nr][nc] = dist[r][c] + 1;

                    q.enqueue(new int[]{nr, nc});

                }

            }

        }

        return -1;
    }

}