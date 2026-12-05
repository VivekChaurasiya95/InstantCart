package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.camera.camera2.internal.l;
import com.appsflyer.AdRevenueScheme;
import defpackage.w;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/GPSLocation;", "", b.CITY, "", AdRevenueScheme.COUNTRY, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "region", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getCountry", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getRegion", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/bureau/devicefingerprint/models/devicedataholder/GPSLocation;", "equals", "", "other", "hashCode", "", "toString", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GPSLocation {
    private final String city;
    private final String country;
    private final Double latitude;
    private final Double longitude;
    private final String region;

    public GPSLocation(String str, String str2, Double d2, Double d3, String str3) {
        this.city = str;
        this.country = str2;
        this.latitude = d2;
        this.longitude = d3;
        this.region = str3;
    }

    public static /* synthetic */ GPSLocation copy$default(GPSLocation gPSLocation, String str, String str2, Double d2, Double d3, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gPSLocation.city;
        }
        if ((i2 & 2) != 0) {
            str2 = gPSLocation.country;
        }
        if ((i2 & 4) != 0) {
            d2 = gPSLocation.latitude;
        }
        if ((i2 & 8) != 0) {
            d3 = gPSLocation.longitude;
        }
        if ((i2 & 16) != 0) {
            str3 = gPSLocation.region;
        }
        String str4 = str3;
        Double d4 = d2;
        return gPSLocation.copy(str, str2, d4, d3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @NotNull
    public final GPSLocation copy(String city, String country, Double latitude, Double longitude, String region) {
        return new GPSLocation(city, country, latitude, longitude, region);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GPSLocation)) {
            return false;
        }
        GPSLocation gPSLocation = (GPSLocation) other;
        return Intrinsics.e(this.city, gPSLocation.city) && Intrinsics.e(this.country, gPSLocation.country) && Intrinsics.e(this.latitude, gPSLocation.latitude) && Intrinsics.e(this.longitude, gPSLocation.longitude) && Intrinsics.e(this.region, gPSLocation.region);
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        String str = this.city;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.country;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d2 = this.latitude;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str3 = this.region;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.city;
        String str2 = this.country;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        String str3 = this.region;
        StringBuilder sbW = w.w("GPSLocation(city=", str, ", country=", str2, ", latitude=");
        sbW.append(d2);
        sbW.append(", longitude=");
        sbW.append(d3);
        sbW.append(", region=");
        return l.v(sbW, str3, ")");
    }
}
