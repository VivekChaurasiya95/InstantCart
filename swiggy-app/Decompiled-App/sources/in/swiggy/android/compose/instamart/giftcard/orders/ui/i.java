package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import com.facebook.appevents.iap.t;
import in.swiggy.android.widget.searchsuggestion.loading.compose.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33449a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f33450c;

    public /* synthetic */ i(q qVar, float f2, int i2) {
        this.f33449a = 3;
        this.f33450c = qVar;
        this.b = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33449a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                k.h(this.b, androidx.compose.runtime.j.t(1), mVar, this.f33450c);
                break;
            case 1:
                in.swiggy.android.rating.compose.screen.e.c(this.b, androidx.compose.runtime.j.t(1), mVar, this.f33450c);
                break;
            case 2:
                l.a(this.b, androidx.compose.runtime.j.t(1), mVar, this.f33450c);
                break;
            default:
                t.n(this.b, androidx.compose.runtime.j.t(1), mVar, this.f33450c);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(float f2, q qVar, int i2, int i3) {
        this.f33449a = i3;
        this.b = f2;
        this.f33450c = qVar;
    }
}
