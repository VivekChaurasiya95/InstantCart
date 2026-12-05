package defpackage;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.datacollectors.TestLocationInfoProvider", f = "TestLocationInfoProvider.kt", l = {178}, m = "isLocationEnabledViaPlayServices")
public final class s0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f91087a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r1 f91088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f91089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(r1 r1Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f91088c = r1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f91089d |= Integer.MIN_VALUE;
        return r1.e(this.f91088c, this);
    }
}
