package kotlin.time;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t f87594a = new t();

    @Override // kotlin.time.u
    public final TimeMark a() {
        r.f87592a.getClass();
        return new s(r.b());
    }

    public final String toString() {
        r.f87592a.getClass();
        return "TimeSource(System.nanoTime())";
    }
}
