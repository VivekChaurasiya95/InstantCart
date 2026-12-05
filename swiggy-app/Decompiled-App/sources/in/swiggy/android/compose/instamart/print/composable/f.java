package in.swiggy.android.compose.instamart.print.composable;

import androidx.compose.foundation.l2;
import androidx.compose.runtime.y2;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.compose.instamart.print.viewmodel.b0;
import in.swiggy.android.compose.instamart.print.viewmodel.c0;
import in.swiggy.android.compose.instamart.print.viewmodel.d0;
import in.swiggy.android.compose.instamart.print.viewmodel.e0;
import in.swiggy.android.compose.instamart.print.viewmodel.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33562a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33563c;

    public /* synthetic */ f(int i2, Object obj, Object obj2) {
        this.f33562a = i2;
        this.b = obj;
        this.f33563c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f33562a;
        Object obj = this.f33563c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Function1) obj2).invoke(((in.swiggy.android.compose.instamart.print.viewmodel.g) obj).f33681a);
                return Unit.f87273a;
            case 1:
                ((in.swiggy.android.compose.instamart.print.viewmodel.k) obj2).a4(!((b0) obj).f33665d);
                return Unit.f87273a;
            case 2:
                ((Function1) obj2).invoke(Boolean.valueOf(!((in.swiggy.android.compose.instamart.print.viewmodel.e) ((in.swiggy.android.compose.instamart.print.viewmodel.f) obj)).f33675a));
                return Unit.f87273a;
            case 3:
                e0 e0Var = (e0) ((y2) obj).getValue();
                boolean zA = ((l2) obj2).f3534g.a();
                if (e0Var instanceof c0) {
                    return "error";
                }
                if (Intrinsics.e(e0Var, d0.f33674a)) {
                    return "shimmer";
                }
                if (e0Var instanceof b0) {
                    return zA ? "scrolling" : FirebaseAnalytics.Param.CONTENT;
                }
                androidx.work.impl.model.p.j();
                return null;
            default:
                ((Function1) obj2).invoke((f0) obj);
                return Unit.f87273a;
        }
    }
}
