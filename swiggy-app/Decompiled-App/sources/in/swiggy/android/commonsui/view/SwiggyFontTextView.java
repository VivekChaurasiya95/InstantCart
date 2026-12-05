package in.swiggy.android.commonsui.view;

import android.app.Application;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.Font;

/* JADX INFO: loaded from: classes4.dex */
public class SwiggyFontTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Application f32748h;

    public SwiggyFontTextView(Context context) {
        super(context);
        if (isInEditMode()) {
            return;
        }
        q(null);
    }

    public final void q(AttributeSet attributeSet) {
        if (this.f32748h != null) {
            this.f32748h = (Application) getContext().getApplicationContext();
        }
        setWillNotDraw(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.SwiggyFontTextView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyFontTextView_swiggyFont)) {
                setTypeface(Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.SwiggyFontTextView_swiggyFont, Font.Regular.ordinal())]);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i2) {
        super.setTextAppearance(getContext(), i2);
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i2, in.swiggy.android.commonsui.ui.p.SwiggyFontTextView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyFontTextView_swiggyFont)) {
                setTypeface(Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.SwiggyFontTextView_swiggyFont, Font.Regular.ordinal())]);
            }
        } catch (Throwable th) {
            w.l("SwiggyFontTextView", th);
        }
    }

    public void setTypeface(Font font) {
        setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(getContext(), font));
    }

    public SwiggyFontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        q(attributeSet);
    }

    public SwiggyFontTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        if (isInEditMode()) {
            return;
        }
        q(attributeSet);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i2, in.swiggy.android.commonsui.ui.p.SwiggyFontTextView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyFontTextView_swiggyFont)) {
                setTypeface(Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.SwiggyFontTextView_swiggyFont, Font.Regular.ordinal())]);
            }
        } catch (Throwable th) {
            w.l("SwiggyFontTextView", th);
        }
    }
}
