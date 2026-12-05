package in.swiggy.android.commonsui.bindingadapters;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f32217a = -1;
    public long b = -1;

    public final long a() {
        long j2 = this.b;
        if (j2 > 0) {
            long j3 = this.f32217a;
            if (j3 > 0 && j2 >= j3) {
                return j2 - j3;
            }
        }
        long j4 = this.f32217a;
        if (j4 > 0) {
            return j4;
        }
        if (j2 > 0) {
            return j2;
        }
        return 0L;
    }

    public final String toString() {
        return String.valueOf(a());
    }
}
