package in.swiggy.android.track.v4.viewmodels.widgetvm;

import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67823a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ z(d0 d0Var, int i2) {
        this.f67823a = i2;
        this.b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f67823a;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, "swiggy://track-internal/delivery-rating?businessLine=INSTAMART&rate=" + iIntValue, null, 4);
                return Unit.f87273a;
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                kotlinx.coroutines.flow.c0 c0Var = d0Var.p;
                if (c0Var != null) {
                    ((q0) c0Var).l(null, num);
                    return Unit.f87273a;
                }
                Intrinsics.l("cardHeightState");
                throw null;
            default:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                Function1 function1 = d0Var.I;
                if (function1 != null) {
                    function1.invoke(weakReference);
                }
                return Unit.f87273a;
        }
    }
}
