package com.google.maps.android.compose;

import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PolygonKt$Polygon$3$6 extends Lambda implements Function2<w, List<? extends List<? extends LatLng>>, Unit> {
    public static final PolygonKt$Polygon$3$6 b = new PolygonKt$Polygon$3$6(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        w wVar = (w) obj;
        List list = (List) obj2;
        wVar.getClass();
        list.getClass();
        try {
            wVar.f23449a.f21306a.zzs(list);
            return Unit.f87273a;
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }
}
