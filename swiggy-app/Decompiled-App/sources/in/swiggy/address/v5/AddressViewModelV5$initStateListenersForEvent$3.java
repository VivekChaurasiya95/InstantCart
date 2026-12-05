package in.swiggy.address.v5;

import in.swiggy.address.v5.ui.errorDialog.data.i;
import in.swiggy.address.v5.ui.errorDialog.data.k;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.AddressViewModelV5$initStateListenersForEvent$3", f = "AddressViewModelV5.kt", l = {210}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressViewModelV5$initStateListenersForEvent$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28938a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: in.swiggy.address.v5.AddressViewModelV5$initStateListenersForEvent$3$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.AddressViewModelV5$initStateListenersForEvent$3$1", f = "AddressViewModelV5.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/address/v5/ui/errorDialog/data/k;", "it", "", "<anonymous>", "(Lin/swiggy/address/v5/ui/errorDialog/data/k;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<k, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f28939a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f28939a = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f28939a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((k) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            e eVar = this.f28939a;
            in.swiggy.address.v5.ui.errorDialog.c cVar = eVar.v;
            String strD = eVar.N3().d(p0.c());
            Map mapP3 = eVar.P3();
            cVar.getClass();
            Object value = cVar.b.getValue();
            i iVar = value instanceof i ? (i) value : null;
            if (iVar != null) {
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put(EntityTileTextContainer.TITLE, iVar.f29041a);
                mapBuilder.put("primary_cta", in.swiggy.android.orderdetails.utils.b.x(iVar.f29044e));
                mapBuilder.put("secondary_cta", in.swiggy.android.orderdetails.utils.b.x(iVar.f29045f));
                MapBuilder mapBuilderB = mapBuilder.b();
                in.swiggy.android.analytics.interfaces.a aVar = cVar.f29032a;
                r rVar = t.f32023a;
                rVar.getClass();
                z1 z1Var = z1.f88597a;
                aVar.a(aVar.s("pin-selection-screen", "impression-error-dialog", strD, 9999, rVar.d(new r0(z1Var, z1Var), mapBuilderB), mapP3));
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressViewModelV5$initStateListenersForEvent$3(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressViewModelV5$initStateListenersForEvent$3(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressViewModelV5$initStateListenersForEvent$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28938a;
        if (i2 == 0) {
            l.b(obj);
            e eVar = this.b;
            e0 e0Var = eVar.w;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(eVar, null);
            this.f28938a = 1;
            if (kotlinx.coroutines.flow.i.h(e0Var, anonymousClass1, this) == coroutineSingletons) {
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
