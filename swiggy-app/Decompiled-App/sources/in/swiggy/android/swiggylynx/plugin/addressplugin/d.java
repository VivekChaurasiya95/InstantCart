package in.swiggy.android.swiggylynx.plugin.addressplugin;

import android.app.Activity;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.WorkSource;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.s0;
import androidx.compose.ui.input.pointer.b0;
import androidx.databinding.w;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import com.google.android.gms.internal.location.zzce;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.Task;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.dependencyconfig.g;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressFullFormResponsePayload;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressResponsePayload;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressResponsePayload;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.UserContext;
import in.swiggy.android.swiggylynx.plugin.location.getLocation.GPSLocationV2RequestPayload;
import in.swiggy.android.swiggylynx.plugin.location.selectedlocation.GPSLocationResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.dataModels.i;
import in.swiggy.koordinates.compass.permission.LocationPermissionException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements f {

    @NotNull
    public static final b Companion = new b();
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f64973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f64974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f64975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f64976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.permission.d f64977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SwiggyLynxWebView f64978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditAddressRequestPayload f64979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f64980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u1 f64981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public kotlinx.coroutines.m f64982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.nux.login.b f64983m = new in.swiggy.android.nux.login.b(this, 25);
    public final in.swiggy.android.mvvm.viewmodels.address.e n = new in.swiggy.android.mvvm.viewmodels.address.e(this, 16);
    public final in.swiggy.android.dogallery.ui.gallery.tab.a o = new in.swiggy.android.dogallery.ui.gallery.tab.a(this, 8);

    public d(AppCompatActivity appCompatActivity, in.swiggy.koordinates.compass.core.b bVar, g gVar, boolean z, in.swiggy.android.base.services.uicomponent.a aVar, in.swiggy.android.permission.d dVar) {
        this.b = appCompatActivity;
        this.f64973c = bVar;
        this.f64974d = gVar;
        this.f64975e = z;
        this.f64976f = aVar;
        this.f64977g = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x017f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0184  */
    /* JADX WARN: Code duplicated, block: B:47:0x0191  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a0, code lost:
    
        if (r41.E(r7, r6, r5, r3) == r4) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object D(d dVar, GPSLocationV2RequestPayload gPSLocationV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView, ContinuationImpl continuationImpl) {
        AddressPlugin$getLocationWithPermissionRequest$1 addressPlugin$getLocationWithPermissionRequest$1;
        boolean zBooleanValue;
        String str2;
        GPSLocationV2RequestPayload gPSLocationV2RequestPayload2;
        com.swiggy.lynx.webinterface.a aVar;
        LocationManager locationManager;
        Object objS;
        boolean z;
        String str3;
        GPSLocationV2RequestPayload gPSLocationV2RequestPayload3;
        AppCompatActivity appCompatActivity = dVar.b;
        if (continuationImpl instanceof AddressPlugin$getLocationWithPermissionRequest$1) {
            addressPlugin$getLocationWithPermissionRequest$1 = (AddressPlugin$getLocationWithPermissionRequest$1) continuationImpl;
            int i2 = addressPlugin$getLocationWithPermissionRequest$1.f64960g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressPlugin$getLocationWithPermissionRequest$1.f64960g = i2 - Integer.MIN_VALUE;
            } else {
                addressPlugin$getLocationWithPermissionRequest$1 = new AddressPlugin$getLocationWithPermissionRequest$1(dVar, continuationImpl);
            }
        } else {
            addressPlugin$getLocationWithPermissionRequest$1 = new AddressPlugin$getLocationWithPermissionRequest$1(dVar, continuationImpl);
        }
        Object objS2 = addressPlugin$getLocationWithPermissionRequest$1.f64958e;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressPlugin$getLocationWithPermissionRequest$1.f64960g;
        int i4 = 2;
        if (i3 != 0) {
            if (i3 == 1) {
                aVar = addressPlugin$getLocationWithPermissionRequest$1.f64956c;
                str2 = addressPlugin$getLocationWithPermissionRequest$1.b;
                gPSLocationV2RequestPayload2 = addressPlugin$getLocationWithPermissionRequest$1.f64955a;
                l.b(objS2);
            } else if (i3 == 2) {
                z = addressPlugin$getLocationWithPermissionRequest$1.f64957d;
                aVar = addressPlugin$getLocationWithPermissionRequest$1.f64956c;
                str3 = addressPlugin$getLocationWithPermissionRequest$1.b;
                gPSLocationV2RequestPayload3 = addressPlugin$getLocationWithPermissionRequest$1.f64955a;
                l.b(objS2);
                if (!((Boolean) objS2).booleanValue()) {
                    str2 = str3;
                    G(str2, aVar);
                    return Unit.f87273a;
                }
                addressPlugin$getLocationWithPermissionRequest$1.f64955a = null;
                addressPlugin$getLocationWithPermissionRequest$1.b = null;
                addressPlugin$getLocationWithPermissionRequest$1.f64956c = null;
                addressPlugin$getLocationWithPermissionRequest$1.f64957d = z;
                addressPlugin$getLocationWithPermissionRequest$1.f64960g = 3;
            } else {
                if (i3 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objS2);
            }
            return Unit.f87273a;
        }
        l.b(objS2);
        appCompatActivity.getClass();
        zBooleanValue = androidx.compose.ui.graphics.b.a(appCompatActivity, "android.permission.ACCESS_FINE_LOCATION") == 0;
        if (zBooleanValue) {
            str2 = str;
            gPSLocationV2RequestPayload2 = gPSLocationV2RequestPayload;
            aVar = swiggyLynxWebView;
            if (zBooleanValue) {
                addressPlugin$getLocationWithPermissionRequest$1.f64955a = gPSLocationV2RequestPayload2;
                addressPlugin$getLocationWithPermissionRequest$1.b = str2;
                addressPlugin$getLocationWithPermissionRequest$1.f64956c = aVar;
                addressPlugin$getLocationWithPermissionRequest$1.f64957d = zBooleanValue;
                addressPlugin$getLocationWithPermissionRequest$1.f64960g = 2;
                locationManager = dVar.f64974d.f41473a;
                locationManager.getClass();
                if (!locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network")) {
                    objS = Boolean.TRUE;
                } else {
                    kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(addressPlugin$getLocationWithPermissionRequest$1));
                    mVar.t();
                    dVar.f64982l = mVar;
                    com.google.android.gms.location.g.a(100);
                    LocationRequest locationRequest = new LocationRequest(100, 0L, 0L, Math.max(0L, 0L), Long.MAX_VALUE, Long.MAX_VALUE, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, 0L, 0, 0, null, false, new WorkSource(null), null);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(locationRequest);
                    LocationSettingsRequest locationSettingsRequest = new LocationSettingsRequest(arrayList, false, false);
                    int i5 = com.google.android.gms.location.d.f21146a;
                    Task taskCheckLocationSettings = new zzce((Activity) appCompatActivity).checkLocationSettings(locationSettingsRequest);
                    taskCheckLocationSettings.getClass();
                    taskCheckLocationSettings.g(new a0(new s0(mVar, dVar, 20), 4));
                    taskCheckLocationSettings.d(new com.airbnb.lottie.network.f(21, dVar, mVar));
                    mVar.v(new b0(dVar, 9));
                    objS = mVar.s();
                }
                if (objS != obj) {
                    Object obj2 = objS;
                    z = zBooleanValue;
                    objS2 = obj2;
                    str3 = str2;
                    gPSLocationV2RequestPayload3 = gPSLocationV2RequestPayload2;
                    if (!((Boolean) objS2).booleanValue()) {
                        addressPlugin$getLocationWithPermissionRequest$1.f64955a = null;
                        addressPlugin$getLocationWithPermissionRequest$1.b = null;
                        addressPlugin$getLocationWithPermissionRequest$1.f64956c = null;
                        addressPlugin$getLocationWithPermissionRequest$1.f64957d = z;
                        addressPlugin$getLocationWithPermissionRequest$1.f64960g = 3;
                    } else {
                        str2 = str3;
                    }
                }
            }
            G(str2, aVar);
            return Unit.f87273a;
        }
        addressPlugin$getLocationWithPermissionRequest$1.f64955a = gPSLocationV2RequestPayload;
        str2 = str;
        addressPlugin$getLocationWithPermissionRequest$1.b = str2;
        addressPlugin$getLocationWithPermissionRequest$1.f64956c = swiggyLynxWebView;
        addressPlugin$getLocationWithPermissionRequest$1.f64957d = zBooleanValue;
        addressPlugin$getLocationWithPermissionRequest$1.f64960g = 1;
        kotlinx.coroutines.m mVar2 = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(addressPlugin$getLocationWithPermissionRequest$1));
        mVar2.t();
        if (dVar.f64977g == null) {
            k kVar = Result.b;
            mVar2.resumeWith(Boolean.FALSE);
        } else {
            w wVar = new w(i4, mVar2, dVar);
            mVar2.v(new s0(21, dVar, wVar));
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(appCompatActivity);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            n.w(lifecycleScope, kotlinx.coroutines.internal.m.f88127a.f87714d, null, new AddressPlugin$requestLocationPermission$2$2(dVar, wVar, null), 2);
        }
        objS2 = mVar2.s();
        if (objS2 != obj) {
            gPSLocationV2RequestPayload2 = gPSLocationV2RequestPayload;
            aVar = swiggyLynxWebView;
        }
        return obj;
        zBooleanValue = ((Boolean) objS2).booleanValue();
        if (zBooleanValue) {
            addressPlugin$getLocationWithPermissionRequest$1.f64955a = gPSLocationV2RequestPayload2;
            addressPlugin$getLocationWithPermissionRequest$1.b = str2;
            addressPlugin$getLocationWithPermissionRequest$1.f64956c = aVar;
            addressPlugin$getLocationWithPermissionRequest$1.f64957d = zBooleanValue;
            addressPlugin$getLocationWithPermissionRequest$1.f64960g = 2;
            locationManager = dVar.f64974d.f41473a;
            locationManager.getClass();
            if (locationManager.isProviderEnabled("gps")) {
                objS = Boolean.TRUE;
            } else {
                objS = Boolean.TRUE;
            }
            if (objS != obj) {
                Object obj3 = objS;
                z = zBooleanValue;
                objS2 = obj3;
                str3 = str2;
                gPSLocationV2RequestPayload3 = gPSLocationV2RequestPayload2;
                if (!((Boolean) objS2).booleanValue()) {
                    addressPlugin$getLocationWithPermissionRequest$1.f64955a = null;
                    addressPlugin$getLocationWithPermissionRequest$1.b = null;
                    addressPlugin$getLocationWithPermissionRequest$1.f64956c = null;
                    addressPlugin$getLocationWithPermissionRequest$1.f64957d = z;
                    addressPlugin$getLocationWithPermissionRequest$1.f64960g = 3;
                } else {
                    str2 = str3;
                }
            }
            return obj;
        }
        G(str2, aVar);
        return Unit.f87273a;
    }

    public static void G(String str, com.swiggy.lynx.webinterface.a aVar) {
        str.getClass();
        aVar.getClass();
        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
        aVar.a(str, 1, null, aVar2, aVar2.serializer());
    }

    public static void H(in.swiggy.koordinates.compass.core.dataModels.a aVar, String str, com.swiggy.lynx.webinterface.a aVar2) {
        str.getClass();
        aVar2.getClass();
        in.swiggy.koordinates.core.e eVar = aVar.f84847a;
        aVar2.b(str, 0, null, new GPSLocationResponsePayload(eVar.f85061a, eVar.b), GPSLocationResponsePayload.INSTANCE.serializer());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object E(GPSLocationV2RequestPayload gPSLocationV2RequestPayload, String str, com.swiggy.lynx.webinterface.a aVar, ContinuationImpl continuationImpl) throws LocationPermissionException {
        AddressPlugin$getLocationWithAccuracy$1 addressPlugin$getLocationWithAccuracy$1;
        String str2;
        Object obj;
        com.swiggy.lynx.webinterface.a aVar2;
        GPSLocationV2RequestPayload gPSLocationV2RequestPayload2 = gPSLocationV2RequestPayload;
        if (continuationImpl instanceof AddressPlugin$getLocationWithAccuracy$1) {
            addressPlugin$getLocationWithAccuracy$1 = (AddressPlugin$getLocationWithAccuracy$1) continuationImpl;
            int i2 = addressPlugin$getLocationWithAccuracy$1.f64950f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressPlugin$getLocationWithAccuracy$1.f64950f = i2 - Integer.MIN_VALUE;
            } else {
                addressPlugin$getLocationWithAccuracy$1 = new AddressPlugin$getLocationWithAccuracy$1(this, continuationImpl);
            }
        } else {
            addressPlugin$getLocationWithAccuracy$1 = new AddressPlugin$getLocationWithAccuracy$1(this, continuationImpl);
        }
        Object obj2 = addressPlugin$getLocationWithAccuracy$1.f64948d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressPlugin$getLocationWithAccuracy$1.f64950f;
        if (i3 == 0) {
            l.b(obj2);
            in.swiggy.koordinates.compass.core.dataModels.b bVar = new in.swiggy.koordinates.compass.core.dataModels.b(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, 1, 300000L, gPSLocationV2RequestPayload2.b ? gPSLocationV2RequestPayload2.f65402c : 500.0d);
            addressPlugin$getLocationWithAccuracy$1.f64946a = gPSLocationV2RequestPayload2;
            str2 = str;
            addressPlugin$getLocationWithAccuracy$1.b = str2;
            addressPlugin$getLocationWithAccuracy$1.f64947c = aVar;
            addressPlugin$getLocationWithAccuracy$1.f64950f = 1;
            Object objB = ((in.swiggy.koordinates.compass.impl.c) this.f64973c).b(bVar, true, false, addressPlugin$getLocationWithAccuracy$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objB;
            aVar2 = aVar;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar2 = addressPlugin$getLocationWithAccuracy$1.f64947c;
            String str3 = addressPlugin$getLocationWithAccuracy$1.b;
            GPSLocationV2RequestPayload gPSLocationV2RequestPayload3 = addressPlugin$getLocationWithAccuracy$1.f64946a;
            l.b(obj2);
            str2 = str3;
            gPSLocationV2RequestPayload2 = gPSLocationV2RequestPayload3;
            obj = obj2;
        }
        i iVar = (i) obj;
        if (iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f) {
            in.swiggy.koordinates.compass.core.dataModels.a aVar3 = ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).f84861a;
            boolean z = aVar3.b <= ((double) gPSLocationV2RequestPayload2.f65402c);
            if (!gPSLocationV2RequestPayload2.b || z) {
                H(aVar3, str2, aVar2);
            } else {
                G(str2, aVar2);
            }
        } else {
            G(str2, aVar2);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(String str, SwiggyLynxWebView swiggyLynxWebView, ContinuationImpl continuationImpl) throws LocationPermissionException {
        AddressPlugin$getLocationWithExistingPermissions$1 addressPlugin$getLocationWithExistingPermissions$1;
        if (continuationImpl instanceof AddressPlugin$getLocationWithExistingPermissions$1) {
            addressPlugin$getLocationWithExistingPermissions$1 = (AddressPlugin$getLocationWithExistingPermissions$1) continuationImpl;
            int i2 = addressPlugin$getLocationWithExistingPermissions$1.f64954e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressPlugin$getLocationWithExistingPermissions$1.f64954e = i2 - Integer.MIN_VALUE;
            } else {
                addressPlugin$getLocationWithExistingPermissions$1 = new AddressPlugin$getLocationWithExistingPermissions$1(this, continuationImpl);
            }
        } else {
            addressPlugin$getLocationWithExistingPermissions$1 = new AddressPlugin$getLocationWithExistingPermissions$1(this, continuationImpl);
        }
        Object objB = addressPlugin$getLocationWithExistingPermissions$1.f64952c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressPlugin$getLocationWithExistingPermissions$1.f64954e;
        if (i3 == 0) {
            l.b(objB);
            in.swiggy.koordinates.compass.core.dataModels.b bVar = new in.swiggy.koordinates.compass.core.dataModels.b(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, 1, 300000L, 500.0d);
            addressPlugin$getLocationWithExistingPermissions$1.f64951a = str;
            addressPlugin$getLocationWithExistingPermissions$1.b = swiggyLynxWebView;
            addressPlugin$getLocationWithExistingPermissions$1.f64954e = 1;
            objB = ((in.swiggy.koordinates.compass.impl.c) this.f64973c).b(bVar, false, true, addressPlugin$getLocationWithExistingPermissions$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            swiggyLynxWebView = addressPlugin$getLocationWithExistingPermissions$1.b;
            str = addressPlugin$getLocationWithExistingPermissions$1.f64951a;
            l.b(objB);
        }
        i iVar = (i) objB;
        if (iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f) {
            H(((in.swiggy.koordinates.compass.core.dataModels.f) iVar).f84861a, str, swiggyLynxWebView);
        } else {
            G(str, swiggyLynxWebView);
        }
        return Unit.f87273a;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        f.Companion.getClass();
        return kotlin.collections.a0.e(e.b, e.f64985c, e.f64986d, e.f64987e, e.f64988f, e.f64989g, e.f64990h);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d, com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        SwiggyLynxWebView swiggyLynxWebView;
        SwiggyLynxWebView swiggyLynxWebView2;
        Address address;
        String id;
        kotlinx.coroutines.m mVar;
        if (i2 == 146) {
            if (i3 != -1 || intent == null) {
                String str = this.f64980j;
                if (str == null || (swiggyLynxWebView = this.f64978h) == null) {
                    return;
                }
                swiggyLynxWebView.b(str, 0, null, null, j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()));
                return;
            }
            in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
            Bundle extras = intent.getExtras();
            Address address2 = (Address) cVarT.a(extras != null ? extras.getString("addressJson") : null, Address.class);
            String id2 = address2 != null ? address2.getId() : null;
            if (id2 == null) {
                id2 = "";
            }
            AddNewAddressResponsePayload addNewAddressResponsePayload = new AddNewAddressResponsePayload(id2, UserContext.OFO_EVENTS);
            String str2 = this.f64980j;
            if (str2 == null || (swiggyLynxWebView2 = this.f64978h) == null) {
                return;
            }
            swiggyLynxWebView2.b(str2, 0, null, addNewAddressResponsePayload, AddNewAddressResponsePayload.INSTANCE.serializer());
            return;
        }
        if (i2 == 148 || i2 == 151) {
            if (i3 != -1 || intent == null) {
                this.f64980j = null;
                this.f64978h = null;
                this.f64979i = null;
                return;
            }
            Bundle extras2 = intent.getExtras();
            String string = extras2 != null ? extras2.getString("addressJson") : null;
            EditAddressResponsePayload editAddressResponsePayload = new EditAddressResponsePayload(string, null);
            String str3 = this.f64980j;
            SwiggyLynxWebView swiggyLynxWebView3 = this.f64978h;
            this.f64980j = null;
            this.f64978h = null;
            this.f64979i = null;
            if (str3 != null && swiggyLynxWebView3 != null) {
                swiggyLynxWebView3.b(str3, 0, null, editAddressResponsePayload, EditAddressResponsePayload.INSTANCE.serializer());
            }
            if (i2 != 151 || string == null || (id = (address = (Address) kotlin.jvm.internal.m.t().a(string, Address.class)).getId()) == null) {
                return;
            }
            ((in.swiggy.koordinates.compass.impl.c) this.f64973c).g(new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude()), id);
            return;
        }
        if (i2 != 153) {
            if (i2 == 294 && (mVar = this.f64982l) != null) {
                if (mVar.x()) {
                    k kVar = Result.b;
                    mVar.resumeWith(Boolean.valueOf(i3 == -1));
                }
                this.f64982l = null;
                return;
            }
            return;
        }
        if (i3 != -1 || intent == null) {
            String str4 = this.f64980j;
            SwiggyLynxWebView swiggyLynxWebView4 = this.f64978h;
            this.f64980j = null;
            this.f64978h = null;
            this.f64979i = null;
            if (str4 == null || swiggyLynxWebView4 == null) {
                return;
            }
            swiggyLynxWebView4.b(str4, 0, null, null, j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()));
            return;
        }
        Bundle extras3 = intent.getExtras();
        EditAddressFullFormResponsePayload editAddressFullFormResponsePayload = new EditAddressFullFormResponsePayload(extras3 != null ? extras3.getString("addressJson") : null);
        String str5 = this.f64980j;
        SwiggyLynxWebView swiggyLynxWebView5 = this.f64978h;
        this.f64980j = null;
        this.f64978h = null;
        this.f64979i = null;
        if (str5 == null || swiggyLynxWebView5 == null) {
            return;
        }
        swiggyLynxWebView5.b(str5, 0, null, editAddressFullFormResponsePayload, EditAddressFullFormResponsePayload.INSTANCE.serializer());
    }
}
