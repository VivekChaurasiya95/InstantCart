package in.swiggy.android.searchsuggestion;

import in.swiggy.android.searchutils.SRPSourceScreen;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64177a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ d0(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f64177a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f64177a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                g0 g0Var = (g0) aVar;
                in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = (in.swiggy.android.tejas.feature.search.suggestions.model.b) obj;
                bVar.getClass();
                g0Var.f64182l.invoke(bVar, g0Var.M, null, SRPSourceScreen.SUGGESTION);
                break;
            default:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f) aVar;
                if (fVar.h1()) {
                    fVar.b2(false, false);
                }
                break;
        }
        return Unit.f87273a;
    }
}
