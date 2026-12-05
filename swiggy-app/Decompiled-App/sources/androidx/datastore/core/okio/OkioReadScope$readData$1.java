package androidx.datastore.core.okio;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okio.k0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.okio.OkioReadScope", f = "OkioStorage.kt", l = {180, 187}, m = "readData$suspendImpl")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OkioReadScope$readData$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10325a;
    public k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f10327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioReadScope$readData$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10327d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10326c = obj;
        this.f10328e |= Integer.MIN_VALUE;
        return a.f(this.f10327d, this);
    }
}
