package com.google.maps.android.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PolylineKt$Polyline$3$1 extends Lambda implements Function2<x, Function1<? super com.google.android.gms.maps.model.g, ? extends Unit>, Unit> {
    public static final PolylineKt$Polyline$3$1 b = new PolylineKt$Polyline$3$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        x xVar = (x) obj;
        Function1 function1 = (Function1) obj2;
        xVar.getClass();
        function1.getClass();
        xVar.b = function1;
        return Unit.f87273a;
    }
}
