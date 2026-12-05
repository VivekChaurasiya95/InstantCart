package in.swiggy.android.widget.instamart.item.component;

import android.animation.AnimatorInflater;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.a;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00028\u00008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/BaseItemV4Component;", "Landroidx/viewbinding/a;", "VB", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "Lin/swiggy/android/commons/utils/l;", "Lin/swiggy/android/widget/instamart/item/component/x0;", LoggingConstants.THREE_DS_EVENT, "", "setSwitchItemAnimationEvent", "(Lin/swiggy/android/commons/utils/l;)V", "model", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "", "Lin/swiggy/dls/im/componentkit/items/tooltip/e;", "b", "Ljava/util/List;", "getToolTipTargets", "()Ljava/util/List;", "toolTipTargets", "u", "Lkotlin/Lazy;", "getBinding", "()Landroidx/viewbinding/a;", CLConstants.CRED_TYPE_BINDING, "", "getHasSwitchHalfCardDismissListener$widget_instamart_item", "()Z", "hasSwitchHalfCardDismissListener", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseItemV4Component<VB extends androidx.viewbinding.a> extends ConstraintLayout {
    public static final /* synthetic */ int v = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73751a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f73752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.a1 f73753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.component.shoppingList.a f73754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f73755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f73756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f73757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f73758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f73759j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f73760k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f73761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f73762m;
    public boolean n;
    public boolean o;
    public in.swiggy.android.commons.utils.l p;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c q;
    public in.swiggy.android.commons.utils.l r;
    public final c s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseItemV4Component(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = new ArrayList();
        this.f73756g = -1;
        this.f73757h = -1;
        this.s = new c(this, 1);
        this.binding = LazyKt.lazy(new c(this, 2));
        getBinding();
    }

    public static void w(BaseItemV4Component baseItemV4Component) {
        BaseItemV4Component baseItemV4Component2 = baseItemV4Component;
        boolean zHasWindowFocus = baseItemV4Component2.hasWindowFocus();
        in.swiggy.android.commons.utils.l lVar = baseItemV4Component2.p;
        if (lVar == null) {
            return;
        }
        if (!baseItemV4Component2.s()) {
            baseItemV4Component2.o();
            baseItemV4Component2.p();
            return;
        }
        if (!baseItemV4Component2.f73762m && in.swiggy.android.imCart.customisation.b.b.get() >= ((x0) lVar.f32015a).b && zHasWindowFocus && in.swiggy.android.imCart.customisation.b.f52159a.get() <= 0) {
            x0 x0Var = (x0) lVar.a();
            if (x0Var != null) {
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = x0Var.f74117c;
                baseItemV4Component2.r = lVar;
                baseItemV4Component2.q = cVar;
                String str = x0Var.f74116a;
                BaseItemV4Component$playPendingSwitchItemAnimationIfReady$1$didStart$1 baseItemV4Component$playPendingSwitchItemAnimationIfReady$1$didStart$1 = new BaseItemV4Component$playPendingSwitchItemAnimationIfReady$1$didStart$1(0, baseItemV4Component2, BaseItemV4Component.class, "onSwitchAtcAnimationStarted", "onSwitchAtcAnimationStarted()V", 0);
                baseItemV4Component2 = baseItemV4Component;
                if (!baseItemV4Component.x(str, baseItemV4Component$playPendingSwitchItemAnimationIfReady$1$didStart$1, new BaseItemV4Component$playPendingSwitchItemAnimationIfReady$1$didStart$2(0, baseItemV4Component, BaseItemV4Component.class, "onSwitchAtcAnimationFinished", "onSwitchAtcAnimationFinished()V", 0), cVar != null ? new BaseItemV4Component$playPendingSwitchItemAnimationIfReady$1$didStart$3$1(0, cVar, in.swiggy.android.widget.instamart.item.kit.interfaces.c.class, "completeNormally", "completeNormally()V", 0) : new in.swiggy.android.widget.dish.compose.kit.q(22), cVar != null ? new in.swiggy.android.widget.cart.crouton.compose.p(19, cVar, baseItemV4Component) : new in.swiggy.android.widget.dish.compose.kit.q(23))) {
                    if (cVar != null) {
                        cVar.a();
                    }
                    baseItemV4Component2.q = null;
                    baseItemV4Component2.r = null;
                }
            }
            in.swiggy.android.commons.utils.l lVar2 = baseItemV4Component2.p;
            if (lVar2 != null && lVar2.b) {
                baseItemV4Component2.p = null;
            }
            baseItemV4Component2.C();
        }
    }

    public static void y(BaseItemV4Component baseItemV4Component) {
        Function1 function1;
        in.swiggy.dls.im.componentkit.items.n0 n0VarM315getDataModel = baseItemV4Component.m315getDataModel();
        ArrayList arrayList = baseItemV4Component.b;
        boolean z = n0VarM315getDataModel != null && n0VarM315getDataModel.m0;
        c cVar = new c(baseItemV4Component, 0);
        arrayList.getClass();
        kotlin.collections.f0.y(arrayList, new in.swiggy.android.widget.grid.dish.first.compose.b0(16), true);
        if (z) {
            arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.SWITCH, cVar));
        }
        if (n0VarM315getDataModel == null || (function1 = n0VarM315getDataModel.u) == null) {
            return;
        }
        function1.invoke(arrayList);
    }

    public final void A(boolean z) {
        ValueAnimator valueAnimator = this.f73758i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f73758i = null;
        this.f73762m = false;
        if (this.o) {
            this.o = false;
            if (z) {
                B();
            } else {
                q();
            }
        }
        if (this.n) {
            m(this.f73753d);
        } else {
            this.f73760k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            E(this.f73753d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        l(this.f73753d);
    }

    public void B() {
    }

    public final void C() {
        in.swiggy.android.commons.utils.l lVar;
        boolean z = isAttachedToWindow() && s() && (lVar = this.p) != null && !lVar.b;
        if (z == this.t) {
            return;
        }
        c cVar = this.s;
        if (z) {
            AtomicInteger atomicInteger = in.swiggy.android.imCart.customisation.b.f52159a;
            cVar.getClass();
            in.swiggy.android.imCart.customisation.b.f52160c.add(cVar);
        } else {
            AtomicInteger atomicInteger2 = in.swiggy.android.imCart.customisation.b.f52159a;
            cVar.getClass();
            in.swiggy.android.imCart.customisation.b.f52160c.remove(cVar);
        }
        this.t = z;
    }

    public final void D(in.swiggy.dls.im.componentkit.items.a1 a1Var) {
        if (Intrinsics.e(this.f73753d, a1Var)) {
            return;
        }
        this.f73753d = a1Var;
        if ((a1Var != null ? a1Var.f83760a : null) == null) {
            in.swiggy.android.widget.instamart.item.component.shoppingList.a aVar = this.f73754e;
            if (aVar != null) {
                aVar.f74067j = null;
                aVar.f74063f.reset();
                aVar.f74062e.setShader(null);
                ((Rect) aVar.f74066i).setEmpty();
                aVar.f74064g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                aVar.f74065h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                aVar.invalidateSelf();
            }
            this.f73755f = null;
            this.f73756g = -1;
            this.f73757h = -1;
        }
        invalidate();
    }

    public void E(in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
    }

    public void F(in.swiggy.dls.im.componentkit.items.a1 a1Var, float f2) {
    }

    public abstract void G(in.swiggy.dls.im.componentkit.items.n0 n0Var, boolean z);

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        canvas.getClass();
        super.dispatchDraw(canvas);
        in.swiggy.dls.im.componentkit.items.a1 a1Var = this.f73753d;
        if (a1Var == null || (num = a1Var.f83760a) == null) {
            return;
        }
        int iIntValue = num.intValue();
        in.swiggy.android.widget.instamart.item.component.shoppingList.a aVar = this.f73754e;
        if (aVar == null) {
            aVar = new in.swiggy.android.widget.instamart.item.component.shoppingList.a(getResources().getDimension(in.swiggy.android.widget_instamart_item.c.im_ck_switch_oic_border_arm_length), getResources().getDimension(in.swiggy.android.widget_instamart_item.c.im_ck_switch_oic_border_corner_radius), getResources().getDimension(in.swiggy.android.widget_instamart_item.c.im_ck_switch_oic_border_stroke_width));
            this.f73754e = aVar;
        }
        Integer num2 = this.f73755f;
        if (num2 == null || num2.intValue() != iIntValue) {
            aVar.e(iIntValue);
            this.f73755f = num;
        }
        if (this.f73756g != getWidth() || this.f73757h != getHeight()) {
            aVar.setBounds(0, 0, getWidth(), getHeight());
            this.f73756g = getWidth();
            this.f73757h = getHeight();
        }
        aVar.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!this.f73752c && motionEvent.getAction() == 0) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73751a;
            if ((n0Var != null ? n0Var.s : null) != null) {
                this.f73752c = true;
                try {
                    setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("BaseItemV4Component", e2);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @NotNull
    public final VB getBinding() {
        return (VB) this.binding.getF87262a();
    }

    @NotNull
    public final View getEntryView() {
        View root = getBinding().getRoot();
        root.getClass();
        return root;
    }

    /* JADX INFO: renamed from: getHasSwitchHalfCardDismissListener$widget_instamart_item, reason: from getter */
    public final boolean getT() {
        return this.t;
    }

    @NotNull
    public final List<in.swiggy.dls.im.componentkit.items.tooltip.e> getToolTipTargets() {
        return this.b;
    }

    public final void l(in.swiggy.dls.im.componentkit.items.a1 a1Var) {
        float f2 = this.f73762m ? 1.0f : 0.0f;
        if (this.f73761l == f2) {
            return;
        }
        ValueAnimator valueAnimator = this.f73759j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f73761l, f2);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(f2 > this.f73761l ? new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f) : new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new b(this, a1Var, 1));
        valueAnimatorOfFloat.start();
        this.f73759j = valueAnimatorOfFloat;
    }

    public final void m(in.swiggy.dls.im.componentkit.items.a1 a1Var) {
        float f2 = (this.f73762m || this.n) ? 1.0f : 0.0f;
        if (this.f73760k == f2) {
            return;
        }
        ValueAnimator valueAnimator = this.f73758i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f73760k, f2);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(f2 > this.f73760k ? new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f) : new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new b(this, a1Var, 0));
        valueAnimatorOfFloat.start();
        this.f73758i = valueAnimatorOfFloat;
    }

    public final void n(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        n0Var.getClass();
        in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73751a;
        boolean z = (n0Var2 == null || in.swiggy.android.widget.list.expandable.cta.di.a.G(n0Var2, n0Var)) ? false : true;
        if (!n0Var.m0 || z) {
            o();
            p();
            if (n0Var2 != null && n0Var2.m0) {
                z();
            }
        }
        this.f73751a = n0Var;
        C();
    }

    public final void o() {
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = this.q;
        if (cVar != null) {
            cVar.a();
        }
        this.q = null;
        this.r = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C();
        w(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        o();
        p();
        z();
        A(false);
        this.n = false;
        ValueAnimator valueAnimator = this.f73758i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f73758i = null;
        ValueAnimator valueAnimator2 = this.f73759j;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f73759j = null;
        this.f73760k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f73761l = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        E(this.f73753d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        F(this.f73753d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (this.t) {
            AtomicInteger atomicInteger = in.swiggy.android.imCart.customisation.b.f52159a;
            c cVar = this.s;
            cVar.getClass();
            in.swiggy.android.imCart.customisation.b.f52160c.remove(cVar);
            this.t = false;
        }
        super.onDetachedFromWindow();
        this.f73752c = false;
        setStateListAnimator(null);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            w(this);
        }
    }

    public final void p() {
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
        C();
    }

    public void q() {
    }

    public abstract androidx.viewbinding.a r();

    public final boolean s() {
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73751a;
        return n0Var != null && n0Var.m0;
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        if (model != m315getDataModel()) {
            n(model);
            G(model, false);
        }
        setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(18, model, this));
    }

    public final void setSwitchItemAnimationEvent(in.swiggy.android.commons.utils.l event) {
        if (event != null && !s()) {
            o();
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = ((x0) event.f32015a).f74117c;
            if (cVar != null) {
                cVar.a();
            }
            event.a();
            p();
            return;
        }
        if (this.r != event) {
            o();
        }
        if (this.p != event) {
            o();
            p();
        }
        this.p = event;
        C();
        w(this);
    }

    public void t(androidx.viewbinding.a aVar) {
        aVar.getClass();
    }

    public final void u(ToolTipType toolTipType, boolean z) {
        toolTipType.getClass();
        if (toolTipType != ToolTipType.SWITCH) {
            return;
        }
        if (!z) {
            if (this.f73762m || this.o) {
                A(true);
                w(this);
                return;
            }
            return;
        }
        if (s() && !this.f73762m) {
            this.f73762m = true;
            this.o = true;
            v();
            m(this.f73753d);
            l(this.f73753d);
        }
    }

    public void v() {
    }

    public boolean x(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        str.getClass();
        return false;
    }

    public void z() {
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m315getDataModel() {
        return this.f73751a;
    }
}
