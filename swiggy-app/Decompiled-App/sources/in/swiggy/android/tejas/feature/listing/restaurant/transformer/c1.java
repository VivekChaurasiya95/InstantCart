package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Ribbon;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c1 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Ribbon ribbon = (Ribbon) obj;
        ribbon.getClass();
        if (Intrinsics.e(ribbon, new Ribbon(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null))) {
            return null;
        }
        RibbonInfo ribbonInfo = new RibbonInfo();
        ribbonInfo.mType = ribbon.getType();
        RibbonData ribbonData = new RibbonData();
        ribbonData.mText = ribbon.getText();
        ribbonData.mTextColorHex = ribbon.getText_color();
        ribbonData.mImageId = ribbon.getImage_id();
        ribbonData.mBackgroundColor = ribbon.getTop_background_color();
        ribbonData.mTailBackgroundColor = ribbon.getBottom_background_color();
        ribbonInfo.mRibbonData = ribbonData;
        return ribbonInfo;
    }
}
