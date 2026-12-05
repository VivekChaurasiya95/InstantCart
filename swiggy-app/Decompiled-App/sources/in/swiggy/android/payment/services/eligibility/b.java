package in.swiggy.android.payment.services.eligibility;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61758a;
    public final /* synthetic */ g b;

    public /* synthetic */ b(g gVar, int i2) {
        this.f61758a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f61758a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                d.e(gVar, "BaseEligibilityService", (Throwable) obj);
                break;
            default:
                in.swiggy.android.tejas.feature.inappupi.a aVar = (in.swiggy.android.tejas.feature.inappupi.a) obj;
                aVar.getClass();
                ((in.swiggy.android.feature.inAppUpi.e) gVar.f61772j).f(aVar);
                break;
        }
        return Unit.f87273a;
    }
}
