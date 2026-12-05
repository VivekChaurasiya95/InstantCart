package androidx.datastore.core.okio;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.okio.OkioStorageConnection", f = "OkioStorage.kt", l = {113}, m = "readScope")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OkioStorageConnection$readScope$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f10329a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f10332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10333f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkioStorageConnection$readScope$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10332e = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10331d = obj;
        this.f10333f |= Integer.MIN_VALUE;
        return this.f10332e.b(null, this);
    }
}
