package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CreativeType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomBarPopupCardType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CreativeType creativeType = (CreativeType) obj;
        creativeType.getClass();
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE)) {
            return BottomBarPopupCardType.IMAGE;
        }
        return Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE) ? BottomBarPopupCardType.LOTTIE : BottomBarPopupCardType.INVALID;
    }
}
