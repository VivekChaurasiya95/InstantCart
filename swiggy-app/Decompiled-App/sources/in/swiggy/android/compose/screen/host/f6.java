package in.swiggy.android.compose.screen.host;

import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f6 implements kotlinx.coroutines.flow.h, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34900a;
    public final /* synthetic */ x7 b;

    public /* synthetic */ f6(x7 x7Var, int i2) {
        this.f34900a = i2;
        this.b = x7Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        View view;
        int i2 = this.f34900a;
        x7 x7Var = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean z = x7Var.p;
                kotlinx.coroutines.d0 d0Var = x7Var.f35871g;
                if (z != zBooleanValue) {
                    x7Var.p = zBooleanValue;
                    if (zBooleanValue) {
                        kotlinx.coroutines.n.j(d0Var.getCoroutineContext());
                        x7Var.b();
                    } else if (!x7Var.o) {
                        kotlinx.coroutines.n.w(d0Var, null, null, new MealTooltipCoordinator$scheduleIdleShow$1(x7Var, null), 3);
                    }
                }
                Unit unit = Unit.f87273a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit;
            default:
                in.swiggy.android.widget.meals.compose.kit.c cVar = (in.swiggy.android.widget.meals.compose.kit.c) obj;
                x7Var.getClass();
                cVar.getClass();
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                if (in.swiggy.android.instamart_tooltip_kit.u.b(CKToolTipType.FINAL_PRICE) && (view = x7Var.f35874j) != null) {
                    u7 u7Var = new u7(cVar.f74885a, cVar.b, cVar.f74886c);
                    x7Var.f35875k = u7Var;
                    x7Var.f35872h.b(x7Var.a(view, u7Var), x7Var.s, new in.swiggy.android.accounts.components.ui.header.f(24));
                }
                Unit unit2 = Unit.f87273a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit2;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f34900a) {
            case 0:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        switch (this.f34900a) {
            case 0:
                return new AdaptedFunctionReference(2, this.b, x7.class, "onAipOverlayFullScreenChanged", "onAipOverlayFullScreenChanged(Z)V", 4);
            default:
                return new AdaptedFunctionReference(2, this.b, x7.class, "onAnchorAvailable", "onAnchorAvailable(Lin/swiggy/android/widget/meals/compose/kit/MealTooltipAnchorHostEvent;)V", 4);
        }
    }

    public final int hashCode() {
        switch (this.f34900a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
