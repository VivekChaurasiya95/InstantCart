package defpackage;

import com.bureau.devicefingerprint.models.devicedataholder.AppSetId;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.datacollectors.AppSetIdProvider", f = "AppSetIdProvider.kt", l = {21}, m = "getAppSetId")
public final class finally$LPT9 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AppSetId f27444a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w0 f27445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public finally$LPT9(w0 w0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f27445c = w0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f27446d |= Integer.MIN_VALUE;
        return this.f27445c.a(this);
    }
}
