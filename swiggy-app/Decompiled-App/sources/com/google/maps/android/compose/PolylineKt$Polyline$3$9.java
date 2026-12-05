package com.google.maps.android.compose;

import android.os.RemoteException;
import com.google.android.gms.maps.model.Cap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PolylineKt$Polyline$3$9 extends Lambda implements Function2<x, Cap, Unit> {
    public static final PolylineKt$Polyline$3$9 b = new PolylineKt$Polyline$3$9(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        x xVar = (x) obj;
        Cap cap = (Cap) obj2;
        xVar.getClass();
        cap.getClass();
        try {
            xVar.f23450a.f21307a.zzy(cap);
            return Unit.f87273a;
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }
}
