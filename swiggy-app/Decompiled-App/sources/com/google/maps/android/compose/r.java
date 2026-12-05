package com.google.maps.android.compose;

import androidx.compose.runtime.w2;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements com.google.android.gms.maps.b, com.google.android.gms.maps.d, com.google.android.gms.maps.c, com.google.android.gms.maps.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f23424a;

    public /* synthetic */ r(s sVar) {
        this.f23424a = sVar;
    }

    @Override // com.google.android.gms.maps.c
    public void a() {
        s sVar = this.f23424a;
        c cVar = sVar.f23428e;
        CameraPosition cameraPositionG = sVar.f23425a.g();
        cameraPositionG.getClass();
        cVar.getClass();
        ((w2) cVar.f23399c).setValue(cameraPositionG);
    }

    @Override // com.google.android.gms.maps.e
    public void b(LatLng latLng) {
        latLng.getClass();
        ((Function1) ((w2) this.f23424a.b.b).getValue()).invoke(latLng);
    }

    @Override // com.google.android.gms.maps.b
    public void c() {
        s sVar = this.f23424a;
        ((w2) sVar.f23428e.f23398a).setValue(Boolean.FALSE);
        c cVar = sVar.f23428e;
        CameraPosition cameraPositionG = sVar.f23425a.g();
        cameraPositionG.getClass();
        cVar.getClass();
        ((w2) cVar.f23399c).setValue(cameraPositionG);
    }

    @Override // com.google.android.gms.maps.d
    public void d(int i2) {
        CameraMoveStartedReason cameraMoveStartedReason;
        s sVar = this.f23424a;
        c cVar = sVar.f23428e;
        CameraMoveStartedReason.Companion.getClass();
        CameraMoveStartedReason[] cameraMoveStartedReasonArrValues = CameraMoveStartedReason.values();
        int length = cameraMoveStartedReasonArrValues.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                cameraMoveStartedReason = null;
                break;
            }
            cameraMoveStartedReason = cameraMoveStartedReasonArrValues[i3];
            if (cameraMoveStartedReason.getValue() == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (cameraMoveStartedReason == null) {
            cameraMoveStartedReason = CameraMoveStartedReason.UNKNOWN;
        }
        cVar.getClass();
        cameraMoveStartedReason.getClass();
        ((w2) cVar.b).setValue(cameraMoveStartedReason);
        ((w2) sVar.f23428e.f23398a).setValue(Boolean.TRUE);
    }
}
