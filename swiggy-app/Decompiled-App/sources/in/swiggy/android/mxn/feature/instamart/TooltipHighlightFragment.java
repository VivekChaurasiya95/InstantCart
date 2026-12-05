package in.swiggy.android.mxn.feature.instamart;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.v;
import androidx.camera.view.n;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.video.s;
import com.google.android.gms.dynamite.f;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.instamart_tooltip_kit.f1;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.databinding.u0;
import in.swiggy.android.mxn.l;
import in.swiggy.android.mxn.o;
import in.swiggy.android.widget.instamart.item.component.BaseItemV4Component;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/mxn/feature/instamart/TooltipHighlightFragment;", "Landroidx/fragment/app/DialogFragment;", "Lin/swiggy/android/mvvm/injection/a;", "<init>", "()V", "in/swiggy/android/nux/fragments/b", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class TooltipHighlightFragment extends DialogFragment implements in.swiggy.android.mvvm.injection.a, TraceFieldInterface {
    public static final String C0 = q.a(TooltipHighlightFragment.class).f();
    public boolean A0;
    public k N;
    public javax.inject.a O;
    public final Lazy P;
    public j9 Q;
    public u0 R;
    public ToolTipTargetData S;
    public Function0 T;
    public boolean U;
    public boolean V;
    public f1 W;
    public boolean X;
    public long Y;
    public View Z;
    public s c0;
    public final Lazy p0;

    public TooltipHighlightFragment() {
        d dVar = new d(this, q.a(in.swiggy.android.mxn.instamart.grid.viewModel.c.class), this);
        Lazy lazy = p.f32020a;
        this.P = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) dVar);
        this.p0 = LazyKt.lazy(new a(this, 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        if (r7.b() == true) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Unit u1(TooltipHighlightFragment tooltipHighlightFragment) {
        in.swiggy.dls.im.componentkit.items.tooltip.c tooltipContainer;
        Window window;
        com.facebook.appevents.cloudbridge.c m2Var;
        View viewA;
        LabelViewAttributes labelViewAttributesR3;
        super.onStart();
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
        u.D();
        boolean z = (tooltipHighlightFragment.S == null || tooltipHighlightFragment.B1() || u.e()) ? false : true;
        if (tooltipHighlightFragment.F1() && u.f()) {
            ToolTipTargetData toolTipTargetData = tooltipHighlightFragment.S;
            LogInstrumentation.d("MenuTooltipGate", "fragment skip-on-start: hasUserTouchedScreen=true type=" + (toolTipTargetData != null ? toolTipTargetData.getF57105a() : null));
            tooltipHighlightFragment.dismissAllowingStateLoss();
            z = false;
        }
        int i2 = 3;
        if (z && tooltipHighlightFragment.C1()) {
            ToolTipTargetData toolTipTargetData2 = tooltipHighlightFragment.S;
            if (toolTipTargetData2 != null && (viewA = toolTipTargetData2.a()) != null && (labelViewAttributesR3 = tooltipHighlightFragment.A1().R3()) != null) {
                f1 f1Var = new f1(viewA, new Rect(labelViewAttributesR3.getF57102a(), labelViewAttributesR3.getB(), labelViewAttributesR3.getF57103c() + labelViewAttributesR3.getF57102a(), labelViewAttributesR3.getF57104d() + labelViewAttributesR3.getB()), new a(tooltipHighlightFragment, 3));
                tooltipHighlightFragment.W = f1Var;
            }
            tooltipHighlightFragment.X = true;
            tooltipHighlightFragment.y1();
            return Unit.f87273a;
        }
        if (z) {
            tooltipHighlightFragment.H1(true);
        }
        Dialog dialog = tooltipHighlightFragment.getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setDimAmount(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            window.setGravity(0);
            if (tooltipHighlightFragment.D1()) {
                window.setWindowAnimations(o.TooltipHighlightDialogAnimation);
            }
            if (tooltipHighlightFragment.C1() || tooltipHighlightFragment.A0) {
                ToolTipTargetData toolTipTargetData3 = tooltipHighlightFragment.S;
                ToolTipType f57105a = toolTipTargetData3 != null ? toolTipTargetData3.getF57105a() : null;
                boolean zC1 = tooltipHighlightFragment.C1();
                boolean zD1 = tooltipHighlightFragment.D1();
                ToolTipTargetData toolTipTargetData4 = tooltipHighlightFragment.S;
                boolean z2 = (toolTipTargetData4 != null ? toolTipTargetData4.getF57105a() : null) == ToolTipType.MENU_CART_FTUE;
                boolean z3 = tooltipHighlightFragment.A0;
                StringBuilder sb = new StringBuilder("applyEdgeToEdgeDialogSystemBars: switching type=");
                sb.append(f57105a);
                sb.append(" isSwitch=");
                sb.append(zC1);
                sb.append(" isFilter=");
                com.airbnb.lottie.compose.a.A(sb, zD1, " isCartFtue=", z2, " origin=");
                sb.append(z3);
                LogInstrumentation.d("MenuTooltipGate", sb.toString());
                if (tooltipHighlightFragment.C1() || tooltipHighlightFragment.A0) {
                    com.facebook.appevents.c.b0(window, false);
                    window.addFlags(Integer.MIN_VALUE);
                    window.setStatusBarColor(0);
                    window.setNavigationBarColor(0);
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 28) {
                        window.setNavigationBarDividerColor(0);
                    }
                    if (i3 >= 29) {
                        window.setStatusBarContrastEnforced(false);
                        window.setNavigationBarContrastEnforced(false);
                    }
                    v vVar = new v(window.getDecorView());
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 35) {
                        m2Var = new o2(window, vVar);
                    } else if (i4 >= 30) {
                        m2Var = new n2(window, vVar);
                    } else {
                        m2Var = i4 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
                    }
                    m2Var.Z(false);
                    m2Var.Y(false);
                }
            }
        }
        if (tooltipHighlightFragment.C1() && tooltipHighlightFragment.C1() && tooltipHighlightFragment.R != null && (tooltipContainer = tooltipHighlightFragment.z1().w.getTooltipContainer()) != null) {
            tooltipContainer.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        Dialog dialog2 = tooltipHighlightFragment.getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new in.swiggy.android.commonsui.ui.fragment.d(tooltipHighlightFragment, i2));
        }
        tooltipHighlightFragment.A1().b.observe(tooltipHighlightFragment.getViewLifecycleOwner(), new m(new b(tooltipHighlightFragment, 2)));
        return Unit.f87273a;
    }

    public static Unit v1(TooltipHighlightFragment tooltipHighlightFragment) {
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
        u.x();
        super.dismissAllowingStateLoss();
        return Unit.f87273a;
    }

    public final in.swiggy.android.mxn.instamart.grid.viewModel.c A1() {
        return (in.swiggy.android.mxn.instamart.grid.viewModel.c) this.P.getF87262a();
    }

    public final boolean B1() {
        Function0 f57108e;
        LabelViewAttributes labelViewAttributes;
        ToolTipTargetData toolTipTargetData = this.S;
        if (toolTipTargetData == null || (f57108e = toolTipTargetData.getF57108e()) == null || (labelViewAttributes = (LabelViewAttributes) f57108e.invoke()) == null) {
            return true;
        }
        return labelViewAttributes.equals(new LabelViewAttributes());
    }

    public final boolean C1() {
        ToolTipTargetData toolTipTargetData = this.S;
        return (toolTipTargetData != null ? toolTipTargetData.getF57105a() : null) == ToolTipType.SWITCH;
    }

    public final boolean D1() {
        ToolTipTargetData toolTipTargetData = this.S;
        if ((toolTipTargetData != null ? toolTipTargetData.getF57105a() : null) == ToolTipType.MENU_DYNAMIC_FILTER) {
            return true;
        }
        ToolTipTargetData toolTipTargetData2 = this.S;
        return (toolTipTargetData2 != null ? toolTipTargetData2.getF57105a() : null) == ToolTipType.SRP_FILTER;
    }

    public final AnimatorSet E1(boolean z) {
        in.swiggy.dls.im.componentkit.items.tooltip.c tooltipContainer = z1().w.getTooltipContainer();
        if (tooltipContainer == null) {
            return null;
        }
        boolean zB = tooltipContainer.b();
        Lazy lazy = this.p0;
        float fFloatValue = zB ? ((Number) lazy.getF87262a()).floatValue() : ((Number) lazy.getF87262a()).floatValue() * (-1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(500L);
        animatorSet.setDuration(500L);
        animatorSet.addListener(new in.swiggy.android.clusterwidget.b(12, this, tooltipContainer));
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(tooltipContainer, (Property<in.swiggy.dls.im.componentkit.items.tooltip.c, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        Property property2 = View.TRANSLATION_Y;
        animatorSet.playTogether(objectAnimatorOfFloat, ObjectAnimator.ofFloat(tooltipContainer, (Property<in.swiggy.dls.im.componentkit.items.tooltip.c, Float>) property2, tooltipContainer.getY(), tooltipContainer.getY() + fFloatValue));
        animatorSet.addListener(new in.swiggy.android.apputils.bindingadapters.a(this, z));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        animatorSet2.addListener(new c(this, 1));
        animatorSet2.playTogether(ObjectAnimator.ofFloat(tooltipContainer, (Property<in.swiggy.dls.im.componentkit.items.tooltip.c, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), ObjectAnimator.ofFloat(tooltipContainer, (Property<in.swiggy.dls.im.componentkit.items.tooltip.c, Float>) property2, tooltipContainer.getY(), (fFloatValue * (-1.0f)) + tooltipContainer.getY()));
        animatorSet2.addListener(new n(tooltipContainer, 20));
        return z ? animatorSet : animatorSet2;
    }

    public final boolean F1() {
        ToolTipTargetData toolTipTargetData = this.S;
        if ((toolTipTargetData != null ? toolTipTargetData.getF57105a() : null) == ToolTipType.DE_CX_CHAT_FTUE) {
            return false;
        }
        ToolTipTargetData toolTipTargetData2 = this.S;
        if ((toolTipTargetData2 != null ? toolTipTargetData2.getF57105a() : null) == ToolTipType.TOING_PRICE_COMPARISON_DISH_FIRST) {
            return false;
        }
        ToolTipTargetData toolTipTargetData3 = this.S;
        if ((toolTipTargetData3 != null ? toolTipTargetData3.getF57105a() : null) == ToolTipType.MENU_CART_FTUE) {
            return false;
        }
        ToolTipTargetData toolTipTargetData4 = this.S;
        return (toolTipTargetData4 != null ? toolTipTargetData4.getF57105a() : null) != ToolTipType.ORDER_INFO_FTUE;
    }

    public final void H1(boolean z) {
        ToolTipTargetData toolTipTargetData = this.S;
        if (toolTipTargetData != null && toolTipTargetData.getF57105a() == ToolTipType.SWITCH) {
            View viewA = toolTipTargetData.a();
            BaseItemV4Component baseItemV4Component = viewA instanceof BaseItemV4Component ? (BaseItemV4Component) viewA : null;
            if (baseItemV4Component != null) {
                baseItemV4Component.u(toolTipTargetData.getF57105a(), z);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getX1() {
        return this.Q;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        if (getDialog() != null) {
            if (this.U) {
                this.V = true;
                return;
            }
            int i2 = 0;
            AnimatorSet animatorSetE1 = E1(false);
            if (animatorSetE1 != null) {
                animatorSetE1.start();
                animatorSetE1.addListener(new c(this, i2));
            } else if (getDialog() != null) {
                super.dismissAllowingStateLoss();
            }
        }
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.Q = j9Var;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        j9 j9Var = this.Q;
        if (j9Var == null || !j9Var.a(this)) {
            f.t0(this);
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("TooltipHighlightFragment");
        try {
            TraceMachine.enterMethod(null, "TooltipHighlightFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "TooltipHighlightFragment#onCreate", null);
        }
        if (C1() || this.A0) {
            setStyle(1, o.SwitchTooltipHighlightDialog);
        }
        super.onCreate(bundle);
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (C1() && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setWindowAnimations(o.TooltipHighlightDialogAnimation);
        }
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        in.swiggy.dls.im.componentkit.items.tooltip.c tooltipContainer;
        boolean z;
        ToolTipTargetData toolTipTargetData;
        ToolTipType f57105a;
        try {
            TraceMachine.enterMethod(null, "TooltipHighlightFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "TooltipHighlightFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        x1();
        int i2 = 0;
        this.X = false;
        int i3 = 1;
        if (F1()) {
            if (this.S == null || B1()) {
                if (this.S == null) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zB1 = B1();
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                boolean zE = u.e();
                toolTipTargetData = this.S;
                if (toolTipTargetData != null) {
                    f57105a = toolTipTargetData.getF57105a();
                } else {
                    f57105a = null;
                }
                StringBuilder sbQ = x0.q("fragment dismiss-on-create: dataNull=", " invalidAttrs=", " hasUserScrolled=", z, zB1);
                sbQ.append(zE);
                sbQ.append(" type=");
                sbQ.append(f57105a);
                LogInstrumentation.d("MenuTooltipGate", sbQ.toString());
                u.x();
                super.dismissAllowingStateLoss();
            } else {
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = u.f54442a;
                if (u.e()) {
                    if (this.S == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zB2 = B1();
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = u.f54442a;
                    boolean zE2 = u.e();
                    toolTipTargetData = this.S;
                    if (toolTipTargetData != null) {
                        f57105a = toolTipTargetData.getF57105a();
                    } else {
                        f57105a = null;
                    }
                    StringBuilder sbQ2 = x0.q("fragment dismiss-on-create: dataNull=", " invalidAttrs=", " hasUserScrolled=", z, zB2);
                    sbQ2.append(zE2);
                    sbQ2.append(" type=");
                    sbQ2.append(f57105a);
                    LogInstrumentation.d("MenuTooltipGate", sbQ2.toString());
                    u.x();
                    super.dismissAllowingStateLoss();
                }
            }
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue4 = u.f54442a;
            u.w(new a(this, 1));
        }
        A1().S3().observe(this, new in.swiggy.android.mvvm.lifecycle.c(1, new b(this, i2)));
        A1().T3().observe(this, new in.swiggy.android.mvvm.lifecycle.c(1, new b(this, i3)));
        in.swiggy.android.mxn.instamart.grid.viewModel.c cVarA1 = A1();
        cVarA1.f57508a = getArguments();
        cVarA1.X3(this.S);
        cVarA1.init();
        z zVarD = h.d(layoutInflater, l.im_ck_tooltip_label_with_img_indicators, null, false, null);
        u0 u0Var = (u0) zVarD;
        u0Var.Z(A1());
        zVarD.getClass();
        this.R = u0Var;
        if (C1()) {
            z1().j();
            if (C1() && this.R != null && (tooltipContainer = z1().w.getTooltipContainer()) != null) {
                tooltipContainer.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
        View view = z1().f10142e;
        view.getClass();
        TraceMachine.exitMethod();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        x1();
        H1(false);
        super.onDestroyView();
        Function0 function0 = this.T;
        if (function0 != null) {
            function0.invoke();
        }
        this.T = null;
        ToolTipTargetData toolTipTargetData = this.S;
        if ((toolTipTargetData != null ? toolTipTargetData.getF57105a() : null) == ToolTipType.TOING_PRICE_COMPARISON_DISH_FIRST) {
            in.swiggy.android.mxn.toing.a.f();
        }
        if (F1()) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            u.E();
            u.x();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.X) {
            return;
        }
        z1().w.post(new in.swiggy.android.imOverlay.ui.b(this, 13));
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new TooltipHighlightFragment$startAutoDismiss$1(this, null), 2);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new a(this, 2));
    }

    public final void x1() {
        View view;
        this.Y++;
        s sVar = this.c0;
        if (sVar != null && (view = this.Z) != null) {
            view.removeCallbacks(sVar);
        }
        this.c0 = null;
        this.Z = null;
        f1 f1Var = this.W;
        if (f1Var != null) {
            f1Var.c();
        }
        this.W = null;
    }

    public final void y1() {
        x1();
        if (isAdded()) {
            super.dismissAllowingStateLoss();
        }
    }

    public final u0 z1() {
        u0 u0Var = this.R;
        if (u0Var != null) {
            return u0Var;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }
}
