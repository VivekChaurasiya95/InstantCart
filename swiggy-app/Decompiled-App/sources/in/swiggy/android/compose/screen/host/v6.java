package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v6 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35781a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f35782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35783d;

    public /* synthetic */ v6(int i2, int i3, Object obj, boolean z, boolean z2) {
        this.f35781a = i3;
        this.b = z;
        this.f35782c = z2;
        this.f35783d = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35781a) {
            case 0:
                Function0 function0 = (Function0) this.f35783d;
                ((Integer) obj2).getClass();
                j7.g(androidx.compose.runtime.j.t(7), (androidx.compose.runtime.m) obj, function0, this.b, this.f35782c);
                break;
            case 1:
                Function0 function1 = (Function0) this.f35783d;
                ((Integer) obj2).getClass();
                j7.g(androidx.compose.runtime.j.t(7), (androidx.compose.runtime.m) obj, function1, this.b, this.f35782c);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(385);
                in.swiggy.android.instamart.discovery.landing.compose.screen.d0.j(this.b, this.f35782c, (androidx.compose.ui.q) this.f35783d, (androidx.compose.runtime.m) obj, iT);
                break;
        }
        return Unit.f87273a;
    }
}
