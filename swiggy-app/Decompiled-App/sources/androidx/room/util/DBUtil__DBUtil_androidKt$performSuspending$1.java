package androidx.room.util;

import androidx.room.u;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", l = {249, 251, 251}, m = "performSuspending")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DBUtil__DBUtil_androidKt$performSuspending$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f11882a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11886f;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11885e = obj;
        this.f11886f |= Integer.MIN_VALUE;
        return a.f(null, this, null, false, false);
    }
}
