package in.swiggy.address.v5.ui.map;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29193a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f29195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29196e;

    public /* synthetic */ p(androidx.compose.ui.q qVar, boolean z, String str, int i2) {
        this.f29195d = qVar;
        this.b = z;
        this.f29194c = str;
        this.f29196e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29193a;
        int i3 = this.f29196e;
        boolean z = this.b;
        androidx.compose.ui.q qVar = this.f29195d;
        String str = this.f29194c;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                n.d(androidx.compose.runtime.j.t(i3 | 1), mVar, qVar, str, z);
                break;
            case 1:
                c.f(androidx.compose.runtime.j.t(i3 | 1), mVar, qVar, str, z);
                break;
            case 2:
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.d(androidx.compose.runtime.j.t(i3 | 1), mVar, qVar, str, z);
                break;
            default:
                androidx.transition.h.i(androidx.compose.runtime.j.t(i3 | 1), mVar, qVar, str, z);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ p(String str, androidx.compose.ui.q qVar, boolean z, int i2) {
        this.f29194c = str;
        this.f29195d = qVar;
        this.b = z;
        this.f29196e = i2;
    }

    public /* synthetic */ p(String str, boolean z, androidx.compose.ui.q qVar, int i2) {
        this.f29194c = str;
        this.b = z;
        this.f29195d = qVar;
        this.f29196e = i2;
    }

    public /* synthetic */ p(boolean z, String str, androidx.compose.ui.q qVar, int i2) {
        this.b = z;
        this.f29194c = str;
        this.f29195d = qVar;
        this.f29196e = i2;
    }
}
