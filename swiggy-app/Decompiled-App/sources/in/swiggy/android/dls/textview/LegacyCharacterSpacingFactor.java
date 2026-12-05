package in.swiggy.android.dls.textview;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/dls/textview/LegacyCharacterSpacingFactor;", "", "factor", "", "<init>", "(Ljava/lang/String;IF)V", "getFactor", "()F", "CHARACTER_SPACING_FACTOR_MINUS_40", "CHARACTER_SPACING_FACTOR_MINUS_2_5", "CHARACTER_SPACING_FACTOR_MINUS_2_344", "CHARACTER_SPACING_FACTOR_MINUS_2_812", "CHARACTER_SPACING_FACTOR_4_16", "CHARACTER_SPACING_FACTOR_2_3475", "CHARACTER_SPACING_FACTOR_1_5625", "CHARACTER_SPACING_FACTOR_0_5", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum LegacyCharacterSpacingFactor {
    CHARACTER_SPACING_FACTOR_MINUS_40(-40.0f),
    CHARACTER_SPACING_FACTOR_MINUS_2_5(-2.5f),
    CHARACTER_SPACING_FACTOR_MINUS_2_344(-2.344f),
    CHARACTER_SPACING_FACTOR_MINUS_2_812(-2.812f),
    CHARACTER_SPACING_FACTOR_4_16(4.16f),
    CHARACTER_SPACING_FACTOR_2_3475(2.34375f),
    CHARACTER_SPACING_FACTOR_1_5625(1.5625f),
    CHARACTER_SPACING_FACTOR_0_5(0.5f);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final float factor;

    LegacyCharacterSpacingFactor(float f2) {
        this.factor = f2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final float getFactor() {
        return this.factor;
    }
}
