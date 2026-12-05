package kotlin.time;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r f87592a = new r();
    public static final long b = System.nanoTime();

    public static long b() {
        return System.nanoTime() - b;
    }

    @Override // kotlin.time.u
    public final TimeMark a() {
        return new s(b());
    }

    public final String toString() {
        return "TimeSource(System.nanoTime())";
    }
}
