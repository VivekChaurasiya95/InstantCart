package in.swiggy.dls.im.componentkit.items;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class OfferFlippingView extends FrameLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f83729l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f83730a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f83731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f83732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f83733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k0 f83734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f83735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f83736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l0 f83737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f83738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f83739k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferFlippingView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.f83730a = LazyKt.lazy(new in.swiggy.dls.componentkit.searchbar.hint.c(12, context, this));
        this.f83731c = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
        this.f83732d = 600L;
        this.f83734f = j0.f83853a;
        this.f83739k = true;
    }

    public static void a(OfferFlippingView offerFlippingView, Ref$ObjectRef ref$ObjectRef, long j2) {
        Runnable runnable = offerFlippingView.f83736h;
        Object obj = ref$ObjectRef.f87429a;
        if (obj == null) {
            Intrinsics.l("runnable");
            throw null;
        }
        if (runnable == ((Runnable) obj)) {
            offerFlippingView.f83736h = null;
        }
        if (offerFlippingView.e(j2) && offerFlippingView.e(j2)) {
            int i2 = 1;
            if (!offerFlippingView.f83738j || offerFlippingView.getHeight() == 0) {
                offerFlippingView.c(j2, new h0(offerFlippingView, j2, 1));
                return;
            }
            LinearLayout topView = offerFlippingView.getTopView();
            LinearLayout bottomView = offerFlippingView.getBottomView();
            int height = offerFlippingView.getHeight();
            ValueAnimator valueAnimator = offerFlippingView.f83733e;
            if (valueAnimator != null) {
                offerFlippingView.f83733e = null;
                valueAnimator.cancel();
            }
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -height);
            valueAnimatorOfFloat.setDuration(offerFlippingView.f83732d);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.track.v4.service.h(topView, bottomView, height, i2));
            valueAnimatorOfFloat.addListener(new m0(ref$BooleanRef, offerFlippingView, j2, topView, height, bottomView));
            valueAnimatorOfFloat.start();
            offerFlippingView.f83733e = valueAnimatorOfFloat;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final in.swiggy.dls.im.componentkit.databinding.a getBinding() {
        return (in.swiggy.dls.im.componentkit.databinding.a) this.f83730a.getF87262a();
    }

    private final LinearLayout getBottomView() {
        boolean z = this.f83739k;
        in.swiggy.dls.im.componentkit.databinding.a binding = getBinding();
        return z ? binding.f83607i : binding.f83601c;
    }

    private final LinearLayout getTopView() {
        boolean z = this.f83739k;
        in.swiggy.dls.im.componentkit.databinding.a binding = getBinding();
        return z ? binding.f83601c : binding.f83607i;
    }

    public final void c(long j2, Function0 function0) {
        if (e(j2)) {
            if (this.f83738j && getHeight() > 0) {
                function0.invoke();
                return;
            }
            View.OnLayoutChangeListener onLayoutChangeListener = this.f83737i;
            if (onLayoutChangeListener != null) {
                removeOnLayoutChangeListener(onLayoutChangeListener);
            }
            l0 l0Var = new l0(this, j2, function0);
            this.f83737i = l0Var;
            addOnLayoutChangeListener(l0Var);
        }
    }

    public final void d(boolean z) {
        this.f83735g++;
        Runnable runnable = this.f83736h;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.f83736h = null;
        ValueAnimator valueAnimator = this.f83733e;
        if (valueAnimator != null) {
            this.f83733e = null;
            valueAnimator.cancel();
        }
        l0 l0Var = this.f83737i;
        if (l0Var != null) {
            removeOnLayoutChangeListener(l0Var);
            this.f83737i = null;
        }
        if (z) {
            this.f83738j = false;
        }
    }

    public final boolean e(long j2) {
        return Intrinsics.e(this.f83734f, i0.f83850a) && this.f83735g == j2;
    }

    public final void f(int i2) {
        getTopView().setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        getBottomView().setTranslationY(i2);
        getTopView().setVisibility(0);
        getBottomView().setVisibility(0);
    }

    public final void g(long j2, long j3) {
        Runnable runnable = this.f83736h;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.f83736h = null;
        if (e(j3)) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            com.google.android.exoplayer2.video.s sVar = new com.google.android.exoplayer2.video.s(j3, this, ref$ObjectRef, 6);
            ref$ObjectRef.f87429a = sVar;
            this.f83736h = sVar;
            postDelayed(sVar, j2);
        }
    }

    public final n getFlippingTextData() {
        return this.b;
    }

    public final void h(String str, TextStyleV2 textStyleV2) {
        if (str == null || StringsKt.T(str) || textStyleV2 == null) {
            str = null;
        }
        if (str == null) {
            in.swiggy.dls.im.componentkit.databinding.a binding = getBinding();
            binding.f83604f.setVisibility(8);
            binding.f83605g.setVisibility(8);
            binding.f83603e.setVisibility(8);
            return;
        }
        in.swiggy.dls.im.componentkit.databinding.a binding2 = getBinding();
        DlsTextView dlsTextView = binding2.f83604f;
        dlsTextView.setText(str);
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        dlsTextView.setVisibility(0);
        binding2.f83605g.setVisibility(0);
        binding2.f83603e.setVisibility(binding2.f83602d.getVisibility() == 0 ? 0 : 8);
    }

    public final void i() {
        n nVar = this.b;
        String str = nVar != null ? nVar.f83905e : null;
        if (str == null || StringsKt.T(str)) {
            return;
        }
        k0 k0Var = this.f83734f;
        i0 i0Var = i0.f83850a;
        if (Intrinsics.e(k0Var, i0Var)) {
            return;
        }
        this.f83734f = i0Var;
        long j2 = this.f83735g + 1;
        this.f83735g = j2;
        c(j2, new h0(this, j2, 0));
    }

    public final void j() {
        this.f83734f = j0.f83853a;
        d(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            if (getHeight() > 0) {
                this.f83738j = true;
                f(getHeight());
            }
            i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i3 <= 0) {
            this.f83738j = false;
            return;
        }
        k0 k0Var = this.f83734f;
        i0 i0Var = i0.f83850a;
        if (Intrinsics.e(k0Var, i0Var)) {
            d(false);
        }
        this.f83738j = true;
        f(i3);
        if (Intrinsics.e(this.f83734f, i0Var)) {
            g(this.f83731c, this.f83735g);
        }
    }

    public final void setData(n nVar) {
        if (nVar == null) {
            h(null, null);
            return;
        }
        boolean z = nVar.f83909i;
        String str = nVar.f83905e;
        String str2 = nVar.f83902a;
        this.b = nVar;
        DlsTextView dlsTextView = getBinding().f83602d;
        dlsTextView.setText(str2);
        dlsTextView.setTextColor(nVar.b);
        TextStyleV2 textStyleV2 = nVar.f83904d;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        Integer num = nVar.f83903c;
        if (num != null) {
            dlsTextView.setTextColor(num.intValue());
        }
        dlsTextView.setVisibility(!StringsKt.T(str2) ? 0 : 8);
        getBinding().b.setVisibility((StringsKt.T(str2) || !z) ? 8 : 0);
        DlsTextView dlsTextView2 = getBinding().f83608j;
        dlsTextView2.setText(str);
        dlsTextView2.setTextColor(nVar.f83906f);
        TextStyleV2 textStyleV3 = nVar.f83908h;
        if (textStyleV3 != null) {
            dlsTextView2.setTextStyleV2(textStyleV3);
        }
        Integer num2 = nVar.f83907g;
        if (num2 != null) {
            dlsTextView2.setTextColor(num2.intValue());
        }
        dlsTextView2.setVisibility(!StringsKt.T(str) ? 0 : 8);
        getBinding().f83606h.setVisibility((StringsKt.T(str) || !z) ? 8 : 0);
        h(nVar.f83910j, nVar.f83911k);
        setVisibility((getBinding().f83602d.getVisibility() == 0 || getBinding().f83608j.getVisibility() == 0) ? 0 : 8);
        this.f83739k = true;
        n nVar2 = this.b;
        String str3 = nVar2 != null ? nVar2.f83905e : null;
        i0 i0Var = i0.f83850a;
        if (str3 == null || StringsKt.T(str3)) {
            j();
            this.f83739k = true;
        } else if (!Intrinsics.e(this.f83734f, i0Var)) {
            i();
        }
        if (getHeight() > 0) {
            if (Intrinsics.e(this.f83734f, i0Var)) {
                d(false);
            }
            this.f83738j = true;
            f(getHeight());
            if (Intrinsics.e(this.f83734f, i0Var)) {
                g(this.f83731c, this.f83735g);
            }
        }
    }

    public final void setFlippingTextData(n nVar) {
        this.b = nVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OfferFlippingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OfferFlippingView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OfferFlippingView(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ OfferFlippingView(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
