package in.swiggy.android.tejas.commons.feature;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/DisplayStyle;", "", "<init>", "(Ljava/lang/String;I)V", "DISPLAY_STYLE_INVALID", "DISPLAY_STYLE_WITH_TEXT", "DISPLAY_STYLE_WITH_IMAGE_AND_TEXT", "DISPLAY_STYLE_WITH_TEXT_AND_PRICE", "DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE", "DISPLAY_STYLE_SWATCH", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DisplayStyle {
    DISPLAY_STYLE_INVALID,
    DISPLAY_STYLE_WITH_TEXT,
    DISPLAY_STYLE_WITH_IMAGE_AND_TEXT,
    DISPLAY_STYLE_WITH_TEXT_AND_PRICE,
    DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE,
    DISPLAY_STYLE_SWATCH;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
