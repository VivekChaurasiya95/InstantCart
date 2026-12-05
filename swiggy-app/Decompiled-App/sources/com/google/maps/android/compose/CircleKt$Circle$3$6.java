package com.google.maps.android.compose;

import android.os.RemoteException;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CircleKt$Circle$3$6 extends Lambda implements Function2<e, a0, Unit> {
    public static final CircleKt$Circle$3$6 b = new CircleKt$Circle$3$6(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        e eVar = (e) obj;
        long j2 = ((a0) obj2).f7017a;
        eVar.getClass();
        com.google.android.gms.maps.model.c cVar = eVar.f23404a;
        try {
            cVar.f21301a.zzs(i0.o(j2));
            return Unit.f87273a;
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }
}
