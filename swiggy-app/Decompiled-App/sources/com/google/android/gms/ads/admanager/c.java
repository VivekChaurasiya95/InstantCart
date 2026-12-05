package com.google.android.gms.ads.admanager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends com.google.android.gms.ads.interstitial.a {
    public static void load(@NonNull Context context, @NonNull String str, @NonNull a aVar, @NonNull d dVar) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "AdUnitId cannot be null.");
        c0.j(aVar, "AdManagerAdRequest cannot be null.");
        throw null;
    }
}
