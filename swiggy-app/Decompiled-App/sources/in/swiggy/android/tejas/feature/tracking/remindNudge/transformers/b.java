package in.swiggy.android.tejas.feature.tracking.remindNudge.transformers;

import com.swiggy.gandalf.widgets.v2.HalfCardSectionInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HalfCardSectionInfo halfCardSectionInfo = (HalfCardSectionInfo) obj;
        halfCardSectionInfo.getClass();
        if (Intrinsics.e(halfCardSectionInfo, new HalfCardSectionInfo(null, null, null, null, 15, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo(halfCardSectionInfo.getMessage(), halfCardSectionInfo.getImage_id(), halfCardSectionInfo.getTrailing_icon());
    }
}
