package in.swiggy.android.pnrscan;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f62225f = new w("scan_failure", "Uh Oh! We couldn't read your PNR", "Please try again or enter your PNR manually.", "Upload Again", new in.swiggy.android.perfkit.jankstats.i(23));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof w);
    }

    public final int hashCode() {
        return 867124675;
    }

    public final String toString() {
        return "ScanFailure";
    }
}
