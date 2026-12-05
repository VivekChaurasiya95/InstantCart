package com.google.maps.android.compose;

import android.os.Parcel;
import android.os.RemoteException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 176)
public final class MapUpdaterKt$MapUpdater$2$3 extends Lambda implements Function2<s, String, Unit> {
    public static final MapUpdaterKt$MapUpdater$2$3 b = new MapUpdaterKt$MapUpdater$2$3(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        s sVar = (s) obj;
        String str = (String) obj2;
        sVar.getClass();
        com.google.android.gms.maps.g gVar = sVar.f23425a;
        gVar.getClass();
        try {
            com.google.android.gms.maps.internal.d dVar = gVar.f21190a;
            Parcel parcelZza = dVar.zza();
            parcelZza.writeString(str);
            dVar.zzc(61, parcelZza);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
        return Unit.f87273a;
    }
}
