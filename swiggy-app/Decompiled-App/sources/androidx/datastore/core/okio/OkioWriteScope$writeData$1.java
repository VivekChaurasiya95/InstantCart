package androidx.datastore.core.okio;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okio.i0;
import okio.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.okio.OkioWriteScope", f = "OkioStorage.kt", l = {216}, m = "writeData")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OkioWriteScope$writeData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f10340a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i0 f10341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f10343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10344f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioWriteScope$writeData$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10343e = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10342d = obj;
        this.f10344f |= Integer.MIN_VALUE;
        return this.f10343e.d(null, this);
    }
}
