class UndergroundSystem {
    public static class CheckIn {
        public String station;
        public int time;

        public CheckIn(String station, int time) {
            this.station = station;
            this.time = time;
        }
    }

    public static class Stat {
        public long total;
        public int count;
    }

    public Map<Integer, CheckIn> checkIns = new HashMap<>();
    public Map<String, Stat> stats = new HashMap<>();

    public UndergroundSystem() {}

    public void checkIn(int id, String stationName, int t) {
        checkIns.put(id, new CheckIn(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        CheckIn in = checkIns.remove(id);
        Stat s = stats.computeIfAbsent(in.station + "->" + stationName, k -> new Stat());
        s.total += t - in.time;
        s.count++;
    }

    public double getAverageTime(String startStation, String endStation) {
        Stat s = stats.get(startStation + "->" + endStation);
        return (double) s.total / s.count;
    }
}