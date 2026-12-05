package androidx.room;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f11817a;
    public final g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f11818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReentrantLock f11819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final defpackage.h f11820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final defpackage.h f11821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.text.input.internal.n f11822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f11823h;

    public i(u uVar, HashMap map, HashMap map2, String... strArr) {
        this.f11817a = uVar;
        g0 g0Var = new g0(uVar, map, map2, strArr, uVar.f11866k, new InvalidationTracker$implementation$1(1, this, i.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0));
        this.b = g0Var;
        this.f11818c = new LinkedHashMap();
        this.f11819d = new ReentrantLock();
        this.f11820e = new defpackage.h(this, 21);
        this.f11821f = new defpackage.h(this, 22);
        this.f11822g = new androidx.compose.foundation.text.input.internal.n(uVar);
        this.f11823h = new Object();
        g0Var.f11814k = new androidx.compose.foundation.relocation.b(this, 15);
    }

    public final Object a(SuspendLambda suspendLambda) throws Throwable {
        u uVar = this.f11817a;
        if (uVar.p() && !uVar.t()) {
            return Unit.f87273a;
        }
        Object objF = this.b.f(suspendLambda);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }
}
