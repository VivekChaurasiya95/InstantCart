package in.swiggy.android.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import in.swiggy.android.commonsui.view.fonts.Font;

/* JADX INFO: loaded from: classes7.dex */
public final class SwiggyButton extends AppCompatButton {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        if (isInEditMode()) {
            return;
        }
        a(attributeSet);
    }

    public final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.SwiggyButton);
            typedArrayObtainStyledAttributes.getClass();
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyButton_swiggyFont)) {
                Font font = Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.SwiggyButton_swiggyFont, Font.Regular.ordinal())];
                Context context = getContext();
                context.getClass();
                setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(context, font));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyButton(Context context) {
        super(context);
        context.getClass();
        isInEditMode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        if (isInEditMode()) {
            return;
        }
        a(attributeSet);
    }
}
