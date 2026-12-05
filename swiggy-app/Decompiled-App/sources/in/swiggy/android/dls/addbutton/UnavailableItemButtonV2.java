package in.swiggy.android.dls.addbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class UnavailableItemButtonV2 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.o f43936a;
    public w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ItemEmphasis f43937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnavailableItemButtonV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, UnavailableItemButtonV2$binding$1.b);
        aVarO.getClass();
        this.f43936a = (in.swiggy.android.dls.databinding.o) aVarO;
        this.b = u.f43985c;
        ItemEmphasis itemEmphasis = ItemEmphasis.HIGH;
        this.f43937c = itemEmphasis;
        this.f43938d = getDefaultLabel();
        int[] iArr = in.swiggy.android.dls.r.ItemButton;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        setButtonSize(typedArrayObtainStyledAttributes.getInt(in.swiggy.android.dls.r.ItemButton_itemButtonSizeV2, 0));
        setItemEmphasis(typedArrayObtainStyledAttributes.getInt(in.swiggy.android.dls.r.ItemButton_itemButtonEmphasis, 0) != 0 ? ItemEmphasis.LOW : itemEmphasis);
        setLabel(typedArrayObtainStyledAttributes.getString(in.swiggy.android.dls.r.ItemButton_itemButtonLabel));
        setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final String getDefaultLabel() {
        String string = getResources().getString(in.swiggy.android.dls.p.add_button_unavailable);
        string.getClass();
        return string;
    }

    private final void setButtonSize(int i2) {
        w wVar;
        if (i2 == 0) {
            wVar = u.f43985c;
        } else if (i2 == 1) {
            wVar = r.f43982c;
        } else if (i2 != 2) {
            wVar = i2 != 3 ? u.f43985c : p.f43980c;
        } else {
            wVar = q.f43981c;
        }
        setButtonSize(wVar);
    }

    private final void setEmphasis(ItemEmphasis itemEmphasis) {
        int i2 = y.f43989a[itemEmphasis.ordinal()];
        if (i2 == 1) {
            setBackgroundResource(in.swiggy.android.dls.i.unavailable_button_background);
        } else if (i2 == 2) {
            setBackgroundResource(0);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    @NotNull
    public final w getButtonSize() {
        return this.b;
    }

    @NotNull
    public final ItemEmphasis getItemEmphasis() {
        return this.f43937c;
    }

    public final String getLabel() {
        return this.f43938d;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (!Intrinsics.e(this.b, p.f43980c)) {
            i2 = View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(this.b.f43987a), 1073741824);
        }
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(this.b.b), 1073741824));
    }

    public final void setItemEmphasis(@NotNull ItemEmphasis itemEmphasis) {
        itemEmphasis.getClass();
        this.f43937c = itemEmphasis;
        setEmphasis(itemEmphasis);
    }

    public final void setLabel(String str) {
        if (Intrinsics.e(this.f43938d, str)) {
            return;
        }
        if (str == null) {
            str = getDefaultLabel();
        }
        this.f43938d = str;
        setContentDescription(str);
        this.f43936a.b.setText(this.f43938d);
    }

    public final void setTextColor(@NotNull TextColor textColor) {
        textColor.getClass();
        this.f43936a.b.setTextColor(textColor);
    }

    public final void setTextStyleV2(@NotNull TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        this.f43936a.b.setTextStyleV2(textStyleV2);
    }

    public final void setButtonSize(@NotNull w wVar) {
        wVar.getClass();
        if (Intrinsics.e(this.b, wVar)) {
            return;
        }
        this.b = wVar;
        requestLayout();
    }
}
