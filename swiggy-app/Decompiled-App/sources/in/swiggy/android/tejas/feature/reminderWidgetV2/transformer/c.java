package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.CreativeType;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.MediaCreativeTypeInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CreativeType creativeType = (CreativeType) obj;
        creativeType.getClass();
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE)) {
            return MediaCreativeTypeInfo.Image;
        }
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE)) {
            return MediaCreativeTypeInfo.Lottie;
        }
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_VIDEO.INSTANCE)) {
            return MediaCreativeTypeInfo.Video;
        }
        if (Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_ICON.INSTANCE)) {
            return MediaCreativeTypeInfo.Icon;
        }
        return Intrinsics.e(creativeType, CreativeType.CREATIVE_TYPE_INVALID.INSTANCE) ? MediaCreativeTypeInfo.Invalid : MediaCreativeTypeInfo.Invalid;
    }
}
