package in.swiggy.android.dls.filterchip.inline;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\b\u0001\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010*\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001e¨\u0006+"}, d2 = {"Lin/swiggy/android/dls/filterchip/inline/MoreFilterChip;", "Lin/swiggy/android/dls/filterchip/inline/CompactInlineChip;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/filterchip/inline/p;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/filterchip/inline/p;)V", "Landroid/widget/EditText;", "editTextView", "setupEditTextForExpand", "(Landroid/widget/EditText;)V", "", "resId", "setCrossIconDrawable", "(I)V", "Landroid/content/res/ColorStateList;", "tint", "setCrossIconTint", "(Landroid/content/res/ColorStateList;)V", "Landroid/view/View$OnClickListener;", "listener", "setCrossIconClickListener", "(Landroid/view/View$OnClickListener;)V", "getLabelMeasuredWidth", "()I", "", "u", "Z", "getShouldCollapse", "()Z", "setShouldCollapse", "(Z)V", "shouldCollapse", "z", "Lkotlin/Lazy;", "getLeftEdgePadding", "leftEdgePadding", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"RestrictedApi", "ClickableViewAccessibility"})
public final class MoreFilterChip extends CompactInlineChip {
    public static final /* synthetic */ int B = 0;
    public final int A;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public EditText f45093m;
    public final int n;
    public boolean o;
    public boolean p;
    public com.wibmo.threeds2.sdk.ui.l q;
    public int r;
    public int s;
    public u1 t;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean shouldCollapse;
    public ValueAnimator v;
    public RecyclerView w;
    public int x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Lazy leftEdgePadding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreFilterChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.n = View.generateViewId();
        this.s = Integer.MAX_VALUE;
        this.shouldCollapse = true;
        int i2 = 0;
        this.leftEdgePadding = LazyKt.lazy(new s(this, i2));
        this.A = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_12dp);
        setOnClickListener(new t(this, i2));
    }

    private final int getLabelMeasuredWidth() {
        return getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.getMeasuredWidth();
    }

    private final int getLeftEdgePadding() {
        return ((Number) this.leftEdgePadding.getF87262a()).intValue();
    }

    private final void setCrossIconClickListener(View.OnClickListener listener) {
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setOnClickListener(listener);
    }

    private final void setCrossIconDrawable(int resId) {
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setImageResource(resId);
    }

    private final void setCrossIconTint(ColorStateList tint) {
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setImageTintList(tint);
    }

    private final void setupEditTextForExpand(EditText editTextView) {
        editTextView.setFocusable(true);
        editTextView.setFocusableInTouchMode(true);
        p pVarM290getDataModel = m290getDataModel();
        if ((pVarM290getDataModel != null ? pVarM290getDataModel.f45137d : null) == UIType.SWIGGY_AI && Build.VERSION.SDK_INT >= 29) {
            int color = Color.parseColor("#5A76E1");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(color);
            gradientDrawable.setSize(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_1dp), -1);
            editTextView.setTextCursorDrawable(gradientDrawable);
        }
        editTextView.requestFocus();
    }

    public static Unit t(MoreFilterChip moreFilterChip, p pVar, in.swiggy.android.nux.loginlimit.h hVar) {
        moreFilterChip.setMinWidth(moreFilterChip.r);
        moreFilterChip.setMaxWidth(moreFilterChip.s);
        ViewGroup.LayoutParams layoutParams = moreFilterChip.getLayoutParams();
        layoutParams.width = -2;
        moreFilterChip.setLayoutParams(layoutParams);
        moreFilterChip.requestLayout();
        EditText editText = moreFilterChip.f45093m;
        if (editText != null) {
            com.wibmo.threeds2.sdk.ui.l lVar = moreFilterChip.q;
            if (lVar != null) {
                editText.removeTextChangedListener(lVar);
            }
            editText.setOnEditorActionListener(null);
            editText.setOnFocusChangeListener(null);
            moreFilterChip.removeView(editText);
        }
        moreFilterChip.f45093m = null;
        moreFilterChip.q = null;
        super.setDataModel(pVar);
        boolean withAnimation = moreFilterChip.getWithAnimation();
        moreFilterChip.setWithAnimation(false);
        moreFilterChip.setChecked(true);
        moreFilterChip.setWithAnimation(withAnimation);
        moreFilterChip.A();
        c cVar = (c) hVar;
        cVar.f45103h.invoke(pVar);
        cVar.f45105j.invoke();
        return Unit.f87273a;
    }

    public final void A() {
        if (this.y) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null) {
                return;
            }
            marginLayoutParams.setMarginEnd(this.x);
            setLayoutParams(marginLayoutParams);
            this.y = false;
        }
    }

    public final boolean getShouldCollapse() {
        return this.shouldCollapse;
    }

    @Override // in.swiggy.android.dls.filterchip.inline.CompactInlineChip
    public final void m() {
        super.m();
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        u1 u1Var = this.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u1 u1Var = this.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t = null;
    }

    @Override // in.swiggy.android.dls.filterchip.inline.CompactInlineChip
    public void setDataModel(@NotNull p model) {
        model.getClass();
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.v = null;
        u1 u1Var = this.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t = null;
        this.shouldCollapse = true;
        this.o = false;
        this.p = false;
        setMinWidth(0);
        setMaxWidth(Integer.MAX_VALUE);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
        } else {
            layoutParams = null;
        }
        setLayoutParams(layoutParams);
        EditText editText = this.f45093m;
        if (editText != null) {
            com.wibmo.threeds2.sdk.ui.l lVar = this.q;
            if (lVar != null) {
                editText.removeTextChangedListener(lVar);
            }
            editText.setOnEditorActionListener(null);
            editText.setOnFocusChangeListener(null);
            removeView(editText);
        }
        this.f45093m = null;
        this.q = null;
        z();
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.setVisibility(0);
        f backgroundDrawable = getBackgroundDrawable();
        Context context = getContext();
        context.getClass();
        backgroundDrawable.b(kotlin.jvm.internal.m.S(context, this.f45088g ? in.swiggy.android.dls.f.colorBorderSelected : in.swiggy.android.dls.f.colorBorderTertiary));
        A();
        super.setDataModel(model);
    }

    public final void setShouldCollapse(boolean z) {
        this.shouldCollapse = z;
    }

    public final void u(final int i2, final int i3, final int i4, final boolean z, final Pair pair, Function0 function0) {
        long jC = kotlin.math.c.c(280.0d);
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        final RecyclerView recyclerViewY = y();
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(jC);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(z, i2, i3, i4, ref$IntRef, recyclerViewY, this, valueAnimatorOfFloat, pair) { // from class: in.swiggy.android.dls.filterchip.inline.u

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f45145a;
            public final /* synthetic */ int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f45146c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f45147d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Ref$IntRef f45148e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ RecyclerView f45149f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ MoreFilterChip f45150g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ Pair f45151h;

            {
                this.f45151h = pair;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RecyclerView recyclerView;
                int i5 = MoreFilterChip.B;
                float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator2)).floatValue();
                boolean z2 = this.f45145a;
                int i6 = this.b;
                int i7 = this.f45146c;
                int iB = z2 ? kotlin.math.c.b(i7 * fFloatValue) + i6 : i6 - kotlin.math.c.b(i7 * fFloatValue);
                int iB2 = kotlin.math.c.b(this.f45147d * fFloatValue);
                Ref$IntRef ref$IntRef2 = this.f45148e;
                int i8 = iB2 - ref$IntRef2.f87427a;
                ref$IntRef2.f87427a = iB2;
                if (i8 != 0 && (recyclerView = this.f45149f) != null) {
                    recyclerView.scrollBy(i8, 0);
                }
                MoreFilterChip moreFilterChip = this.f45150g;
                ViewGroup.LayoutParams layoutParams = moreFilterChip.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.width = iB;
                    Pair pair2 = this.f45151h;
                    if (pair2 != null) {
                        int iIntValue = ((Number) pair2.f87263a).intValue();
                        marginLayoutParams.setMarginEnd(kotlin.math.c.b((((Number) pair2.b).intValue() - iIntValue) * fFloatValue) + iIntValue);
                    }
                    moreFilterChip.setLayoutParams(marginLayoutParams);
                } else {
                    ViewGroup.LayoutParams layoutParams2 = moreFilterChip.getLayoutParams();
                    layoutParams2.width = iB;
                    moreFilterChip.setLayoutParams(layoutParams2);
                }
                moreFilterChip.requestLayout();
            }
        });
        valueAnimatorOfFloat.addListener(new in.swiggy.android.activityservices.impl.quickOverlayAnimation.f(5, function0));
        valueAnimatorOfFloat.start();
        this.v = valueAnimatorOfFloat;
    }

    public final void v() {
        int right;
        p pVarM290getDataModel = m290getDataModel();
        in.swiggy.android.nux.loginlimit.h hVar = pVarM290getDataModel != null ? pVarM290getDataModel.f45135a : null;
        if ((hVar instanceof c) && this.o) {
            this.o = false;
            ValueAnimator valueAnimator = this.v;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c cVar = (c) hVar;
            r rVar = cVar.f45099d;
            String str = cVar.b;
            cVar.f45105j.invoke();
            EditText editText = this.f45093m;
            if (editText == null) {
                return;
            }
            int width = getWidth();
            RecyclerView recyclerViewY = y();
            if (recyclerViewY == null) {
                right = 0;
            } else {
                right = getRight() - (recyclerViewY.getWidth() - recyclerViewY.getPaddingEnd());
            }
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.setText(str);
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int labelMeasuredWidth = width - ((getLabelMeasuredWidth() + (getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_12dp) * 2)) + (getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_6dp) + getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_16dp)));
            int i2 = (-labelMeasuredWidth) + right;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = width;
            setLayoutParams(layoutParams);
            editText.setVisibility(8);
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.setText(str);
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.setVisibility(0);
            o(rVar);
            z();
            Object systemService = getContext().getSystemService("input_method");
            systemService.getClass();
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            EditText editText2 = this.f45093m;
            if (editText2 != null) {
                inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
            }
            EditText editText3 = this.f45093m;
            if (editText3 != null) {
                editText3.clearFocus();
            }
            EditText editText4 = this.f45093m;
            if (editText4 != null) {
                editText4.setText("");
            }
            q(false);
            u(width, labelMeasuredWidth, i2, false, null, new s(this, 1));
        }
    }

    public final void w(String str) {
        int right;
        str.getClass();
        p pVarM290getDataModel = m290getDataModel();
        if (pVarM290getDataModel == null) {
            return;
        }
        in.swiggy.android.nux.loginlimit.h hVar = pVarM290getDataModel.f45135a;
        if (hVar instanceof c) {
            this.o = false;
            ValueAnimator valueAnimator = this.v;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            EditText editText = this.f45093m;
            if (editText == null) {
                return;
            }
            int width = getWidth();
            RecyclerView recyclerViewY = y();
            if (recyclerViewY == null) {
                right = 0;
            } else {
                right = getRight() - (recyclerViewY.getWidth() - recyclerViewY.getPaddingEnd());
            }
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.setText(str);
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int labelMeasuredWidth = width - ((getLabelMeasuredWidth() + (getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_12dp) * 2)) + (getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_6dp) + this.A));
            int i2 = (-labelMeasuredWidth) + right;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = width;
            setLayoutParams(layoutParams);
            editText.setVisibility(8);
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.setText(str);
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.setVisibility(0);
            Object systemService = getContext().getSystemService("input_method");
            systemService.getClass();
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            EditText editText2 = this.f45093m;
            if (editText2 != null) {
                inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
            }
            EditText editText3 = this.f45093m;
            if (editText3 != null) {
                editText3.clearFocus();
            }
            EditText editText4 = this.f45093m;
            if (editText4 != null) {
                editText4.setText("");
            }
            u(width, labelMeasuredWidth, i2, false, null, new in.swiggy.android.composer.feature.referral.ui.t(27, this, new p((in.swiggy.android.nux.loginlimit.h) new a(str), pVarM290getDataModel.b, true, pVarM290getDataModel.f45137d, pVarM290getDataModel.f45138e), hVar));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0134  */
    public final void x() {
        int left;
        Pair pair;
        p pVarM290getDataModel = m290getDataModel();
        in.swiggy.android.nux.loginlimit.h hVar = pVarM290getDataModel != null ? pVarM290getDataModel.f45135a : null;
        if (!(hVar instanceof c) || this.o) {
            return;
        }
        int i2 = 1;
        this.o = true;
        this.p = true;
        c cVar = (c) hVar;
        cVar.f45104i.invoke();
        EditText editText = this.f45093m;
        if (editText == null) {
            editText = new EditText(getContext());
            editText.setId(this.n);
            androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e(0, -2);
            eVar.s = in.swiggy.android.dls.k.logo_image;
            eVar.f9453i = 0;
            eVar.f9456l = 0;
            eVar.u = in.swiggy.android.dls.k.cross_container;
            eVar.E = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            eVar.setMarginStart(editText.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_12dp));
            eVar.setMarginEnd(editText.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_12dp));
            eVar.A = editText.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_12dp);
            editText.setLayoutParams(eVar);
            editText.setMinWidth(editText.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_80dp));
            editText.setBackground(null);
            editText.setInputType(1);
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            editText.setPadding(0, 0, 0, 0);
            androidx.work.impl.utils.a.m(editText, TextStyleV2.BODY2_NEUTRAL_REGULAR);
            Context context = editText.getContext();
            context.getClass();
            editText.setTextColor(kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.textColorHighEmphasis));
            editText.setCursorVisible(true);
            editText.setFocusable(true);
            editText.setFocusableInTouchMode(true);
            editText.setVisibility(8);
            addView(editText);
            this.f45093m = editText;
        }
        editText.setHint(cVar.f45098c);
        Context context2 = getContext();
        context2.getClass();
        editText.setHintTextColor(kotlin.jvm.internal.m.S(context2, in.swiggy.android.dls.f.textColorLowEmphasis));
        TextWatcher textWatcher = this.q;
        if (textWatcher != null) {
            editText.removeTextChangedListener(textWatcher);
        }
        com.wibmo.threeds2.sdk.ui.l lVar = new com.wibmo.threeds2.sdk.ui.l(cVar, 2);
        this.q = lVar;
        editText.addTextChangedListener(lVar);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: in.swiggy.android.dls.filterchip.inline.v
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                if (i3 != 6) {
                    int i4 = MoreFilterChip.B;
                    return false;
                }
                MoreFilterChip moreFilterChip = this.f45152a;
                moreFilterChip.shouldCollapse = false;
                Object systemService = moreFilterChip.getContext().getSystemService("input_method");
                systemService.getClass();
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                EditText editText2 = moreFilterChip.f45093m;
                if (editText2 == null) {
                    return true;
                }
                inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                return true;
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: in.swiggy.android.dls.filterchip.inline.w
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                LifecycleCoroutineScope lifecycleScope;
                if (z) {
                    int i3 = MoreFilterChip.B;
                    return;
                }
                MoreFilterChip moreFilterChip = this.f45153a;
                if (!moreFilterChip.o || moreFilterChip.p) {
                    return;
                }
                u1 u1Var = moreFilterChip.t;
                u1 u1VarW = null;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(moreFilterChip);
                if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                    u1VarW = kotlinx.coroutines.n.w(lifecycleScope, null, null, new MoreFilterChip$setupEditTextCallbacks$4$1(moreFilterChip, null), 3);
                }
                moreFilterChip.t = u1VarW;
            }
        });
        this.r = getMinWidth();
        this.s = getMaxWidth();
        int width = getWidth();
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.more_chip_expanded_width);
        int i3 = dimensionPixelSize - width;
        RecyclerView recyclerViewY = y();
        if (recyclerViewY == null) {
            left = 0;
        } else {
            left = getLeft() - (recyclerViewY.getPaddingStart() + getLeftEdgePadding());
        }
        int i4 = left + i3;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = width;
        setLayoutParams(layoutParams);
        RecyclerView recyclerViewY2 = y();
        if (recyclerViewY2 == null || this.y) {
            pair = null;
        } else {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams == null) {
                pair = null;
            } else {
                this.x = marginLayoutParams.getMarginEnd();
                int width2 = (recyclerViewY2.getWidth() - getLeftEdgePadding()) - getResources().getDimensionPixelSize(in.swiggy.android.dls.h.more_chip_expanded_width);
                int i5 = this.x;
                if (width2 > i5) {
                    this.y = true;
                    pair = new Pair(Integer.valueOf(i5), Integer.valueOf(width2));
                } else {
                    pair = null;
                }
            }
        }
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45002c.setVisibility(8);
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f45003d.setVisibility(8);
        editText.setVisibility(0);
        setCrossIconDrawable(in.swiggy.android.dls.i.dls_generic_close_12dp);
        Context context3 = getContext();
        context3.getClass();
        setCrossIconTint(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context3, in.swiggy.android.dls.f.textColorDisabled)));
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setVisibility(0);
        AppCompatImageView appCompatImageView = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b;
        ViewGroup.LayoutParams layoutParams3 = appCompatImageView.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams3.width = this.A;
        appCompatImageView.setLayoutParams(layoutParams3);
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setAlpha(1.0f);
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setClickable(true);
        setCrossIconClickListener(new t(this, i2));
        setupEditTextForExpand(editText);
        p pVarM290getDataModel2 = m290getDataModel();
        if ((pVarM290getDataModel2 != null ? pVarM290getDataModel2.f45137d : null) == UIType.SWIGGY_AI) {
            float dimension = getResources().getDimension(in.swiggy.android.dls.h.dimen_1dp) * 1.2f;
            float dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_small);
            Context context4 = getContext();
            context4.getClass();
            int[] iArr = {kotlin.jvm.internal.m.S(context4, in.swiggy.android.dls.f.gradientAiTextH1), kotlin.jvm.internal.m.S(context4, in.swiggy.android.dls.f.gradientAiTextH2), kotlin.jvm.internal.m.S(context4, in.swiggy.android.dls.f.gradientAiTextH3)};
            Context context5 = getContext();
            context5.getClass();
            setBackground(new n(dimension, dimensionPixelSize2, iArr, Integer.valueOf(kotlin.jvm.internal.m.S(context5, in.swiggy.android.dls.f.colorBackgroundQuaternary)), null, 32));
        } else {
            f backgroundDrawable = getBackgroundDrawable();
            Context context6 = getContext();
            context6.getClass();
            backgroundDrawable.b(kotlin.jvm.internal.m.S(context6, in.swiggy.android.dls.f.colorBorderSelected));
        }
        u(width, i3, i4, true, pair, new com.moengage.richnotification.internal.b(this, dimensionPixelSize, editText, cVar, 5));
    }

    public final RecyclerView y() {
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            return recyclerView;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof RecyclerView) {
                RecyclerView recyclerView2 = (RecyclerView) parent;
                this.w = recyclerView2;
                return recyclerView2;
            }
        }
        return null;
    }

    public final void z() {
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setVisibility(8);
        AppCompatImageView appCompatImageView = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b;
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.width = 0;
        appCompatImageView.setLayoutParams(layoutParams);
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setOnClickListener(null);
        getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setClickable(false);
    }

    public /* synthetic */ MoreFilterChip(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MoreFilterChip(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }
}
