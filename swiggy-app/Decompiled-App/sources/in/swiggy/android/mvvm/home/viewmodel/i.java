package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57847a;
    public final /* synthetic */ w b;

    public /* synthetic */ i(w wVar, int i2) {
        this.f57847a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f57847a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                wVar.g4.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mvvm.home.t(str)));
                break;
            default:
                CTA cta = (CTA) obj;
                cta.getClass();
                in.swiggy.android.mndutils.interfaces.p.d((in.swiggy.android.discovery.navigation.b) wVar.D2.getF87262a(), cta.getLink(), null, 6);
                break;
        }
        return Unit.f87273a;
    }
}
