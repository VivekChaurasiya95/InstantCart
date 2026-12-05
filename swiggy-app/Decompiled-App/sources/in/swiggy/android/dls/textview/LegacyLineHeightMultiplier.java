package in.swiggy.android.dls.textview;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/dls/textview/LegacyLineHeightMultiplier;", "", "multiplier", "", "<init>", "(Ljava/lang/String;IF)V", "getMultiplier", "()F", "LINE_HEIGHT_MULTIPLIER_1", "LINE_HEIGHT_MULTIPLIER_1_32", "LINE_HEIGHT_MULTIPLIER_1_3", "LINE_HEIGHT_MULTIPLIER_1333", "LINE_HEIGHT_MULTIPLIER_1_28", "LINE_HEIGHT_MULTIPLIER_1_3143", "LINE_HEIGHT_MULTIPLIER_1_27", "LINE_HEIGHT_MULTIPLIER_1_26", "LINE_HEIGHT_MULTIPLIER_1_22", "LINE_HEIGHT_MULTIPLIER_1_375", "LINE_HEIGHT_MULTIPLIER_1_4", "LINE_HEIGHT_MULTIPLIER_1_5", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum LegacyLineHeightMultiplier {
    LINE_HEIGHT_MULTIPLIER_1(1.0f),
    LINE_HEIGHT_MULTIPLIER_1_32(1.32f),
    LINE_HEIGHT_MULTIPLIER_1_3(1.3f),
    LINE_HEIGHT_MULTIPLIER_1333(1.333f),
    LINE_HEIGHT_MULTIPLIER_1_28(1.28f),
    LINE_HEIGHT_MULTIPLIER_1_3143(1.4286f),
    LINE_HEIGHT_MULTIPLIER_1_27(1.27f),
    LINE_HEIGHT_MULTIPLIER_1_26(1.26f),
    LINE_HEIGHT_MULTIPLIER_1_22(1.22f),
    LINE_HEIGHT_MULTIPLIER_1_375(1.375f),
    LINE_HEIGHT_MULTIPLIER_1_4(1.4f),
    LINE_HEIGHT_MULTIPLIER_1_5(1.5f);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final float multiplier;

    LegacyLineHeightMultiplier(float f2) {
        this.multiplier = f2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final float getMultiplier() {
        return this.multiplier;
    }
}
