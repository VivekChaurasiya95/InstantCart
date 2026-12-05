package in.swiggy.android.nux.loginsignup.phonenumber;

import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60796a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f60797c;

    public /* synthetic */ m(k kVar, q qVar, int i2) {
        this.b = kVar;
        this.f60797c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f60796a;
        Object obj3 = this.f60797c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                o.a((k) obj4, (q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                in.swiggy.android.seo.a aVar = (in.swiggy.android.seo.a) obj4;
                String str = (String) obj3;
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                str3.getClass();
                boolean z = str2.equals("-") && str3.equals("-");
                boolean zK = str != null ? StringsKt.K(str, "android-app://", false) : false;
                if (z || zK) {
                    aVar.f64248h = false;
                } else if (StringsKt.K(str2, "stores.swiggy.com", false) || StringsKt.K(str2, "instamart", false)) {
                    aVar.f64248h = true;
                    aVar.f64247g = "im-landing-event";
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m(in.swiggy.android.seo.a aVar, String str) {
        this.b = aVar;
        this.f60797c = str;
    }
}
