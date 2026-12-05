package androidx.core.app;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y {
    public static AudioAttributes a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    public static AudioAttributes.Builder b() {
        return new AudioAttributes.Builder();
    }

    public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i2) {
        return builder.setContentType(i2);
    }

    public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i2) {
        return builder.setUsage(i2);
    }
}
