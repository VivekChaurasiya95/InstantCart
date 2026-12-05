package androidx.metrics.performance;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10920g;

    @Override // androidx.metrics.performance.c
    public final boolean equals(Object obj) {
        if (!(obj instanceof d) || !super.equals(obj)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f10919f == dVar.f10919f && this.f10920g == dVar.f10920g;
    }

    @Override // androidx.metrics.performance.c
    public final int hashCode() {
        return Long.hashCode(this.f10920g) + (Long.hashCode(this.f10919f) * 31) + (super.hashCode() * 31);
    }

    @Override // androidx.metrics.performance.c
    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameData(frameStartNanos=");
        sb.append(this.b);
        sb.append(", frameDurationUiNanos=");
        sb.append(this.f10916c);
        sb.append(", frameDurationCpuNanos=");
        sb.append(this.f10918e);
        sb.append(", frameDurationTotalNanos=");
        sb.append(this.f10919f);
        sb.append(", frameOverrunNanos=");
        sb.append(this.f10920g);
        sb.append(", isJank=");
        sb.append(this.f10917d);
        sb.append(", states=");
        return androidx.activity.a.p(sb, this.f10915a, ')');
    }
}
