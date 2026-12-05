package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import androidx.core.content.res.m;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.i;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83070a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f83070a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int dimensionPixelSize;
        int i2 = this.f83070a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = OfferTabLayoutV1.U;
                Paint paint = new Paint();
                paint.setColor(in.swiggy.android.feature.logout.a.g0((Context) obj, f.colorBorderSecondary));
                return paint;
            case 1:
                int i4 = OfferTabLayoutV1.U;
                dimensionPixelSize = ((Context) obj).getResources().getDimensionPixelSize(h.spacing_medium);
                break;
            case 2:
                dimensionPixelSize = ((Context) obj).getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tab_bottom_padding);
                break;
            default:
                OfferItemV1 offerItemV1 = (OfferItemV1) obj;
                int i5 = OfferItemV1.f83041i;
                Resources resources = offerItemV1.getResources();
                int i6 = i.dls_ic_chevron_right_12dp;
                ThreadLocal threadLocal = m.f9736a;
                Drawable drawable = resources.getDrawable(i6, null);
                if (drawable == null) {
                    return null;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
                drawable.setBounds(0, 0, offerItemV1.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp), offerItemV1.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp));
                return drawable;
        }
        return Integer.valueOf(dimensionPixelSize);
    }
}
