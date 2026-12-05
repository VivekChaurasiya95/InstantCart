package io.ktor.client.engine;

import androidx.core.view.d2;
import com.google.android.gms.ads.internal.client.r;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.UnsafeHeaderException;
import io.ktor.http.Url;
import io.ktor.http.n;
import io.ktor.http.o;
import io.ktor.http.p;
import io.ktor.utils.io.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.HttpClientEngine$install$1", f = "HttpClientEngine.kt", l = {154, 166}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "", "Lio/ktor/client/request/c;", FirebaseAnalytics.Param.CONTENT, "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Ljava/lang/Object;)V"}, k = 3, mv = {2, 3, 0})
final class HttpClientEngine$install$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f85833a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.util.pipeline.d f85834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f85835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.a f85836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f85837f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClientEngine$install$1(io.ktor.client.a aVar, a aVar2, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85836e = aVar;
        this.f85837f = aVar2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpClientEngine$install$1 httpClientEngine$install$1 = new HttpClientEngine$install$1(this.f85836e, this.f85837f, (kotlin.coroutines.d) obj3);
        httpClientEngine$install$1.f85834c = (io.ktor.util.pipeline.d) obj;
        httpClientEngine$install$1.f85835d = obj2;
        return httpClientEngine$install$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0199, code lost:
    
        if (r3.d(r6, r18) == r5) goto L61;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        a0 a0VarC;
        r rVar;
        Iterable iterable;
        Object objU2;
        a0 a0VarC2;
        io.ktor.client.a aVar = this.f85836e;
        in.swiggy.android.nux.databinding.a0 a0Var = aVar.f85798i;
        io.ktor.util.pipeline.d dVar = this.f85834c;
        Object obj2 = this.f85835d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        boolean z = false;
        if (i2 != 0) {
            if (i2 == 1) {
                r rVar2 = this.f85833a;
                l.b(obj);
                rVar = rVar2;
                objU2 = obj;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        io.ktor.client.request.c cVar = new io.ktor.client.request.c();
        io.ktor.client.request.c cVar2 = (io.ktor.client.request.c) dVar.f86292a;
        cVar2.getClass();
        cVar.f86051e = cVar2.f86051e;
        cVar.b(cVar2);
        if (obj2 == null) {
            cVar.f86050d = io.ktor.http.content.a.f86186a;
            kotlin.jvm.internal.f fVarA = q.a(Object.class);
            try {
                a0VarC2 = q.c(Object.class);
            } catch (Throwable unused) {
                a0VarC2 = null;
            }
            cVar.a(new io.ktor.util.reflect.a(fVarA, a0VarC2));
        } else if (obj2 instanceof io.ktor.http.content.c) {
            cVar.f86050d = obj2;
            cVar.a(null);
        } else {
            cVar.f86050d = obj2;
            kotlin.jvm.internal.f fVarA2 = q.a(Object.class);
            try {
                a0VarC = q.c(Object.class);
            } catch (Throwable unused2) {
                a0VarC = null;
            }
            cVar.a(new io.ktor.util.reflect.a(fVarA2, a0VarC));
        }
        a0Var.Z(io.ktor.client.utils.a.b);
        Url urlB = cVar.f86048a.b();
        io.ktor.http.r rVar3 = cVar.b;
        n nVar = cVar.f86049c;
        nVar.getClass();
        Map map = (Map) nVar.b;
        map.getClass();
        o oVar = new o(map, true);
        Object obj3 = cVar.f86050d;
        io.ktor.http.content.c cVar3 = obj3 instanceof io.ktor.http.content.c ? (io.ktor.http.content.c) obj3 : null;
        if (cVar3 == null) {
            d2.g(cVar.f86050d, "No request transformation found: ");
            return null;
        }
        w1 w1Var = cVar.f86051e;
        io.ktor.util.e eVar = cVar.f86052f;
        rVar = new r(urlB, rVar3, oVar, cVar3, w1Var, eVar);
        eVar.e(g.b, aVar.f85799j);
        int i3 = oVar.f86277f;
        if (i3 == 0) {
            iterable = EmptySet.f87282a;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i4 = 0; i4 < i3; i4++) {
                linkedHashSet.add(oVar.f86275d[i4]);
            }
            iterable = linkedHashSet;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : iterable) {
            if (p.f86203a.contains((String) obj4)) {
                arrayList.add(obj4);
            }
        }
        if (!arrayList.isEmpty()) {
            String string = arrayList.toString();
            string.getClass();
            throw new UnsafeHeaderException("Header(s) " + string + " are controlled by the engine and cannot be set explicitly");
        }
        Iterator it = ((Set) rVar.f20128h).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            a aVar2 = this.f85837f;
            if (!zHasNext) {
                this.f85834c = dVar;
                this.f85835d = null;
                this.f85833a = rVar;
                this.b = 1;
                objU2 = a.u2(aVar2, rVar, this);
                if (objU2 != coroutineSingletons) {
                    break;
                }
                return coroutineSingletons;
            }
            d dVar2 = (d) it.next();
            if (!aVar2.S1().contains(dVar2)) {
                kotlinx.io.a.x(dVar2, "Engine doesn't support ");
                return null;
            }
        }
        io.ktor.client.request.f fVar = (io.ktor.client.request.f) objU2;
        rVar.getClass();
        fVar.getClass();
        io.ktor.client.call.a aVar3 = new io.ktor.client.call.a(aVar);
        aVar3.b = new io.ktor.client.request.a(aVar3, rVar);
        aVar3.f85816c = new io.ktor.client.call.e(aVar3, fVar);
        io.ktor.util.e attributes = aVar3.getAttributes();
        io.ktor.util.a aVar4 = io.ktor.client.call.a.f85814e;
        attributes.getClass();
        aVar4.getClass();
        attributes.c().remove(aVar4);
        Object obj5 = fVar.f86066e;
        if (!(obj5 instanceof m)) {
            aVar3.getAttributes().e(aVar4, obj5);
        }
        io.ktor.client.call.e eVarD = aVar3.d();
        a0Var.Z(io.ktor.client.utils.a.f86100c);
        kotlinx.coroutines.n.r(eVarD.getCoroutineContext()).E(new in.swiggy.dls.componentkit.orderitemcard.ui.c(aVar, eVarD, z, 12));
        this.f85834c = null;
        this.f85835d = null;
        this.f85833a = null;
        this.b = 2;
    }
}
