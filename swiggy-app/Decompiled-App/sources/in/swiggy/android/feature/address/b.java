package in.swiggy.android.feature.address;

import androidx.constraintlayout.core.motion.utils.f;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.navigation.i;
import com.google.android.gms.maps.g;
import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.j;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.mapMarker.LatLngCorrectionMarkerState;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.w;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements com.google.android.gms.maps.b, com.google.android.gms.maps.c, com.google.android.gms.maps.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f47627a;

    public /* synthetic */ b(i iVar) {
        this.f47627a = iVar;
    }

    @Override // com.google.android.gms.maps.c
    public void a() {
        i iVar = this.f47627a;
        ((in.swiggy.android.feature.address.smartNudges.latLngCorrection.i) ((c) iVar.f10994d)).Q3(((g) iVar.f10993c).g().b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.maps.b
    public void c() {
        LatLngCorrectionMarkerState latLngCorrectionMarkerState;
        i iVar = this.f47627a;
        boolean z = iVar.b;
        g gVar = (g) iVar.f10993c;
        c cVar = (c) iVar.f10994d;
        if (z && !iVar.f10992a) {
            iVar.f10992a = false;
            iVar.b = false;
            return;
        }
        LatLng latLng = gVar.g().f21201a;
        latLng.getClass();
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.i iVar2 = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.i) cVar;
        iVar2.getClass();
        iVar2.R3(latLng, true);
        f fVar = iVar2.f47715i;
        LatLngCorrectionMarkerState latLngCorrectionMarkerState2 = (LatLngCorrectionMarkerState) ((MutableLiveData) fVar.f9034g).getValue();
        MutableLiveData mutableLiveData = (MutableLiveData) fVar.f9034g;
        if (latLng.equals(iVar2.s) || latLngCorrectionMarkerState2 == LatLngCorrectionMarkerState.HIDDEN) {
            j jVar = iVar2.f47716j;
            ObservableField observableField = jVar.f47724f;
            k kVar = iVar2.f47710d;
            observableField.f(kVar.getString(m.order_delivered_here));
            jVar.f47725g.f(kVar.getString(m.verify_pin_placed_correctly));
            latLngCorrectionMarkerState = LatLngCorrectionMarkerState.HIDDEN;
        } else {
            latLngCorrectionMarkerState = LatLngCorrectionMarkerState.EXPANDED;
        }
        mutableLiveData.setValue(latLngCorrectionMarkerState);
        iVar2.Q3(gVar.g().b);
    }

    @Override // com.google.android.gms.maps.d
    public void d(int i2) {
        i iVar = this.f47627a;
        ((in.swiggy.android.feature.address.smartNudges.latLngCorrection.i) ((c) iVar.f10994d)).Q3(((g) iVar.f10993c).g().b);
        if (i2 == 1) {
            iVar.b = false;
        } else if (i2 == 2 || i2 == 3) {
            iVar.b = true;
        }
        if (iVar.b) {
            return;
        }
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.i iVar2 = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.i) ((c) iVar.f10994d);
        k kVar = iVar2.f47710d;
        j jVar = iVar2.f47716j;
        f fVar = iVar2.f47715i;
        ((MutableLiveData) fVar.f9031d).setValue(Boolean.TRUE);
        if (iVar2.s != null) {
            jVar.f47724f.f(kVar.getString(w.lat_lng_correction_marker_title));
            jVar.f47725g.f(kVar.getString(w.lat_lng_correction_marker_sub_title));
        }
        ((MutableLiveData) fVar.f9034g).setValue(LatLngCorrectionMarkerState.COLLAPSED);
    }
}
