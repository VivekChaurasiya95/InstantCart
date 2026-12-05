package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet;

import android.graphics.Color;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.validator.a {
    @Override // in.swiggy.android.tejas.validator.a
    public final boolean a(Object obj) {
        in.swiggy.android.tejas.feature.home.model.pageconfig.productexpiryalert.a aVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.productexpiryalert.a) obj;
        aVar.getClass();
        TextInfo textInfoH = aVar.h();
        try {
            Color.parseColor(textInfoH != null ? textInfoH.getTitleColor() : null);
            TextInfo textInfoH2 = aVar.h();
            try {
                Color.parseColor(textInfoH2 != null ? textInfoH2.getSubtitleColor() : null);
                try {
                    Color.parseColor(aVar.i());
                    return true;
                } catch (Exception e2) {
                    w.l("ColorUtils", e2);
                    return false;
                }
            } catch (Exception e3) {
                w.l("ColorUtils", e3);
                return false;
            }
        } catch (Exception e4) {
            w.l("ColorUtils", e4);
            return false;
        }
    }
}
