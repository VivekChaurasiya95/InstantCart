package com.bureau.devicefingerprint.models.devicedataholder;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b%\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010 \"\u0004\b-\u0010\"R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010 \"\u0004\b/\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010 \"\u0004\b1\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010 \"\u0004\b3\u0010\"R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b4\u0010\u0014\"\u0004\b5\u0010\u0016¨\u00066"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfoHolder;", "", "city_", "", "latitude_", "longitude_", "gpsPrecision_", "", "country_", "region_", "altitude", "", "accuracy", "provider", "bearing", "speed", "elapsedTimeMillis", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Long;)V", "getAccuracy", "()Ljava/lang/Float;", "setAccuracy", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getAltitude", "()Ljava/lang/Double;", "setAltitude", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getBearing", "setBearing", "getCity_", "()Ljava/lang/String;", "setCity_", "(Ljava/lang/String;)V", "getCountry_", "setCountry_", "getElapsedTimeMillis", "()Ljava/lang/Long;", "setElapsedTimeMillis", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getGpsPrecision_", "setGpsPrecision_", "getLatitude_", "setLatitude_", "getLongitude_", "setLongitude_", "getProvider", "setProvider", "getRegion_", "setRegion_", "getSpeed", "setSpeed", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocationInfoHolder {
    private Float accuracy;
    private Double altitude;
    private Float bearing;
    private String city_;
    private String country_;
    private Long elapsedTimeMillis;
    private Float gpsPrecision_;
    private String latitude_;
    private String longitude_;
    private String provider;
    private String region_;
    private Float speed;

    public /* synthetic */ LocationInfoHolder(String str, String str2, String str3, Float f2, String str4, String str5, Double d2, Float f3, String str6, Float f4, Float f5, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : f2, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : d2, (i2 & 128) != 0 ? null : f3, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : f4, (i2 & 1024) != 0 ? null : f5, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : l2);
    }

    public final Float getAccuracy() {
        return this.accuracy;
    }

    public final Double getAltitude() {
        return this.altitude;
    }

    public final Float getBearing() {
        return this.bearing;
    }

    public final String getCity_() {
        return this.city_;
    }

    public final String getCountry_() {
        return this.country_;
    }

    public final Long getElapsedTimeMillis() {
        return this.elapsedTimeMillis;
    }

    public final Float getGpsPrecision_() {
        return this.gpsPrecision_;
    }

    public final String getLatitude_() {
        return this.latitude_;
    }

    public final String getLongitude_() {
        return this.longitude_;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getRegion_() {
        return this.region_;
    }

    public final Float getSpeed() {
        return this.speed;
    }

    public final void setAccuracy(Float f2) {
        this.accuracy = f2;
    }

    public final void setAltitude(Double d2) {
        this.altitude = d2;
    }

    public final void setBearing(Float f2) {
        this.bearing = f2;
    }

    public final void setCity_(String str) {
        this.city_ = str;
    }

    public final void setCountry_(String str) {
        this.country_ = str;
    }

    public final void setElapsedTimeMillis(Long l2) {
        this.elapsedTimeMillis = l2;
    }

    public final void setGpsPrecision_(Float f2) {
        this.gpsPrecision_ = f2;
    }

    public final void setLatitude_(String str) {
        this.latitude_ = str;
    }

    public final void setLongitude_(String str) {
        this.longitude_ = str;
    }

    public final void setProvider(String str) {
        this.provider = str;
    }

    public final void setRegion_(String str) {
        this.region_ = str;
    }

    public final void setSpeed(Float f2) {
        this.speed = f2;
    }

    public LocationInfoHolder(String str, String str2, String str3, Float f2, String str4, String str5, Double d2, Float f3, String str6, Float f4, Float f5, Long l2) {
        this.city_ = str;
        this.latitude_ = str2;
        this.longitude_ = str3;
        this.gpsPrecision_ = f2;
        this.country_ = str4;
        this.region_ = str5;
        this.altitude = d2;
        this.accuracy = f3;
        this.provider = str6;
        this.bearing = f4;
        this.speed = f5;
        this.elapsedTimeMillis = l2;
    }

    public LocationInfoHolder() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }
}
