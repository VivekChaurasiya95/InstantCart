package in.swiggy.android.dls.addbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class QuantityTextSwitcher extends TextSwitcher {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f43925j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43926a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f43927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f43928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextColor f43929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f43930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f43931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f43932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f43933i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuantityTextSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f43926a = context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        String string = context.getString(in.swiggy.android.dls.p.add_button_default_text);
        string.getClass();
        this.f43931g = string;
        DlsTextView dlsTextViewA = a(in.swiggy.android.dls.k.quantity_text_1);
        addView(dlsTextViewA);
        this.f43932h = dlsTextViewA;
        DlsTextView dlsTextViewA2 = a(in.swiggy.android.dls.k.quantity_text_2);
        addView(dlsTextViewA2);
        this.f43933i = dlsTextViewA2;
    }

    public final DlsTextView a(int i2) {
        Context context = getContext();
        context.getClass();
        DlsTextView dlsTextView = new DlsTextView(context, null, 2, null);
        dlsTextView.setId(i2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        dlsTextView.setLayoutParams(layoutParams);
        dlsTextView.setGravity(17);
        int i3 = this.f43926a;
        dlsTextView.setPadding(i3, i3, i3, i3);
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_ADD_BUTTON);
        dlsTextView.setTextStyle(TextStyle.BUTTON1);
        return dlsTextView;
    }

    public final void b(Integer num, TextColor textColor, Integer num2) {
        this.f43927c = num;
        this.f43929e = textColor;
        this.f43928d = num2;
        if (this.b == 0) {
            int iIntValue = num != null ? num.intValue() : 0;
            DlsTextView dlsTextView = this.f43932h;
            dlsTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, iIntValue, 0);
            Integer num3 = this.f43927c;
            int iIntValue2 = num3 != null ? num3.intValue() : 0;
            DlsTextView dlsTextView2 = this.f43933i;
            dlsTextView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, iIntValue2, 0);
            Integer num4 = this.f43928d;
            if (num4 != null) {
                int iIntValue3 = num4.intValue();
                dlsTextView.setCompoundDrawablePadding(iIntValue3);
                dlsTextView2.setCompoundDrawablePadding(iIntValue3);
            }
            TextColor textColor2 = this.f43929e;
            if (textColor2 == null) {
                return;
            }
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(textColor2.getColorAttr(), typedValue, true);
            com.payu.otpparser.d.X(dlsTextView, ColorStateList.valueOf(typedValue.data));
            com.payu.otpparser.d.X(dlsTextView2, ColorStateList.valueOf(typedValue.data));
        }
    }

    public final void c(int i2, boolean z, boolean z2) {
        String string;
        Integer num;
        if (z2) {
            string = "";
        } else if (i2 > 0) {
            string = String.valueOf(i2);
        } else if (Intrinsics.e(this.f43930f, Boolean.TRUE)) {
            string = this.f43931g;
        } else {
            string = getContext().getString(in.swiggy.android.dls.p.add_button_default_text);
            string.getClass();
        }
        if (z) {
            if (i2 > this.b || z2) {
                setInAnimation(getContext(), in.swiggy.android.dls.d.slide_in_from_bottom_to_mid);
                setOutAnimation(getContext(), in.swiggy.android.dls.d.slide_out_from_mid_to_top);
            } else {
                setInAnimation(getContext(), in.swiggy.android.dls.d.slide_in_from_top_to_mid);
                setOutAnimation(getContext(), in.swiggy.android.dls.d.slide_out_from_mid_to_bottom);
            }
            if (!z2) {
                this.b = i2;
            }
            setText(string);
        } else {
            if (!z2) {
                this.b = i2;
            }
            setCurrentText(string);
        }
        if (this.b == 0 && (num = this.f43927c) != null) {
            b(num, this.f43929e, this.f43928d);
            return;
        }
        if (i2 <= 0 || this.f43927c == null) {
            return;
        }
        DlsTextView dlsTextView = this.f43932h;
        dlsTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        dlsTextView.setCompoundDrawablePadding(0);
        DlsTextView dlsTextView2 = this.f43933i;
        dlsTextView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        dlsTextView2.setCompoundDrawablePadding(0);
    }

    @NotNull
    public final DlsTextView getQuantityText1() {
        return this.f43932h;
    }

    @NotNull
    public final DlsTextView getQuantityText2() {
        return this.f43933i;
    }

    public final void setSwitcherText(@NotNull String str) {
        str.getClass();
        if (StringsKt.T(str)) {
            return;
        }
        this.f43930f = Boolean.TRUE;
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.f43931g = upperCase;
        if (this.b == 0) {
            this.f43932h.setText(upperCase);
        }
    }

    public final void setTextColor(@NotNull TextColor textColor) {
        textColor.getClass();
        this.f43932h.setTextColor(textColor);
        this.f43933i.setTextColor(textColor);
    }

    public final void setTextStyle(@NotNull TextStyle textStyle) {
        textStyle.getClass();
        this.f43932h.setTextStyle(textStyle);
        this.f43933i.setTextStyle(textStyle);
    }

    public final void setTextStyle(@NotNull TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        this.f43932h.setTextStyleV2(textStyleV2);
        this.f43933i.setTextStyleV2(textStyleV2);
    }
}
