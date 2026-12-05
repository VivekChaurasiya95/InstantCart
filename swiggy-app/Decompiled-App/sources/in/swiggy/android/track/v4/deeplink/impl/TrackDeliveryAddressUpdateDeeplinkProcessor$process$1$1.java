package in.swiggy.android.track.v4.deeplink.impl;

import androidx.fragment.app.FragmentManager;
import androidx.work.impl.model.p;
import com.swiggy.pos.service.grpc.v1.AddressEditState;
import com.swiggy.pos.service.grpc.v1.AddressEditStateDetails;
import com.swiggy.pos.service.grpc.v1.AddressEditStateResponse;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.track.addressUpdate.handlers.APIFailureCase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.deeplink.impl.TrackDeliveryAddressUpdateDeeplinkProcessor$process$1$1", f = "TrackDeliveryAddressUpdateDeeplinkProcessor.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackDeliveryAddressUpdateDeeplinkProcessor$process$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66785a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f66786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f66787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f66788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f66789f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackDeliveryAddressUpdateDeeplinkProcessor$process$1$1(j jVar, String str, double d2, double d3, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f66786c = str;
        this.f66787d = d2;
        this.f66788e = d3;
        this.f66789f = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackDeliveryAddressUpdateDeeplinkProcessor$process$1$1(this.b, this.f66786c, this.f66787d, this.f66788e, this.f66789f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackDeliveryAddressUpdateDeeplinkProcessor$process$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        String string;
        j jVar = this.b;
        TrackOrderActivity trackOrderActivity = jVar.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66785a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.track.addressUpdate.usecase.a aVar = jVar.f66807c;
            if (aVar == null) {
                Intrinsics.l("addressUpdateEligibilityUseCase");
                throw null;
            }
            String str = jVar.f66806a.f66964a;
            this.f66785a = 1;
            objA = aVar.a(str, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objA = obj;
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objA;
        if (trackOrderActivity.isFinishing() || trackOrderActivity.isDestroyed()) {
            return Unit.f87273a;
        }
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        String str2 = this.f66786c;
        if (z) {
            AddressEditStateDetails info = ((AddressEditStateResponse) ((in.swiggy.android.tejas.h) fVar).c()).getInfo();
            AddressEditState address_edit_state = info != null ? info.getAddress_edit_state() : null;
            float permitted_distance_in_km = info != null ? (float) info.getPermitted_distance_in_km() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (info == null || (string = info.getEdit_state_message()) == null || string.length() <= 0) {
                string = null;
            }
            boolean zE = Intrinsics.e(address_edit_state, AddressEditState.ADDRESS_EDIT_STATE_UNEDITED.INSTANCE);
            in.swiggy.android.track.v4.service.d dVar = jVar.f66808d;
            if (zE) {
                if (dVar == null) {
                    Intrinsics.l("trackActivityService");
                    throw null;
                }
                str2.getClass();
                if (dVar.f67148i == null) {
                    Intrinsics.l("mTrackInterface");
                    throw null;
                }
                FragmentManager supportFragmentManager = dVar.f67141a.getSupportFragmentManager();
                supportFragmentManager.getClass();
                String str3 = dVar.f67145f.f66964a;
                Address address = new Address();
                address.Q0(str2);
                address.T0(this.f66787d);
                address.U0(this.f66788e);
                in.swiggy.android.track.v4.service.b bVar = new in.swiggy.android.track.v4.service.b(dVar, 0);
                in.swiggy.android.track.v4.service.a aVar2 = new in.swiggy.android.track.v4.service.a(dVar);
                String str4 = dVar.f67149j;
                TrackAddressHalfCardFragment.A0.getClass();
                in.swiggy.android.mxn_common.helpers.b.K(supportFragmentManager, str3, address, permitted_distance_in_km, bVar, aVar2, str4, null, null);
            } else {
                if (dVar == null) {
                    Intrinsics.l("trackActivityService");
                    throw null;
                }
                if (string == null) {
                    in.swiggy.android.mvvm.services.k kVar = jVar.f66809e;
                    if (kVar == null) {
                        Intrinsics.l("resourcesService");
                        throw null;
                    }
                    string = kVar.getString(in.swiggy.android.track.n.address_change_generic_message);
                }
                dVar.c(str2, string, this.f66789f ? APIFailureCase.EDIT_NOT_ELIGIBLE_DE_ASSIGNED : APIFailureCase.EDIT_NOT_ELIGIBLE_FROM_API);
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            in.swiggy.android.track.v4.service.d dVar2 = jVar.f66808d;
            if (dVar2 == null) {
                Intrinsics.l("trackActivityService");
                throw null;
            }
            in.swiggy.android.mvvm.services.k kVar2 = jVar.f66809e;
            if (kVar2 == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            dVar2.c(str2, kVar2.getString(in.swiggy.android.track.n.address_change_generic_message), APIFailureCase.EDIT_ELIGIBILITY_API_FAILED);
        }
        return Unit.f87273a;
    }
}
