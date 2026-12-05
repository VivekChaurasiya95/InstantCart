package com.google.maps.android.compose;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 176)
public final class MapUpdaterKt$MapUpdater$2$2 extends Lambda implements Function2<s, LayoutDirection, Unit> {
    public static final MapUpdaterKt$MapUpdater$2$2 b = new MapUpdaterKt$MapUpdater$2$2(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        s sVar = (s) obj;
        LayoutDirection layoutDirection = (LayoutDirection) obj2;
        sVar.getClass();
        layoutDirection.getClass();
        sVar.f23427d = layoutDirection;
        return Unit.f87273a;
    }
}
