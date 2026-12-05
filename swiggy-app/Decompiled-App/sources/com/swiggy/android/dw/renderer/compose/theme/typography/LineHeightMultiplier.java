package com.swiggy.android.dw.renderer.compose.theme.typography;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/android/dw/renderer/compose/theme/typography/LineHeightMultiplier;", "", "multiplier", "", "<init>", "(Ljava/lang/String;IF)V", "getMultiplier", "()F", "LINE_HEIGHT_MULTIPLIER_1", "LINE_HEIGHT_MULTIPLIER_1_0833", "LINE_HEIGHT_MULTIPLIER_1_125", "LINE_HEIGHT_MULTIPLIER_1_1667", "LINE_HEIGHT_MULTIPLIER_1_2", "LINE_HEIGHT_MULTIPLIER_1_2_CAPTION", "LINE_HEIGHT_MULTIPLIER_1_0909", "LINE_HEIGHT_MULTIPLIER_1_2222", "LINE_HEIGHT_MULTIPLIER_1_2308", "LINE_HEIGHT_MULTIPLIER_1_2857", "LINE_HEIGHT_MULTIPLIER_1_3", "LINE_HEIGHT_MULTIPLIER_1_2941", "LINE_HEIGHT_MULTIPLIER_1_375", "renderer-compose-beta"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum LineHeightMultiplier {
    LINE_HEIGHT_MULTIPLIER_1(1.0f),
    LINE_HEIGHT_MULTIPLIER_1_0833(1.0833f),
    LINE_HEIGHT_MULTIPLIER_1_125(1.125f),
    LINE_HEIGHT_MULTIPLIER_1_1667(1.1667f),
    LINE_HEIGHT_MULTIPLIER_1_2(1.2f),
    LINE_HEIGHT_MULTIPLIER_1_2_CAPTION(1.2f),
    LINE_HEIGHT_MULTIPLIER_1_0909(1.0909f),
    LINE_HEIGHT_MULTIPLIER_1_2222(1.2222f),
    LINE_HEIGHT_MULTIPLIER_1_2308(1.2308f),
    LINE_HEIGHT_MULTIPLIER_1_2857(1.2857f),
    LINE_HEIGHT_MULTIPLIER_1_3(1.3f),
    LINE_HEIGHT_MULTIPLIER_1_2941(1.2941f),
    LINE_HEIGHT_MULTIPLIER_1_375(1.375f);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final float multiplier;

    LineHeightMultiplier(float f2) {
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
