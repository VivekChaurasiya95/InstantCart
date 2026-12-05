package com.google.maps.android.compose;

import android.os.RemoteException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MarkerKt$MarkerImpl$6$19 extends Lambda implements Function2<u, Float, Unit> {
    public static final MarkerKt$MarkerImpl$6$19 b = new MarkerKt$MarkerImpl$6$19(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        u uVar = (u) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        uVar.getClass();
        try {
            uVar.b.f21305a.zzC(fFloatValue);
            return Unit.f87273a;
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }
}
