package com.google.accompanist.pager;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ldev/chrisbanes/snapper/b;", "layoutInfo", "", "startIndex", "targetIndex", "invoke", "(Ldev/chrisbanes/snapper/b;II)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PagerDefaults$singlePageSnapIndex$1 extends Lambda implements kotlin.jvm.functions.c {
    public static final PagerDefaults$singlePageSnapIndex$1 b = new PagerDefaults$singlePageSnapIndex$1(3);

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        dev.chrisbanes.snapper.b bVar = (dev.chrisbanes.snapper.b) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        bVar.getClass();
        return Integer.valueOf(r.d(r.d(iIntValue2, iIntValue - 1, iIntValue + 1), 0, bVar.f27390a.i().n - 1));
    }
}
