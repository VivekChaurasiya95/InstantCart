package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", f = "DataStoreImpl.kt", l = {544, 447, 449}, m = "updateData")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10177a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$ObjectRef f10179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f10180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f10182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10183h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10182g = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10181f = obj;
        this.f10183h |= Integer.MIN_VALUE;
        return this.f10182g.a(null, this);
    }
}
