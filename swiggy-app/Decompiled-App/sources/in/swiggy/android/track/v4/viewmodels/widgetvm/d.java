package in.swiggy.android.track.v4.viewmodels.widgetvm;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67669a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ d(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f67669a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f67669a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                Integer num = (Integer) obj;
                num.getClass();
                ((e) aVar).f67686j.setValue(num);
                return Unit.f87273a;
            case 1:
                CTA cta = (CTA) obj;
                cta.getClass();
                in.swiggy.android.track.v4.navigation.a.b(((e) aVar).f67684h, cta.getLink(), cta.getCtaInfo(), 4);
                return Unit.f87273a;
            default:
                k kVar = (k) aVar;
                Integer num2 = (Integer) obj;
                num2.getClass();
                if (kVar.f67728d.f66560i) {
                    kotlinx.coroutines.flow.c0 c0Var = kVar.f67736l;
                    if (c0Var == null) {
                        Intrinsics.l("cardHeightState");
                        throw null;
                    }
                    ((q0) c0Var).l(null, num2);
                }
                return Unit.f87273a;
        }
    }
}
