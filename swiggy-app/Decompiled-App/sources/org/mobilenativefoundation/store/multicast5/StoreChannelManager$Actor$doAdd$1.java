package org.mobilenativefoundation.store.multicast5;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.multicast5.StoreChannelManager$Actor", f = "ChannelManager.kt", l = {335}, m = "doAdd")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class StoreChannelManager$Actor$doAdd$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f90461a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f90462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f90463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f90464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreChannelManager$Actor$doAdd$1(m mVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f90463d = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90462c = obj;
        this.f90464e |= Integer.MIN_VALUE;
        return this.f90463d.e(null, this);
    }
}
