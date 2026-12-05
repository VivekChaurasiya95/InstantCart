package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {237, 243, 246}, m = "handleUpdate")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DataStoreImpl$handleUpdate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10198a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.t f10199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f10201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10202f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$handleUpdate$1(k kVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10201e = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10200d = obj;
        this.f10202f |= Integer.MIN_VALUE;
        return k.c(this.f10201e, null, this);
    }
}
