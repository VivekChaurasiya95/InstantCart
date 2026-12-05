package in.swiggy.android.mvvm.viewmodels.account;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.utils.w;
import in.swiggy.koordinates.compass.core.dataModels.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.account.AddressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1", f = "AddressFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class AddressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f58000a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Address f58001c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1(i iVar, Address address, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f58001c = address;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AddressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1 addressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1 = new AddressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1(this.b, this.f58001c, dVar);
        addressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1.f58000a = obj;
        return addressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFragmentViewModel$deleteAddressDialogActions$2$1$onDeleteAddress$1) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String city;
        String city2;
        i iVar = this.b;
        MutableLiveData mutableLiveData = iVar.C0;
        in.swiggy.android.activityservices.impl.b bVar = iVar.D;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f58000a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            Address address = this.f58001c;
            address.getClass();
            q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) iVar.X3()).f85010f.getValue()).b;
            if ((qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) && Intrinsics.e(((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a, address.getId())) {
                in.swiggy.koordinates.compass.core.b bVarX3 = iVar.X3();
                in.swiggy.koordinates.core.e eVar = new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude());
                if (address.getSubLocality() != null) {
                    city = address.getSubLocality();
                } else if (address.getArea() != null) {
                    city = address.getArea();
                } else {
                    city = address.getCity() != null ? address.getCity() : "";
                }
                if (city == null) {
                    city = "";
                }
                String addressString = address.getAddressString();
                if (addressString == null) {
                    addressString = "";
                }
                String city3 = address.getCity();
                if (city3 == null) {
                    city3 = "Other";
                }
                if (address.getSubLocality() != null) {
                    city2 = address.getSubLocality();
                } else if (address.getArea() != null) {
                    city2 = address.getArea();
                } else {
                    city2 = address.getCity() != null ? address.getCity() : "";
                }
                if (city2 == null) {
                    city2 = "";
                }
                ((in.swiggy.koordinates.compass.impl.c) bVarX3).h(eVar, new in.swiggy.koordinates.compass.core.dataModels.k(city, addressString, city3, city2));
            }
            String string = iVar.a4().getString("gps_off_location_attributes", null);
            String string2 = iVar.a4().getString("last_delivered_address_id", null);
            SharedPreferences.Editor editorEdit = iVar.a4().edit();
            if (string != null) {
                in.swiggy.koordinates.compass.analytics.f fVar2 = (in.swiggy.koordinates.compass.analytics.f) kotlin.jvm.internal.m.t().a(string, in.swiggy.koordinates.compass.analytics.f.class);
                if (Intrinsics.e(fVar2 != null ? fVar2.f84829d : null, address.getId())) {
                    editorEdit.remove("gps_off_location_attributes");
                }
            }
            if (Intrinsics.e(string2, address.getId())) {
                editorEdit.remove("last_delivered_address_id");
            }
            editorEdit.apply();
            iVar.v4();
            if (iVar.U) {
                mutableLiveData.setValue(new in.swiggy.android.composer.feature.manageAddress.state.h(iVar.f4().getString(in.swiggy.android.commonapp.m.address_deleted_message), new e(iVar, 2)));
            } else {
                bVar.f29885e.G0(2000, iVar.f4().getString(in.swiggy.android.commonapp.m.address_deleted_message));
            }
            w wVar = iVar.M;
            if (wVar == null) {
                Intrinsics.l("ofoUtil");
                throw null;
            }
            String id = address.getId();
            wVar.f68113e.remove(id != null ? id : "");
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            if (!iVar.U) {
                bVar.f29885e.G0(2000, iVar.f4().getString(in.swiggy.android.commonapp.m.address_delete_request_failed));
            }
            mutableLiveData.setValue(new in.swiggy.android.composer.feature.manageAddress.state.h(iVar.f4().getString(in.swiggy.android.commonapp.m.address_delete_request_failed), new e(iVar, 3)));
        }
        return Unit.f87273a;
    }
}
