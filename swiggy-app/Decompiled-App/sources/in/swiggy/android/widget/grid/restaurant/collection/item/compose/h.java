package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72888a;
    public final /* synthetic */ k b;

    public /* synthetic */ h(k kVar, int i2) {
        this.f72888a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f72888a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                in.swiggy.android.widget.restaurant.commons.services.i iVar = kVar.q;
                if (zBooleanValue && Intrinsics.e(iVar.f77252l, kVar.E.mId)) {
                    kVar.p();
                    iVar.f77252l = "0";
                } else if (!zBooleanValue) {
                    iVar.f77246f.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.apputils.models.d("0", 4, false, false), null, 6));
                    kVar.s(false);
                }
                return Unit.f87273a;
            default:
                Restaurant restaurant = kVar.E;
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.apputils.models.d dVar = (in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c();
                    if (Intrinsics.e(dVar.f30364a, restaurant.mId)) {
                        boolean z = dVar.b;
                        boolean z2 = kVar.H;
                        if (z != z2) {
                            kVar.s(!z2);
                        }
                    }
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    Object objD = gVar.d();
                    in.swiggy.android.apputils.models.d dVar2 = objD instanceof in.swiggy.android.apputils.models.d ? (in.swiggy.android.apputils.models.d) objD : null;
                    if (dVar2 != null) {
                        String str = dVar2.f30364a;
                        if (Intrinsics.e(str, restaurant.mId)) {
                            boolean z3 = dVar2.b;
                            boolean z4 = kVar.H;
                            if (z3 != z4) {
                                kVar.s(!z4);
                            }
                        }
                        if (Intrinsics.e(str, restaurant.mId) && (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d)) {
                            kVar.r.f69854a.a(new h1("login", null, null, null, null, null, null, null, 254));
                        }
                    }
                }
                return Unit.f87273a;
        }
    }
}
