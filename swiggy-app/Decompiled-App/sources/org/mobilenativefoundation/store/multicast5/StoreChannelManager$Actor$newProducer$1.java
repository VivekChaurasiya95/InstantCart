package org.mobilenativefoundation.store.multicast5;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class StoreChannelManager$Actor$newProducer$1 extends FunctionReferenceImpl implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objN = ((m) this.receiver).f90489a.n((h) obj, (kotlin.coroutines.d) obj2);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f87273a;
    }
}
