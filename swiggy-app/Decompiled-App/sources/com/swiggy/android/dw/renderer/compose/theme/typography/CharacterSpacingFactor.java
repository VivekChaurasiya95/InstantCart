package com.swiggy.android.dw.renderer.compose.theme.typography;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/swiggy/android/dw/renderer/compose/theme/typography/CharacterSpacingFactor;", "", "factor", "", "<init>", "(Ljava/lang/String;IF)V", "getFactor", "()F", "CHARACTER_SPACING_FACTOR_MINUS_40", "CHARACTER_SPACING_FACTOR_MINUS_50", "CHARACTER_SPACING_FACTOR_MINUS_80", "CHARACTER_SPACING_FACTOR_MINUS_90", "CHARACTER_SPACING_FACTOR_MINUS_85", "CHARACTER_SPACING_FACTOR_MINUS_93_333", "CHARACTER_SPACING_FACTOR_MINUS_59_09", "CHARACTER_SPACING_FACTOR_MINUS_8", "CHARACTER_SPACING_FACTOR_0_00001", "CHARACTER_SPACING_FACTOR_33_28", "CHARACTER_SPACING_FACTOR_25", "CHARACTER_SPACING_FACTOR_20", "renderer-compose-beta"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum CharacterSpacingFactor {
    CHARACTER_SPACING_FACTOR_MINUS_40(-40.0f),
    CHARACTER_SPACING_FACTOR_MINUS_50(-50.0f),
    CHARACTER_SPACING_FACTOR_MINUS_80(-80.0f),
    CHARACTER_SPACING_FACTOR_MINUS_90(-90.0f),
    CHARACTER_SPACING_FACTOR_MINUS_85(-85.0f),
    CHARACTER_SPACING_FACTOR_MINUS_93_333(-93.333f),
    CHARACTER_SPACING_FACTOR_MINUS_59_09(-59.09f),
    CHARACTER_SPACING_FACTOR_MINUS_8(8.0f),
    CHARACTER_SPACING_FACTOR_0_00001(10000.0f),
    CHARACTER_SPACING_FACTOR_33_28(33.28f),
    CHARACTER_SPACING_FACTOR_25(25.0f),
    CHARACTER_SPACING_FACTOR_20(20.0f);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final float factor;

    CharacterSpacingFactor(float f2) {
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
