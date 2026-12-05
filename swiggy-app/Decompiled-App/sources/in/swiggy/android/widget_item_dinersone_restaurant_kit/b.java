package in.swiggy.android.widget_item_dinersone_restaurant_kit;

import in.swiggy.android.commons.utils.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79356a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f79356a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f79356a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar = dVar.f79359c;
                if (zBooleanValue && Intrinsics.e(cVar.f58724g, dVar.b)) {
                    dVar.b();
                    cVar.f58724g = "0";
                } else if (!zBooleanValue) {
                    cVar.f58721d.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.apputils.models.d("0", 4, false, false), null, 6));
                    dVar.f79358a.f(false);
                }
                break;
            case 1:
                w.l(dVar.f79364h, (Throwable) obj);
                break;
            case 2:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    dVar.c((in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c());
                } else if (fVar instanceof in.swiggy.android.tejas.g) {
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    if (gVar.d() instanceof in.swiggy.android.apputils.models.d) {
                        Object objD = gVar.d();
                        objD.getClass();
                        dVar.c((in.swiggy.android.apputils.models.d) objD);
                    }
                }
                break;
            case 3:
                w.l(dVar.f79364h, (Throwable) obj);
                break;
            default:
                in.swiggy.android.apputils.models.d dVar2 = (in.swiggy.android.apputils.models.d) obj;
                dVar2.getClass();
                dVar.c(dVar2);
                break;
        }
        return Unit.f87273a;
    }
}
