package coil.intercept;

import android.content.Context;
import androidx.work.impl.model.p;
import coil.request.k;
import coil.request.m;
import coil.size.f;
import defpackage.e;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f13283a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f13285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f13286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final coil.c f13287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13288g;

    public c(k kVar, List list, int i2, k kVar2, f fVar, coil.c cVar, boolean z) {
        this.f13283a = kVar;
        this.b = list;
        this.f13284c = i2;
        this.f13285d = kVar2;
        this.f13286e = fVar;
        this.f13287f = cVar;
        this.f13288g = z;
    }

    public final void a(k kVar, b bVar) {
        Context context = kVar.f13351a;
        k kVar2 = this.f13283a;
        if (context != kVar2.f13351a) {
            p.h(bVar, "Interceptor '", "' cannot modify the request's context.");
            return;
        }
        if (kVar.b == m.b) {
            p.h(bVar, "Interceptor '", "' cannot set the request's data to null.");
            return;
        }
        if (kVar.f13352c != kVar2.f13352c) {
            p.h(bVar, "Interceptor '", "' cannot modify the request's target.");
        } else if (kVar.x != kVar2.x) {
            p.h(bVar, "Interceptor '", "' cannot modify the request's lifecycle.");
        } else {
            if (kVar.y == kVar2.y) {
                return;
            }
            p.h(bVar, "Interceptor '", "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(k kVar, ContinuationImpl continuationImpl) throws Throwable {
        RealInterceptorChain$proceed$1 realInterceptorChain$proceed$1;
        b bVar;
        Object objD;
        if (continuationImpl instanceof RealInterceptorChain$proceed$1) {
            realInterceptorChain$proceed$1 = (RealInterceptorChain$proceed$1) continuationImpl;
            int i2 = realInterceptorChain$proceed$1.f13277e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                realInterceptorChain$proceed$1.f13277e = i2 - Integer.MIN_VALUE;
            } else {
                realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
            }
        } else {
            realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
        }
        Object obj = realInterceptorChain$proceed$1.f13275c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = realInterceptorChain$proceed$1.f13277e;
        if (i3 == 0) {
            l.b(obj);
            List list = this.b;
            int i4 = this.f13284c;
            if (i4 > 0) {
                a(kVar, (b) list.get(i4 - 1));
            }
            bVar = (b) list.get(i4);
            c cVar = new c(this.f13283a, this.b, i4 + 1, kVar, this.f13286e, this.f13287f, this.f13288g);
            realInterceptorChain$proceed$1.f13274a = this;
            realInterceptorChain$proceed$1.b = bVar;
            realInterceptorChain$proceed$1.f13277e = 1;
            objD = bVar.d(cVar, realInterceptorChain$proceed$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b bVar2 = realInterceptorChain$proceed$1.b;
            c cVar2 = realInterceptorChain$proceed$1.f13274a;
            l.b(obj);
            bVar = bVar2;
            this = cVar2;
            objD = obj;
        }
        coil.request.l lVar = (coil.request.l) objD;
        this.a(lVar.b(), bVar);
        return lVar;
    }
}
