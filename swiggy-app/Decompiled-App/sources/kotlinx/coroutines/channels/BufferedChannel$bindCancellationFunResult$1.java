package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BufferedChannel$bindCancellationFunResult$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    public BufferedChannel$bindCancellationFunResult$1(b bVar) {
        super(3, bVar, b.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = ((h) obj2).f87762a;
        Function1 function1 = ((b) this.receiver).b;
        function1.getClass();
        Object objB = h.b(obj4);
        objB.getClass();
        coil3.svg.internal.a.n(function1, objB, (CoroutineContext) obj3);
        return Unit.f87273a;
    }
}
