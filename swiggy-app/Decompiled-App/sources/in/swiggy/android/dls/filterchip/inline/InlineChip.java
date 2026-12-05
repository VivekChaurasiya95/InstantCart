package in.swiggy.android.dls.filterchip.inline;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\r2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\r2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 R\"\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lin/swiggy/android/dls/filterchip/inline/InlineChip;", "Lcom/google/android/material/chip/Chip;", "", "Lin/swiggy/android/dls/filterchip/inline/p;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/filterchip/inline/p;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/filterchip/inline/p;)V", "", "checked", "setChecked", "(Z)V", "Lkotlin/Function0;", "listener", "setShimmerAnimationEndListener", "(Lkotlin/jvm/functions/Function0;)V", "setShimmerAnimationRepeatListener", "Lin/swiggy/android/dls/filterchip/b;", "icon", "setIcon", "(Lin/swiggy/android/dls/filterchip/b;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setLogoAsIcon", "(Landroid/graphics/drawable/Drawable;)V", "setLogoAsFixedSizeIcon", "Lkotlin/Function1;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function1;", "onSelectionChanged", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ClickableViewAccessibility"})
public class InlineChip extends Chip {
    public static final /* synthetic */ int I = 0;
    public final boolean A;
    public TextColor B;
    public final Paint C;
    public final Haptic D;
    public boolean E;
    public Function0 F;
    public Function0 G;
    public final ValueAnimator H;
    public Drawable y;
    public p z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, in.swiggy.android.dls.f.inlineChipStyle);
        context.getClass();
        this.B = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        int i2 = 1;
        Paint paint = new Paint(1);
        paint.setColor(kotlin.jvm.internal.m.S(context, ShimmerColor.HIGH_EMPHASIS.getColorAttribute()));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(getChipStrokeWidth());
        this.C = paint;
        Haptic haptic = Haptic.Weak;
        this.D = haptic;
        this.D = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        setOnTouchListener(new k(this, i2));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        valueAnimatorOfFloat.setDuration(getResources().getInteger(in.swiggy.android.dls.l.inline_chip_shimmer_animation_duration));
        valueAnimatorOfFloat.addListener(new androidx.camera.view.n(this, 10));
        valueAnimatorOfFloat.addUpdateListener(new i(this, i2));
        this.H = valueAnimatorOfFloat;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, in.swiggy.android.dls.r.InlineChip, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        setChecked(typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.dls.r.InlineChip_checked, false));
        typedArrayObtainStyledAttributes.recycle();
        setOnCloseIconClickListener(new j(this, i2));
        setOnCheckedChangeListener(new o(this));
        setPadding(getPaddingLeft(), getResources().getDimensionPixelSize(in.swiggy.android.dls.h.filter_chip_label_top_padding), getPaddingRight(), getPaddingBottom());
        this.A = true;
        setChecked(isChecked());
    }

    private final Function1<Boolean, Unit> getOnSelectionChanged() {
        p pVar = this.z;
        if (pVar != null) {
            return pVar.f45138e;
        }
        return null;
    }

    public static void j(InlineChip inlineChip, boolean z) {
        float dimension;
        Function1<Boolean, Unit> onSelectionChanged = inlineChip.getOnSelectionChanged();
        if (onSelectionChanged != null) {
            onSelectionChanged.invoke(Boolean.valueOf(z));
        }
        if (z) {
            dimension = inlineChip.getResources().getDimension(in.swiggy.android.dls.h.filter_chip_text_end_padding_with_close_icon);
        } else {
            if (z) {
                androidx.work.impl.model.p.j();
                return;
            }
            dimension = inlineChip.getResources().getDimension(in.swiggy.android.dls.h.filter_chip_text_end_padding_without_close_icon);
        }
        inlineChip.setTextEndPadding(dimension);
    }

    private final void setIcon(in.swiggy.android.dls.filterchip.b icon) {
        float dimension = getResources().getDimension(in.swiggy.android.dls.h.spacing_medium);
        if (icon instanceof in.swiggy.android.dls.filterchip.a) {
            Drawable drawable = ((in.swiggy.android.dls.filterchip.a) icon).f45020a;
            Context context = getContext();
            context.getClass();
            n(drawable, ColorStateList.valueOf(kotlin.jvm.internal.m.S(context, isChecked() ? in.swiggy.android.dls.f.textColorButtonSelected : in.swiggy.android.dls.f.textColorHighestEmphasis)), dimension);
            return;
        }
        if (icon == null) {
            n(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLogoAsFixedSizeIcon(Drawable drawable) {
        this.y = drawable;
        float intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        float dimension = getResources().getDimension(in.swiggy.android.dls.h.inline_chip_remote_icon_size);
        n(com.bumptech.glide.e.q(getContext(), R.color.transparent), null, Math.max((int) dimension, (int) (intrinsicWidth * dimension)));
    }

    private final void setLogoAsIcon(Drawable drawable) {
        this.y = drawable;
        n(com.bumptech.glide.e.q(getContext(), R.color.transparent), null, Math.max(drawable.getIntrinsicHeight(), drawable.getIntrinsicWidth()));
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        Object failure;
        p pVar;
        Function1 function1;
        canvas.getClass();
        super.draw(canvas);
        Drawable drawable = this.y;
        if (drawable != null && ((((z = drawable instanceof BitmapDrawable)) && !((BitmapDrawable) drawable).getBitmap().isRecycled()) || !z)) {
            try {
                kotlin.k kVar = Result.b;
                Rect bounds = getChipDrawable().getBounds();
                bounds.getClass();
                float chipStartPadding = getChipStartPadding() + getIconStartPadding();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                p pVar2 = this.z;
                if (pVar2 != null) {
                    in.swiggy.android.nux.loginlimit.h hVar = pVar2.f45135a;
                    if ((hVar instanceof b) && (((b) hVar).f45095c instanceof r)) {
                        float intrinsicWidth2 = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
                        intrinsicHeight = (int) getResources().getDimension(in.swiggy.android.dls.h.inline_chip_remote_icon_size);
                        intrinsicWidth = (int) (intrinsicHeight * intrinsicWidth2);
                    }
                }
                RectF rectF = new RectF();
                float f2 = bounds.left + chipStartPadding;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
                float fExactCenterY = bounds.exactCenterY() - (intrinsicHeight / 2);
                rectF.top = fExactCenterY;
                rectF.bottom = fExactCenterY + intrinsicHeight;
                Rect rect = new Rect();
                rectF.roundOut(rect);
                drawable.setBounds(rect);
                drawable.draw(canvas);
                failure = Unit.f87273a;
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Throwable thA = Result.a(failure);
            if (thA != null && (pVar = this.z) != null) {
                in.swiggy.android.nux.loginlimit.h hVar2 = pVar.f45135a;
                if (hVar2 instanceof b) {
                    in.swiggy.android.swiggylynx.utils.f fVar = ((b) hVar2).f45095c;
                    if ((fVar instanceof r) && (function1 = ((r) fVar).f45142d) != null) {
                        function1.invoke(thA);
                    }
                }
            }
        }
        if (this.E) {
            Rect bounds2 = getChipDrawable().getBounds();
            bounds2.getClass();
            float chipStrokeWidth = getChipStrokeWidth() / 2.0f;
            RectF rectF2 = new RectF();
            rectF2.set(bounds2.left + chipStrokeWidth, bounds2.top + chipStrokeWidth, bounds2.right - chipStrokeWidth, bounds2.bottom - chipStrokeWidth);
            float chipCornerRadius = getChipCornerRadius() - chipStrokeWidth;
            canvas.drawRoundRect(rectF2, chipCornerRadius, chipCornerRadius, this.C);
        }
    }

    public final String l() {
        in.swiggy.android.nux.loginlimit.h hVar;
        p pVar = this.z;
        if (pVar == null || (hVar = pVar.f45135a) == null) {
            return "";
        }
        String string = getResources().getString(in.swiggy.android.dls.p.inline_chip_accessibility_class_name);
        string.getClass();
        StringBuilder sb = new StringBuilder();
        if (hVar instanceof a) {
            sb.append(((a) hVar).b);
        } else if (hVar instanceof b) {
            b bVar = (b) hVar;
            String str = bVar.b;
            sb.append(bVar.f45096d);
            if (str != null && !StringsKt.T(str)) {
                sb.append(" " + str);
            }
        }
        sb.append(" " + string);
        return sb.toString();
    }

    public final void m(String str, TextColor textColor, boolean z) {
        float dimensionPixelSize;
        if (str == null || StringsKt.T(str)) {
            dimensionPixelSize = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            dimensionPixelSize = z ? getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_6_dp) : getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        }
        setTextStartPadding(dimensionPixelSize);
        setText(str);
        if (textColor == null) {
            textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        this.B = textColor;
        TextColor textColor2 = isChecked() ? TextColor.TEXT_COLOR_BUTTON_SELECTED : this.B;
        Context context = getContext();
        context.getClass();
        setTextColor(kotlin.jvm.internal.m.S(context, textColor2.getColorAttr()));
    }

    public final void n(Drawable drawable, ColorStateList colorStateList, float f2) {
        setChipIcon(drawable);
        setChipIconTint(colorStateList);
        setChipIconSize(f2);
        setChipIconVisible(drawable != null);
    }

    @Override // com.google.android.material.chip.Chip, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String string = isChecked() ? getResources().getString(in.swiggy.android.dls.p.inline_chip_accessibility_cta_clear_filter) : getResources().getString(in.swiggy.android.dls.p.inline_chip_accessibility_cta_apply_filter);
        string.getClass();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, string));
        accessibilityNodeInfo.setClassName("");
    }

    @Override // com.google.android.material.chip.Chip, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        super.setChecked(checked);
        if (this.A) {
            setCloseIconVisible(checked);
            setContentDescription(l());
            TextColor textColor = isChecked() ? TextColor.TEXT_COLOR_BUTTON_SELECTED : this.B;
            Context context = getContext();
            context.getClass();
            setTextColor(kotlin.jvm.internal.m.S(context, textColor.getColorAttr()));
            p pVar = this.z;
            in.swiggy.android.nux.loginlimit.h hVar = pVar != null ? pVar.f45135a : null;
            if ((hVar instanceof a ? (a) hVar : null) != null) {
                setIcon(null);
            }
            if (isChecked()) {
                this.H.end();
            }
        }
    }

    public void setDataModel(@NotNull p model) {
        model.getClass();
        this.z = model;
        in.swiggy.android.nux.loginlimit.h hVar = model.f45135a;
        int i2 = 1;
        if (hVar instanceof a) {
            m(((a) hVar).b, null, false);
            this.y = null;
            n(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setIcon(null);
        } else if (hVar instanceof b) {
            b bVar = (b) hVar;
            m(bVar.b, bVar.f45097e, true);
            in.swiggy.android.swiggylynx.utils.f fVar = bVar.f45095c;
            if (fVar instanceof q) {
                Function1 function1 = ((q) fVar).f45139a;
                Context context = getContext();
                context.getClass();
                setLogoAsIcon((Drawable) function1.invoke(kotlin.jvm.internal.m.s0(context)));
            } else {
                if (!(fVar instanceof r)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                r rVar = (r) fVar;
                String str = rVar.f45140a;
                in.swiggy.android.dls.imageloading.a aVar = rVar.b;
                aVar.b.R(aVar.f45171a.b(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.inline_chip_remote_icon_size), 0, str), new com.google.android.exoplayer2.text.cea.i(this, 29));
            }
        } else {
            if (!(hVar instanceof c)) {
                androidx.work.impl.model.p.j();
                return;
            }
            m(((c) hVar).b, null, false);
            this.y = null;
            n(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            n(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        setOnCloseIconClickListener(new j(this, i2));
        setOnCheckedChangeListener(new o(this));
        setContentDescription(l());
    }

    public final void setShimmerAnimationEndListener(Function0<Unit> listener) {
        this.F = listener;
    }

    public final void setShimmerAnimationRepeatListener(Function0<Unit> listener) {
        this.G = listener;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public p m291getDataModel() {
        return this.z;
    }
}
