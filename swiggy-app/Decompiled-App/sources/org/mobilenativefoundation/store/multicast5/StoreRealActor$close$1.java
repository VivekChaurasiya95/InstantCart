package org.mobilenativefoundation.store.multicast5;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.multicast5.StoreRealActor", f = "StoreRealActor.kt", l = {79, 81}, m = "close")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class StoreRealActor$close$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f90471a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f90472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f90473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreRealActor$close$1(m mVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f90472c = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f90473d |= Integer.MIN_VALUE;
        return this.f90472c.d(this);
    }
}
