package com.swiggy.android.dw.renderer.compose.theme.typography;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/android/dw/renderer/compose/theme/typography/FontMultiplier;", "", "multiplier", "", "<init>", "(Ljava/lang/String;ID)V", "getMultiplier", "()D", "MULTIPLIER_2", "MULTIPLIER_1_5", "MULTIPLIER_1_25", "MULTIPLIER_1_125", "MULTIPLIER_1_0625", "MULTIPLIER_1", "MULTIPLIER_0_875", "MULTIPLIER_0_8125", "MULTIPLIER_0_6875", "MULTIPLIER_0_75", "MULTIPLIER_0_625", "renderer-compose-beta"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FontMultiplier {
    MULTIPLIER_2(2.0d),
    MULTIPLIER_1_5(1.5d),
    MULTIPLIER_1_25(1.25d),
    MULTIPLIER_1_125(1.125d),
    MULTIPLIER_1_0625(1.0625d),
    MULTIPLIER_1(1.0d),
    MULTIPLIER_0_875(0.875d),
    MULTIPLIER_0_8125(0.8125d),
    MULTIPLIER_0_6875(0.6875d),
    MULTIPLIER_0_75(0.75d),
    MULTIPLIER_0_625(0.625d);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final double multiplier;

    FontMultiplier(double d2) {
        this.multiplier = d2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final double getMultiplier() {
        return this.multiplier;
    }
}
