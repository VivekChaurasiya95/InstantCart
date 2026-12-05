package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import androidx.annotation.NonNull;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzxn {
    public static zzxn zzg(@NonNull Iterable iterable, int i2, int i3, float f2) {
        Iterator it = iterable.iterator();
        int iMax = 0;
        int iMin = i2;
        int iMin2 = i3;
        int iMax2 = 0;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            iMin = Math.min(iMin, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax = Math.max(iMax, point.x);
            iMax2 = Math.max(iMax2, point.y);
        }
        float f3 = i2;
        float f4 = i3;
        return new zzxg((iMin + b.DEFAULT_ASPECT_RATIO) / f3, (iMin2 + b.DEFAULT_ASPECT_RATIO) / f4, (iMax + b.DEFAULT_ASPECT_RATIO) / f3, (iMax2 + b.DEFAULT_ASPECT_RATIO) / f4, b.DEFAULT_ASPECT_RATIO);
    }

    public abstract float zza();

    public abstract float zzb();

    public abstract float zzc();

    public abstract float zzd();

    public abstract float zze();

    public final float zzf() {
        if (!zzh()) {
            return b.DEFAULT_ASPECT_RATIO;
        }
        return (zzd() - zze()) * (zzb() - zzc());
    }

    public final boolean zzh() {
        return zzc() >= b.DEFAULT_ASPECT_RATIO && zzc() < zzb() && zzb() <= 1.0f && zze() >= b.DEFAULT_ASPECT_RATIO && zze() < zzd() && zzd() <= 1.0f;
    }
}
