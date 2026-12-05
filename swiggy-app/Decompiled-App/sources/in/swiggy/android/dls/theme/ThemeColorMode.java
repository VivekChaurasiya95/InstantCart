package in.swiggy.android.dls.theme;

import in.swiggy.android.tejas.oldapi.models.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/dls/theme/ThemeColorMode;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/android/dls/theme/a", "Light", "Dark", c.ITEM_LINK_POP, "InstamartLight", "InstamartDark", "TOING", "GiftingLight", "DigitalMenuBrandBlue", "DigitalMenuBrandGreen", "DigitalMenuBrandOrange", "DigitalMenuBrandBlack", "GourmetDark", "DineoutLight", "DineoutDark", "AIP", "FoodGenAITheme", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ThemeColorMode {
    Light,
    Dark,
    POP,
    InstamartLight,
    InstamartDark,
    TOING,
    GiftingLight,
    DigitalMenuBrandBlue,
    DigitalMenuBrandGreen,
    DigitalMenuBrandOrange,
    DigitalMenuBrandBlack,
    GourmetDark,
    DineoutLight,
    DineoutDark,
    AIP,
    FoodGenAITheme;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final a Companion = new a();

    @NotNull
    private static final ThemeColorMode[] VALUES = values();

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final ThemeColorMode[] getVALUES() {
        Companion.getClass();
        return VALUES;
    }
}
