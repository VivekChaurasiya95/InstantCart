package in.swiggy.android.mvvm.home.services;

import android.content.Context;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventStorage;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventsDatabase;
import in.swiggy.swiggylytics.core.impl.EventStorage;
import in.swiggy.swiggylytics.core.impl.NonConfigEventStorage;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$trackAccessibilitySession$1", f = "HomeActivityUIComponentService.kt", l = {1593}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityUIComponentService$trackAccessibilitySession$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57641a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f57642c;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$trackAccessibilitySession$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService$trackAccessibilitySession$1$1", f = "HomeActivityUIComponentService.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o f57643a;
        public final /* synthetic */ HashMap b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(o oVar, HashMap map, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f57643a = oVar;
            this.b = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f57643a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.analytics.newrelic.b bVar = this.f57643a.U;
            if (bVar != null) {
                bVar.a("accessibility", this.b);
                return Unit.f87273a;
            }
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityUIComponentService$trackAccessibilitySession$1(o oVar, HashMap map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
        this.f57642c = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityUIComponentService$trackAccessibilitySession$1(this.b, this.f57642c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityUIComponentService$trackAccessibilitySession$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57641a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            o oVar = this.b;
            Context applicationContext = oVar.f57674a.getApplicationContext();
            EventStorage eventStorageB = EventStorage.b(applicationContext);
            NonConfigEventStorage nonConfigEventStorageB = NonConfigEventStorage.b(applicationContext);
            applicationContext.getClass();
            CommonEventStorage commonEventStorage = new CommonEventStorage(CommonEventsDatabase.Companion.a(applicationContext), CustomEventType.HighPriority);
            eventStorageB.getClass();
            int iK = EventStorage.f85499c.x().k();
            nonConfigEventStorageB.getClass();
            int iK2 = NonConfigEventStorage.f85501c.x().k();
            int iL = commonEventStorage.l();
            int iD = EventStorage.f85499c.x().d();
            int iD2 = NonConfigEventStorage.f85501c.x().d();
            int iD3 = commonEventStorage.d();
            int iF = EventStorage.f85499c.x().f();
            int iF2 = NonConfigEventStorage.f85501c.x().f();
            int iJ = commonEventStorage.j();
            Integer num = new Integer(iK);
            HashMap map = this.f57642c;
            map.put("swiggylytics_db_event_storage_count", num);
            map.put("swiggylytics_db_non_config_event_storage_count_v2", new Integer(iK2));
            map.put("swiggylytics_db_common_event_storage_count", new Integer(iL));
            map.put("swiggylytics_db_event_storage_in_memory_count", new Integer(iD));
            map.put("swiggylytics_db_non_config_event_storage_in_memory_count", new Integer(iD2));
            map.put("swiggylytics_db_common_event_storage_in_memory_count", new Integer(iD3));
            map.put("swiggylytics_db_duplicate_event_storage_count", new Integer(iF));
            map.put("swiggylytics_db_duplicate_non_config_event_storage_count", new Integer(iF2));
            map.put("swiggylytics_db_duplicate_common_event_storage_count", new Integer(iJ));
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(oVar, map, null);
            this.f57641a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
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
