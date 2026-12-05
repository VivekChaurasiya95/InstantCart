package com.squareup.wire.internal;

import com.newrelic.agent.android.util.Constants;
import j$.time.Duration;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/squareup/wire/internal/DurationJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "j$/time/Duration", "Lcom/squareup/wire/Duration;", "<init>", "()V", "value", "", "toStringOrNumber", "(Lj$/time/Duration;)Ljava/lang/String;", "fromString", "(Ljava/lang/String;)Lj$/time/Duration;", "wire-runtime"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DurationJsonFormatter implements JsonFormatter<Duration> {

    @NotNull
    public static final DurationJsonFormatter INSTANCE = new DurationJsonFormatter();

    private DurationJsonFormatter() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.internal.JsonFormatter
    @NotNull
    public Duration fromString(@NotNull String value) {
        int i2;
        value.getClass();
        int iQ = StringsKt.Q(value, 's', 0, 6);
        if (iQ != value.length() - 1) {
            throw new NumberFormatException();
        }
        int iQ2 = StringsKt.Q(value, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
        if (iQ2 == -1) {
            Duration durationOfSeconds = Duration.ofSeconds(Long.parseLong(value.substring(0, iQ)));
            durationOfSeconds.getClass();
            return durationOfSeconds;
        }
        long j2 = Long.parseLong(value.substring(0, iQ2));
        int i3 = iQ2 + 1;
        long j3 = Long.parseLong(value.substring(i3, iQ));
        if (x.x(value, "-", false)) {
            j3 = -j3;
        }
        int i4 = iQ - i3;
        int i5 = i4;
        while (true) {
            if (i5 >= 9) {
                break;
            }
            j3 *= 10;
            i5++;
        }
        for (i2 = 9; i2 < i4; i2++) {
            j3 /= 10;
        }
        Duration durationOfSeconds2 = Duration.ofSeconds(j2, j3);
        durationOfSeconds2.getClass();
        return durationOfSeconds2;
    }

    @Override // com.squareup.wire.internal.JsonFormatter
    @NotNull
    public String toStringOrNumber(@NotNull Duration value) {
        String str;
        value.getClass();
        long seconds = value.getSeconds();
        int nano = value.getNano();
        if (seconds < 0) {
            if (seconds == Long.MIN_VALUE) {
                str = "-922337203685477580";
                seconds = 8;
            } else {
                seconds = -seconds;
                str = "-";
            }
            if (nano != 0) {
                seconds--;
                nano = 1000000000 - nano;
            }
        } else {
            str = "";
        }
        if (nano == 0) {
            return String.format("%s%ds", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds)}, 2));
        }
        if (nano % 1000000 == 0) {
            return String.format("%s%d.%03ds", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds), Long.valueOf(((long) nano) / Constants.Network.MAX_PAYLOAD_SIZE)}, 3));
        }
        return nano % 1000 == 0 ? String.format("%s%d.%06ds", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds), Long.valueOf(((long) nano) / 1000)}, 3)) : String.format("%s%d.%09ds", Arrays.copyOf(new Object[]{str, Long.valueOf(seconds), Long.valueOf(nano)}, 3));
    }
}
