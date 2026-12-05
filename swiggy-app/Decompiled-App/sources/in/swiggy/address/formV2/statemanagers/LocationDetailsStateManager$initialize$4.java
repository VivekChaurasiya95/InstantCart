package in.swiggy.address.formV2.statemanagers;

import in.swiggy.address.formV2.statemanagers.common.UpdateSource;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.TowerInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.LocationDetailsStateManager$initialize$4", f = "LocationDetailsStateManager.kt", l = {171}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationDetailsStateManager$initialize$4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27884a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: in.swiggy.address.formV2.statemanagers.LocationDetailsStateManager$initialize$4$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.LocationDetailsStateManager$initialize$4$1", f = "LocationDetailsStateManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lin/swiggy/android/addresskit/models/AddressFormConfig;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<AddressFormConfig, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f27885a;
        public final /* synthetic */ h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f27885a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((AddressFormConfig) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String area;
            String addressString;
            AddressFormConfig addressFormConfig = (AddressFormConfig) this.f27885a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            Address address = addressFormConfig.getAddress();
            SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = addressFormConfig.getSearchedLocationUiDataConfiguration();
            String str = "";
            if ((searchedLocationUiDataConfiguration == null || (area = searchedLocationUiDataConfiguration.getPlaceSearchTitle()) == null) && (area = address.getArea()) == null) {
                area = "";
            }
            SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration2 = addressFormConfig.getSearchedLocationUiDataConfiguration();
            if ((searchedLocationUiDataConfiguration2 == null || (addressString = searchedLocationUiDataConfiguration2.getPlaceSearchSubTitle()) == null) && (addressString = address.getAddressString()) == null) {
                addressString = "";
            }
            TowerInfo towerInfo = address.getTowerInfo();
            h hVar = this.b;
            if (!Intrinsics.e(towerInfo, hVar.f28030m.getValue())) {
                hVar.f28030m.k(towerInfo);
                if (towerInfo != null) {
                    hVar.K3();
                }
            }
            if (towerInfo != null) {
                String name = towerInfo.getName();
                String strConcat = name != null ? name.concat(", ") : null;
                if (strConcat != null) {
                    str = strConcat;
                }
            }
            q0 q0Var = hVar.f28027j;
            in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), ((Object) str) + area + ", " + addressString, null, false, false, UpdateSource.USER_INPUT, null, null, 446);
            q0Var.getClass();
            q0Var.l(null, aVarA);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationDetailsStateManager$initialize$4(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LocationDetailsStateManager$initialize$4(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationDetailsStateManager$initialize$4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f27884a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h hVar = this.b;
            p0 p0Var = hVar.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(hVar, null);
            this.f27884a = 1;
            if (kotlinx.coroutines.flow.i.h(p0Var, anonymousClass1, this) == coroutineSingletons) {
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
