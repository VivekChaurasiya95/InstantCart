package in.swiggy.android.instamart_widgets.pdp.offerpanel;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import in.swiggy.android.instamart_base.product.AdditionalInfo;
import in.swiggy.android.instamart_base.product.OfferPanel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OfferPanel f54793a;

    public /* synthetic */ c(OfferPanel offerPanel) {
        this.f54793a = offerPanel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String backgroundColor;
        View view = (View) obj;
        view.getClass();
        AdditionalInfo additionalInfo = this.f54793a.getAdditionalInfo();
        if (additionalInfo != null && (backgroundColor = additionalInfo.getBackgroundColor()) != null) {
            if (StringsKt.T(backgroundColor)) {
                backgroundColor = null;
            }
            if (backgroundColor != null) {
                if (in.swiggy.android.dlsutils.e.h(backgroundColor)) {
                    return Integer.valueOf(Color.parseColor(backgroundColor));
                }
                if (in.swiggy.android.dlsutils.e.i(backgroundColor)) {
                    Resources.Theme theme = view.getContext().getTheme();
                    theme.getClass();
                    int iO = m.O(theme, in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary"));
                    if (iO != 0) {
                        return Integer.valueOf(view.getContext().getColor(iO));
                    }
                }
            }
        }
        return null;
    }
}
