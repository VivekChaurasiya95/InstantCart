package in.swiggy.android.dls.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.appevents.iap.t;
import com.google.android.material.button.MaterialButton;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class NormalButton extends MaterialButton {
    public static final /* synthetic */ int A = 0;
    public Resources.Theme t;
    public a u;
    public final Haptic v;
    public boolean w;
    public boolean x;
    public NormalButtonSize y;
    public ButtonType z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Resources.Theme theme = context.getTheme();
        theme.getClass();
        this.t = theme;
        Haptic haptic = Haptic.Weak;
        this.v = haptic;
        this.v = m.v(context, attributeSet, haptic);
        setOnTouchListener(new View.OnTouchListener() { // from class: in.swiggy.android.dls.button.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i3 = NormalButton.A;
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                NormalButton normalButton = this.f44032a;
                if (!normalButton.hasOnClickListeners() || !normalButton.isClickable()) {
                    return false;
                }
                in.swiggy.android.widget.grid.meals.view.di.a.C(normalButton, normalButton.v);
                return false;
            }
        });
        this.y = NormalButtonSize.Medium;
        this.z = ButtonType.Primary;
    }

    private final void setTextStyle(int i2) {
        Resources.Theme theme = getContext().getTheme();
        theme.getClass();
        setTextAppearance(m.O(theme, i2));
    }

    public final void e(int i2, int i3) {
        Context context = getContext();
        context.getClass();
        ColorStateList colorStateListB = androidx.work.impl.utils.a.b(context, this.t, in.swiggy.android.dls.f.colorBackgroundButtonDisabled, i2);
        Context context2 = getContext();
        context2.getClass();
        ColorStateList colorStateListB2 = androidx.work.impl.utils.a.b(context2, this.t, TextColor.TEXT_COLOR_BUTTON_DISABLED.getColorAttr(), i3);
        if (getDropShadowEnabled$lib_release() && this.w) {
            setBackground(null);
            setBackgroundTintList(null);
            t.Y(this);
        } else {
            setPadding(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), 0, getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), 0);
            super.setBackgroundTintList(colorStateListB);
        }
        super.setTextColor(colorStateListB2);
    }

    public final void f(ThemeType themeType) {
        themeType.getClass();
        Context context = getContext();
        context.getClass();
        this.t = u.k0(themeType, context);
        e(this.z.getBgColorAttr(), this.z.getTextColor().getColorAttr());
        setBorder(this.u);
    }

    @NotNull
    public final NormalButtonSize getButtonSize() {
        return this.y;
    }

    @NotNull
    public final ButtonType getButtonType() {
        return this.z;
    }

    public final boolean getDropShadowEnabled$lib_release() {
        TypedValue typedValue = new TypedValue();
        this.t.resolveAttribute(in.swiggy.android.dls.f.buttonDropShadow, typedValue, true);
        return typedValue.data == 1;
    }

    @NotNull
    public final Resources.Theme getModelTheme$lib_release() {
        return this.t;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        setMeasuredDimension(getMeasuredWidth(), getResources().getDimensionPixelSize(this.y.getSizeDimen()));
    }

    public final void setBorder(a aVar) {
        if (getDropShadowEnabled$lib_release() && this.x) {
            aVar = new a(in.swiggy.android.dls.h.dimen_1dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY);
        }
        this.u = aVar;
        if (aVar == null) {
            setStrokeColor(ColorStateList.valueOf(0));
            setStrokeWidth(0);
            return;
        }
        Context context = getContext();
        context.getClass();
        setStrokeColor(ColorStateList.valueOf(m.R(aVar.f44023a.getColorAttr(), context, this.t)));
        setStrokeWidth(getResources().getDimensionPixelSize(aVar.b));
    }

    public final void setButtonSize(@NotNull NormalButtonSize normalButtonSize) {
        normalButtonSize.getClass();
        setTextStyle(normalButtonSize.getTextStyle());
        this.y = normalButtonSize;
        requestLayout();
        invalidate();
    }

    public final void setButtonType(@NotNull ButtonType buttonType) {
        buttonType.getClass();
        this.w = buttonType == ButtonType.Primary;
        this.x = buttonType == ButtonType.Secondary;
        e(buttonType.getBgColorAttr(), buttonType.getTextColor().getColorAttr());
        this.z = buttonType;
    }

    public final void setModelTheme$lib_release(@NotNull Resources.Theme theme) {
        theme.getClass();
        this.t = theme;
    }

    @Override // android.widget.TextView
    @kotlin.d
    public /* synthetic */ void setTextColor(int i2) {
        super.setTextColor(i2);
    }

    @Override // android.widget.TextView
    @kotlin.d
    public /* synthetic */ void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NormalButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ NormalButton(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? in.swiggy.android.dls.f.normalButtonStyle : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NormalButton(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
