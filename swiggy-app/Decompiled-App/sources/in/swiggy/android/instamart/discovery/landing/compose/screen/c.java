package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53637a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53638c;

    public /* synthetic */ c(Object obj, Object obj2, int i2, int i3) {
        this.f53637a = i3;
        this.b = obj;
        this.f53638c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53637a;
        Object obj3 = this.f53638c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                d0.h((String) obj4, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(55));
                break;
            default:
                ((Integer) obj2).getClass();
                t1.e((in.swiggy.android.widget.compose.kit.h0) obj4, (in.swiggy.android.widget.compose.factory.a) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(65));
                break;
        }
        return Unit.f87273a;
    }
}
