package in.swiggy.android.feature.kycDownloader;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import defpackage.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49218a = 0;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f49219c;

    public /* synthetic */ b(y2 y2Var, g gVar) {
        this.b = y2Var;
        this.f49219c = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f49218a;
        g gVar = this.f49219c;
        y2 y2Var = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c cVar = (c) y2Var.getValue();
                    if (cVar instanceof f) {
                        i0Var.j0(454693238);
                        f fVar = (f) cVar;
                        in.swiggy.android.widget.grid.rxcards.view.di.b.b(fVar.f49222a, fVar.b, fVar.f49223c, i0Var, 0);
                        i0Var.s(false);
                    } else if (cVar instanceof e) {
                        i0Var.j0(454700242);
                        e eVar = (e) cVar;
                        in.swiggy.android.orderdetails.utils.b.b(eVar.f49221a, eVar.b, gVar, i0Var, 0);
                        i0Var.s(false);
                    } else {
                        if (!(cVar instanceof d)) {
                            throw w.y(454691325, i0Var, false);
                        }
                        i0Var.j0(1211013223);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                num.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.a(y2Var, gVar, mVar, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(y2 y2Var, g gVar, int i2) {
        this.b = y2Var;
        this.f49219c = gVar;
    }
}
