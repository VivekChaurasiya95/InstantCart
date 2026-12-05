package com.google.accompanist.pager;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "it", "Lcom/google/accompanist/pager/e;", "invoke", "(Ljava/util/List;)Lcom/google/accompanist/pager/e;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PagerState$Companion$Saver$2 extends Lambda implements Function1<List<? extends Object>, e> {
    public static final PagerState$Companion$Saver$2 b = new PagerState$Companion$Saver$2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        list.getClass();
        Object obj2 = list.get(0);
        obj2.getClass();
        return new e(((Integer) obj2).intValue());
    }
}
