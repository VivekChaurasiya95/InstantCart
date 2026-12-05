package in.swiggy.address.formV2.ui.buildingPhoto;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28153a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f28154c;

    public /* synthetic */ g(androidx.compose.ui.q qVar, Function0 function0, int i2, int i3) {
        this.f28153a = i3;
        this.b = qVar;
        this.f28154c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28153a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                com.payu.otpparser.d.g(androidx.compose.runtime.j.t(1), mVar, this.b, this.f28154c);
                break;
            case 1:
                in.swiggy.android.restaurantlistingpage.repeatitems.e.a(androidx.compose.runtime.j.t(1), mVar, this.b, this.f28154c);
                break;
            case 2:
                com.facebook.appevents.ml.g.a(androidx.compose.runtime.j.t(1), mVar, this.b, this.f28154c);
                break;
            case 3:
                in.swiggy.android.feature.chatbubble.v2.ui.c.e(androidx.compose.runtime.j.t(1), mVar, this.b, this.f28154c);
                break;
            case 4:
                in.swiggy.android.search.query.compose.a.e(androidx.compose.runtime.j.t(1), mVar, this.b, this.f28154c);
                break;
            default:
                in.swiggy.android.search.query.compose.a.a(androidx.compose.runtime.j.t(1), mVar, this.b, this.f28154c);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(Function0 function0, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f28153a = i3;
        this.f28154c = function0;
        this.b = qVar;
    }
}
