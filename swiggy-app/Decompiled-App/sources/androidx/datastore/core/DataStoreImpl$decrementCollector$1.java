package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "decrementCollector")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DataStoreImpl$decrementCollector$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f10193a;
    public kotlinx.coroutines.sync.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f10195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$decrementCollector$1(k kVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10195d = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10194c = obj;
        this.f10196e |= Integer.MIN_VALUE;
        return k.b(this.f10195d, this);
    }
}
