package androidx.work.impl.constraints.controllers;

import androidx.work.NetworkType;
import androidx.work.impl.model.s;
import androidx.work.r;

/* JADX INFO: loaded from: classes.dex */
public final class f extends b {
    public final int b;

    static {
        r.g("NetworkNotRoamingCtrlr");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.work.impl.constraints.trackers.e eVar) {
        super(eVar);
        eVar.getClass();
        this.b = 7;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public final boolean c(s sVar) {
        sVar.getClass();
        return sVar.f12662j.f12378a == NetworkType.NOT_ROAMING;
    }

    @Override // androidx.work.impl.constraints.controllers.b
    public final int d() {
        return this.b;
    }

    @Override // androidx.work.impl.constraints.controllers.b
    public final boolean e(Object obj) {
        androidx.work.impl.constraints.f fVar = (androidx.work.impl.constraints.f) obj;
        fVar.getClass();
        return (fVar.f12542a && fVar.f12544d) ? false : true;
    }
}
