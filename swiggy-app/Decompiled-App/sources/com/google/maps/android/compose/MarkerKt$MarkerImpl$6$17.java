package com.google.maps.android.compose;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzaj;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MarkerKt$MarkerImpl$6$17 extends Lambda implements Function2<u, String, Unit> {
    public static final MarkerKt$MarkerImpl$6$17 b = new MarkerKt$MarkerImpl$6$17(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        u uVar = (u) obj;
        String str = (String) obj2;
        uVar.getClass();
        zzaj zzajVar = uVar.b.f21305a;
        try {
            zzajVar.zzA(str);
            try {
                if (zzajVar.zzH()) {
                    try {
                        zzajVar.zzD();
                    } catch (RemoteException e2) {
                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                        return null;
                    }
                }
                return Unit.f87273a;
            } catch (RemoteException e3) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e3);
                return null;
            }
        } catch (RemoteException e4) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e4);
            return null;
        }
    }
}
