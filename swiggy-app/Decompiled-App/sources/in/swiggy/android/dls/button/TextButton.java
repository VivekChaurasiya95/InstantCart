package in.swiggy.android.dls.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.work.impl.model.p;
import com.google.android.material.button.MaterialButton;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.r;
import in.swiggy.android.dls.textview.FontMultiplier;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.collections.x;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TextButton extends MaterialButton {
    public static final /* synthetic */ int w = 0;
    public ThemeType t;
    public final Haptic u;
    public TextButtonSize v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, in.swiggy.android.dls.f.textButtonStyle);
        context.getClass();
        Haptic haptic = Haptic.Weak;
        this.u = haptic;
        this.u = m.v(context, attributeSet, haptic);
        this.v = TextButtonSize.Medium;
        TextColor.Companion.getClass();
        int iD = x.D(TextColor.VALUES, TextColor.COLOR_PRIMARY);
        int[] iArr = r.TextButton;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        TextButtonSize.Companion.getClass();
        setButtonSize(TextButtonSize.VALUES[typedArrayObtainStyledAttributes.getInt(r.TextButton_dlsTextButtonSize, 0)]);
        setTextColor(TextColor.VALUES[typedArrayObtainStyledAttributes.getInt(r.TextButton_dlsTextColor, iD)]);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 4));
    }

    private final void setFontStyleAndSize(int i2) {
        FontMultiplier multiplier;
        TextStyleV2 textStyleV2A = s.A(i2);
        double multiplier2 = (textStyleV2A == null || (multiplier = textStyleV2A.getMultiplier()) == null) ? 1.0d : multiplier.getMultiplier();
        in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this, i2);
        Context context = getContext();
        context.getClass();
        setTextSize(1, (float) (((double) com.facebook.appevents.cloudbridge.c.p(context)) * multiplier2));
        float letterSpacing = getLetterSpacing();
        if (textStyleV2A != null) {
            Resources resources = getResources();
            resources.getClass();
            letterSpacing = com.facebook.appevents.cloudbridge.c.v(textStyleV2A, resources);
        }
        setLetterSpacing(letterSpacing);
    }

    private final void setTextStyle(TextButtonSize textButtonSize) {
        int i2 = g.f44035a[textButtonSize.ordinal()];
        if (i2 == 1) {
            setFontStyleAndSize(in.swiggy.android.dls.f.textAppearanceButton2);
        } else if (i2 == 2) {
            setFontStyleAndSize(in.swiggy.android.dls.f.textAppearanceButton5);
        } else {
            p.j();
        }
    }

    @NotNull
    public final TextButtonSize getButtonSize() {
        return this.v;
    }

    public final void setButtonSize(@NotNull TextButtonSize textButtonSize) {
        textButtonSize.getClass();
        this.v = textButtonSize;
        setTextStyle(textButtonSize);
    }

    public final void setTextColor(@NotNull TextColor textColor) {
        textColor.getClass();
        Context context = getContext();
        context.getClass();
        super.setTextColor(androidx.work.impl.utils.a.a(context, in.swiggy.android.dls.f.textColorLowEmphasis, textColor.getColorAttr()));
    }

    public final void setTheme(@NotNull ThemeType themeType) {
        themeType.getClass();
        this.t = themeType;
    }

    public final void setThemedTextColor(@NotNull TextColor textColor) {
        Resources.Theme themeK0;
        textColor.getClass();
        ThemeType themeType = this.t;
        if (themeType == null) {
            setTextColor(textColor);
            return;
        }
        if (themeType != null) {
            Context context = getContext();
            context.getClass();
            themeK0 = u.k0(themeType, context);
        } else {
            themeK0 = null;
        }
        if (themeK0 == null) {
            setTextColor(textColor);
            return;
        }
        Context context2 = getContext();
        context2.getClass();
        super.setTextColor(androidx.work.impl.utils.a.b(context2, themeK0, in.swiggy.android.dls.f.textColorLowEmphasis, textColor.getColorAttr()));
    }

    public final void setUnderlineText(boolean z) {
        getPaint().setUnderlineText(z);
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
}
