package in.swiggy.android.feature.search.facets;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50304a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ g(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f50304a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f50304a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) aVar;
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
                nVar.getClass();
                hVar.D = null;
                hVar.F = false;
                in.swiggy.android.facets.a aVar2 = hVar.d2;
                if (aVar2 != null) {
                    aVar2.V0(hVar.c0, nVar.e(), null, false, hVar.c2);
                }
                break;
            default:
                ((s) aVar).f50361j.f(((Boolean) obj).booleanValue());
                break;
        }
        return Unit.f87273a;
    }
}
