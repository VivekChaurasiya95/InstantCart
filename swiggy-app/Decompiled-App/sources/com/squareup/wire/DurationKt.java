package com.squareup.wire;

import j$.time.Duration;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0002\b\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006*\n\u0010\u0007\"\u00020\u00032\u00020\u0003¨\u0006\b"}, d2 = {"", "seconds", "nano", "j$/time/Duration", "Lcom/squareup/wire/Duration;", "durationOfSeconds", "(JJ)Lj$/time/Duration;", "Duration", "wire-runtime"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DurationKt {
    @NotNull
    public static final Duration durationOfSeconds(long j2, long j3) {
        Duration durationOfSeconds = Duration.ofSeconds(j2, j3);
        durationOfSeconds.getClass();
        return durationOfSeconds;
    }
}
