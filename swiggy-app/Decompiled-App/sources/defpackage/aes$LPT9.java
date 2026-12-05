package defpackage;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.DataMapper", f = "DataMapper.kt", l = {475, 476}, m = "getAppGuId")
public final class aes$LPT9 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f54a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f55c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f56d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aes$LPT9(f0 f0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56d = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f55c = obj;
        this.f57e |= Integer.MIN_VALUE;
        return this.f56d.b(this);
    }
}
