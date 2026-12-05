package com.google.accompanist.pager;

import androidx.compose.runtime.saveable.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Lcom/google/accompanist/pager/e;", "it", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Lcom/google/accompanist/pager/e;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PagerState$Companion$Saver$1 extends Lambda implements Function2<l, e, List<? extends Object>> {
    public static final PagerState$Companion$Saver$1 b = new PagerState$Companion$Saver$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        e eVar = (e) obj2;
        ((l) obj).getClass();
        eVar.getClass();
        return z.c(Integer.valueOf(eVar.h()));
    }
}
