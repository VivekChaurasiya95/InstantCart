package in.swiggy.android.widget.instamart.item.component;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74113a;
    public final /* synthetic */ OpenItemV3Component b;

    public /* synthetic */ w(OpenItemV3Component openItemV3Component, int i2) {
        this.f74113a = i2;
        this.b = openItemV3Component;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.dls.im.componentkit.models.k kVar;
        int i2 = this.f74113a;
        OpenItemV3Component openItemV3Component = this.b;
        switch (i2) {
            case 0:
                int i3 = OpenItemV3Component.n;
                return openItemV3Component.getOrInflateNewBadge().f74118a;
            case 1:
                in.swiggy.dls.im.componentkit.items.n0 n0Var = openItemV3Component.f73836d;
                if (n0Var == null || (kVar = n0Var.U) == null) {
                    return null;
                }
                boolean z = kVar.b;
                in.swiggy.android.widget_instamart_item.databinding.o oVar = openItemV3Component.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String;
                if (z) {
                    return new in.swiggy.dls.im.componentkit.utils.c(oVar.O, false, 6);
                }
                oVar.O.setVisibility(8);
                return null;
            case 2:
                return openItemV3Component.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.t;
            default:
                return openItemV3Component.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.t;
        }
    }
}
