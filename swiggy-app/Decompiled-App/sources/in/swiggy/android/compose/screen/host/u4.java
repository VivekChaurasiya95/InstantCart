package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35686a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f35687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35689e;

    public /* synthetic */ u4(Object obj, float f2, float f3, Object obj2, int i2, int i3) {
        this.f35686a = i3;
        this.f35688d = obj;
        this.b = f2;
        this.f35687c = f3;
        this.f35689e = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35686a;
        Object obj3 = this.f35689e;
        Object obj4 = this.f35688d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(3073);
                kc.b((androidx.compose.ui.graphics.m0) obj4, this.b, this.f35687c, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                s0.l((xe) obj4, this.b, this.f35687c, (Function1) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }
}
