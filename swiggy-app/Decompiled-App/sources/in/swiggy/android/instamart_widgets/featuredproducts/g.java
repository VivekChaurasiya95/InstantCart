package in.swiggy.android.instamart_widgets.featuredproducts;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54551a;
    public final /* synthetic */ h b;

    public /* synthetic */ g(h hVar, int i2) {
        this.f54551a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f54551a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                return hVar.Z;
            case 1:
                return hVar.z();
            default:
                in.swiggy.android.mxn.feature.dynamicwidget.e eVarZ = hVar.z();
                if (eVarZ != null) {
                    Map mapQ0 = eVarZ.Q0(null);
                    in.swiggy.android.analytics.interfaces.a aVar = eVarZ.p;
                    String str = eVarZ.O;
                    String str2 = eVarZ.f69571c;
                    if (str2 == null) {
                        str2 = "-";
                    }
                    eVarZ.p.a(aVar.s(str, "impression-banner-video-error", str2, eVarZ.t + 1, eVarZ.f69572d, mapQ0));
                }
                return Unit.f87273a;
        }
    }
}
