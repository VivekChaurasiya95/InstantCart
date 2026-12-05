package in.swiggy.android.discovery.pageviewmodels;

import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42201a;
    public final /* synthetic */ k b;

    public /* synthetic */ d(k kVar, int i2) {
        this.f42201a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42201a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                return (in.swiggy.android.clusterwidget.usecase.a) kVar.L2.getF87262a();
            case 1:
                return Boolean.valueOf(kVar.f42250l.c());
            case 2:
                return Boolean.valueOf(kVar.X4().i());
            case 3:
                return Boolean.valueOf(in.swiggy.android.dish.dishviewmodels.s.O(kVar.f42242d));
            case 4:
                return Boolean.valueOf(kVar.f42242d.B());
            case 5:
                kVar.b4();
                return Unit.f87273a;
            case 6:
                kVar.t4().z5();
                return Unit.f87273a;
            case 7:
                return kVar.f42242d.q();
            case 8:
                kVar.p5();
                return Unit.f87273a;
            case 9:
                kVar.p5();
                return Unit.f87273a;
            default:
                return new in.swiggy.android.mxn.feature.habitforming.j((SharedPreferences) kVar.U4().get(), kVar.w4());
        }
    }
}
