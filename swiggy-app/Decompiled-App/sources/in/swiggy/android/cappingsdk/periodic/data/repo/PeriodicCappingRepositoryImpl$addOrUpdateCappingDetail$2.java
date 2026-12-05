package in.swiggy.android.cappingsdk.periodic.data.repo;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.periodic.data.repo.PeriodicCappingRepositoryImpl$addOrUpdateCappingDetail$2", f = "PeriodicCappingRepositoryImpl.kt", l = {64, 71, 86}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class PeriodicCappingRepositoryImpl$addOrUpdateCappingDetail$2 extends SuspendLambda implements Function2<d0, d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.periodic.data.models.c f30982a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f30983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cappingsdk.periodic.data.models.d f30984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f30985e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicCappingRepositoryImpl$addOrUpdateCappingDetail$2(a aVar, in.swiggy.android.cappingsdk.periodic.data.models.d dVar, Function1 function1, d dVar2) {
        super(2, dVar2);
        this.f30983c = aVar;
        this.f30984d = dVar;
        this.f30985e = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PeriodicCappingRepositoryImpl$addOrUpdateCappingDetail$2(this.f30983c, this.f30984d, this.f30985e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PeriodicCappingRepositoryImpl$addOrUpdateCappingDetail$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bb, code lost:
    
        if (r0 == r2) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010b, code lost:
    
        if (r0 == r2) goto L56;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object failure;
        in.swiggy.android.cappingsdk.periodic.data.models.c cVar;
        Object objD;
        Map mapC;
        Map periodicCappingDetailsStore;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        boolean z = true;
        in.swiggy.android.cappingsdk.periodic.data.models.d dVar = this.f30984d;
        a aVar = this.f30983c;
        if (i2 == 0) {
            l.b(obj);
            String string = aVar.f30991a.f30969a.getString("cappingDetails", "");
            String str = string != null ? string : "";
            try {
                k kVar = Result.b;
                failure = in.swiggy.android.tejas.commons.utils.a.a().a(str, in.swiggy.android.cappingsdk.periodic.data.models.c.class);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            cVar = (in.swiggy.android.cappingsdk.periodic.data.models.c) failure;
            String str2 = dVar.f30977a;
            this.f30982a = cVar;
            this.b = 1;
            e eVar = o0.f88175a;
            objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new PeriodicCappingRepositoryImpl$getCappingDetail$2(cVar, aVar, str2, null), this);
            if (objD != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                l.b(obj);
                aVar.b.a("PeriodicCappingRepositoryImpl : updated capping details");
                return Boolean.valueOf(z);
            }
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            z = false;
            return Boolean.valueOf(z);
        }
        cVar = this.f30982a;
        l.b(obj);
        objD = obj;
        in.swiggy.android.cappingsdk.periodic.data.models.a aVar2 = (in.swiggy.android.cappingsdk.periodic.data.models.a) objD;
        if (aVar2 != null) {
            in.swiggy.android.cappingsdk.periodic.data.models.a aVar3 = (in.swiggy.android.cappingsdk.periodic.data.models.a) this.f30985e.invoke(aVar2);
            Map linkedHashMap = (cVar == null || (periodicCappingDetailsStore = cVar.getPeriodicCappingDetailsStore()) == null) ? null : new LinkedHashMap(periodicCappingDetailsStore);
            if (linkedHashMap != null) {
                linkedHashMap.put(dVar.f30977a, aVar3);
            }
            if (linkedHashMap == null) {
                linkedHashMap = p0.c();
            }
            in.swiggy.android.cappingsdk.periodic.data.models.c cVar2 = new in.swiggy.android.cappingsdk.periodic.data.models.c(linkedHashMap);
            this.f30982a = null;
            this.b = 2;
            e eVar2 = o0.f88175a;
            Object objD2 = n.D(kotlinx.coroutines.scheduling.d.f88225a, new PeriodicCappingRepositoryImpl$saveCappingDetails$2(aVar, cVar2, null), this);
            if (objD2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objD2 = Unit.f87273a;
            }
        } else {
            in.swiggy.android.cappingsdk.periodic.data.models.a aVar4 = new in.swiggy.android.cappingsdk.periodic.data.models.a(1, System.currentTimeMillis(), dVar.f30977a, dVar.f30978c, dVar.b, false);
            if (cVar == null || (mapC = cVar.getPeriodicCappingDetailsStore()) == null) {
                mapC = p0.c();
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapC);
            linkedHashMap2.put(dVar.f30977a, aVar4);
            in.swiggy.android.cappingsdk.periodic.data.models.c cVar3 = new in.swiggy.android.cappingsdk.periodic.data.models.c(linkedHashMap2);
            this.f30982a = null;
            this.b = 3;
            e eVar3 = o0.f88175a;
            Object objD3 = n.D(kotlinx.coroutines.scheduling.d.f88225a, new PeriodicCappingRepositoryImpl$saveCappingDetails$2(aVar, cVar3, null), this);
            if (objD3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objD3 = Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }
}
