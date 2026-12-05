package androidx.work.impl.constraints.controllers;

import androidx.work.impl.model.s;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.constraints.trackers.e f12536a;

    public b(androidx.work.impl.constraints.trackers.e eVar) {
        eVar.getClass();
        this.f12536a = eVar;
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public final boolean a(s sVar) {
        return c(sVar) && e(this.f12536a.a());
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public final kotlinx.coroutines.flow.a b(androidx.work.e eVar) {
        eVar.getClass();
        return i.f(new BaseConstraintController$track$1(this, null));
    }

    public abstract int d();

    public abstract boolean e(Object obj);
}
