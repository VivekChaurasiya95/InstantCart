package in.swiggy.android.dls.compose.minorActionButton;

import androidx.compose.ui.graphics.a0;
import defpackage.w;
import in.swiggy.android.discovery.viewmodels.l;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44449c;

    public e(long j2) {
        this.f44449c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && a0.d(this.f44449c, ((e) obj).f44449c);
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f44449c);
    }

    public final String toString() {
        return w.D("Custom(color=", a0.j(this.f44449c), ")");
    }
}
