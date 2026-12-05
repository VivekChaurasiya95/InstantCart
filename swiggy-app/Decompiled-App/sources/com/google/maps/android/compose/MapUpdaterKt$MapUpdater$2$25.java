package com.google.maps.android.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 176)
public final class MapUpdaterKt$MapUpdater$2$25 extends Lambda implements Function2<s, c, Unit> {
    public static final MapUpdaterKt$MapUpdater$2$25 b = new MapUpdaterKt$MapUpdater$2$25(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        s sVar = (s) obj;
        c cVar = (c) obj2;
        sVar.getClass();
        cVar.getClass();
        if (!Intrinsics.e(cVar, sVar.f23428e)) {
            sVar.f23428e.c(null);
            sVar.f23428e = cVar;
            cVar.c(sVar.f23425a);
        }
        return Unit.f87273a;
    }
}
