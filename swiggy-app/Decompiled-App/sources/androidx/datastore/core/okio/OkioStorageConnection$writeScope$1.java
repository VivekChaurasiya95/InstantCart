package androidx.datastore.core.okio;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okio.e0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.okio.OkioStorageConnection", f = "OkioStorage.kt", l = {236, 137}, m = "writeScope")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OkioStorageConnection$writeScope$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f10334a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e0 f10335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f10338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10339g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioStorageConnection$writeScope$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10338f = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10337e = obj;
        this.f10339g |= Integer.MIN_VALUE;
        return this.f10338f.c(null, this);
    }
}
