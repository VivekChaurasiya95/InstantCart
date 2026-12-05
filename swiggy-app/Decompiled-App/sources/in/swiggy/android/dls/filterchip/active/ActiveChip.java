package in.swiggy.android.dls.filterchip.active;

import android.animation.AnimatorInflater;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.appsflyer.internal.k;
import com.bumptech.glide.e;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.databinding.f;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.r;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001f\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0013R\u0014\u0010#\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lin/swiggy/android/dls/filterchip/active/ActiveChip;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/filterchip/active/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/filterchip/active/c;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/filterchip/active/c;)V", "", "selected", "setSelected", "(Z)V", "setFilterUi", "(Landroid/util/AttributeSet;)V", "Landroid/view/View;", "view", "setLeftView", "(Landroid/view/View;)V", "f", "Z", "getCanAnimateOnSelectionChange", "()Z", "setCanAnimateOnSelectionChange", "canAnimateOnSelectionChange", "Lin/swiggy/android/dls/textview/DlsTextView;", "getChipLabelView", "()Lin/swiggy/android/dls/textview/DlsTextView;", "chipLabelView", "Landroid/widget/LinearLayout;", "getChipContainer", "()Landroid/widget/LinearLayout;", "chipContainer", "Landroidx/appcompat/widget/AppCompatImageView;", "getChipEndImageView", "()Landroidx/appcompat/widget/AppCompatImageView;", "chipEndImageView", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ClickableViewAccessibility", "CustomViewStyleable"})
public final class ActiveChip extends ConstraintLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f45021h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f45022a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Haptic f45024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FilterUiSize f45025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean canAnimateOnSelectionChange;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.inline.f f45027g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, ActiveChip$binding$1.b);
        aVarO.getClass();
        f fVar = (f) aVarO;
        this.f45022a = fVar;
        Haptic haptic = Haptic.Weak;
        this.f45024d = haptic;
        FilterUiSize filterUiSize = FilterUiSize.Normal;
        this.f45025e = filterUiSize;
        this.canAnimateOnSelectionChange = true;
        setFilterUi(attributeSet);
        int[] iArr = r.ActiveChip;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        if (this.f45025e == filterUiSize) {
            setBackground(typedArrayObtainStyledAttributes.getInt(r.ActiveChip_shape, 0) == 0 ? e.q(context, i.dropdown_chip_background_selector) : e.q(context, i.dropdown_rectangle_chip_background_selector));
        } else {
            in.swiggy.android.dls.filterchip.inline.f fVar2 = new in.swiggy.android.dls.filterchip.inline.f(context);
            this.f45027g = fVar2;
            setBackground(fVar2);
        }
        typedArrayObtainStyledAttributes.recycle();
        setClickable(true);
        setFocusable(true);
        setElevation(getResources().getDimension(h.filter_chip_elevation));
        setPadding(getResources().getDimensionPixelSize(h.filter_chip_horizontal_padding), getPaddingTop(), getResources().getDimensionPixelSize(h.filter_chip_horizontal_padding), getPaddingBottom());
        if (this.f45025e != filterUiSize) {
            fVar.f44988a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
        }
        this.f45024d = m.v(context, attributeSet, haptic);
        setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 5));
        p(false, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(this.f45025e == filterUiSize ? h.active_chip_left_view_height : h.active_chip_left_view_height_new);
        ViewGroup.LayoutParams layoutParams = getChipContainer().getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        getChipContainer().setLayoutParams(layoutParams);
    }

    private final LinearLayout getChipContainer() {
        return this.f45022a.f44990d;
    }

    private final AppCompatImageView getChipEndImageView() {
        return this.f45022a.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DlsTextView getChipLabelView() {
        return this.f45022a.f44989c;
    }

    public static void l(ActiveChip activeChip, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        AppCompatImageView chipEndImageView = activeChip.getChipEndImageView();
        ViewGroup.LayoutParams layoutParams = chipEndImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        marginLayoutParams.setMarginStart(((Integer) animatedValue).intValue());
        chipEndImageView.setLayoutParams(marginLayoutParams);
    }

    public static void m(ActiveChip activeChip, Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) k.f(valueAnimator)).intValue();
        activeChip.getChipLabelView().getLayoutParams().width = iIntValue;
        activeChip.getChipLabelView().setAlpha(iIntValue / (activeChip.f45023c + 0.1f));
        if (iIntValue == ref$IntRef.f87427a) {
            activeChip.getChipLabelView().setVisibility(0);
        }
        if (iIntValue == ref$IntRef2.f87427a) {
            activeChip.getChipLabelView().setVisibility(ref$IntRef2.f87427a == activeChip.f45023c ? 0 : 8);
            c cVar = activeChip.b;
            if (cVar != null) {
                if (ref$IntRef2.f87427a == 0 && cVar.f45034d == null) {
                    ViewGroup.LayoutParams layoutParams = activeChip.getChipEndImageView().getLayoutParams();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0, 0);
                    valueAnimatorOfInt.setDuration(40L);
                    valueAnimatorOfInt.addUpdateListener(new l(activeChip, 9));
                    valueAnimatorOfInt.start();
                } else {
                    AppCompatImageView chipEndImageView = activeChip.getChipEndImageView();
                    ViewGroup.LayoutParams layoutParams2 = chipEndImageView.getLayoutParams();
                    if (layoutParams2 == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return;
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams.setMarginStart(activeChip.getResources().getDimensionPixelSize(h.spacing_x_small));
                        chipEndImageView.setLayoutParams(marginLayoutParams);
                    }
                }
            }
        }
        activeChip.getChipLabelView().requestLayout();
    }

    public static final void o(ActiveChip activeChip, boolean z) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        int i2 = activeChip.f45023c;
        ref$IntRef2.f87427a = i2;
        int i3 = 0;
        if (!z) {
            ref$IntRef2.f87427a = 0;
            ref$IntRef.f87427a = i2;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(ref$IntRef.f87427a, ref$IntRef2.f87427a);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new a(i3, activeChip, ref$IntRef, ref$IntRef2));
        valueAnimatorOfInt.start();
    }

    private final void setFilterUi(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.FilterUiSize);
        typedArrayObtainStyledAttributes.getClass();
        this.f45025e = typedArrayObtainStyledAttributes.getInt(r.FilterUiSize_filterUiSize, 0) == 0 ? FilterUiSize.Normal : FilterUiSize.Compact;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void setLeftView(View view) {
        getChipContainer().removeAllViews();
        getChipContainer().setVisibility(view != null ? 0 : 8);
        if (view != null) {
            LinearLayout chipContainer = getChipContainer();
            chipContainer.getClass();
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            chipContainer.addView(view);
        }
    }

    public final boolean getCanAnimateOnSelectionChange() {
        return this.canAnimateOnSelectionChange;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c cVar = this.b;
        if (cVar == null) {
            return;
        }
        in.swiggy.android.dls.a aVar = cVar.f45035e;
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setContentDescription(aVar.f43904a);
            accessibilityNodeInfo.setSelected(false);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, aVar.b));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(this.f45025e == FilterUiSize.Normal ? h.filter_chip_height : h.filter_chip_new_height), 1073741824));
    }

    public final void p(boolean z, boolean z2) {
        in.swiggy.android.dls.filterchip.inline.f fVar = this.f45027g;
        if (fVar == null) {
            return;
        }
        if (z) {
            fVar.f45118k.end();
        }
        int i2 = !z ? in.swiggy.android.dls.f.colorBackgroundQuaternary : in.swiggy.android.dls.f.colorBackgroundSelected;
        int i3 = z ? in.swiggy.android.dls.f.colorBorderSelected : in.swiggy.android.dls.f.colorBorderTertiary;
        TextColor textColor = z ? TextColor.TEXT_COLOR_BUTTON_SELECTED : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        f fVar2 = this.f45022a;
        if (!z2) {
            Context context = getContext();
            context.getClass();
            fVar.a(m.S(context, i2));
            Context context2 = getContext();
            context2.getClass();
            fVar.b(m.S(context2, i3));
            fVar2.f44989c.setTextColor(textColor);
            return;
        }
        long jC = kotlin.math.c.c(280.0d);
        Context context3 = getContext();
        context3.getClass();
        fVar.c(m.S(context3, i2), jC);
        Context context4 = getContext();
        context4.getClass();
        fVar.d(m.S(context4, i3), jC);
        fVar2.f44989c.A(textColor, jC);
    }

    public final void q(in.swiggy.android.dls.filterchip.b bVar, boolean z) {
        ColorStateList colorStateListValueOf;
        if (bVar instanceof in.swiggy.android.dls.filterchip.a) {
            Context context = getContext();
            context.getClass();
            colorStateListValueOf = ColorStateList.valueOf(m.S(context, isSelected() ? TextColor.TEXT_COLOR_BUTTON_SELECTED.getColorAttr() : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS.getColorAttr()));
        } else {
            colorStateListValueOf = null;
        }
        getChipEndImageView().setImageTintList(colorStateListValueOf);
        Drawable drawable = bVar instanceof in.swiggy.android.dls.filterchip.a ? ((in.swiggy.android.dls.filterchip.a) bVar).f45020a : null;
        int dimensionPixelSize = z ? 0 : getResources().getDimensionPixelSize(h.spacing_x_small);
        AppCompatImageView chipEndImageView = getChipEndImageView();
        ViewGroup.LayoutParams layoutParams = chipEndImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(dimensionPixelSize);
        chipEndImageView.setLayoutParams(marginLayoutParams);
        if (drawable != null) {
            getChipEndImageView().setImageDrawable(drawable);
        } else {
            getChipEndImageView().setVisibility(8);
        }
    }

    public final void setCanAnimateOnSelectionChange(boolean z) {
        this.canAnimateOnSelectionChange = z;
    }

    public void setDataModel(@NotNull c model) {
        model.getClass();
        this.b = model;
        boolean z = model.b;
        View view = model.f45034d;
        setSelected(z);
        String str = model.f45032a;
        ObservableField observableField = model.f45036f;
        if (str.length() > 0) {
            getChipLabelView().setText(str);
            observableField.z(new in.swiggy.android.composer.common.m(6, this, observableField));
        }
        boolean z2 = false;
        getChipLabelView().setVisibility(!StringsKt.T(str) ? 0 : 8);
        setLeftView(view);
        in.swiggy.android.dls.filterchip.b bVar = model.f45033c;
        if (StringsKt.T(str) && view == null) {
            z2 = true;
        }
        q(bVar, z2);
    }

    @Override // android.view.View
    public void setSelected(boolean selected) {
        Object tag = getTag();
        c cVar = this.b;
        boolean zE = Intrinsics.e(tag, cVar != null ? cVar.f45037g : null);
        boolean z = false;
        p(selected, zE && isSelected() != selected && this.canAnimateOnSelectionChange);
        c cVar2 = this.b;
        setTag(cVar2 != null ? cVar2.f45037g : null);
        super.setSelected(selected);
        c cVar3 = this.b;
        if (cVar3 != null) {
            in.swiggy.android.dls.filterchip.b bVar = cVar3.f45033c;
            if (StringsKt.T(cVar3.f45032a) && cVar3.f45034d == null) {
                z = true;
            }
            q(bVar, z);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m287getDataModel() {
        return this.b;
    }

    public /* synthetic */ ActiveChip(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ActiveChip(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }
}
