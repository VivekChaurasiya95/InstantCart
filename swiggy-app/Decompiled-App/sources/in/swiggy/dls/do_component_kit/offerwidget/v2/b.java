package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.core.content.res.m;
import in.swiggy.android.dls.i;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83106a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ b(int i2, ViewGroup viewGroup) {
        this.f83106a = i2;
        this.b = viewGroup;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f83106a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                OfferItemV2 offerItemV2 = (OfferItemV2) viewGroup;
                int i3 = OfferItemV2.f83078j;
                Resources resources = offerItemV2.getResources();
                int i4 = i.dls_ic_chevron_right_12dp;
                ThreadLocal threadLocal = m.f9736a;
                Drawable drawable = resources.getDrawable(i4, null);
                if (drawable == null) {
                    return null;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
                drawable.setBounds(0, 0, offerItemV2.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp), offerItemV2.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp));
                return drawable;
            default:
                return OfferPanelV2.c((OfferPanelV2) viewGroup);
        }
    }
}
