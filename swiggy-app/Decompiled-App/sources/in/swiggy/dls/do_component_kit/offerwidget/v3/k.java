package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.content.Context;
import android.text.TextUtils;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends DlsTextView {
    public in.swiggy.dls.do_component_kit.offerwidget.model.k D;
    public final CornerRadius E;
    public int F;
    public final Lazy G;
    public final Lazy H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, in.swiggy.dls.do_component_kit.offerwidget.model.k kVar, CornerRadius cornerRadius) {
        super(context, null, 2, null);
        context.getClass();
        this.D = kVar;
        this.E = cornerRadius;
        this.F = -1;
        this.G = LazyKt.lazy(new g(context, 3));
        this.H = LazyKt.lazy(new g(context, 4));
        setGravity(17);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(getPaddingHorizontalPx(), getPaddingVerticalPx(), getPaddingHorizontalPx(), getPaddingVerticalPx());
        setIncludeFontPadding(false);
    }

    private final int getPaddingHorizontalPx() {
        return ((Number) this.H.getF87262a()).intValue();
    }

    private final int getPaddingVerticalPx() {
        return ((Number) this.G.getF87262a()).intValue();
    }

    public final int getPosition() {
        return this.F;
    }

    public final in.swiggy.dls.do_component_kit.offerwidget.model.k getTabStyle() {
        return this.D;
    }

    public final void setPosition(int i2) {
        this.F = i2;
    }

    public final void setTabStyle(in.swiggy.dls.do_component_kit.offerwidget.model.k kVar) {
        this.D = kVar;
    }
}
