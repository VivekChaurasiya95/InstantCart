package defpackage;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.BureauAPIInternal", f = "BureauAPIInternal.kt", l = {344, 346}, m = "waitForBackendConfigJobToFinish")
public final class verify$check extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f91134a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b2 f91135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f91136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public verify$check(b2 b2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f91135c = b2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f91136d |= Integer.MIN_VALUE;
        return this.f91135c.e(this);
    }
}
