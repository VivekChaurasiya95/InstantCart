package com.swiggy.android.dw.renderer.compose.theme.typography;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/swiggy/android/dw/renderer/compose/theme/typography/SizeMultiplier;", "", "baseSize", "", "<init>", "(Ljava/lang/String;II)V", "getBaseSize", "()I", "SMALL_MOBILE_MULTIPLIER", "MEDIUM_MOBILE_MULTIPLIER", "LARGE_MOBILE_MULTIPLIER", "renderer-compose-beta"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum SizeMultiplier {
    SMALL_MOBILE_MULTIPLIER(14),
    MEDIUM_MOBILE_MULTIPLIER(16),
    LARGE_MOBILE_MULTIPLIER(17);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final int baseSize;

    SizeMultiplier(int i2) {
        this.baseSize = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getBaseSize() {
        return this.baseSize;
    }
}
