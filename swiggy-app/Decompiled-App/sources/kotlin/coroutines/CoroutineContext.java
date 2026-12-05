package kotlin.coroutines;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "", "kotlin/coroutines/h", "Element", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface CoroutineContext {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface Element extends CoroutineContext {
        h getKey();
    }

    Object fold(Object obj, Function2 function2);

    Element get(h hVar);

    CoroutineContext minusKey(h hVar);

    CoroutineContext plus(CoroutineContext coroutineContext);
}
