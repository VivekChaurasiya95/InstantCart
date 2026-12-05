package in.swiggy.android.dls.filterchip.dropdown;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.b0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.r;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lin/swiggy/android/dls/filterchip/dropdown/DropdownChip;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/filterchip/dropdown/k;", "Lin/swiggy/android/dls/filterchip/dropdown/n;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/filterchip/dropdown/k;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/filterchip/dropdown/k;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "setFilterUi", "(Landroid/util/AttributeSet;)V", "setBackgroundBasedOnAttributeSet", "Lin/swiggy/android/dls/a;", "accessibilityInfo", "setAccessibilityInfo", "(Lin/swiggy/android/dls/a;)V", "Landroid/view/View;", "view", "setLeftChildView", "(Landroid/view/View;)V", "", "isVisible", "setChevronVisibility", "(Z)V", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ClickableViewAccessibility"})
public final class DropdownChip extends ConstraintLayout implements n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f45038k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.g f45039a;
    public q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f45040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f45041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f45042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Haptic f45043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FilterUiSize f45044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.dls.filterchip.inline.f f45045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f45046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dataencryption.c f45047j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropdownChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, DropdownChip$binding$1.b);
        aVarO.getClass();
        this.f45039a = (in.swiggy.android.dls.databinding.g) aVarO;
        Haptic haptic = Haptic.Weak;
        this.f45043f = haptic;
        this.f45044g = FilterUiSize.Normal;
        DlsTextView dlsTextView = new DlsTextView(context, null, 2, null);
        dlsTextView.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_REGULAR);
        this.f45046i = dlsTextView;
        setClickable(true);
        setFocusable(true);
        setElevation(getResources().getDimension(in.swiggy.android.dls.h.filter_chip_elevation));
        setFilterUi(attributeSet);
        setBackgroundBasedOnAttributeSet(attributeSet);
        super.setOnClickListener(new b0(this, 19));
        setPadding(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.filter_chip_horizontal_padding), getPaddingTop(), getResources().getDimensionPixelSize(in.swiggy.android.dls.h.filter_chip_horizontal_padding), getPaddingBottom());
        this.f45043f = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 7));
        this.f45047j = new in.swiggy.android.dataencryption.c(this, 20);
    }

    public static void l(DropdownChip dropdownChip, View view, int i2) {
        ValueAnimator valueAnimator = dropdownChip.f45041d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getWidth(), i2);
        dropdownChip.f45041d = valueAnimatorOfInt;
        int i3 = 7;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 7));
        }
        ValueAnimator valueAnimator2 = dropdownChip.f45041d;
        if (valueAnimator2 != null) {
            valueAnimator2.addListener(new androidx.camera.view.n(dropdownChip, i3));
        }
        ValueAnimator valueAnimator3 = dropdownChip.f45041d;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(200L);
        }
        ValueAnimator valueAnimator4 = dropdownChip.f45041d;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    private final void setAccessibilityInfo(in.swiggy.android.dls.a accessibilityInfo) {
        setContentDescription(accessibilityInfo.f43904a);
    }

    private final void setBackgroundBasedOnAttributeSet(AttributeSet attributeSet) {
        if (this.f45044g == FilterUiSize.Compact) {
            Context context = getContext();
            context.getClass();
            in.swiggy.android.dls.filterchip.inline.f fVar = new in.swiggy.android.dls.filterchip.inline.f(context);
            this.f45045h = fVar;
            setBackground(fVar);
            return;
        }
        Context context2 = getContext();
        context2.getClass();
        int[] iArr = r.DropdownChip;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(r.DropdownChip_type, 0);
        this.f45042e = i2;
        setBackground(i2 == 0 ? com.bumptech.glide.e.q(getContext(), in.swiggy.android.dls.i.dropdown_chip_background_selector) : com.bumptech.glide.e.q(getContext(), in.swiggy.android.dls.i.dropdown_rectangle_chip_background_selector));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void setChevronVisibility(boolean isVisible) {
        f fVar;
        k kVar = this.f45040c;
        in.swiggy.android.dls.databinding.g gVar = this.f45039a;
        if (kVar == null || (fVar = kVar.b) == null || !fVar.f45057e) {
            gVar.b.setVisibility(8);
        } else {
            gVar.b.setVisibility(isVisible ? 0 : 8);
        }
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void setFilterUi(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.FilterUiSize);
        typedArrayObtainStyledAttributes.getClass();
        this.f45044g = typedArrayObtainStyledAttributes.getInt(r.FilterUiSize_filterUiSize, 0) == 0 ? FilterUiSize.Normal : FilterUiSize.Compact;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void setLeftChildView(View view) {
        LinearLayout linearLayout = this.f45039a.f44992c;
        view.getClass();
        linearLayout.removeAllViews();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        linearLayout.addView(view);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        measure(0, 0);
        layoutParams.height = getMeasuredHeight();
        layoutParams.width = getMeasuredWidth();
        setLayoutParams(layoutParams);
    }

    public final void m(f fVar) {
        setEnabled(fVar.b);
        boolean z = fVar.b;
        setSelected(z && fVar.f45054a);
        in.swiggy.android.dls.filterchip.inline.f fVar2 = this.f45045h;
        if (fVar2 != null) {
            Context context = getContext();
            context.getClass();
            fVar2.a(kotlin.jvm.internal.m.S(context, isSelected() ? in.swiggy.android.dls.f.colorBackgroundSelected : in.swiggy.android.dls.f.colorBackgroundQuaternary));
            Context context2 = getContext();
            context2.getClass();
            fVar2.b(kotlin.jvm.internal.m.S(context2, isSelected() ? in.swiggy.android.dls.f.colorBorderSelected : in.swiggy.android.dls.f.colorBorderTertiary));
        }
        AppCompatImageView appCompatImageView = this.f45039a.b;
        Context context3 = getContext();
        context3.getClass();
        appCompatImageView.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context3, isSelected() ? in.swiggy.android.dls.f.textColorButtonSelected : in.swiggy.android.dls.f.textColorHighestEmphasis)));
        setChevronVisibility(z);
        setAccessibilityInfo(fVar.f45056d);
        setLeftChildView(fVar.f45055c);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        k kVar = this.f45040c;
        if (kVar == null) {
            return;
        }
        f fVar = kVar.b;
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setSelected(false);
            if (fVar.b) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fVar.f45056d.b));
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(this.f45044g == FilterUiSize.Normal ? in.swiggy.android.dls.h.filter_chip_height : in.swiggy.android.dls.h.filter_chip_new_height), 1073741824));
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        view.getClass();
        super.onVisibilityChanged(view, i2);
        if (i2 != 0) {
            q qVar = this.b;
            if (qVar != null) {
                qVar.f45073e = false;
            }
            if (qVar != null) {
                qVar.dismiss();
            }
        }
    }

    public void setDataModel(@NotNull k model) {
        model.getClass();
        this.f45040c = model;
        m(model.b);
    }

    @Override // android.view.View
    @kotlin.d
    public /* synthetic */ void setOnClickListener(View.OnClickListener l2) {
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public k m289getDataModel() {
        return this.f45040c;
    }
}
