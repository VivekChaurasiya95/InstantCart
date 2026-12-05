package in.swiggy.android.mxn.grid.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59567a;
    public final /* synthetic */ h b;

    public /* synthetic */ e(h hVar, int i2) {
        this.f59567a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f59567a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                Integer num = (Integer) obj;
                if (hVar.G) {
                    if (num.intValue() >= 0 && num.intValue() < hVar.R.size() && hVar.J) {
                        hVar.L = num.intValue();
                        hVar.c();
                        hVar.e(false);
                    } else if (hVar.J && !hVar.O) {
                        in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                        if (fVar != null) {
                            fVar.l();
                        }
                        ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).K0();
                        hVar.e(true);
                    }
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && hVar.J && !hVar.O) {
                    in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                    if (fVar2 != null) {
                        fVar2.i();
                    }
                } else {
                    in.swiggy.android.mxn.feature.home.video.f fVar3 = ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).A;
                    if (fVar3 != null) {
                        fVar3.h();
                    }
                    ((in.swiggy.android.mxn.feature.home.a) hVar.R.get(hVar.M)).K0();
                }
                hVar.G = bool.booleanValue();
                break;
        }
        return Unit.f87273a;
    }
}
