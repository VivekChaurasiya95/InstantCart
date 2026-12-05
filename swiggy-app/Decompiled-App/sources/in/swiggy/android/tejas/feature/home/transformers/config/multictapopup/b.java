package in.swiggy.android.tejas.feature.home.transformers.config.multictapopup;

import com.swiggy.gandalf.widgets.v2.RibbonAsset;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RibbonAsset ribbonAsset = (RibbonAsset) obj;
        ribbonAsset.getClass();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.b(ribbonAsset.getIcon(), ribbonAsset.getWidth(), ribbonAsset.getHeight());
    }
}
