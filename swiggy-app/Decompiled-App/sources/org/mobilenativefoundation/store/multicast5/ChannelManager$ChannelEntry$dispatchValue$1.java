package org.mobilenativefoundation.store.multicast5;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.multicast5.ChannelManager$ChannelEntry", f = "ChannelManager.kt", l = {59}, m = "dispatchValue")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ChannelManager$ChannelEntry$dispatchValue$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f90432a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f90433c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelManager$ChannelEntry$dispatchValue$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90432a = obj;
        this.f90433c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
