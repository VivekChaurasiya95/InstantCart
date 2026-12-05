package in.swiggy.android.services.appdebuglogs;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.appdebuglogs.AppDebugLogsApi", f = "AppDebugLogsApi.kt", l = {83}, m = "send$commonapp", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppDebugLogsApi$send$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f64328a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f64329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppDebugLogsApi$send$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64329c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f64330d |= Integer.MIN_VALUE;
        return this.f64329c.c(null, null, this);
    }
}
