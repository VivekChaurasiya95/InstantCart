package androidx.work.impl.constraints.controllers;

import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.impl.model.s;
import androidx.work.r;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f12538c = r.g("NetworkMeteredCtrlr");
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.work.impl.constraints.trackers.e eVar) {
        super(eVar);
        eVar.getClass();
        this.b = 7;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public final boolean c(s sVar) {
        sVar.getClass();
        return sVar.f12662j.f12378a == NetworkType.METERED;
    }

    @Override // androidx.work.impl.constraints.controllers.b
    public final int d() {
        return this.b;
    }

    @Override // androidx.work.impl.constraints.controllers.b
    public final boolean e(Object obj) {
        androidx.work.impl.constraints.f fVar = (androidx.work.impl.constraints.f) obj;
        fVar.getClass();
        boolean z = fVar.f12542a;
        if (Build.VERSION.SDK_INT >= 26) {
            return (z && fVar.f12543c) ? false : true;
        }
        r.e().a(f12538c, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !z;
    }
}
