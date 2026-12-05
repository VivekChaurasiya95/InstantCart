package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.work.r;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.x;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", f = "WorkConstraintsTracker.kt", l = {178}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/n;", "Landroidx/work/impl/constraints/c;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {1, 8, 0})
final class NetworkRequestConstraintController$track$1 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12517a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.e f12518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f12519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkRequestConstraintController$track$1(androidx.work.e eVar, e eVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f12518c = eVar;
        this.f12519d = eVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        NetworkRequestConstraintController$track$1 networkRequestConstraintController$track$1 = new NetworkRequestConstraintController$track$1(this.f12518c, this.f12519d, dVar);
        networkRequestConstraintController$track$1.b = obj;
        return networkRequestConstraintController$track$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkRequestConstraintController$track$1) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Function0<Unit> function0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12517a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            final n nVar = (n) this.b;
            final NetworkRequest networkRequestA = this.f12518c.a();
            if (networkRequestA == null) {
                m mVar = (m) nVar;
                mVar.getClass();
                mVar.k0(null);
                return Unit.f87273a;
            }
            final u1 u1VarW = kotlinx.coroutines.n.w(nVar, null, null, new NetworkRequestConstraintController$track$1$timeoutJob$1(this.f12519d, nVar, null), 3);
            Function1<c, Unit> function1 = new Function1<c, Unit>() { // from class: androidx.work.impl.constraints.NetworkRequestConstraintController$track$1$onConstraintState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    c cVar = (c) obj2;
                    cVar.getClass();
                    u1VarW.e(null);
                    ((m) nVar).g(cVar);
                    return Unit.f87273a;
                }
            };
            if (Build.VERSION.SDK_INT >= 30) {
                final h hVar = h.f12545a;
                final ConnectivityManager connectivityManager = this.f12519d.f12541a;
                hVar.getClass();
                synchronized (h.b) {
                    LinkedHashMap linkedHashMap = h.f12546c;
                    boolean zIsEmpty = linkedHashMap.isEmpty();
                    linkedHashMap.put(networkRequestA, function1);
                    if (zIsEmpty) {
                        r.e().a(l.f12551a, "NetworkRequestConstraintController register shared callback");
                        connectivityManager.registerDefaultNetworkCallback(hVar);
                    }
                }
                function0 = new Function0<Unit>() { // from class: androidx.work.impl.constraints.SharedNetworkCallback$addCallback$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Object obj2 = h.b;
                        NetworkRequest networkRequest = networkRequestA;
                        ConnectivityManager connectivityManager2 = connectivityManager;
                        h hVar2 = hVar;
                        synchronized (obj2) {
                            LinkedHashMap linkedHashMap2 = h.f12546c;
                            linkedHashMap2.remove(networkRequest);
                            if (linkedHashMap2.isEmpty()) {
                                r.e().a(l.f12551a, "NetworkRequestConstraintController unregister shared callback");
                                connectivityManager2.unregisterNetworkCallback(hVar2);
                            }
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                int i3 = d.f12539c;
                final ConnectivityManager connectivityManager2 = this.f12519d.f12541a;
                final d dVar = new d(function1);
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                try {
                    r.e().a(l.f12551a, "NetworkRequestConstraintController register callback");
                    connectivityManager2.registerNetworkCallback(networkRequestA, dVar);
                    ref$BooleanRef.f87424a = true;
                } catch (RuntimeException e2) {
                    if (!x.p(e2.getClass().getName(), "TooManyRequestsException", false)) {
                        throw e2;
                    }
                    r.e().b(l.f12551a, "NetworkRequestConstraintController couldn't register callback", e2);
                    function1.invoke(new b(7));
                }
                function0 = new Function0<Unit>() { // from class: androidx.work.impl.constraints.IndividualNetworkCallback$Companion$addCallback$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        if (ref$BooleanRef.f87424a) {
                            r.e().a(l.f12551a, "NetworkRequestConstraintController unregister callback");
                            connectivityManager2.unregisterNetworkCallback(dVar);
                        }
                        return Unit.f87273a;
                    }
                };
            }
            Function0<Unit> function2 = new Function0<Unit>() { // from class: androidx.work.impl.constraints.NetworkRequestConstraintController$track$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    function0.invoke();
                    return Unit.f87273a;
                }
            };
            this.f12517a = 1;
            if (kotlinx.coroutines.channels.l.b(nVar, function2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
