package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {101}, m = "readScope")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileStorageConnection$readScope$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f10264a;
    public l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f10267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileStorageConnection$readScope$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10267e = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10266d = obj;
        this.f10268f |= Integer.MIN_VALUE;
        return this.f10267e.b(null, this);
    }
}
