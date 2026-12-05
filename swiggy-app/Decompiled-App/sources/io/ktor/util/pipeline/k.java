package io.ktor.util.pipeline;

import java.util.List;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends d {
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f86298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f86299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.coroutines.d[] f86300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f86301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86302g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Object obj, Object obj2, List list) {
        super(obj2);
        obj.getClass();
        obj2.getClass();
        list.getClass();
        this.b = list;
        this.f86298c = new j(this);
        this.f86299d = obj;
        this.f86300e = new kotlin.coroutines.d[list.size()];
        this.f86301f = -1;
    }

    @Override // io.ktor.util.pipeline.d
    public final Object a(Object obj, ContinuationImpl continuationImpl) {
        this.f86302g = 0;
        if (this.b.size() == 0) {
            return obj;
        }
        obj.getClass();
        this.f86299d = obj;
        if (this.f86301f < 0) {
            return c(continuationImpl);
        }
        defpackage.e.f("Already started");
        return null;
    }

    @Override // io.ktor.util.pipeline.d
    public final Object b() {
        return this.f86299d;
    }

    @Override // io.ktor.util.pipeline.d
    public final Object c(kotlin.coroutines.d dVar) {
        Object obj;
        if (this.f86302g == this.b.size()) {
            obj = this.f86299d;
        } else {
            dVar.getClass();
            int i2 = this.f86301f + 1;
            this.f86301f = i2;
            kotlin.coroutines.d[] dVarArr = this.f86300e;
            dVarArr[i2] = dVar;
            if (e(true)) {
                int i3 = this.f86301f;
                if (i3 < 0) {
                    defpackage.e.f("No more continuations to resume");
                    return null;
                }
                this.f86301f = i3 - 1;
                dVarArr[i3] = null;
                obj = this.f86299d;
            } else {
                obj = CoroutineSingletons.COROUTINE_SUSPENDED;
            }
        }
        if (obj == CoroutineSingletons.COROUTINE_SUSPENDED) {
            dVar.getClass();
        }
        return obj;
    }

    @Override // io.ktor.util.pipeline.d
    public final Object d(Object obj, kotlin.coroutines.d dVar) {
        obj.getClass();
        this.f86299d = obj;
        return c(dVar);
    }

    public final boolean e(boolean z) {
        kotlin.jvm.functions.c cVar;
        Object obj;
        j jVar;
        do {
            int i2 = this.f86302g;
            List list = this.b;
            if (i2 == list.size()) {
                if (z) {
                    return true;
                }
                kotlin.k kVar = Result.b;
                f(this.f86299d);
                return false;
            }
            this.f86302g = i2 + 1;
            cVar = (kotlin.jvm.functions.c) list.get(i2);
            try {
                obj = this.f86299d;
                jVar = this.f86298c;
                cVar.getClass();
                obj.getClass();
                jVar.getClass();
                u.m(3, cVar);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                f(new Result.Failure(th));
                return false;
            }
        } while (cVar.invoke(this, obj, jVar) != CoroutineSingletons.COROUTINE_SUSPENDED);
        return false;
    }

    public final void f(Object obj) {
        int i2 = this.f86301f;
        if (i2 < 0) {
            defpackage.e.f("No more continuations to resume");
            return;
        }
        kotlin.coroutines.d[] dVarArr = this.f86300e;
        kotlin.coroutines.d dVarC = dVarArr[i2];
        dVarC.getClass();
        int i3 = this.f86301f;
        this.f86301f = i3 - 1;
        dVarArr[i3] = null;
        kotlin.coroutines.f fVar = (kotlin.coroutines.f) dVarC.getContext().get(kotlin.coroutines.f.i1);
        if (!(fVar instanceof z) || ((z) fVar).isDispatchNeeded(dVarC.getContext())) {
            dVarC = kotlin.coroutines.intrinsics.a.c(dVarC);
        }
        Throwable thA = Result.a(obj);
        if (thA == null) {
            dVarC.resumeWith(obj);
            return;
        }
        try {
            thA.getCause();
        } catch (Throwable unused) {
        }
        kotlin.k kVar = Result.b;
        dVarC.resumeWith(new Result.Failure(thA));
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f86298c.getContext();
    }
}
