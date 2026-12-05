package in.swiggy.android.docamerapaybill.viewmodels;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.mvvm.services.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45442a;
    public final /* synthetic */ e b;

    public /* synthetic */ a(e eVar, int i2) {
        this.f45442a = i2;
        this.b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.f45442a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                d0 d0Var = eVar.w;
                if (d0Var == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                boolean zI = d0Var.i();
                k kVarF4 = eVar.f4();
                in.swiggy.android.commons.utils.contextservice.c cVar = eVar.f45455m;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                String str = eVar.f45446d;
                in.swiggy.android.discovery.services.a aVar = eVar.s;
                if (aVar == null) {
                    Intrinsics.l("clickNavigatorService");
                    throw null;
                }
                String str2 = eVar.B;
                int i3 = 1;
                if (zI) {
                    d0 d0Var2 = eVar.w;
                    if (d0Var2 == null) {
                        Intrinsics.l("themeManager");
                        throw null;
                    }
                    if (d0Var2.h()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                f fVar = new f(kVarF4, cVar, str, aVar, str2, zI, z, new b(eVar, i3));
                eVar.f45452j.injectMembers(fVar);
                fVar.c1 = new a(eVar, 2);
                return fVar;
            case 1:
                eVar.Z3().S3();
                return Unit.f87273a;
            default:
                return new in.swiggy.android.docamerapaybill.analytics.a(eVar.K);
        }
    }
}
