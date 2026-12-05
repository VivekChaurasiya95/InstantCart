package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46500a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ t(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f46500a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar;
        int i2 = this.f46500a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                e0 e0Var = (e0) aVar;
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                k0 k0Var = (k0) e0Var.O2.getValue();
                in.swiggy.android.tejas.feature.floatingprogressbutton.model.b bVarA = (k0Var == null || (cVar = k0Var.f46428d) == null) ? null : cVar.a();
                e0Var.Z4(bVarA != null ? (int) bVarA.l() : 5, str, str2, str2);
                break;
            case 1:
                e0 e0Var2 = (e0) aVar;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (fFloatValue != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fFloatValue2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    e0Var2.Y1 = fFloatValue;
                    e0Var2.Z1 = fFloatValue2;
                    e0Var2.V2.postValue(Boolean.TRUE);
                }
                break;
            default:
                Float f2 = (Float) obj;
                f2.getClass();
                Float f3 = (Float) obj2;
                f3.getClass();
                t tVar = ((m0) aVar).f46458i;
                if (tVar != null) {
                    tVar.invoke(f2, f3);
                }
                break;
        }
        return Unit.f87273a;
    }
}
