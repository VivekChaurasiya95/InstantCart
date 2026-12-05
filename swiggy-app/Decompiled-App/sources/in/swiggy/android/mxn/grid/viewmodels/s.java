package in.swiggy.android.mxn.grid.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59706a;
    public final /* synthetic */ t b;

    public /* synthetic */ s(t tVar, int i2) {
        this.f59706a = i2;
        this.b = tVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f59706a;
        t tVar = this.b;
        switch (i2) {
            case 0:
                Integer num = (Integer) obj;
                if (num.intValue() >= 0 && num.intValue() < tVar.K.size() && tVar.D && tVar.A) {
                    tVar.F = num.intValue();
                    tVar.c();
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && tVar.D) {
                    in.swiggy.android.mxn.feature.home.video.f fVar = ((in.swiggy.android.mxn.feature.home.b) tVar.K.get(tVar.G)).x;
                    if (fVar != null) {
                        fVar.i();
                    }
                } else {
                    in.swiggy.android.mxn.feature.home.video.f fVar2 = ((in.swiggy.android.mxn.feature.home.b) tVar.K.get(tVar.G)).x;
                    if (fVar2 != null) {
                        fVar2.h();
                    }
                }
                tVar.A = bool.booleanValue();
                break;
        }
        return Unit.f87273a;
    }
}
