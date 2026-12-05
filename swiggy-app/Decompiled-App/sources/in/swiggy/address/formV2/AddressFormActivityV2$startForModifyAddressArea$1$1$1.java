package in.swiggy.address.formV2;

import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.AddressFormActivityV2$startForModifyAddressArea$1$1$1", f = "AddressFormActivityV2.kt", l = {155}, m = "invokeSuspend", v = 1)
public final class AddressFormActivityV2$startForModifyAddressArea$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AddressFormConfig f27811a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AddressFormActivityV2 f27812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressFormConfig f27813d;

    /* JADX INFO: renamed from: in.swiggy.address.formV2.AddressFormActivityV2$startForModifyAddressArea$1$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.AddressFormActivityV2$startForModifyAddressArea$1$1$1$1", f = "AddressFormActivityV2.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AddressFormActivityV2 f27814a;
        public final /* synthetic */ AddressFormConfig b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AddressFormActivityV2 addressFormActivityV2, AddressFormConfig addressFormConfig, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f27814a = addressFormActivityV2;
            this.b = addressFormConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f27814a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            AddressFormActivityV2 addressFormActivityV2 = this.f27814a;
            addressFormActivityV2.setIntent(addressFormActivityV2.getIntent().putExtra("extra_address_form_config", this.b));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFormActivityV2$startForModifyAddressArea$1$1$1(AddressFormActivityV2 addressFormActivityV2, AddressFormConfig addressFormConfig, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f27812c = addressFormActivityV2;
        this.f27813d = addressFormConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressFormActivityV2$startForModifyAddressArea$1$1$1(this.f27812c, this.f27813d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFormActivityV2$startForModifyAddressArea$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AddressFormConfig addressFormConfig;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        AddressFormActivityV2 addressFormActivityV2 = this.f27812c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            MovieBeamLoginContextManager$State movieBeamLoginContextManager$State = in.swiggy.android.moviebeam.context.b.f57473a;
            MovieBeamLoginContextManager$State movieBeamLoginContextManager$State2 = MovieBeamLoginContextManager$State.ADDRESS_FORM_ACTIVE;
            if (movieBeamLoginContextManager$State == movieBeamLoginContextManager$State2 && in.swiggy.android.moviebeam.context.b.f57473a == movieBeamLoginContextManager$State2) {
                in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
            }
            AddressFormConfig addressFormConfig2 = (AddressFormConfig) addressFormActivityV2.C0().getValue();
            AddressFormConfig addressFormConfig3 = this.f27813d;
            AddressFormConfig addressFormConfigCopy$default = AddressFormConfig.copy$default(addressFormConfig2, addressFormConfig3.getAddressJson(), addressFormConfig3.getAddressId(), null, null, null, addressFormConfig3.getSearchedLocationUiDataConfiguration(), null, false, null, null, null, null, null, 8156, null);
            addressFormConfigCopy$default.getAddress();
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(addressFormActivityV2, addressFormConfigCopy$default, null);
            this.f27811a = addressFormConfigCopy$default;
            this.b = 1;
            if (n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            addressFormConfig = addressFormConfigCopy$default;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            addressFormConfig = this.f27811a;
            kotlin.l.b(obj);
        }
        addressFormActivityV2.v.k(addressFormConfig);
        addressFormActivityV2.D0().M3();
        return Unit.f87273a;
    }
}
