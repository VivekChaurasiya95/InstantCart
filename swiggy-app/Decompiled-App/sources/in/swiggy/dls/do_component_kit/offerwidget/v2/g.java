package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.do_component_kit.offerwidget.model.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends DlsTextView {
    public k D;
    public final CornerRadius E;
    public int F;
    public final Lazy G;
    public final Lazy H;
    public in.swiggy.android.dls.imageloading.e I;
    public in.swiggy.android.dls.imageloading.e J;
    public in.swiggy.android.dls.imageloading.e K;
    public String L;
    public OfferTabV2$TabState M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, k kVar, CornerRadius cornerRadius) {
        super(context, null, 2, null);
        context.getClass();
        this.D = kVar;
        this.E = cornerRadius;
        this.F = -1;
        this.G = LazyKt.lazy(new d(context, 3));
        this.H = LazyKt.lazy(new d(context, 4));
        this.L = "";
        this.M = OfferTabV2$TabState.UNSELECTED;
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

    private final String getTitleForDisplay() {
        if (this.L.length() > 0) {
            return this.L;
        }
        CharSequence text = getText();
        return (text == null || text.length() <= 0) ? "" : StringsKt.u0(x.t(getText().toString(), "%", "", false)).toString();
    }

    public final void D(int i2, Integer num) {
        Float f2;
        CornerRadius cornerRadius = this.E;
        float fC = androidx.compose.ui.contentcapture.b.c((cornerRadius == null || (f2 = cornerRadius.f79598a) == null) ? 30.0f : f2.floatValue(), getContext());
        int dimensionPixelSize = num != null ? getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_1dp) : 0;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(fC);
        if (num != null && dimensionPixelSize > 0) {
            gradientDrawable.setStroke(dimensionPixelSize, num.intValue());
        }
        setBackgroundDrawable(gradientDrawable);
    }

    public final boolean E() {
        return (this.I == null && this.J == null && this.K == null) ? false : true;
    }

    public final void F() {
        Pair pair;
        in.swiggy.android.dls.imageloading.e eVar;
        h hVar;
        if (E()) {
            int i2 = f.f83110a[this.M.ordinal()];
            if (i2 == 1) {
                pair = new Pair(Boolean.TRUE, Boolean.FALSE);
            } else if (i2 == 2) {
                Boolean bool = Boolean.FALSE;
                pair = new Pair(bool, bool);
            } else {
                if (i2 != 3) {
                    p.j();
                    return;
                }
                pair = new Pair(Boolean.FALSE, Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) pair.f87263a).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair.b).booleanValue();
            if (E()) {
                String titleForDisplay = getTitleForDisplay();
                if (titleForDisplay.length() == 0) {
                    return;
                }
                if (zBooleanValue2) {
                    eVar = this.K;
                } else if (!zBooleanValue || (eVar = this.I) == null) {
                    eVar = this.J;
                }
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
                androidx.compose.ui.contentcapture.b.k(this, (eVar == null || (hVar = eVar.b) == null) ? null : hVar.b(dimensionPixelSize, dimensionPixelSize, eVar.f45173a), titleForDisplay);
            }
        }
    }

    public final int getPosition() {
        return this.F;
    }

    public final k getTabStyle() {
        return this.D;
    }

    public final void setPosition(int i2) {
        this.F = i2;
    }

    public final void setTabStyle(k kVar) {
        this.D = kVar;
    }
}
