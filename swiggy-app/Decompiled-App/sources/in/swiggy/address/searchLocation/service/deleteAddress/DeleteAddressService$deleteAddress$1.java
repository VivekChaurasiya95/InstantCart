package in.swiggy.address.searchLocation.service.deleteAddress;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.g;
import in.swiggy.android.dls.i;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.h;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.k;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.address.searchLocation.service.deleteAddress.DeleteAddressService$deleteAddress$1", f = "DeleteAddressService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class DeleteAddressService$deleteAddress$1 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f28490a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Address f28491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f28492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAddressService$deleteAddress$1(b bVar, Address address, d0 d0Var, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f28491c = address;
        this.f28492d = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        DeleteAddressService$deleteAddress$1 deleteAddressService$deleteAddress$1 = new DeleteAddressService$deleteAddress$1(this.b, this.f28491c, this.f28492d, dVar);
        deleteAddressService$deleteAddress$1.f28490a = obj;
        return deleteAddressService$deleteAddress$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeleteAddressService$deleteAddress$1) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String city;
        String city2;
        f fVar = (f) this.f28490a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = fVar instanceof h;
        d0 d0Var = this.f28492d;
        b bVar = this.b;
        if (z) {
            dagger.a aVar = bVar.b;
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar.get())).p();
            listP.getClass();
            ArrayList arrayList = new ArrayList(listP);
            Address address = this.f28491c;
            ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar.get())).b0(arrow.core.extensions.list.functorFilter.a.a(arrayList, new a(address, 0)));
            dagger.a aVar2 = bVar.f28498d;
            q qVar = ((j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar2.get())).f85010f.getValue()).b;
            if ((qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) && Intrinsics.e(((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a, address.getId())) {
                in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) aVar2.get();
                e eVar = new e(address.getLatitude(), address.getLongitude());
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
                ((in.swiggy.koordinates.compass.impl.c) bVar2).h(eVar, new k(city, addressString, city3, city2 != null ? city2 : ""));
            }
            dagger.a aVar3 = bVar.f28497c;
            String string = ((SharedPreferences) aVar3.get()).getString("gps_off_location_attributes", null);
            if (string != null && Intrinsics.e(((in.swiggy.koordinates.compass.analytics.f) m.t().a(string, in.swiggy.koordinates.compass.analytics.f.class)).f84829d, address.getId())) {
                Object obj2 = aVar3.get();
                obj2.getClass();
                SharedPreferences.Editor editorEdit = ((SharedPreferences) obj2).edit();
                editorEdit.remove("gps_off_location_attributes");
                editorEdit.apply();
            }
            if (Intrinsics.e(((SharedPreferences) aVar3.get()).getString("last_delivered_address_id", null), address.getId())) {
                Object obj3 = aVar3.get();
                obj3.getClass();
                SharedPreferences.Editor editorEdit2 = ((SharedPreferences) obj3).edit();
                editorEdit2.remove("last_delivered_address_id");
                editorEdit2.apply();
            }
            bVar.b(in.swiggy.address.searchLocation.service.deleteAddress.state.c.f28506a, d0Var);
            in.swiggy.android.mvvm.services.k kVar = bVar.f28499e;
            Drawable drawableMutate = kVar.f(i.dls_generic_delete_filled_24dp).mutate();
            drawableMutate.getClass();
            drawableMutate.setTint(kVar.a(g.errorRed1));
            ((in.swiggy.address.utils.c) bVar.f28500f).getClass();
            bVar.b(new in.swiggy.address.searchLocation.service.deleteAddress.state.f(new in.swiggy.dls.componentkit.snackbar.datamodels.g(address.x().concat(" has been successfully deleted"), (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableMutate, new com.swiggy.sand.badges.v1.a(19)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 2500L, false, (in.swiggy.android.dls.a) null, 84)), d0Var);
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            in.swiggy.android.mvvm.services.k kVar2 = bVar.f28499e;
            Drawable drawableMutate2 = kVar2.f(i.dls_generic_circular_warning_filled_24dp).mutate();
            drawableMutate2.getClass();
            drawableMutate2.setTint(kVar2.a(g.errorRed1));
            bVar.b(new in.swiggy.address.searchLocation.service.deleteAddress.state.f(new in.swiggy.dls.componentkit.snackbar.datamodels.g("Oops! Something went wrong. Please try again later.", (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableMutate2, new com.swiggy.sand.badges.v1.a(18)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 2500L, false, (in.swiggy.android.dls.a) null, 84)), d0Var);
        }
        return Unit.f87273a;
    }
}
