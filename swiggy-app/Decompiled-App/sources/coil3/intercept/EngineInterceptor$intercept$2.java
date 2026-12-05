package coil3.intercept;

import android.content.Context;
import coil3.decode.DataSource;
import coil3.j;
import coil3.o;
import coil3.request.f;
import coil3.request.l;
import coil3.request.n;
import com.google.android.gms.auth.api.signin.internal.h;
import defpackage.e;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil3/request/n;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil3/request/n;"}, k = 3, mv = {2, 2, 0})
final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super n>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13645a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f13646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f13648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ coil3.f f13649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ coil3.memory.a f13650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f13651h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(b bVar, f fVar, Object obj, l lVar, coil3.f fVar2, coil3.memory.a aVar, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = bVar;
        this.f13646c = fVar;
        this.f13647d = obj;
        this.f13648e = lVar;
        this.f13649f = fVar2;
        this.f13650g = aVar;
        this.f13651h = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new EngineInterceptor$intercept$2(this.b, this.f13646c, this.f13647d, this.f13648e, this.f13649f, this.f13650g, this.f13651h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngineInterceptor$intercept$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        boolean z;
        coil3.memory.d dVarC;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13645a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            b bVar = this.b;
            f fVar = this.f13646c;
            Object obj2 = this.f13647d;
            l lVar = this.f13648e;
            coil3.f fVar2 = this.f13649f;
            this.f13645a = 1;
            objB = b.b(bVar, fVar, obj2, lVar, fVar2, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objB = obj;
        }
        a aVar = (a) objB;
        androidx.browser.customtabs.d dVar = this.b.b;
        synchronized (dVar) {
            try {
                o oVar = (o) ((WeakReference) dVar.f896c).get();
                if (oVar == null) {
                    dVar.m();
                } else if (((Context) dVar.f899f) == null) {
                    Context context = oVar.f13767a.f13691a;
                    dVar.f899f = context;
                    context.registerComponentCallbacks((coil3.util.b) dVar.f898e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h hVar = this.b.f13668d;
        coil3.memory.a aVar2 = this.f13650g;
        f fVar3 = this.f13646c;
        if (aVar2 == null || !fVar3.f13815j.getWriteEnabled() || !aVar.f13663a.b() || (dVarC = ((o) hVar.b).c()) == null) {
            z = false;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("coil#is_sampled", Boolean.valueOf(aVar.b));
            String str = aVar.f13665d;
            if (str != null) {
                linkedHashMap.put("coil#disk_cache_key", str);
            }
            j jVar = aVar.f13663a;
            Map mapK0 = in.swiggy.android.orderdetails.utils.b.k0(linkedHashMap);
            synchronized (dVarC.f13686c) {
                long jA = jVar.a();
                if (jA < 0) {
                    throw new IllegalStateException(("Image size must be non-negative: " + jA).toString());
                }
                dVarC.f13685a.g(aVar2, jVar, mapK0, jA);
            }
            z = true;
        }
        j jVar2 = aVar.f13663a;
        f fVar4 = this.f13646c;
        DataSource dataSource = aVar.f13664c;
        coil3.memory.a aVar3 = z ? this.f13650g : null;
        String str2 = aVar.f13665d;
        boolean z2 = aVar.b;
        d dVar2 = this.f13651h;
        return new n(jVar2, fVar4, dataSource, aVar3, str2, z2, (dVar2 instanceof d) && dVar2.f13674g);
    }
}
