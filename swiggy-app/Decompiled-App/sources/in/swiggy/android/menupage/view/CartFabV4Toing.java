package in.swiggy.android.menupage.view;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.res.m;
import androidx.databinding.h;
import com.robinhood.ticker.TickerView;
import in.swiggy.android.menupage.databinding.s;
import in.swiggy.android.menupage.i;
import in.swiggy.android.menupage.j;

/* JADX INFO: loaded from: classes6.dex */
public final class CartFabV4Toing extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f56801a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartFabV4Toing(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        a(context);
    }

    public final void a(Context context) {
        Typeface typefaceA;
        context.getClass();
        if (isInEditMode()) {
            LayoutInflater.from(getContext()).inflate(j.layout_cart_crouton_v4_toing, (ViewGroup) this, true);
        } else {
            this.f56801a = (s) h.d(LayoutInflater.from(context), j.layout_cart_crouton_v4_toing, this, true, null);
        }
        TickerView tickerView = (TickerView) findViewById(i.tv_ticker_price);
        if (tickerView == null || (typefaceA = m.a(context, in.swiggy.android.dls.j.gilroy_bold)) == null) {
            return;
        }
        tickerView.setTypeface(typefaceA);
    }

    public final s getMViewDataBindingV4() {
        return this.f56801a;
    }

    public final void setMViewDataBindingV4(s sVar) {
        this.f56801a = sVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartFabV4Toing(Context context) {
        super(context);
        context.getClass();
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartFabV4Toing(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        a(context);
    }
}
