package com.google.android.gms.ads.rewardedinterstitial;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.f;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static void load(@NonNull Context context, @NonNull String str, @NonNull f fVar, @NonNull b bVar) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "AdUnitId cannot be null.");
        c0.j(fVar, "AdRequest cannot be null.");
        c0.j(bVar, "LoadCallback cannot be null.");
        throw null;
    }

    public static void load(@NonNull Context context, @NonNull String str, @NonNull com.google.android.gms.ads.admanager.a aVar, @NonNull b bVar) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "AdUnitId cannot be null.");
        c0.j(aVar, "AdManagerAdRequest cannot be null.");
        throw null;
    }
}
