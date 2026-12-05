package in.swiggy.android.rx.favorite.usecase;

import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.widget.restaurant.commons.services.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62958a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f62958a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f62958a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                i iVar = cVar.f62960c;
                if (zBooleanValue && Intrinsics.e(iVar.f77252l, cVar.b)) {
                    cVar.b();
                    iVar.f77252l = "0";
                } else if (!zBooleanValue) {
                    iVar.f77246f.onNext(f.a.b(f.Companion, new in.swiggy.android.apputils.models.d("0", 4, false, false), null, 6));
                    cVar.f62959a.f(false);
                }
                break;
            default:
                f fVar = (f) obj;
                fVar.getClass();
                if (fVar instanceof h) {
                    cVar.c((in.swiggy.android.apputils.models.d) ((h) fVar).c());
                } else if (fVar instanceof g) {
                    g gVar = (g) fVar;
                    if (gVar.d() instanceof in.swiggy.android.apputils.models.d) {
                        Object objD = gVar.d();
                        objD.getClass();
                        cVar.c((in.swiggy.android.apputils.models.d) objD);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
