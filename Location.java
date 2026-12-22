class Location {
    public int baris;
    public int kolom;
    public double nilaiMax;

    public Location(int baris, int kolom, double nilaiMax) {
        this.baris = baris;
        this.kolom = kolom;
        this.nilaiMax = nilaiMax;
    }
    public static Location cariMax(double[][] a) {
        int barisMax = 0;
        int kolomMax = 0;
        double nilaiMax = a[0][0];

        for (int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[i].length; j++) {
                if(a[i][j] > nilaiMax) {
                    nilaiMax = a[i][j];
                    barisMax = i + 1;
                    kolomMax = j + 1;
                }
            }
        }
        return new Location(barisMax, kolomMax, nilaiMax);
    }

}
