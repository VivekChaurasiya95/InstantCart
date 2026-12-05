package in.swiggy.android.accounts.viewmodel;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29719a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CTA f29720c;

    public /* synthetic */ e(m mVar, CTA cta, int i2) {
        this.f29719a = i2;
        this.b = mVar;
        this.f29720c = cta;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29719a;
        CTA cta = this.f29720c;
        m mVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.listingkit.interfaces.k.v(mVar.I, "deeplink", cta.getLink(), null, 4);
                break;
            case 1:
                in.swiggy.android.listingkit.interfaces.k.v(mVar.I, "deeplink", cta.getLink(), null, 4);
                com.google.android.material.internal.l lVarA = mVar.M.a();
                String text = cta.getText();
                if (text == null) {
                    text = "";
                }
                String strM4 = mVar.M4();
                String strI4 = mVar.I4();
                strM4.getClass();
                strI4.getClass();
                lVarA.x(new in.swiggy.android.analytics_sdk.event.senders.kmm.b(strM4, strI4, text, 1));
                break;
            case 2:
                in.swiggy.android.listingkit.interfaces.k.v(mVar.I, "deeplink", cta.getLink(), null, 4);
                break;
            default:
                in.swiggy.android.listingkit.interfaces.k.v(mVar.I, "deeplink", cta.getLink(), null, 4);
                break;
        }
        return Unit.f87273a;
    }
}
