package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {214, 118}, m = "writeScope")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileStorageConnection$writeScope$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f10269a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f10271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f10273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10274g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileStorageConnection$writeScope$1(n nVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10273f = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10272e = obj;
        this.f10274g |= Integer.MIN_VALUE;
        return this.f10273f.c(null, this);
    }
}
