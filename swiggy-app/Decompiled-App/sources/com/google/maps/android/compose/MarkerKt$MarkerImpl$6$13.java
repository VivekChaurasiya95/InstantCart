package com.google.maps.android.compose;

import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MarkerKt$MarkerImpl$6$13 extends Lambda implements Function2<u, LatLng, Unit> {
    public static final MarkerKt$MarkerImpl$6$13 b = new MarkerKt$MarkerImpl$6$13(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        u uVar = (u) obj;
        LatLng latLng = (LatLng) obj2;
        uVar.getClass();
        latLng.getClass();
        uVar.b.e(latLng);
        return Unit.f87273a;
    }
}
