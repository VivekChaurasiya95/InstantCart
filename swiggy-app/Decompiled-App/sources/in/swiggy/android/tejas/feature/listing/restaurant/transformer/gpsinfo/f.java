package in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo;

import com.swiggy.presentation.food.v2.RecordInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RecordData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RecordInfo recordInfo = (RecordInfo) obj;
        recordInfo.getClass();
        if (Intrinsics.e(recordInfo, new RecordInfo(null, null, null, 7, null))) {
            return null;
        }
        return new RecordData(recordInfo.getValue_(), recordInfo.getFont_color());
    }
}
