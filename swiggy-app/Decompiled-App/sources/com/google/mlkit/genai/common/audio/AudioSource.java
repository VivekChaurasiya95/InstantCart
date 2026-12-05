package com.google.mlkit.genai.common.audio;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class AudioSource {
    private final ParcelFileDescriptor zza;

    private AudioSource(ParcelFileDescriptor parcelFileDescriptor) {
        this.zza = parcelFileDescriptor;
    }

    @NonNull
    public static AudioSource fromMic() {
        return new AudioSource(null);
    }

    @NonNull
    public static AudioSource fromPfd(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        return new AudioSource(parcelFileDescriptor);
    }

    public ParcelFileDescriptor getPfd() {
        return this.zza;
    }
}
