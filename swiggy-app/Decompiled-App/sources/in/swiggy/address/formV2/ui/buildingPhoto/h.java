package in.swiggy.address.formV2.ui.buildingPhoto;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28155a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f28156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28157d;

    public /* synthetic */ h(String str, int i2, Function0 function0, int i3) {
        this.f28155a = 4;
        this.b = str;
        this.f28157d = i2;
        this.f28156c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28155a;
        int i3 = this.f28157d;
        Function0 function0 = this.f28156c;
        String str = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                com.payu.otpparser.d.t(str, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                num.getClass();
                in.swiggy.android.compose.search.cart.d.a(str, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                num.intValue();
                in.swiggy.android.dodigitalmenu.ui.compose.b.c(str, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                num.getClass();
                in.swiggy.android.dosplitbill.presentation.ui.e.g(str, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                num.getClass();
                in.swiggy.android.widget.entity.masthead.compose.m.h(i3, androidx.compose.runtime.j.t(1), mVar, str, function0);
                break;
            default:
                num.getClass();
                in.swiggy.android.widget.restaurant.license.compose.c.e(str, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h(String str, Function0 function0, int i2, int i3) {
        this.f28155a = i3;
        this.b = str;
        this.f28156c = function0;
        this.f28157d = i2;
    }
}
