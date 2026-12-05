package com.google.maps.android.compose;

import androidx.compose.runtime.h1;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f23446d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f23447a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.maps.model.e f23448c;

    static {
        new androidx.work.impl.model.e(1, MarkerState$Companion$Saver$1.b, MarkerState$Companion$Saver$2.b);
    }

    public v(LatLng latLng) {
        latLng.getClass();
        this.f23447a = androidx.compose.runtime.t.p(latLng);
        this.b = androidx.compose.runtime.t.p(DragState.END);
    }

    public final void a(com.google.android.gms.maps.model.e eVar) {
        com.google.android.gms.maps.model.e eVar2 = this.f23448c;
        if (eVar2 == null && eVar == null) {
            return;
        }
        if (eVar2 == null || eVar == null) {
            this.f23448c = eVar;
        } else {
            defpackage.e.f("MarkerState may only be associated with one Marker at a time.");
        }
    }
}
