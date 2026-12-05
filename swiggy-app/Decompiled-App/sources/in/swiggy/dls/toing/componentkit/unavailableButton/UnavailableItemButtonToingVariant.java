package in.swiggy.dls.toing.componentkit.unavailableButton;

import android.content.Context;
import android.util.AttributeSet;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.toing.componentkit.b;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class UnavailableItemButtonToingVariant extends UnavailableItemButton {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnavailableItemButtonToingVariant(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        setTextColor(TextColor.TEXT_COLOR_ADD_BUTTON);
        setButtonBackgroundResource(b.toing_ck_unavailable_button_background);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnavailableItemButtonToingVariant(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
        attributeSet.getClass();
    }

    public /* synthetic */ UnavailableItemButtonToingVariant(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
