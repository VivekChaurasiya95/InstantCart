package dev.chrisbanes.snapper;

import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.v;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f27393a;

    public c(v vVar) {
        vVar.getClass();
        this.f27393a = vVar;
    }

    public final String toString() {
        v vVar = this.f27393a;
        int i2 = vVar.f4273a;
        int i3 = vVar.o;
        return l.r(w.u("SnapperLayoutItemInfo(index=", ", offset=", i2, i3, ", size="), vVar.p, ")");
    }
}
