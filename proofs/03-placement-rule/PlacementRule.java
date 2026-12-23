// Proof for the starred card: get a place in each round.
// The rule is plain logic. It reads nothing and writes nothing: it is given the groups and how
// full they are, and it answers with places.
// Run:  java PlacementRule.java

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class PlacementRule {

    record Group(String id, String round, String track, int max) { }

    static final String[] TRACKS = { "science", "humanities", "art", "music" };

    final List<Group> groups = new ArrayList<>();
    final Map<String, Integer> taken = new HashMap<>();     // group id -> seats taken

    void addGroup(String id, String round, String track, int max) {
        groups.add(new Group(id, round, track, max));
        taken.put(id, 0);
    }

    // The evening as the secretary planned it: every workshop runs in both rounds.
    static PlacementRule evening() {
        PlacementRule rule = new PlacementRule();
        int n = 1;
        for (String round : new String[] { "A", "B" }) {
            for (int i = 0; i < 3; i++) rule.addGroup(String.format("G%02d", n++), round, "science", 25);
            for (int i = 0; i < 2; i++) rule.addGroup(String.format("G%02d", n++), round, "art", 20);
            rule.addGroup(String.format("G%02d", n++), round, "music", 25);
            for (int i = 0; i < 2; i++) rule.addGroup(String.format("G%02d", n++), round, "humanities", 25);
        }
        return rule;
    }

    // One seat: the fullest group of this track in this round that still has room,
    // so that one group fills up before the next one opens.
    // Groups are kept in the order of their ids, so between equals the lowest id wins.
    // Returns null when every group of the track is full in this round.
    Group pick(String round, String track) {
        Group best = null;
        for (Group g : groups) {
            if (!g.round().equals(round) || !g.track().equals(track)) continue;
            if (taken.get(g.id()) >= g.max()) continue;
            if (best == null || taken.get(g.id()) > taken.get(best.id())) best = g;
        }
        return best;
    }

    // A child with two tracks gets both or nothing.
    // A child with one track (second is null) gets round A, and round B only when A is full.
    List<Group> place(String first, String second) {
        List<Group> places = new ArrayList<>();
        if (second == null) {
            Group a = pick("A", first);
            if (a == null) a = pick("B", first);
            if (a != null) places.add(a);
        } else {
            Group a = pick("A", first);
            Group b = pick("B", second);
            if (a == null || b == null) {           // try the other way round
                a = pick("A", second);
                b = pick("B", first);
            }
            if (a != null && b != null) {
                places.add(a);
                places.add(b);
            }
        }
        for (Group g : places) taken.put(g.id(), taken.get(g.id()) + 1);
        return places;
    }

    // ---------------------------------------------------------------- the checks

    static int failed = 0;

    static void check(String what, Object got, Object expected) {
        boolean ok = String.valueOf(got).equals(String.valueOf(expected));
        if (!ok) failed++;
        System.out.printf("%-4s %-58s got %s%n", ok ? "ok" : "FAIL", what, got);
    }

    static String ids(List<Group> places) {
        List<String> ids = new ArrayList<>();
        for (Group g : places) ids.add(g.round() + ":" + g.id());
        return ids.toString();
    }

    public static void main(String[] args) {
        PlacementRule r = evening();
        check("empty evening, science + art", ids(r.place("science", "art")), "[A:G01, B:G12]");
        check("the next science child joins the same groups", ids(r.place("science", "art")), "[A:G01, B:G12]");

        r = evening();
        r.taken.put("G01", 25);
        r.taken.put("G02", 12);
        check("G01 full, G02 half full: G02 before the empty G03", ids(r.place("science", null)), "[A:G02]");

        r = evening();
        r.taken.put("G06", 25);                                         // music is full in round A
        check("music full in A: the two tracks swap rounds", ids(r.place("music", "art")), "[A:G04, B:G14]");

        r = evening();
        r.taken.put("G06", 25);
        r.taken.put("G14", 25);                                         // music is full everywhere
        check("music full everywhere: nothing is given", ids(r.place("science", "music")), "[]");
        check("... and no seat was taken on the way", r.taken.get("G01"), 0);

        r = evening();
        r.taken.put("G06", 10);
        check("one track: round A first", ids(r.place("music", null)), "[A:G06]");
        r.taken.put("G06", 25);
        check("one track: round B only when A is full", ids(r.place("music", null)), "[B:G14]");

        // A whole evening: 190 children, two different tracks each, chosen at random.
        r = evening();
        Random random = new Random(1);
        int placed = 0, sentBack = 0;
        for (int i = 0; i < 190; i++) {
            String first = TRACKS[random.nextInt(4)];
            String second = TRACKS[random.nextInt(4)];
            while (second.equals(first)) second = TRACKS[random.nextInt(4)];
            if (r.place(first, second).isEmpty()) sentBack++; else placed++;
        }
        boolean over = false;
        StringBuilder fills = new StringBuilder();
        for (Group g : r.groups) {
            if (r.taken.get(g.id()) > g.max()) over = true;
            fills.append(g.id()).append('=').append(r.taken.get(g.id())).append('/').append(g.max()).append(' ');
        }
        System.out.println();
        System.out.println("190 children: " + placed + " got two places, " + sentBack + " were sent back to choose again");
        System.out.println(fills);
        check("no group went over its limit", over, false);

        System.out.println(failed == 0 ? "\nAll checks passed." : "\n" + failed + " checks FAILED.");
    }
}
