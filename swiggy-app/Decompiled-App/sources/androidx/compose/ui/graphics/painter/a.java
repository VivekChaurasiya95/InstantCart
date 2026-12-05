package androidx.compose.ui.graphics.painter;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.i;
import androidx.compose.ui.unit.k;
import androidx.compose.ui.unit.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f7201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b0 f7206k;

    public a(i iVar, long j2) {
        int i2;
        this.f7201f = iVar;
        this.f7202g = j2;
        this.f7203h = 1;
        int i3 = (int) (j2 >> 32);
        if (i3 < 0 || (i2 = (int) (4294967295L & j2)) < 0 || i3 > iVar.f7116a.getWidth() || i2 > iVar.f7116a.getHeight()) {
            com.google.gson.internal.c.t("Failed requirement.");
            throw null;
        }
        this.f7204i = j2;
        this.f7205j = 1.0f;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean a(float f2) {
        this.f7205j = f2;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean c(b0 b0Var) {
        this.f7206k = b0Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f7201f, aVar.f7201f) && k.b(0L, 0L) && m.b(this.f7202g, aVar.f7202g) && this.f7203h == aVar.f7203h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7203h) + l.c(l.c(this.f7201f.hashCode() * 31, 31, 0L), 31, this.f7202g);
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        return com.facebook.appevents.cloudbridge.c.g0(this.f7204i);
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(d dVar) {
        int iRound = Math.round(Float.intBitsToFloat((int) (dVar.h() >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)));
        float f2 = this.f7205j;
        b0 b0Var = this.f7206k;
        int i2 = this.f7203h;
        d.E(dVar, this.f7201f, this.f7202g, (((long) iRound) << 32) | (((long) iRound2) & 4294967295L), f2, b0Var, i2, 328);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f7201f);
        sb.append(", srcOffset=");
        sb.append((Object) k.e(0L));
        sb.append(", srcSize=");
        sb.append((Object) m.c(this.f7202g));
        sb.append(", filterQuality=");
        int i2 = this.f7203h;
        if (i2 == 0) {
            str = "None";
        } else if (i2 == 1) {
            str = "Low";
        } else if (i2 == 2) {
            str = "Medium";
        } else {
            str = i2 == 3 ? "High" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }

    public a(i iVar) {
        this(iVar, (((long) iVar.f7116a.getHeight()) & 4294967295L) | (((long) iVar.f7116a.getWidth()) << 32));
    }
}
