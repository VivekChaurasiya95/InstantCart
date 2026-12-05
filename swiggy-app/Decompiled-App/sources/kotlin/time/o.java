package kotlin.time;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87588a;
    public final int b;

    public o(long j2, int i2) {
        this.f87588a = j2;
        this.b = i2;
    }

    @Override // kotlin.time.p
    public final Instant toInstant() {
        long j2 = Instant.f87569c.f87571a;
        long j3 = this.f87588a;
        if (j3 >= j2 && j3 <= Instant.f87570d.f87571a) {
            return kotlin.jvm.internal.m.p(j3, this.b);
        }
        throw new InstantFormatException("The parsed date is outside the range representable by Instant (Unix epoch second " + j3 + ')');
    }
}
