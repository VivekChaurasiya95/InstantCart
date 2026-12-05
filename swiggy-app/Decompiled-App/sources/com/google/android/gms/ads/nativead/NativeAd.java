package com.google.android.gms.ads.nativead;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.m;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NativeAd {
    public abstract void destroy();

    public abstract m getMediaContent();

    public abstract void recordEvent(@NonNull Bundle bundle);

    public abstract Object zza();
}
