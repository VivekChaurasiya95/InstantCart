package androidx.datastore.core;

import java.io.FileInputStream;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", l = {169, 178}, m = "readData$suspendImpl")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileReadScope$readData$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10260a;
    public FileInputStream b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f10262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10263e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileReadScope$readData$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10262d = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10261c = obj;
        this.f10263e |= Integer.MIN_VALUE;
        return l.f(this.f10262d, this);
    }
}
