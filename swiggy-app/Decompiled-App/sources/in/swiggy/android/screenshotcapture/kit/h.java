package in.swiggy.android.screenshotcapture.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlushReason f63339a;
    public final FlushOutcome b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f63341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f63342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f63343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f63344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f63345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f63346i;

    public h(FlushReason flushReason, FlushOutcome flushOutcome, int i2, int i3, int i4, int i5, int i6, Integer num, long j2, int i7) {
        i2 = (i7 & 4) != 0 ? 0 : i2;
        i3 = (i7 & 8) != 0 ? 0 : i3;
        i4 = (i7 & 16) != 0 ? 0 : i4;
        i5 = (i7 & 32) != 0 ? 0 : i5;
        i6 = (i7 & 64) != 0 ? 0 : i6;
        num = (i7 & 256) != 0 ? null : num;
        j2 = (i7 & 512) != 0 ? 0L : j2;
        flushReason.getClass();
        flushOutcome.getClass();
        this.f63339a = flushReason;
        this.b = flushOutcome;
        this.f63340c = i2;
        this.f63341d = i3;
        this.f63342e = i4;
        this.f63343f = i5;
        this.f63344g = i6;
        this.f63345h = num;
        this.f63346i = j2;
    }

    public final FlushOutcome a() {
        return this.b;
    }

    public final int b() {
        return this.f63341d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f63339a == hVar.f63339a && this.b == hVar.b && this.f63340c == hVar.f63340c && this.f63341d == hVar.f63341d && this.f63342e == hVar.f63342e && this.f63343f == hVar.f63343f && this.f63344g == hVar.f63344g && Intrinsics.e(this.f63345h, hVar.f63345h) && this.f63346i == hVar.f63346i;
    }

    public final int hashCode() {
        int iC = androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f63344g, androidx.camera.camera2.internal.l.b(this.f63343f, androidx.camera.camera2.internal.l.b(this.f63342e, androidx.camera.camera2.internal.l.b(this.f63341d, androidx.camera.camera2.internal.l.b(this.f63340c, (this.b.hashCode() + (this.f63339a.hashCode() * 31)) * 31, 31), 31), 31), 31), 31), 31, 0L);
        Integer num = this.f63345h;
        return Long.hashCode(this.f63346i) + ((iC + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlushSummary(reason=");
        sb.append(this.f63339a);
        sb.append(", outcome=");
        sb.append(this.b);
        sb.append(", attempted=");
        androidx.camera.camera2.internal.l.B(this.f63340c, this.f63341d, ", uploaded=", ", requeued=", sb);
        androidx.camera.camera2.internal.l.B(this.f63342e, this.f63343f, ", failed=", ", discarded=", sb);
        sb.append(this.f63344g);
        sb.append(", bytesUploaded=0, sequenceId=");
        sb.append(this.f63345h);
        sb.append(", durationMs=");
        return defpackage.w.i(this.f63346i, ")", sb);
    }
}
