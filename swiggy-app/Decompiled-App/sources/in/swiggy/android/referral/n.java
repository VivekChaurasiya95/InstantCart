package in.swiggy.android.referral;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f62634a;
    public final /* synthetic */ in.swiggy.address.v5.ui.map.j b;

    public /* synthetic */ n(k kVar, in.swiggy.address.v5.ui.map.j jVar) {
        this.f62634a = kVar;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
        if (Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a)) {
            this.f62634a.invoke();
        } else {
            boolean z = jVar instanceof in.swiggy.android.permission.h;
            in.swiggy.address.v5.ui.map.j jVar2 = this.b;
            if (z || (jVar instanceof in.swiggy.android.permission.i)) {
                jVar2.invoke();
            } else if (!(jVar instanceof in.swiggy.android.permission.f)) {
                androidx.work.impl.model.p.j();
                return null;
            }
        }
        return Unit.f87273a;
    }
}
