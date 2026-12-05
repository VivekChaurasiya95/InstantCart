package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class SwitchItemAnimationOverlayView extends LottieAnimationView {
    public static final /* synthetic */ int z = 0;
    public Object o;
    public in.swiggy.android.commons.utils.l p;
    public in.swiggy.android.commons.utils.l q;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c r;
    public boolean s;
    public Function1 t;
    public Function0 u;
    public Function0 v;
    public u0 w;
    public boolean x;
    public final w0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchItemAnimationOverlayView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.y = new w0(this, 0);
        setRepeatCount(0);
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        setVisibility(8);
        setImportantForAccessibility(4);
        setClickable(false);
        setFocusable(false);
    }

    private final u0 getOrCreateAnimationController() {
        u0 u0Var = this.w;
        if (u0Var != null) {
            return u0Var;
        }
        u0 u0Var2 = new u0(this, new in.swiggy.android.widget.faq.compose.a(this, 19));
        this.w = u0Var2;
        return u0Var2;
    }

    public static void t(SwitchItemAnimationOverlayView switchItemAnimationOverlayView) {
        in.swiggy.android.commons.utils.l lVar;
        boolean zHasWindowFocus = switchItemAnimationOverlayView.hasWindowFocus();
        boolean zIsAttachedToWindow = switchItemAnimationOverlayView.isAttachedToWindow();
        if (switchItemAnimationOverlayView.s && zHasWindowFocus && zIsAttachedToWindow && (lVar = switchItemAnimationOverlayView.p) != null) {
            if (in.swiggy.android.imCart.customisation.b.b.get() >= ((x0) lVar.f32015a).b && in.swiggy.android.imCart.customisation.b.f52159a.get() <= 0) {
                x0 x0Var = (x0) lVar.a();
                if (x0Var != null) {
                    in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = x0Var.f74117c;
                    switchItemAnimationOverlayView.q = lVar;
                    switchItemAnimationOverlayView.r = cVar;
                    if (!switchItemAnimationOverlayView.getOrCreateAnimationController().c(x0Var.f74116a, new w0(switchItemAnimationOverlayView, 1), new w0(switchItemAnimationOverlayView, 2), new in.swiggy.android.view.filtergroup.s(x0Var, 27), new in.swiggy.android.widget.cart.crouton.compose.p(22, x0Var, switchItemAnimationOverlayView))) {
                        if (cVar != null) {
                            cVar.a();
                        }
                        switchItemAnimationOverlayView.r = null;
                        switchItemAnimationOverlayView.q = null;
                    }
                }
                in.swiggy.android.commons.utils.l lVar2 = switchItemAnimationOverlayView.p;
                if (lVar2 != null && lVar2.b) {
                    switchItemAnimationOverlayView.p = null;
                }
                switchItemAnimationOverlayView.u();
            }
        }
    }

    public final boolean getHasAnimationController$widget_instamart_item() {
        return this.w != null;
    }

    public final boolean getHasHalfCardDismissListener$widget_instamart_item() {
        return this.x;
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u();
        t(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        r();
        s();
        if (this.x) {
            AtomicInteger atomicInteger = in.swiggy.android.imCart.customisation.b.f52159a;
            w0 w0Var = this.y;
            w0Var.getClass();
            in.swiggy.android.imCart.customisation.b.f52160c.remove(w0Var);
            this.x = false;
        }
        u0 u0Var = this.w;
        if (u0Var != null) {
            u0Var.d();
        }
        this.w = null;
        this.s = false;
        this.o = null;
        this.t = null;
        this.u = null;
        this.v = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            t(this);
        }
    }

    public final void q(Object obj, in.swiggy.android.commons.utils.l lVar, boolean z2, Function1 function1, m mVar, Function0 function0) {
        x0 x0Var;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar;
        boolean z3 = this.o != obj;
        boolean z4 = this.s;
        if (z3) {
            r();
            s();
            u0 u0Var = this.w;
            if (u0Var != null) {
                u0Var.d();
            }
            this.w = null;
            this.o = obj;
        }
        this.t = function1;
        this.u = mVar;
        this.v = function0;
        boolean z5 = z2 && obj != null;
        this.s = z5;
        if (z5) {
            if (this.q != lVar) {
                r();
            }
            if (this.p != lVar) {
                s();
            }
            if (lVar == null || lVar.b) {
                lVar = null;
            }
            this.p = lVar;
            u();
            t(this);
            return;
        }
        r();
        if (lVar != null && (x0Var = (x0) lVar.f32015a) != null && (cVar = x0Var.f74117c) != null) {
            cVar.a();
        }
        if (lVar != null) {
        }
        s();
        if (z4 || z3) {
            u0 u0Var2 = this.w;
            if (u0Var2 != null) {
                u0Var2.d();
            }
            this.w = null;
        }
        u();
    }

    public final void r() {
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = this.r;
        if (cVar != null) {
            cVar.a();
        }
        this.r = null;
        this.q = null;
    }

    public final void s() {
        x0 x0Var;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar;
        in.swiggy.android.commons.utils.l lVar = this.p;
        if (lVar != null && (x0Var = (x0) lVar.f32015a) != null && (cVar = x0Var.f74117c) != null) {
            cVar.a();
        }
        in.swiggy.android.commons.utils.l lVar2 = this.p;
        if (lVar2 != null) {
        }
        this.p = null;
        u();
    }

    public final void u() {
        in.swiggy.android.commons.utils.l lVar;
        boolean z2 = isAttachedToWindow() && this.s && (lVar = this.p) != null && !lVar.b;
        if (z2 == this.x) {
            return;
        }
        w0 w0Var = this.y;
        if (z2) {
            AtomicInteger atomicInteger = in.swiggy.android.imCart.customisation.b.f52159a;
            w0Var.getClass();
            in.swiggy.android.imCart.customisation.b.f52160c.add(w0Var);
        } else {
            AtomicInteger atomicInteger2 = in.swiggy.android.imCart.customisation.b.f52159a;
            w0Var.getClass();
            in.swiggy.android.imCart.customisation.b.f52160c.remove(w0Var);
        }
        this.x = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchItemAnimationOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchItemAnimationOverlayView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SwitchItemAnimationOverlayView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
