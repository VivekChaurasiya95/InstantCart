package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.track;

import com.swiggy.gandalf.widgets.v2.CreativeType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    @NotNull
    public static final CreativeType valueOf(@NotNull CreativeType.Companion companion, @NotNull String str) {
        companion.getClass();
        str.getClass();
        CreativeType.CREATIVE_TYPE_INVALID creative_type_invalid = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        creative_type_invalid.getClass();
        if (!Intrinsics.e(str, "CREATIVE_TYPE_INVALID")) {
            CreativeType.CREATIVE_TYPE_IMAGE creative_type_image = CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE;
            creative_type_image.getClass();
            if (Intrinsics.e(str, "CREATIVE_TYPE_IMAGE")) {
                return creative_type_image;
            }
            CreativeType.CREATIVE_TYPE_LOTTE creative_type_lotte = CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE;
            creative_type_lotte.getClass();
            if (Intrinsics.e(str, "CREATIVE_TYPE_LOTTE")) {
                return creative_type_lotte;
            }
            CreativeType.CREATIVE_TYPE_VIDEO creative_type_video = CreativeType.CREATIVE_TYPE_VIDEO.INSTANCE;
            creative_type_video.getClass();
            if (Intrinsics.e(str, "CREATIVE_TYPE_VIDEO")) {
                return creative_type_video;
            }
            CreativeType.CREATIVE_TYPE_ICON creative_type_icon = CreativeType.CREATIVE_TYPE_ICON.INSTANCE;
            creative_type_icon.getClass();
            if (Intrinsics.e(str, "CREATIVE_TYPE_ICON")) {
                return creative_type_icon;
            }
        }
        return creative_type_invalid;
    }
}
