package in.swiggy.android.feature.print.model;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49743a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f49744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f49745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f49746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f49747f;

    public l(boolean z, in.swiggy.android.feature.print.viewmodels.a aVar, long j2, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        Function0 aVar2 = (i2 & 2) != 0 ? new in.swiggy.android.feature.collection.compose.a(27) : aVar;
        long jC = i0.c(4294704123L);
        j2 = (i2 & 16) != 0 ? i0.c(4293160263L) : j2;
        long jC2 = i0.c(4292138974L);
        this.f49743a = z;
        this.b = aVar2;
        this.f49744c = jC;
        this.f49745d = jC;
        this.f49746e = j2;
        this.f49747f = jC2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f49743a == lVar.f49743a && Intrinsics.e(this.b, lVar.b) && a0.d(this.f49744c, lVar.f49744c) && a0.d(this.f49745d, lVar.f49745d) && a0.d(this.f49746e, lVar.f49746e) && a0.d(this.f49747f, lVar.f49747f);
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.b, Boolean.hashCode(this.f49743a) * 31, 31);
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f49747f) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(iE, 31, this.f49744c), 31, this.f49745d), 31, this.f49746e);
    }

    public final String toString() {
        String strJ = a0.j(this.f49744c);
        String strJ2 = a0.j(this.f49745d);
        String strJ3 = a0.j(this.f49746e);
        String strJ4 = a0.j(this.f49747f);
        StringBuilder sb = new StringBuilder("SwitchStateData(isChecked=");
        sb.append(this.f49743a);
        sb.append(", onToggle=");
        sb.append(this.b);
        sb.append(", thumbColorOn=");
        androidx.compose.ui.unit.a.z(sb, strJ, ", thumbColorOff=", strJ2, ", trackColorOn=");
        return androidx.camera.camera2.internal.l.w(sb, strJ3, ", trackColorOff=", strJ4, ")");
    }
}
