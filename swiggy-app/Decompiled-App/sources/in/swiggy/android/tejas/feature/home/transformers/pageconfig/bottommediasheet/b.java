package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.CreativeType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CreativeType creativeType = (CreativeType) obj;
        creativeType.getClass();
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE)) {
            return MediaCreativeType.Image;
        }
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE)) {
            return MediaCreativeType.Lottie;
        }
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_VIDEO.INSTANCE)) {
            return MediaCreativeType.Video;
        }
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_ICON.INSTANCE)) {
            return MediaCreativeType.Icon;
        }
        if (creativeType instanceof CreativeType.Unrecognized) {
            return MediaCreativeType.Unrecognized;
        }
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            return MediaCreativeType.Invalid;
        }
        p.j();
        return null;
    }
}
