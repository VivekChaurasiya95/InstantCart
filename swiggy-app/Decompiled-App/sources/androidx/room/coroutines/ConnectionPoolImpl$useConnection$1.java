package androidx.room.coroutines;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.coroutines.ConnectionPoolImpl", f = "ConnectionPoolImpl.kt", l = {116, 120, 138, 143}, m = "useConnection")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ConnectionPoolImpl$useConnection$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11695a;
    public Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f11696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$ObjectRef f11697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CoroutineContext f11698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ref$ObjectRef f11699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f11701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f11702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11703j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectionPoolImpl$useConnection$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11702i = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11701h = obj;
        this.f11703j |= Integer.MIN_VALUE;
        return this.f11702i.N0(false, null, this);
    }
}
