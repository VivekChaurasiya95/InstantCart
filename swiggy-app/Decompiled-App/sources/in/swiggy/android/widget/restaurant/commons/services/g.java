package in.swiggy.android.widget.restaurant.commons.services;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.oldapi.network.requests.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77240a;
    public final /* synthetic */ i b;

    public /* synthetic */ g(i iVar, int i2) {
        this.f77240a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77240a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                o oVar = (o) obj;
                oVar.getClass();
                n.w(iVar.f77245e, null, null, new SaveRestaurantService$save$1$1(iVar, oVar, null), 3);
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    iVar.f77244d = (in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c();
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    if (gVar.d() instanceof in.swiggy.android.apputils.models.d) {
                        Object objD = gVar.d();
                        objD.getClass();
                        iVar.f77244d = (in.swiggy.android.apputils.models.d) objD;
                    }
                }
                return Unit.f87273a;
        }
    }
}
