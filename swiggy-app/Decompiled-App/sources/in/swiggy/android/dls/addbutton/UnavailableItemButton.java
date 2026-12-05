package in.swiggy.android.dls.addbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class UnavailableItemButton extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.n f43934a;
    public ItemButtonSize b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43935c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnavailableItemButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f43934a = (in.swiggy.android.dls.databinding.n) androidx.work.impl.utils.a.o(this, UnavailableItemButton$inflateUnavailableItemButtonBinding$1.b);
        this.b = ItemButtonSize.NORMAL;
        this.f43935c = getDefaultLabel();
        setButtonBackgroundResource(in.swiggy.android.dls.i.unavailable_button_background);
        int[] iArr = in.swiggy.android.dls.r.ItemButton;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        ItemButtonSize.Companion.getClass();
        setButtonSize(ItemButtonSize.VALUES[typedArrayObtainStyledAttributes.getInt(in.swiggy.android.dls.r.ItemButton_itemButtonSize, 0)]);
        setLabel(typedArrayObtainStyledAttributes.getString(in.swiggy.android.dls.r.ItemButton_itemButtonLabel));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final String getDefaultLabel() {
        String string = getResources().getString(in.swiggy.android.dls.p.add_button_unavailable);
        string.getClass();
        return string;
    }

    @NotNull
    public final ItemButtonSize getButtonSize() {
        return this.b;
    }

    public final String getLabel() {
        return this.f43935c;
    }

    @NotNull
    public final DlsTextView getUnavailableText() {
        return this.f43934a.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(this.b.getWidth()), 1073741824), View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(this.b.getHeight()), 1073741824));
    }

    public void setButtonBackgroundResource(int i2) {
        setBackgroundResource(i2);
    }

    public final void setButtonSize(@NotNull ItemButtonSize itemButtonSize) {
        itemButtonSize.getClass();
        if (this.b != itemButtonSize) {
            this.b = itemButtonSize;
            setTextStyle(itemButtonSize);
            setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
            requestLayout();
        }
    }

    public final void setLabel(String str) {
        if (Intrinsics.e(this.f43935c, str)) {
            return;
        }
        if (str == null) {
            str = getDefaultLabel();
        }
        this.f43935c = str;
        setContentDescription(str);
        getUnavailableText().setText(this.f43935c);
    }

    public void setTextColor(@NotNull TextColor textColor) {
        textColor.getClass();
        getUnavailableText().setTextColor(textColor);
    }

    public void setTextStyle(@NotNull ItemButtonSize itemButtonSize) {
        itemButtonSize.getClass();
        int i2 = x.f43988a[itemButtonSize.ordinal()];
        if (i2 == 1) {
            getUnavailableText().setTextStyle(TextStyle.BODY3_REGULAR);
        } else if (i2 == 2 || i2 == 3) {
            getUnavailableText().setTextStyle(TextStyle.CAPTION_TEXT);
        } else {
            androidx.work.impl.model.p.j();
        }
    }
}
