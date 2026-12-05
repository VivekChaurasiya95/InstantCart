package in.swiggy.android.track.addressUpdate;

import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.e0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.addressUpdate.TrackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1", f = "TrackAddressHalfCardViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class TrackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66161a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f66162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f66163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1(kotlin.coroutines.d dVar, l lVar, in.swiggy.koordinates.core.e eVar) {
        super(2, dVar);
        this.f66162c = lVar;
        this.f66163d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1 trackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1 = new TrackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1(dVar, this.f66162c, this.f66163d);
        trackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1.b = obj;
        return trackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String id;
        Object objA;
        float fRound;
        String str;
        Address address;
        l lVar = this.f66162c;
        q0 q0Var = lVar.s;
        MutableLiveData mutableLiveData = lVar.u;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66161a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.track.addressUpdate.usecase.f fVar = lVar.f66212e;
            in.swiggy.android.repositories.interfaces.a aVar = lVar.f66219l;
            if (aVar == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t();
            strT.getClass();
            Address address2 = lVar.f66215h;
            if (address2 == null || (id = address2.getId()) == null) {
                id = "";
            }
            float f2 = lVar.f66217j;
            this.b = null;
            this.f66161a = 1;
            boolean zO = com.facebook.appevents.j.O(fVar.f66251c.getValue("enable_li_eligible_addresses_api"), true);
            in.swiggy.koordinates.core.e eVar = this.f66163d;
            objA = zO ? fVar.a(strT, id, f2, eVar, this) : new in.swiggy.android.track.addressUpdate.usecase.d(fVar.b.b(eVar, null, null));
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
        in.swiggy.android.track.addressUpdate.usecase.e eVar2 = (in.swiggy.android.track.addressUpdate.usecase.e) objA;
        boolean z = eVar2 instanceof in.swiggy.android.track.addressUpdate.usecase.d;
        in.swiggy.android.composer.feature.poac.ui.event.c cVar = in.swiggy.android.composer.feature.poac.ui.event.c.f38125a;
        if (z) {
            ArrayList<Address> arrayList = ((in.swiggy.android.track.addressUpdate.usecase.d) eVar2).f66249a;
            ArrayList arrayList2 = new ArrayList();
            for (Address address3 : arrayList) {
                String id2 = address3.getId();
                Address address4 = lVar.f66215h;
                if (Intrinsics.e(id2, address4 != null ? address4.getId() : null) || address3.p() != 4) {
                    String id3 = address3.getId();
                    in.swiggy.android.swiggylocation.base.a aVar2 = lVar.p;
                    if (aVar2 == null) {
                        Intrinsics.l("addressPresentation");
                        throw null;
                    }
                    String id4 = address3.getId();
                    Address address5 = lVar.f66215h;
                    boolean z2 = !Intrinsics.e(id4, address5 != null ? address5.getId() : null);
                    AddressIconSize addressIconSize = AddressIconSize.size16;
                    addressIconSize.getClass();
                    int resId = ((in.swiggy.address.utils.c) aVar2).e(address3, addressIconSize, z2).getResId();
                    if (lVar.p == null) {
                        Intrinsics.l("addressPresentation");
                        throw null;
                    }
                    String strX = address3.x();
                    String strJ = address3.J();
                    String id5 = address3.getId();
                    Address address6 = lVar.f66215h;
                    boolean zE = Intrinsics.e(id5, address6 != null ? address6.getId() : null);
                    Address address7 = lVar.f66215h;
                    if (address7 != null) {
                        fRound = Math.round((address7.Y().distanceTo(address3.Y()) / 1000.0f) * 10.0f) / 10.0f;
                        if (fRound == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fRound = 0.0f;
                        }
                    } else {
                        fRound = Float.MAX_VALUE;
                    }
                    if (fRound == Float.MAX_VALUE) {
                        str = "-";
                    } else if (fRound == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        str = "0 km";
                    } else {
                        str = fRound + " km";
                    }
                    arrayList2.add(new in.swiggy.android.composer.feature.addressHalfCard.data.a(id3, str, strX, zE, resId, strJ, lVar.f66216i == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((address = lVar.f66215h) != null && address.Y().distanceTo(address3.Y()) <= lVar.f66216i)));
                }
            }
            e0.t(arrayList2, new androidx.camera.core.streamsharing.a(new in.swiggy.android.feature.address.a(13), 13));
            q0Var.getClass();
            q0Var.l(null, arrayList2);
            l.R3(lVar);
            mutableLiveData.postValue(cVar);
        } else if (eVar2 instanceof in.swiggy.android.track.addressUpdate.usecase.c) {
            in.swiggy.android.track.addressUpdate.models.e eVar3 = ((in.swiggy.android.track.addressUpdate.usecase.c) eVar2).f66248a;
            List<in.swiggy.android.track.addressUpdate.models.b> eligibleAddresses = eVar3.getEligibleAddresses();
            if (eligibleAddresses == null) {
                eligibleAddresses = EmptyList.f87280a;
            }
            List<in.swiggy.android.track.addressUpdate.models.b> ineligibleAddresses = eVar3.getIneligibleAddresses();
            if (ineligibleAddresses == null) {
                ineligibleAddresses = EmptyList.f87280a;
            }
            if (eligibleAddresses.isEmpty() && ineligibleAddresses.isEmpty()) {
                q0Var.k(EmptyList.f87280a);
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (in.swiggy.android.track.addressUpdate.models.b bVar : eligibleAddresses) {
                    String addressId = bVar.getAddressId();
                    int iU3 = l.U3(bVar.getType());
                    String title = bVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
                    String str2 = title == null ? "" : title;
                    String subtitle = bVar.getSubtitle();
                    String str3 = subtitle == null ? "" : subtitle;
                    boolean zE2 = Intrinsics.e(bVar.getIsSelected(), Boolean.TRUE);
                    Float distanceKm = bVar.getDistanceKm();
                    arrayList3.add(new in.swiggy.android.composer.feature.addressHalfCard.data.a(addressId, String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(distanceKm != null ? distanceKm.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)}, 1)).concat(" km"), str2, zE2, iU3, str3, true));
                }
                for (in.swiggy.android.track.addressUpdate.models.b bVar2 : ineligibleAddresses) {
                    String addressId2 = bVar2.getAddressId();
                    int iU4 = l.U3(bVar2.getType());
                    String title2 = bVar2.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
                    String str4 = title2 == null ? "" : title2;
                    String subtitle2 = bVar2.getSubtitle();
                    String str5 = subtitle2 == null ? "" : subtitle2;
                    Float distanceKm2 = bVar2.getDistanceKm();
                    arrayList3.add(new in.swiggy.android.composer.feature.addressHalfCard.data.a(addressId2, String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(distanceKm2 != null ? distanceKm2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)}, 1)).concat(" km"), str4, false, iU4, str5, false));
                }
                e0.t(arrayList3, new in.swiggy.android.feature.address.a(14));
                q0Var.getClass();
                q0Var.l(null, arrayList3);
            }
            l.R3(lVar);
            mutableLiveData.postValue(cVar);
        } else {
            if (!(eVar2 instanceof in.swiggy.android.track.addressUpdate.usecase.b)) {
                p.j();
                return null;
            }
            in.swiggy.android.analytics.interfaces.a aVarT3 = lVar.T3();
            String str6 = lVar.f66213f;
            String str7 = lVar.f66214g;
            Address address8 = lVar.f66215h;
            lVar.T3().a(aVarT3.f(9999, str6, "impression-address-change-load-failure", str7, l.S3(address8 != null ? address8.getId() : null, null, null)));
            mutableLiveData.postValue(new in.swiggy.android.composer.feature.poac.ui.event.a());
        }
        return Unit.f87273a;
    }
}
