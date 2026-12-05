package in.swiggy.android.view;

import android.content.Context;
import android.util.AttributeSet;
import in.swiggy.android.commonsui.view.IconTextView;

/* JADX INFO: loaded from: classes7.dex */
public class VegIndicator extends IconTextView {
    public final int v;
    public final int w;
    public boolean x;

    public VegIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v = getContext().getColor(in.swiggy.android.commonsui.ui.f.veg_indicator);
        this.w = getContext().getColor(in.swiggy.android.commonsui.ui.f.non_veg_indicator);
        getContext().getColor(in.swiggy.android.commonsui.ui.f.egg_indicator);
        this.x = true;
        t();
    }

    public void setIsVeg(String str) {
        if (str == null) {
            return;
        }
        switch (str) {
            case "NONVEG":
            case "EGG":
                setTextColor(this.w);
                break;
            case "VEG":
                setTextColor(this.v);
                break;
        }
        invalidate();
    }

    public void setIsVegIcon(boolean z) {
        setFontIcon(!z ? 132 : 133);
    }

    public void setVegIcon(String str) {
        if (str != null) {
            switch (str) {
                case "NONVEG":
                case "EGG":
                    setFontIcon(132);
                    break;
                case "VEG":
                    setFontIcon(133);
                    break;
            }
        } else {
            setFontIcon(133);
        }
        invalidate();
    }

    public final void t() {
        setIsVeg(this.x);
        setTextColor(this.x ? this.v : this.w);
    }

    public VegIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.v = getContext().getColor(in.swiggy.android.commonsui.ui.f.veg_indicator);
        this.w = getContext().getColor(in.swiggy.android.commonsui.ui.f.non_veg_indicator);
        getContext().getColor(in.swiggy.android.commonsui.ui.f.egg_indicator);
        this.x = true;
        t();
    }

    public void setIsVeg(boolean z) {
        if (this.x != z) {
            this.x = z;
            setTextColor(z ? this.v : this.w);
            setIsVegIcon(z);
            invalidate();
        }
    }
}
