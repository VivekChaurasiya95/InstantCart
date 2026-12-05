package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33446a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f33447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f33448d;

    public /* synthetic */ h(String str, Function0 function0, q qVar, int i2, int i3) {
        this.f33446a = i3;
        this.b = str;
        this.f33447c = function0;
        this.f33448d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33446a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                k.g(this.b, this.f33447c, this.f33448d, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                in.swiggy.android.floatingcta.ui.d.d(this.b, this.f33447c, this.f33448d, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
