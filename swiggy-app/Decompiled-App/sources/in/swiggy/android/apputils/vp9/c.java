package in.swiggy.android.apputils.vp9;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30421a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30424e;

    public /* synthetic */ c(int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        this.f30421a = (i2 & 1) == 0 ? 1800 : i3;
        if ((i2 & 2) == 0) {
            this.b = 3200;
        } else {
            this.b = i4;
        }
        if ((i2 & 4) == 0) {
            this.f30422c = true;
        } else {
            this.f30422c = z;
        }
        if ((i2 & 8) == 0) {
            this.f30423d = true;
        } else {
            this.f30423d = z2;
        }
        if ((i2 & 16) == 0) {
            this.f30424e = true;
        } else {
            this.f30424e = z3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f30421a == cVar.f30421a && this.b == cVar.b && this.f30422c == cVar.f30422c && this.f30423d == cVar.f30423d && this.f30424e == cVar.f30424e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30424e) + w.c(w.c(l.b(this.b, Integer.hashCode(this.f30421a) * 31, 31), 31, this.f30422c), 31, this.f30423d);
    }

    public final String toString() {
        StringBuilder sbU = w.u("Vp9Config(width=", ", height=", this.f30421a, this.b, ", enableVp9ForAllUsersInXp=");
        com.airbnb.lottie.compose.a.A(sbU, this.f30422c, ", enableDecoderChecking=", this.f30423d, ", enableFallbackToMp4=");
        return w.q(sbU, this.f30424e, ")");
    }

    public c() {
        this.f30421a = 1800;
        this.b = 3200;
        this.f30422c = true;
        this.f30423d = true;
        this.f30424e = true;
    }
}
