package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0004\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0006\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0007\u0010\u000f\"\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfo;", "", "currentLocation_", "Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfoHolder;", "isLocationEnabled_", "", "isLocationPermissionEnabled_", "isMockGPS_", "imldth", "(Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfoHolder;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCurrentLocation_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfoHolder;", "setCurrentLocation_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfoHolder;)V", "getImldth", "()Ljava/lang/Boolean;", "setImldth", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setLocationEnabled_", "setLocationPermissionEnabled_", "setMockGPS_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocationInfo {
    private LocationInfoHolder currentLocation_;
    private Boolean imldth;
    private Boolean isLocationEnabled_;
    private Boolean isLocationPermissionEnabled_;
    private Boolean isMockGPS_;

    public /* synthetic */ LocationInfo(LocationInfoHolder locationInfoHolder, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : locationInfoHolder, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : bool2, (i2 & 8) != 0 ? null : bool3, (i2 & 16) != 0 ? null : bool4);
    }

    public final LocationInfoHolder getCurrentLocation_() {
        return this.currentLocation_;
    }

    public final Boolean getImldth() {
        return this.imldth;
    }

    /* JADX INFO: renamed from: isLocationEnabled_, reason: from getter */
    public final Boolean getIsLocationEnabled_() {
        return this.isLocationEnabled_;
    }

    /* JADX INFO: renamed from: isLocationPermissionEnabled_, reason: from getter */
    public final Boolean getIsLocationPermissionEnabled_() {
        return this.isLocationPermissionEnabled_;
    }

    /* JADX INFO: renamed from: isMockGPS_, reason: from getter */
    public final Boolean getIsMockGPS_() {
        return this.isMockGPS_;
    }

    public final void setCurrentLocation_(LocationInfoHolder locationInfoHolder) {
        this.currentLocation_ = locationInfoHolder;
    }

    public final void setImldth(Boolean bool) {
        this.imldth = bool;
    }

    public final void setLocationEnabled_(Boolean bool) {
        this.isLocationEnabled_ = bool;
    }

    public final void setLocationPermissionEnabled_(Boolean bool) {
        this.isLocationPermissionEnabled_ = bool;
    }

    public final void setMockGPS_(Boolean bool) {
        this.isMockGPS_ = bool;
    }

    public LocationInfo(LocationInfoHolder locationInfoHolder, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.currentLocation_ = locationInfoHolder;
        this.isLocationEnabled_ = bool;
        this.isLocationPermissionEnabled_ = bool2;
        this.isMockGPS_ = bool3;
        this.imldth = bool4;
    }

    public LocationInfo() {
        this(null, null, null, null, null, 31, null);
    }
}
