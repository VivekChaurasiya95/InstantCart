package defpackage;

import in.swiggy.dls.componentkit.restaurantlist.usecase.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: renamed from: extends, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.BureauAPIInternal$Companion", f = "BureauAPIInternal.kt", l = {957}, m = "init")
public final class Cextends extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f27414a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27415c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cextends(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27414a = obj;
        this.f27415c |= Integer.MIN_VALUE;
        return this.b.d(null, this);
    }
}
