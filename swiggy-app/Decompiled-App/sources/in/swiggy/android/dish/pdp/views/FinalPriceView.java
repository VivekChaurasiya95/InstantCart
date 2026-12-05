package in.swiggy.android.dish.pdp.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dish.g;
import in.swiggy.android.dish.h;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class FinalPriceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DlsTextView f43773a;
    public final DlsTextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinalPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        setOrientation(0);
        LayoutInflater.from(context).inflate(h.view_final_price, this);
        View viewFindViewById = findViewById(g.final_price_text);
        viewFindViewById.getClass();
        this.f43773a = (DlsTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(g.final_price_label);
        viewFindViewById2.getClass();
        this.b = (DlsTextView) viewFindViewById2;
    }

    public final void setFinalPrice(String str) {
        this.f43773a.setText(str);
    }

    public final void setLabelText(String str) {
        DlsTextView dlsTextView = this.b;
        dlsTextView.setText(str);
        dlsTextView.setVisibility(str == null || StringsKt.T(str) ? 8 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FinalPriceView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ FinalPriceView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
