package org.jetbrains.compose.resources;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.m1;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.jetbrains.compose.resources.AsyncCache$getOrLoad$2", f = "ResourceCaches.kt", l = {59, 28}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"V", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 3, 0})
final class AsyncCache$getOrLoad$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f90099a;
    public in.swiggy.android.widget.compact.item.v2.compose.factory.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f90100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f90101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f90102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f90103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compact.item.v2.compose.factory.j f90104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f90105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f90106i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncCache$getOrLoad$2(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, String str, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f90104g = jVar;
        this.f90105h = str;
        this.f90106i = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AsyncCache$getOrLoad$2 asyncCache$getOrLoad$2 = new AsyncCache$getOrLoad$2(this.f90104g, this.f90105h, this.f90106i, dVar);
        asyncCache$getOrLoad$2.f90103f = obj;
        return asyncCache$getOrLoad$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AsyncCache$getOrLoad$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0063 A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #0 {all -> 0x008c, blocks: (B:14:0x004e, B:16:0x005a, B:18:0x0063), top: B:26:0x004e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v9, types: [kotlinx.coroutines.i0] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar;
        kotlinx.coroutines.sync.c cVar;
        String str;
        Function1 function1;
        ?? r11;
        d0 d0Var = (d0) this.f90103f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90102e;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                jVar = this.f90104g;
                cVar = (kotlinx.coroutines.sync.c) jVar.b;
                this.f90103f = d0Var;
                this.f90099a = cVar;
                this.b = jVar;
                str = this.f90105h;
                this.f90100c = str;
                function1 = this.f90106i;
                this.f90101d = function1;
                this.f90102e = 1;
                if (cVar.a(this) != coroutineSingletons) {
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                return obj;
            }
            function1 = (Function1) this.f90101d;
            str = this.f90100c;
            jVar = this.b;
            cVar = this.f90099a;
            kotlin.l.b(obj);
            g1 g1Var = (i0) ((LinkedHashMap) jVar.f69783c).get(str);
            if (g1Var != null) {
                boolean zIsCancelled = ((m1) g1Var).isCancelled();
                r11 = g1Var;
                if (zIsCancelled) {
                    j0 j0VarE = kotlinx.coroutines.n.e(d0Var, null, CoroutineStart.LAZY, new AsyncCache$getOrLoad$2$deferred$1$1(function1, null), 1);
                    ((LinkedHashMap) jVar.f69783c).put(str, j0VarE);
                    r11 = j0VarE;
                }
            } else {
                j0 j0VarE2 = kotlinx.coroutines.n.e(d0Var, null, CoroutineStart.LAZY, new AsyncCache$getOrLoad$2$deferred$1$1(function1, null), 1);
                ((LinkedHashMap) jVar.f69783c).put(str, j0VarE2);
                r11 = j0VarE2;
            }
            cVar.e(null);
            this.f90103f = null;
            this.f90099a = null;
            this.b = null;
            this.f90100c = null;
            this.f90101d = null;
            this.f90102e = 2;
            Object objS = r11.s(this);
            return objS == coroutineSingletons ? coroutineSingletons : objS;
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
    }
}
