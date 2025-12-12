import java.io.*;
import java.util.*;

public class HQ01_Headquarters {

    static class DocNhanh {
        BufferedReader br;
        StringTokenizer st;

        public DocNhanh() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String doc() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String dong = br.readLine();
                    if (dong == null) return null;
                    st = new StringTokenizer(dong);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int docSo() {
            return Integer.parseInt(doc());
        }
    }

    static int soDinh;
    static ArrayList<Integer>[] danhSachKe;

    public static void main(String[] args) {
        DocNhanh docDuLieu = new DocNhanh();
        String soStr = docDuLieu.doc();
        if (soStr == null) return;

        soDinh = Integer.parseInt(soStr);

        danhSachKe = new ArrayList[soDinh];
        for (int i = 0; i < soDinh; i++) {
            danhSachKe[i] = new ArrayList<>();
        }

        for (int i = 0; i < soDinh - 1; i++) {
            int dinhU = docDuLieu.docSo();
            int dinhV = docDuLieu.docSo();
            danhSachKe[dinhU].add(dinhV);
            danhSachKe[dinhV].add(dinhU);
        }

        List<Integer> cacTam = timTamCay();

        for (int tam : cacTam) {
            System.out.println(tam);
        }
    }


    static List<Integer> timTamCay() {
        int[] kc1 = bfs(0);
        int dauMutA = timDinhXaNhat(kc1);

        int[] kc2 = bfs(dauMutA);
        int dauMutB = timDinhXaNhat(kc2);

        int[] dinhCha = bfsVoiCha(dauMutA);
        List<Integer> duongDi = truyVetDuongDi(dauMutB, dinhCha);

        List<Integer> cacTam = new ArrayList<>();
        int doDai = duongDi.size();

        if (doDai % 2 == 1) {
            cacTam.add(duongDi.get(doDai / 2));
        } else {
            cacTam.add(duongDi.get(doDai / 2 - 1));
            cacTam.add(duongDi.get(doDai / 2));
        }

        Collections.sort(cacTam);
        return cacTam;
    }


    static int[] bfs(int start) {
        int[] khoangCach = new int[soDinh];
        Arrays.fill(khoangCach, -1);

        Queue<Integer> queue = new LinkedList<>();
        khoangCach[start] = 0;
        queue.add(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : danhSachKe[u]) {
                if (khoangCach[v] == -1) {
                    khoangCach[v] = khoangCach[u] + 1;
                    queue.add(v);
                }
            }
        }

        return khoangCach;
    }


    static int[] bfsVoiCha(int start) {
        int[] dinhCha = new int[soDinh];
        Arrays.fill(dinhCha, -1);

        Queue<Integer> queue = new LinkedList<>();
        boolean[] daTham = new boolean[soDinh];
        daTham[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : danhSachKe[u]) {
                if (!daTham[v]) {
                    daTham[v] = true;
                    dinhCha[v] = u;
                    queue.add(v);
                }
            }
        }

        return dinhCha;
    }
    
    static int timDinhXaNhat(int[] khoangCach) {
        int maxDinh = 0;
        for (int i = 1; i < soDinh; i++) {
            if (khoangCach[i] > khoangCach[maxDinh]) {
                maxDinh = i;
            }
        }
        return maxDinh;
    }
    
    static List<Integer> truyVetDuongDi(int dinhCuoi, int[] dinhCha) {
        List<Integer> duongDi = new ArrayList<>();
        int hienTai = dinhCuoi;

        while (hienTai != -1) {
            duongDi.add(hienTai);
            hienTai = dinhCha[hienTai];
        }

        return duongDi;
    }
}
