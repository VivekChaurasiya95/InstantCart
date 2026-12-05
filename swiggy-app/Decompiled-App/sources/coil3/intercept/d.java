package coil3.intercept;

import androidx.work.impl.model.p;
import coil3.request.f;
import coil3.request.i;
import coil3.request.k;
import defpackage.e;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f13669a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f13671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final coil3.size.f f13672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final coil3.f f13673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13674g;

    public d(f fVar, List list, int i2, f fVar2, coil3.size.f fVar3, coil3.f fVar4, boolean z) {
        this.f13669a = fVar;
        this.b = list;
        this.f13670c = i2;
        this.f13671d = fVar2;
        this.f13672e = fVar3;
        this.f13673f = fVar4;
        this.f13674g = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        RealInterceptorChain$proceed$1 realInterceptorChain$proceed$1;
        b bVar;
        if (continuationImpl instanceof RealInterceptorChain$proceed$1) {
            realInterceptorChain$proceed$1 = (RealInterceptorChain$proceed$1) continuationImpl;
            int i2 = realInterceptorChain$proceed$1.f13662d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                realInterceptorChain$proceed$1.f13662d = i2 - Integer.MIN_VALUE;
            } else {
                realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
            }
        } else {
            realInterceptorChain$proceed$1 = new RealInterceptorChain$proceed$1(this, continuationImpl);
        }
        Object obj = realInterceptorChain$proceed$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = realInterceptorChain$proceed$1.f13662d;
        f fVar = this.f13669a;
        if (i3 == 0) {
            l.b(obj);
            List list = this.b;
            int i4 = this.f13670c;
            b bVar2 = (b) list.get(i4);
            coil3.f fVar2 = this.f13673f;
            boolean z = this.f13674g;
            d dVar = new d(fVar, this.b, i4 + 1, this.f13671d, this.f13672e, fVar2, z);
            realInterceptorChain$proceed$1.f13660a = bVar2;
            realInterceptorChain$proceed$1.f13662d = 1;
            Object objD = bVar2.d(dVar, realInterceptorChain$proceed$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objD;
            bVar = bVar2;
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar = realInterceptorChain$proceed$1.f13660a;
            l.b(obj);
        }
        i iVar = (i) obj;
        f fVarA = iVar.a();
        if (fVarA.f13807a != fVar.f13807a) {
            p.h(bVar, "Interceptor '", "' cannot modify the request's context.");
            return null;
        }
        if (fVarA.b == k.f13829a) {
            p.h(bVar, "Interceptor '", "' cannot set the request's data to null.");
            return null;
        }
        if (fVarA.f13808c != fVar.f13808c) {
            p.h(bVar, "Interceptor '", "' cannot modify the request's target.");
            return null;
        }
        if (fVarA.p == fVar.p) {
            return iVar;
        }
        p.h(bVar, "Interceptor '", "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.");
        return null;
    }
}
