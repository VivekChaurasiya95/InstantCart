package com.google.mlkit.vision.common.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.k;
import com.google.mlkit.vision.common.InputImage;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapInStreamingChecker {
    private static final k zza = new k("StreamingFormatChecker", "");
    private final LinkedList zzb = new LinkedList();
    private long zzc = -1;

    public void check(@NonNull InputImage inputImage) {
        if (inputImage.getFormat() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.zzb.add(Long.valueOf(jElapsedRealtime));
        if (this.zzb.size() > 5) {
            this.zzb.removeFirst();
        }
        if (this.zzb.size() == 5) {
            Long l2 = (Long) this.zzb.peekFirst();
            c0.i(l2);
            if (jElapsedRealtime - l2.longValue() < 5000) {
                long j2 = this.zzc;
                if (j2 == -1 || jElapsedRealtime - j2 >= 5000) {
                    this.zzc = jElapsedRealtime;
                    zza.e("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
                }
            }
        }
    }
}
