package in.swiggy.android.perfkit.crashrecovery;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof a);
    }

    public final int hashCode() {
        return Long.hashCode(5000L) + (Integer.hashCode(4) * 31);
    }

    public final String toString() {
        return "EarlyCrashConfig(maxCrashCount=4, crashThresholdDuration=5000)";
    }
}
