package com.google.maps.android.compose;

import androidx.appcompat.widget.a1;
import com.google.android.gms.maps.model.MapStyleOptions;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23420a;
    public final MapStyleOptions b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MapType f23421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23423e;

    public q(boolean z, MapStyleOptions mapStyleOptions, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        mapStyleOptions = (i2 & 32) != 0 ? null : mapStyleOptions;
        MapType mapType = MapType.NORMAL;
        mapType.getClass();
        this.f23420a = z;
        this.b = mapStyleOptions;
        this.f23421c = mapType;
        this.f23422d = 21.0f;
        this.f23423e = 3.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f23420a == qVar.f23420a && Intrinsics.e(this.b, qVar.b) && this.f23421c == qVar.f23421c && this.f23422d == qVar.f23422d && this.f23423e == qVar.f23423e;
    }

    public final int hashCode() {
        Boolean boolValueOf = Boolean.valueOf(this.f23420a);
        Boolean bool = Boolean.FALSE;
        return Objects.hash(boolValueOf, bool, bool, bool, null, this.b, this.f23421c, Float.valueOf(this.f23422d), Float.valueOf(this.f23423e));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapProperties(isBuildingEnabled=");
        sb.append(this.f23420a);
        sb.append(", isIndoorEnabled=false, isMyLocationEnabled=false, isTrafficEnabled=false, latLngBoundsForCameraTarget=null, mapStyleOptions=");
        sb.append(this.b);
        sb.append(", mapType=");
        sb.append(this.f23421c);
        sb.append(", maxZoomPreference=");
        sb.append(this.f23422d);
        sb.append(", minZoomPreference=");
        return a1.k(sb, this.f23423e, ')');
    }
}
