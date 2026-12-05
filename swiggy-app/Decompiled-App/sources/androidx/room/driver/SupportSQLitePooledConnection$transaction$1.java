package androidx.room.driver;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.driver.SupportSQLitePooledConnection", f = "SupportSQLiteConnectionPool.android.kt", l = {83}, m = "transaction")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SupportSQLitePooledConnection$transaction$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f11780a;
    public androidx.sqlite.db.framework.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f11781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f11782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11783e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSQLitePooledConnection$transaction$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11782d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11781c = obj;
        this.f11783e |= Integer.MIN_VALUE;
        return this.f11782d.e(null, null, this);
    }
}
