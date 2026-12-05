package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.facebook.appevents.iap.t;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.address.alertDialog.AddressAlertDialog;
import in.swiggy.android.feature.address.alertDialog.AddressDialogData;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.mapMarker.LatLngCorrectionMarkerState;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47700a;
    public final /* synthetic */ LatLngCorrectionActivity b;

    public /* synthetic */ b(LatLngCorrectionActivity latLngCorrectionActivity, int i2) {
        this.f47700a = i2;
        this.b = latLngCorrectionActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f47700a;
        LatLngCorrectionActivity latLngCorrectionActivity = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = LatLngCorrectionActivity.t;
                i iVarE0 = latLngCorrectionActivity.E0();
                if (zBooleanValue) {
                    j jVar = iVarE0.f47716j;
                    in.swiggy.android.swiggylocation.location.a aVar = iVarE0.t;
                    com.google.android.gms.maps.model.c cVar = aVar.b;
                    if (cVar != null) {
                        cVar.a();
                    }
                    com.google.android.gms.maps.model.e eVar = aVar.f64757c;
                    if (eVar != null) {
                        eVar.c();
                    }
                    u1 u1Var = iVarE0.p;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    jVar.f47720a.f(true);
                    jVar.b.f(iVarE0.f47710d.getString(m.fetching_current_location));
                    d0 viewModelScope = ViewModelKt.getViewModelScope(iVarE0);
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    iVarE0.p = n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new LatLngCorrectionViewModel$getGpsLocation$1(iVarE0, null), 2);
                } else {
                    iVarE0.getClass();
                }
                return Unit.f87273a;
            case 1:
                String str2 = LatLngCorrectionActivity.t;
                if (((Boolean) obj).booleanValue()) {
                    in.swiggy.android.utils.c.r(latLngCorrectionActivity, null, 147, BusinessLine.Food, 256);
                }
                return Unit.f87273a;
            case 2:
                String str3 = LatLngCorrectionActivity.t;
                if (((Boolean) obj).booleanValue()) {
                    ArrayList<com.google.android.gms.maps.model.f> arrayList = (ArrayList) latLngCorrectionActivity.D0().f47629c;
                    for (com.google.android.gms.maps.model.f fVar : arrayList) {
                        fVar.getClass();
                        try {
                            fVar.f21306a.zzo();
                        } catch (RemoteException e2) {
                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                            return null;
                        }
                    }
                    arrayList.clear();
                    ArrayList<in.swiggy.android.feature.address.reverseGeocode.a> arrayList2 = (ArrayList) latLngCorrectionActivity.E0().r.f85983c;
                    ArrayList<in.swiggy.android.feature.address.reverseGeocode.a> arrayList3 = (ArrayList) latLngCorrectionActivity.E0().r.f85984d;
                    if (arrayList2 != null) {
                        for (in.swiggy.android.feature.address.reverseGeocode.a aVar2 : arrayList2) {
                            in.swiggy.android.feature.address.d dVarD0 = latLngCorrectionActivity.D0();
                            List list = aVar2.f47648c;
                            String str4 = aVar2.b;
                            LatLng latLng = aVar2.f47647a;
                            k kVar = (k) dVarD0.f47628a;
                            dVarD0.e(5.0f, kVar.a(in.swiggy.android.commonapp.e.orange_stroke_color), kVar.a(in.swiggy.android.commonapp.e.transparent_orange_fill_light), list);
                            if (!list.isEmpty()) {
                                dVarD0.d(latLngCorrectionActivity, in.swiggy.android.feature.address.d.a(list), str4, latLng);
                            }
                        }
                    }
                    if (arrayList3 != null) {
                        for (in.swiggy.android.feature.address.reverseGeocode.a aVar3 : arrayList3) {
                            in.swiggy.android.feature.address.d dVarD1 = latLngCorrectionActivity.D0();
                            List list2 = aVar3.f47648c;
                            String str5 = aVar3.b;
                            LatLng latLng2 = aVar3.f47647a;
                            k kVar2 = (k) dVarD1.f47628a;
                            dVarD1.e(7.0f, kVar2.a(in.swiggy.android.commonapp.e.orange_stroke_color), kVar2.a(in.swiggy.android.commonapp.e.transparent_orange_fill_heavy), list2);
                            if (!list2.isEmpty()) {
                                dVarD1.d(latLngCorrectionActivity, in.swiggy.android.feature.address.d.a(list2), str5, latLng2);
                            }
                        }
                    }
                }
                return Unit.f87273a;
            case 3:
                String str6 = LatLngCorrectionActivity.t;
                if (((Boolean) obj).booleanValue()) {
                    ArrayList arrayList4 = (ArrayList) latLngCorrectionActivity.D0().b;
                    Iterator it = arrayList4.iterator();
                    while (it.hasNext()) {
                        ((com.google.android.gms.maps.model.e) it.next()).c();
                    }
                    arrayList4.clear();
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.permission.j jVar2 = (in.swiggy.android.permission.j) obj;
                String str7 = LatLngCorrectionActivity.t;
                i iVarE1 = latLngCorrectionActivity.E0();
                iVarE1.getClass();
                if (jVar2 instanceof in.swiggy.android.permission.g) {
                    ((MutableLiveData) iVarE1.f47715i.f9033f).setValue(Boolean.TRUE);
                } else if (!(jVar2 instanceof in.swiggy.android.permission.h) && (jVar2 instanceof in.swiggy.android.permission.i)) {
                    iVarE1.f47716j.f47723e.f(true);
                }
                return Unit.f87273a;
            case 5:
                String str8 = LatLngCorrectionActivity.t;
                if (((Boolean) obj).booleanValue()) {
                    latLngCorrectionActivity.q.f62154d.invoke();
                }
                return Unit.f87273a;
            case 6:
                String str9 = LatLngCorrectionActivity.t;
                if (((Boolean) obj).booleanValue()) {
                    latLngCorrectionActivity.r.c();
                }
                return Unit.f87273a;
            case 7:
                LatLngCorrectionMarkerState latLngCorrectionMarkerState = (LatLngCorrectionMarkerState) obj;
                String str10 = LatLngCorrectionActivity.t;
                LatLng latLng3 = latLngCorrectionActivity.E0().s;
                if (latLngCorrectionMarkerState != null && latLng3 != null) {
                    int i3 = d.f47702a[latLngCorrectionMarkerState.ordinal()];
                    if (i3 == 1) {
                        in.swiggy.android.accounts.fragmentservices.impl.e eVar3 = latLngCorrectionActivity.n;
                        if (eVar3 == null) {
                            Intrinsics.l("suggestedMarkersHandler");
                            throw null;
                        }
                        com.google.android.gms.maps.model.e eVar4 = (com.google.android.gms.maps.model.e) eVar3.f29599d;
                        if (eVar4 != null) {
                            eVar4.c();
                        }
                        com.google.android.gms.maps.g gVar = (com.google.android.gms.maps.g) eVar3.f29600e;
                        if (gVar != null) {
                            Bitmap bitmapR = t.R(((k) eVar3.b).f(AbstractC0233r.address_correction_marker_collapsed), 188, 188, null);
                            MarkerOptions markerOptions = new MarkerOptions();
                            markerOptions.f21236a = latLng3;
                            markerOptions.f21238d = in.swiggy.android.widget.clustercard.di.a.o(bitmapR);
                            markerOptions.a(0.75f);
                            markerOptions.n = 1.0f;
                            eVar3.f29598c = gVar.b(markerOptions);
                        }
                    } else if (i3 == 2) {
                        in.swiggy.android.accounts.fragmentservices.impl.e eVar5 = latLngCorrectionActivity.n;
                        if (eVar5 == null) {
                            Intrinsics.l("suggestedMarkersHandler");
                            throw null;
                        }
                        com.google.android.gms.maps.model.e eVar6 = (com.google.android.gms.maps.model.e) eVar5.f29598c;
                        if (eVar6 != null) {
                            eVar6.c();
                        }
                        com.google.android.gms.maps.model.e eVar7 = (com.google.android.gms.maps.model.e) eVar5.f29599d;
                        if (eVar7 != null) {
                            eVar7.c();
                        }
                    } else {
                        if (i3 != 3) {
                            p.j();
                            return null;
                        }
                        in.swiggy.android.accounts.fragmentservices.impl.e eVar8 = latLngCorrectionActivity.n;
                        if (eVar8 == null) {
                            Intrinsics.l("suggestedMarkersHandler");
                            throw null;
                        }
                        com.google.android.gms.maps.model.e eVar9 = (com.google.android.gms.maps.model.e) eVar8.f29598c;
                        if (eVar9 != null) {
                            eVar9.c();
                        }
                        com.google.android.gms.maps.g gVar2 = (com.google.android.gms.maps.g) eVar8.f29600e;
                        if (gVar2 != null) {
                            Bitmap bitmapR2 = t.R(((k) eVar8.b).f(AbstractC0233r.address_correction_marker_expanded), 564, 219, null);
                            MarkerOptions markerOptions2 = new MarkerOptions();
                            markerOptions2.f21236a = latLng3;
                            markerOptions2.f21238d = in.swiggy.android.widget.clustercard.di.a.o(bitmapR2);
                            markerOptions2.a(1.0f);
                            markerOptions2.n = 1.0f;
                            eVar8.f29599d = gVar2.b(markerOptions2);
                        }
                    }
                }
                return Unit.f87273a;
            case 8:
                String str11 = LatLngCorrectionActivity.t;
                if (((Boolean) obj).booleanValue()) {
                    latLngCorrectionActivity.finish();
                }
                return Unit.f87273a;
            default:
                a aVar4 = (a) obj;
                String str12 = LatLngCorrectionActivity.t;
                if (aVar4 != null) {
                    FragmentManager supportFragmentManager = latLngCorrectionActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
                    q1VarBeginTransaction.getClass();
                    Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AddressAlertDialog");
                    if (fragmentFindFragmentByTag != null) {
                        q1VarBeginTransaction.i(fragmentFindFragmentByTag);
                    }
                    AddressDialogData addressDialogData = new AddressDialogData(aVar4.f47681a, aVar4.b, aVar4.f47682c, aVar4.f47683d);
                    h hVar = aVar4.f47684e;
                    in.swiggy.android.composer.feature.referral.ui.t tVar = aVar4.f47685f;
                    AddressAlertDialog addressAlertDialog = new AddressAlertDialog();
                    addressAlertDialog.N = new in.swiggy.android.dochatbot.viewmodels.f(22);
                    addressAlertDialog.O = new in.swiggy.android.dochatbot.viewmodels.f(23);
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("AddressAlertDialog.data", addressDialogData);
                    addressAlertDialog.setArguments(bundle);
                    addressAlertDialog.N = hVar;
                    addressAlertDialog.O = tVar;
                    q1VarBeginTransaction.g(s.content, addressAlertDialog, null, 1);
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                }
                return Unit.f87273a;
        }
    }
}
