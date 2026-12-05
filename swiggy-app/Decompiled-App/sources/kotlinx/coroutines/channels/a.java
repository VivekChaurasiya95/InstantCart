package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.r;
import kotlinx.coroutines.internal.s;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f87735a = c.p;
    public kotlinx.coroutines.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f87736c;

    public a(b bVar) {
        this.f87736c = bVar;
    }

    @Override // kotlinx.coroutines.e2
    public final void a(r rVar, int i2) {
        kotlinx.coroutines.m mVar = this.b;
        if (mVar != null) {
            mVar.a(rVar, i2);
        }
    }

    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        i iVarQ;
        Boolean bool;
        Object obj = this.f87735a;
        boolean z = true;
        if (obj == c.p || obj == c.f87758l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f87742i;
            b bVar = this.f87736c;
            i iVar = (i) atomicReferenceFieldUpdater.get(bVar);
            while (!bVar.x()) {
                long andIncrement = b.f87738e.getAndIncrement(bVar);
                long j2 = c.b;
                long j3 = andIncrement / j2;
                int i2 = (int) (andIncrement % j2);
                if (iVar.f88133c != j3) {
                    iVarQ = bVar.q(j3, iVar);
                    if (iVarQ == null) {
                        continue;
                    }
                } else {
                    iVarQ = iVar;
                }
                Object objI = bVar.I(iVarQ, i2, andIncrement, null);
                com.google.android.play.core.appupdate.internal.l lVar = c.f87759m;
                in.swiggy.android.widget.entity.masthead.compose.i iVar2 = null;
                if (objI == lVar) {
                    defpackage.e.f("unreachable");
                    return null;
                }
                com.google.android.play.core.appupdate.internal.l lVar2 = c.o;
                if (objI == lVar2) {
                    if (andIncrement < bVar.u()) {
                        iVarQ.a();
                    }
                    iVar = iVarQ;
                } else {
                    if (objI == c.n) {
                        b bVar2 = this.f87736c;
                        kotlinx.coroutines.m mVarB = f0.b(kotlin.coroutines.intrinsics.a.c(continuationImpl));
                        try {
                            this.b = mVarB;
                            Object objI2 = bVar2.I(iVarQ, i2, andIncrement, this);
                            Function1 function1 = bVar2.b;
                            if (objI2 != lVar) {
                                if (objI2 == lVar2) {
                                    if (andIncrement < bVar2.u()) {
                                        iVarQ.a();
                                    }
                                    i iVar3 = (i) b.f87742i.get(bVar2);
                                    while (true) {
                                        if (bVar2.x()) {
                                            kotlinx.coroutines.m mVar = this.b;
                                            mVar.getClass();
                                            this.b = null;
                                            this.f87735a = c.f87758l;
                                            Throwable thR = bVar.r();
                                            if (thR != null) {
                                                kotlin.k kVar = Result.b;
                                                mVar.resumeWith(new Result.Failure(thR));
                                                break;
                                            }
                                            kotlin.k kVar2 = Result.b;
                                            mVar.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = b.f87738e.getAndIncrement(bVar2);
                                        long j4 = c.b;
                                        long j5 = andIncrement2 / j4;
                                        int i3 = (int) (andIncrement2 % j4);
                                        if (iVar3.f88133c != j5) {
                                            i iVarQ2 = bVar2.q(j5, iVar3);
                                            if (iVarQ2 != null) {
                                                iVar3 = iVarQ2;
                                            }
                                        }
                                        Object objI3 = bVar2.I(iVar3, i3, andIncrement2, this);
                                        if (objI3 == c.f87759m) {
                                            a(iVar3, i3);
                                            break;
                                        }
                                        if (objI3 == c.o) {
                                            if (andIncrement2 < bVar2.u()) {
                                                iVar3.a();
                                            }
                                        } else {
                                            if (objI3 == c.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            iVar3.a();
                                            this.f87735a = objI3;
                                            this.b = null;
                                            bool = Boolean.TRUE;
                                            if (function1 != null) {
                                                iVar2 = new in.swiggy.android.widget.entity.masthead.compose.i(function1, objI3);
                                            }
                                        }
                                    }
                                } else {
                                    iVarQ.a();
                                    this.f87735a = objI2;
                                    this.b = null;
                                    bool = Boolean.TRUE;
                                    if (function1 != null) {
                                        iVar2 = new in.swiggy.android.widget.entity.masthead.compose.i(function1, objI2);
                                    }
                                }
                                mVarB.m(bool, iVar2);
                                break;
                            }
                            a(iVarQ, i2);
                            Object objS = mVarB.s();
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            return objS;
                        } catch (Throwable th) {
                            mVarB.C();
                            throw th;
                        }
                    }
                    iVarQ.a();
                    this.f87735a = objI;
                }
            }
            this.f87735a = c.f87758l;
            Throwable thR2 = bVar.r();
            if (thR2 != null) {
                int i4 = s.f88134a;
                throw thR2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final Object c() throws Throwable {
        Object obj = this.f87735a;
        com.google.android.play.core.appupdate.internal.l lVar = c.p;
        if (obj == lVar) {
            defpackage.e.f("`hasNext()` has not been invoked");
            return null;
        }
        this.f87735a = lVar;
        if (obj != c.f87758l) {
            return obj;
        }
        Throwable thS = this.f87736c.s();
        int i2 = s.f88134a;
        throw thS;
    }
}
