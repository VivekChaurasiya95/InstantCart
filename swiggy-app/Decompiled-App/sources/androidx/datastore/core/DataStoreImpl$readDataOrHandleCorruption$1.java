package androidx.datastore.core;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {365, 366, 368, 369, 380, 384}, m = "readDataOrHandleCorruption")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DataStoreImpl$readDataOrHandleCorruption$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10223a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f10224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$ObjectRef f10225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f10228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f10229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10230i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataOrHandleCorruption$1(k kVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10229h = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10228g = obj;
        this.f10230i |= Integer.MIN_VALUE;
        return k.f(this.f10229h, false, this);
    }
}
