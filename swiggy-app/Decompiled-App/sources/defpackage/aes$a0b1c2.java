package defpackage;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.DataMapper", f = "DataMapper.kt", l = {468}, m = "getAppSetId")
public final class aes$a0b1c2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f58a;
    public final /* synthetic */ f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aes$a0b1c2(f0 f0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f58a = obj;
        this.f59c |= Integer.MIN_VALUE;
        return this.b.d(this);
    }
}
