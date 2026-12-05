package in.swiggy.dls.do_component_kit.pagesection.ui;

import android.content.Context;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.o;
import in.swiggy.dls.do_component_kit.offerwidget.model.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends DlsTextView {
    public k D;
    public int E;
    public final Lazy F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, k kVar) {
        super(context, null, 2, null);
        context.getClass();
        this.D = kVar;
        this.E = -1;
        this.F = LazyKt.lazy(new o(context, 3));
        setGravity(17);
        setMaxLines(1);
        setEllipsize(null);
        setIncludeFontPadding(false);
        setBackgroundColor(0);
        setPadding(getHorizontalPaddingPx(), 0, getHorizontalPaddingPx(), 0);
    }

    private final int getHorizontalPaddingPx() {
        return ((Number) this.F.getF87262a()).intValue();
    }

    public final int getPosition() {
        return this.E;
    }

    public final k getTabStyle() {
        return this.D;
    }

    public final void setPosition(int i2) {
        this.E = i2;
    }

    public final void setTabStyle(k kVar) {
        this.D = kVar;
    }
}
