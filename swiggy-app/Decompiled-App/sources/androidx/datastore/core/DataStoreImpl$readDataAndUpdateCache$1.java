package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {287, 296, 304}, m = "readDataAndUpdateCache")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DataStoreImpl$readDataAndUpdateCache$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f10212a;
    public u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f10215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10216f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataAndUpdateCache$1(k kVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f10215e = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10214d = obj;
        this.f10216f |= Integer.MIN_VALUE;
        return k.e(this.f10215e, false, this);
    }
}
