package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.Dimensions;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuDimensions;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Dimensions dimensions = (Dimensions) obj;
        dimensions.getClass();
        return new MartMenuDimensions(dimensions.getLength_in_cm(), dimensions.getWidth_in_cm(), dimensions.getHeight_in_cm(), dimensions.getVolume_in_cc());
    }
}
