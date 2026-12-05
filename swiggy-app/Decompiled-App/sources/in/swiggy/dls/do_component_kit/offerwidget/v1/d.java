package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.content.Context;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends DlsTextView {
    public int D;
    public final Lazy E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context, null, 2, null);
        context.getClass();
        this.D = -1;
        this.E = LazyKt.lazy(new c(context, 2));
        setTextStyle(TextStyle.BODY1_MEDIUM);
        setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        setGravity(81);
        setPadding(0, 0, 0, getBottomPaddingPx());
    }

    private final int getBottomPaddingPx() {
        return ((Number) this.E.getF87262a()).intValue();
    }

    public final int getPosition() {
        return this.D;
    }

    public final void setPosition(int i2) {
        this.D = i2;
    }
}
