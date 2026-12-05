package in.swiggy.android.discovery.pageskeleton.request;

import com.swiggy.gandalf.widgets.v2.RequestMode;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.u0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageskeleton.request.SkeletonRequester$unifiedLeg$1", f = "SkeletonRequester.kt", l = {75}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/discovery/pageskeleton/request/i;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class SkeletonRequester$unifiedLeg$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42038a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f42039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f42040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f42041e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonRequester$unifiedLeg$1(c cVar, f fVar, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42039c = cVar;
        this.f42040d = fVar;
        this.f42041e = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SkeletonRequester$unifiedLeg$1 skeletonRequester$unifiedLeg$1 = new SkeletonRequester$unifiedLeg$1(this.f42039c, this.f42040d, this.f42041e, dVar);
        skeletonRequester$unifiedLeg$1.b = obj;
        return skeletonRequester$unifiedLeg$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SkeletonRequester$unifiedLeg$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42038a;
        if (i2 == 0) {
            l.b(obj);
            String string = UUID.randomUUID().toString();
            string.getClass();
            c cVar = this.f42039c;
            boolean z = cVar.b == SkeletonTrigger.APP_STARTUP;
            f fVar = this.f42040d;
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b bVar = (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b) fVar.f42064a.get();
            a aVar = cVar.f42054d;
            in.swiggy.koordinates.core.e eVar = cVar.f42052a;
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            String strValueOf = String.valueOf(z);
            String str2 = aVar != null ? aVar.f42049g : null;
            String str3 = aVar != null ? aVar.f42050h : null;
            Boolean boolValueOf = aVar != null ? Boolean.valueOf(aVar.f42051i) : null;
            String str4 = str3;
            String str5 = aVar != null ? aVar.f42044a : "";
            if (aVar != null) {
                str = aVar.b;
            } else {
                RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE.getClass();
                str = "REQUEST_MODE_LOCATION_UPDATE";
            }
            in.swiggy.android.tejas.feature.discovery.pageskeleton.model.b bVar2 = new in.swiggy.android.tejas.feature.discovery.pageskeleton.model.b(d2, d3, z, strValueOf, str2, str4, new in.swiggy.android.tejas.feature.discovery.pageskeleton.model.c(string, new in.swiggy.android.tejas.feature.restaurant.model.h(str5, str, aVar != null ? aVar.f42045c : "", aVar != null ? aVar.f42047e : null, aVar != null ? aVar.f42046d : null, aVar != null ? aVar.f42048f : null), boolValueOf, 1048574));
            boolean z2 = z;
            kotlinx.coroutines.flow.g gVarB = bVar.b(bVar2);
            this.b = null;
            this.f42038a = 1;
            if (hVar instanceof u0) {
                throw ((u0) hVar).f88077a;
            }
            Object objCollect = gVarB.collect(new e(hVar, fVar, string, z2, this.f42041e), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
