package in.swiggy.android.swiggylynx.plugin.addressplugin;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.apputils.EditAddressFormFieldsConfig;
import in.swiggy.android.apputils.OFOAddressFormFieldsConfig;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.dependencyconfig.g;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.swiggylynx.model.address.edit.AddressFormComponent;
import in.swiggy.android.swiggylynx.model.address.edit.AddressFormLynxConfig;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressDirectionsRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.EditReceiverDetailsRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.LynxAddressData;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.UserContext;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.swiggylynx.plugin.decx_chat.UpdateAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.location.getLocation.GPSLocationV2RequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import java.util.List;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface f extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final e Companion = e.f64984a;

    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        AddressFormFocusField addressFormFocusField;
        AddressFormFocusField addressFormFocusField2;
        m mVar;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str = cVar.b;
        com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, e.b)) {
            fVar.getClass();
            EditAddressRequestPayload editAddressRequestPayload = (EditAddressRequestPayload) fVar;
            d dVar2 = (d) this;
            str.getClass();
            dVar2.f64978h = swiggyLynxWebView;
            dVar2.f64980j = str;
            dVar2.f64979i = editAddressRequestPayload;
            dVar2.f64974d.getClass();
            AppCompatActivity appCompatActivity = dVar2.b;
            appCompatActivity.getClass();
            OperationType operationType = editAddressRequestPayload.f64885d;
            LynxAddressData lynxAddressData = editAddressRequestPayload.f64883a;
            int i2 = operationType == null ? -1 : in.swiggy.android.dependencyconfig.f.f41472a[operationType.ordinal()];
            if (i2 == 1) {
                in.swiggy.android.utils.c.m(appCompatActivity, null, new OFOAddressFormFieldsConfig(new AddressFormConfiguration(false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 16383, null), "ofo-add-shared-address", null, false, null), 151, null, o.y(lynxAddressData).toString(), null, null, 194);
                return;
            }
            if (i2 == 2) {
                Map mapC = editAddressRequestPayload.f64887f;
                AddressFormLynxConfig addressFormLynxConfig = editAddressRequestPayload.f64886e;
                if (mapC == null) {
                    mapC = p0.c();
                }
                String str2 = (String) mapC.get("screen_name");
                if (str2 == null) {
                    str2 = "ofo-add-shared-address";
                } else {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = "ofo-add-shared-address";
                    }
                }
                String str3 = str2;
                String string = o.y(lynxAddressData).toString();
                String str4 = lynxAddressData.n;
                AddressFormConfiguration addressFormConfigurationB = addressFormLynxConfig != null ? o.B(editAddressRequestPayload) : new AddressFormConfiguration(false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 16383, null);
                AddressFormComponent addressFormComponent = addressFormLynxConfig != null ? addressFormLynxConfig.f64878d : null;
                int i3 = addressFormComponent != null ? in.swiggy.android.addresskit.utils.a.f29947a[addressFormComponent.ordinal()] : -1;
                if (i3 == 1) {
                    addressFormFocusField = AddressFormFocusField.RECEIVER_DETAILS;
                } else if (i3 == 2) {
                    addressFormFocusField = AddressFormFocusField.LOCATION_DETAILS;
                } else {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            addressFormFocusField2 = null;
                        } else {
                            addressFormFocusField = AddressFormFocusField.DELIVERY_INSTRUCTIONS;
                        }
                        in.swiggy.android.utils.c.o(appCompatActivity, null, in.swiggy.android.utils.c.b(string, str4, null, str3, null, null, null, true, null, addressFormConfigurationB, addressFormFocusField2, false, p0.h("screen_name", mapC), 2420), 153);
                        return;
                    }
                    addressFormFocusField = AddressFormFocusField.BUILDING_PHOTO;
                }
                addressFormFocusField2 = addressFormFocusField;
                in.swiggy.android.utils.c.o(appCompatActivity, null, in.swiggy.android.utils.c.b(string, str4, null, str3, null, null, null, true, null, addressFormConfigurationB, addressFormFocusField2, false, p0.h("screen_name", mapC), 2420), 153);
                return;
            }
            if (i2 != 3 && i2 != 4 && i2 != 5) {
                if (!dVar2.f64975e || (mVar = dVar2.f64976f) == null) {
                    return;
                }
                EditAddressFormFieldsConfig editAddressFormFieldsConfig = new EditAddressFormFieldsConfig(o.B(editAddressRequestPayload), "cart");
                AppCompatActivity appCompatActivityA0 = mVar.a0();
                appCompatActivityA0.getClass();
                in.swiggy.android.utils.c.m(appCompatActivityA0, null, editAddressFormFieldsConfig, 148, null, o.y(lynxAddressData).toString(), null, null, 194);
                return;
            }
            Fragment fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("SaveRecipientDetailsBottomDialogFragment");
            if ((fragmentFindFragmentByTag instanceof SaveRecipientDetailsBottomDialogFragment ? (SaveRecipientDetailsBottomDialogFragment) fragmentFindFragmentByTag : null) == null && in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                in.swiggy.android.commonapp.navigator.a aVar = SaveRecipientDetailsBottomDialogFragment.i2;
                Address addressY = o.y(lynxAddressData);
                if (operationType == null) {
                    operationType = OperationType.ADD_RECEIVER_DETAILS_HALF_CARD_1;
                }
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragmentX = in.swiggy.android.commonapp.navigator.a.x(aVar, addressY, operationType, null, 8);
                saveRecipientDetailsBottomDialogFragmentX.d2 = dVar2.o;
                Context applicationContext = appCompatActivity.getApplicationContext();
                applicationContext.getClass();
                w1 w1Var = (w1) ((SwiggyApplication) applicationContext).u();
                saveRecipientDetailsBottomDialogFragmentX.x1 = (dagger.android.c) w1Var.o5.get();
                saveRecipientDetailsBottomDialogFragmentX.A1 = w1Var.z5;
                saveRecipientDetailsBottomDialogFragmentX.e2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                saveRecipientDetailsBottomDialogFragmentX.f2 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                in.swiggy.android.dodineoutwidgets.di.a.M(saveRecipientDetailsBottomDialogFragmentX, supportFragmentManager, "SaveRecipientDetailsBottomDialogFragment", true);
                return;
            }
            return;
        }
        if (Intrinsics.e(dVar, e.f64985c)) {
            fVar.getClass();
            EditAddressDirectionsRequestPayload editAddressDirectionsRequestPayload = (EditAddressDirectionsRequestPayload) fVar;
            d dVar3 = (d) this;
            str.getClass();
            dVar3.f64978h = swiggyLynxWebView;
            dVar3.f64980j = str;
            dVar3.f64974d.getClass();
            AppCompatActivity appCompatActivity2 = dVar3.b;
            appCompatActivity2.getClass();
            Fragment fragmentFindFragmentByTag2 = appCompatActivity2.getSupportFragmentManager().findFragmentByTag("DirectionsToReachBottomDialogFragment");
            if ((fragmentFindFragmentByTag2 instanceof DirectionsToReachBottomDialogFragment ? (DirectionsToReachBottomDialogFragment) fragmentFindFragmentByTag2 : null) == null && in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity2)) {
                in.swiggy.android.commonapp.navigator.d dVar4 = DirectionsToReachBottomDialogFragment.j2;
                Address addressY2 = o.y(editAddressDirectionsRequestPayload.f64879a);
                OperationType operationType2 = OperationType.UPDATE_INSTRUCTIONS;
                dVar4.getClass();
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragmentY = in.swiggy.android.commonapp.navigator.d.y(addressY2, operationType2, "cart");
                directionsToReachBottomDialogFragmentY.e2 = dVar3.n;
                Context applicationContext2 = appCompatActivity2.getApplicationContext();
                applicationContext2.getClass();
                ((w1) ((SwiggyApplication) applicationContext2).u()).a0(directionsToReachBottomDialogFragmentY);
                in.swiggy.android.dodineoutwidgets.di.a.M(directionsToReachBottomDialogFragmentY, appCompatActivity2.getSupportFragmentManager(), "DirectionsToReachBottomDialogFragment", false);
                return;
            }
            return;
        }
        if (Intrinsics.e(dVar, e.f64986d)) {
            fVar.getClass();
            EditReceiverDetailsRequestPayload editReceiverDetailsRequestPayload = (EditReceiverDetailsRequestPayload) fVar;
            d dVar5 = (d) this;
            str.getClass();
            dVar5.f64978h = swiggyLynxWebView;
            dVar5.f64980j = str;
            dVar5.f64974d.getClass();
            AppCompatActivity appCompatActivity3 = dVar5.b;
            appCompatActivity3.getClass();
            if (appCompatActivity3.isFinishing() || appCompatActivity3.getSupportFragmentManager().isDestroyed()) {
                return;
            }
            FragmentManager supportFragmentManager2 = appCompatActivity3.getSupportFragmentManager();
            supportFragmentManager2.getClass();
            if (supportFragmentManager2.findFragmentByTag("EditReceiverDetailsFragment") != null) {
                return;
            }
            EditReceiverDetailsFragment editReceiverDetailsFragment = new EditReceiverDetailsFragment();
            Bundle bundle = new Bundle();
            _COROUTINE.a.B("name", editReceiverDetailsRequestPayload.f64890a, bundle);
            _COROUTINE.a.B(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER, editReceiverDetailsRequestPayload.b, bundle);
            _COROUTINE.a.B("orderId", editReceiverDetailsRequestPayload.f64891c, bundle);
            _COROUTINE.a.B(EditReceiverDetailsProcessor.KEY_ADDRESS_TAG, editReceiverDetailsRequestPayload.f64892d, bundle);
            _COROUTINE.a.B(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, editReceiverDetailsRequestPayload.f64893e, bundle);
            _COROUTINE.a.B("screen_name", editReceiverDetailsRequestPayload.f64894f, bundle);
            bundle.putBoolean("cta_enabled", editReceiverDetailsRequestPayload.f64895g);
            editReceiverDetailsFragment.setArguments(bundle);
            editReceiverDetailsFragment.e1 = dVar5.f64983m;
            in.swiggy.android.dodineoutwidgets.di.a.M(editReceiverDetailsFragment, supportFragmentManager2, "EditReceiverDetailsFragment", false);
            return;
        }
        if (Intrinsics.e(dVar, e.f64987e)) {
            fVar.getClass();
            AddNewAddressRequestPayload addNewAddressRequestPayload = (AddNewAddressRequestPayload) fVar;
            d dVar6 = (d) this;
            str.getClass();
            dVar6.f64978h = swiggyLynxWebView;
            dVar6.f64980j = str;
            if (addNewAddressRequestPayload.f65003c != UserContext.OFO_EVENTS) {
                swiggyLynxWebView.b(str, 0, null, null, j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()));
                return;
            }
            dVar6.f64974d.getClass();
            AppCompatActivity appCompatActivity4 = dVar6.b;
            appCompatActivity4.getClass();
            List list = addNewAddressRequestPayload.f65004d;
            m mVar2 = dVar6.f64976f;
            if (mVar2 == null) {
                list.getClass();
                in.swiggy.android.utils.c.m(appCompatActivity4, null, com.moengage.core.internal.repository.e.f(list), 146, null, null, null, null, 194);
                return;
            } else {
                list.getClass();
                in.swiggy.android.utils.c.n(mVar2, com.moengage.core.internal.repository.e.f(list), null);
                return;
            }
        }
        if (Intrinsics.e(dVar, e.f64988f)) {
            d dVar7 = (d) this;
            fVar.getClass();
            str.getClass();
            c cVar3 = new c(dVar7, str, swiggyLynxWebView, 0);
            u1 u1Var = dVar7.f64981k;
            if (u1Var != null) {
                u1Var.e(null);
            }
            dVar7.f64981k = n.w(LifecycleOwnerKt.getLifecycleScope(dVar7.b), o0.f88175a.plus(cVar3), null, new AddressPlugin$processGetGPSLocation$1(dVar7, str, swiggyLynxWebView, null), 2);
            return;
        }
        if (Intrinsics.e(dVar, e.f64989g)) {
            GPSLocationV2RequestPayload gPSLocationV2RequestPayload = fVar instanceof GPSLocationV2RequestPayload ? (GPSLocationV2RequestPayload) fVar : null;
            d dVar8 = (d) this;
            str.getClass();
            if (gPSLocationV2RequestPayload == null) {
                d.G(str, swiggyLynxWebView);
                return;
            }
            c cVar4 = new c(dVar8, str, swiggyLynxWebView, 1);
            u1 u1Var2 = dVar8.f64981k;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            dVar8.f64981k = n.w(LifecycleOwnerKt.getLifecycleScope(dVar8.b), o0.f88175a.plus(cVar4), null, new AddressPlugin$processGetGPSLocationV2$1(gPSLocationV2RequestPayload, dVar8, str, swiggyLynxWebView, null), 2);
            return;
        }
        if (Intrinsics.e(dVar, e.f64990h)) {
            UpdateAddressRequestPayload updateAddressRequestPayload = fVar instanceof UpdateAddressRequestPayload ? (UpdateAddressRequestPayload) fVar : null;
            d dVar9 = (d) this;
            str.getClass();
            if (updateAddressRequestPayload != null) {
                String str5 = updateAddressRequestPayload.b;
                String str6 = updateAddressRequestPayload.f65228a;
                if (!StringsKt.T(str6) && !StringsKt.T(str5)) {
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    double d2 = updateAddressRequestPayload.f65229c;
                    double d3 = updateAddressRequestPayload.f65230d;
                    String str7 = updateAddressRequestPayload.f65232f;
                    boolean z = updateAddressRequestPayload.f65231e;
                    OrderType orderType = updateAddressRequestPayload.f65233g;
                    in.swiggy.android.dls.compose.filterchip.dropdown.a aVar2 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(ref$BooleanRef, swiggyLynxWebView, str, 21);
                    g gVar = dVar9.f64974d;
                    gVar.getClass();
                    str7.getClass();
                    orderType.getClass();
                    AppCompatActivity appCompatActivity5 = dVar9.b;
                    appCompatActivity5.getClass();
                    gVar.f41484m.a(str6, str5, d2, d3, str7, z, orderType, appCompatActivity5, aVar2);
                    return;
                }
            }
            swiggyLynxWebView.a(str, 1, "Invalid update address request: orderId/addressId missing", null, j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()));
        }
    }
}
