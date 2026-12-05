package in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory;

import androidx.work.impl.model.p;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.restaurant.commons.services.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68690a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f68690a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f68690a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                i iVar = cVar.r;
                if (zBooleanValue && Intrinsics.e(iVar.f77252l, cVar.C.mId)) {
                    cVar.h();
                    iVar.f77252l = "0";
                } else if (!zBooleanValue) {
                    iVar.f77246f.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.apputils.models.d("0", 4, false, false), null, 6));
                    cVar.o(false);
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    cVar.p((in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c());
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    Object objD = gVar.d();
                    in.swiggy.android.apputils.models.d dVar = objD instanceof in.swiggy.android.apputils.models.d ? (in.swiggy.android.apputils.models.d) objD : null;
                    if (dVar != null) {
                        cVar.p(dVar);
                        if (Intrinsics.e(dVar.f30364a, cVar.C.mId) && (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d)) {
                            cVar.s.f69854a.a(new h1("login", null, null, null, null, null, null, null, 254));
                        }
                    }
                }
                return Unit.f87273a;
        }
    }
}
