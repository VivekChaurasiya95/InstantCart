package in.swiggy.address.v5.ui.map;

import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.AddressMapManager$fetchAddressFromApi$1", f = "AddressMapManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressMapManager$fetchAddressFromApi$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f29080a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f29082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f29083e;

    /* JADX INFO: renamed from: in.swiggy.address.v5.ui.map.AddressMapManager$fetchAddressFromApi$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.AddressMapManager$fetchAddressFromApi$1$1", f = "AddressMapManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f29084a;
        public final /* synthetic */ b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function1 f29085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function0 f29086d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, Function1 function1, Function0 function0, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f29085c = function1;
            this.f29086d = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f29085c, this.f29086d, dVar);
            anonymousClass1.f29084a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Address address;
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f29084a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            boolean z = fVar instanceof in.swiggy.android.tejas.h;
            Function0 function0 = this.f29086d;
            if (!z || (address = (Address) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData()) == null) {
                function0.invoke();
            } else {
                b bVar = this.b;
                bVar.f29146g = address;
                b.n(bVar, new in.swiggy.koordinates.core.e(address.getLatitude(), bVar.f29146g.getLongitude()), true, this.f29085c, false, null, function0, 120);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.address.v5.ui.map.AddressMapManager$fetchAddressFromApi$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.AddressMapManager$fetchAddressFromApi$1$2", f = "AddressMapManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f29087a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0 function0, kotlin.coroutines.d dVar) {
            super(3, dVar);
            this.f29087a = function0;
        }

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new AnonymousClass2(this.f29087a, (kotlin.coroutines.d) obj3).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            this.f29087a.invoke();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressMapManager$fetchAddressFromApi$1(b bVar, String str, Function1 function1, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f29081c = str;
        this.f29082d = function1;
        this.f29083e = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AddressMapManager$fetchAddressFromApi$1 addressMapManager$fetchAddressFromApi$1 = new AddressMapManager$fetchAddressFromApi$1(this.b, this.f29081c, this.f29082d, this.f29083e, dVar);
        addressMapManager$fetchAddressFromApi$1.f29080a = obj;
        return addressMapManager$fetchAddressFromApi$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressMapManager$fetchAddressFromApi$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f29080a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        b bVar = this.b;
        kotlinx.coroutines.flow.g gVarB = bVar.f29145f.b(this.f29081c);
        Function1 function1 = this.f29082d;
        Function0 function0 = this.f29083e;
        kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(gVarB, new AnonymousClass1(bVar, function1, function0, null), 3), new AnonymousClass2(function0, null), 1), d0Var);
        return Unit.f87273a;
    }
}
