package in.swiggy.android.activities;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29835a;
    public final /* synthetic */ DaggerAppCompatActivity b;

    public /* synthetic */ d(DaggerAppCompatActivity daggerAppCompatActivity, int i2) {
        this.f29835a = i2;
        this.b = daggerAppCompatActivity;
    }

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        int i2 = this.f29835a;
        DaggerAppCompatActivity daggerAppCompatActivity = this.b;
        switch (i2) {
            case 0:
                AddressActivityV5 addressActivityV5 = (AddressActivityV5) daggerAppCompatActivity;
                ActivityResult activityResult = (ActivityResult) obj;
                int i3 = AddressActivityV5.y;
                activityResult.getClass();
                Intent intent = activityResult.b;
                if (activityResult.f189a != -1) {
                    return;
                }
                addressActivityV5.C0().W3();
                if (Intrinsics.e(intent != null ? Boolean.valueOf(intent.getBooleanExtra("pickCurrentLocation", false)) : null, Boolean.TRUE)) {
                    addressActivityV5.C0().c4();
                    return;
                }
                androidx.compose.foundation.lazy.staggeredgrid.t tVar = addressActivityV5.C0().f28992l;
                tVar.f4233a = false;
                kotlinx.coroutines.flow.q0 q0Var = (kotlinx.coroutines.flow.q0) tVar.f4236e;
                q0Var.getClass();
                q0Var.l(null, in.swiggy.address.v5.ui.permissionCard.a.f29202a);
                addressActivityV5.C0().L3(in.swiggy.address.v5.ui.errorDialog.data.a.f29034a);
                String stringExtra = intent != null ? intent.getStringExtra("placeId") : null;
                SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = (SearchedLocationUiDataConfiguration) kotlin.jvm.internal.m.t().a(intent != null ? intent.getStringExtra("place_area_name") : null, SearchedLocationUiDataConfiguration.class);
                if (stringExtra != null) {
                    addressActivityV5.C0().V3(stringExtra, searchedLocationUiDataConfiguration);
                    return;
                }
                in.swiggy.address.v5.e eVarC0 = addressActivityV5.C0();
                in.swiggy.koordinates.compass.core.b bVar = addressActivityV5.f29747k;
                if (bVar == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.f85061a;
                in.swiggy.koordinates.compass.core.b bVar2 = addressActivityV5.f29747k;
                if (bVar2 != null) {
                    in.swiggy.address.v5.e.U3(eVarC0, d2, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a.b, false);
                    return;
                } else {
                    Intrinsics.l("locationContext");
                    throw null;
                }
            case 1:
                AddressActivityV5 addressActivityV6 = (AddressActivityV5) daggerAppCompatActivity;
                ActivityResult activityResult2 = (ActivityResult) obj;
                int i4 = AddressActivityV5.y;
                activityResult2.getClass();
                Intent intent2 = activityResult2.b;
                int i5 = activityResult2.f189a;
                if (i5 != -1) {
                    return;
                }
                if (intent2 != null) {
                    addressActivityV6.setResult(i5, intent2);
                } else {
                    addressActivityV6.setResult(i5);
                }
                addressActivityV6.finish();
                return;
            case 2:
                AddressActivityV5 addressActivityV7 = (AddressActivityV5) daggerAppCompatActivity;
                int i6 = AddressActivityV5.y;
                ((ActivityResult) obj).getClass();
                if (in.swiggy.android.widget.griddishfirst.view.di.a.B(addressActivityV7) instanceof in.swiggy.address.ui.addAddress.a) {
                    addressActivityV7.C0().Y3();
                    return;
                }
                return;
            default:
                RequestAddressActivity requestAddressActivity = (RequestAddressActivity) daggerAppCompatActivity;
                ActivityResult activityResult3 = (ActivityResult) obj;
                int i7 = RequestAddressActivity.s;
                activityResult3.getClass();
                if (activityResult3.f189a != -1) {
                    return;
                }
                in.swiggy.address.requestAddress.b bVarC0 = requestAddressActivity.C0();
                bVarC0.f28382k.k(com.bumptech.glide.e.o((in.swiggy.koordinates.compass.core.b) bVarC0.f28373a.f369c));
                bVarC0.J3();
                return;
        }
    }
}
