package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003JJ\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0004\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0005\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0006\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/IPSecurity;", "", "VPN", "", "isCrawler", "isProxy", "isTor", "threatLevel", "", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "getVPN", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getThreatLevel", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/bureau/devicefingerprint/models/devicedataholder/IPSecurity;", "equals", "other", "hashCode", "", "toString", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class IPSecurity {
    private final Boolean VPN;
    private final Boolean isCrawler;
    private final Boolean isProxy;
    private final Boolean isTor;
    private final String threatLevel;

    public IPSecurity(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str) {
        this.VPN = bool;
        this.isCrawler = bool2;
        this.isProxy = bool3;
        this.isTor = bool4;
        this.threatLevel = str;
    }

    public static /* synthetic */ IPSecurity copy$default(IPSecurity iPSecurity, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = iPSecurity.VPN;
        }
        if ((i2 & 2) != 0) {
            bool2 = iPSecurity.isCrawler;
        }
        if ((i2 & 4) != 0) {
            bool3 = iPSecurity.isProxy;
        }
        if ((i2 & 8) != 0) {
            bool4 = iPSecurity.isTor;
        }
        if ((i2 & 16) != 0) {
            str = iPSecurity.threatLevel;
        }
        String str2 = str;
        Boolean bool5 = bool3;
        return iPSecurity.copy(bool, bool2, bool5, bool4, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getVPN() {
        return this.VPN;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsCrawler() {
        return this.isCrawler;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsProxy() {
        return this.isProxy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsTor() {
        return this.isTor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getThreatLevel() {
        return this.threatLevel;
    }

    @NotNull
    public final IPSecurity copy(Boolean VPN, Boolean isCrawler, Boolean isProxy, Boolean isTor, String threatLevel) {
        return new IPSecurity(VPN, isCrawler, isProxy, isTor, threatLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IPSecurity)) {
            return false;
        }
        IPSecurity iPSecurity = (IPSecurity) other;
        return Intrinsics.e(this.VPN, iPSecurity.VPN) && Intrinsics.e(this.isCrawler, iPSecurity.isCrawler) && Intrinsics.e(this.isProxy, iPSecurity.isProxy) && Intrinsics.e(this.isTor, iPSecurity.isTor) && Intrinsics.e(this.threatLevel, iPSecurity.threatLevel);
    }

    public final String getThreatLevel() {
        return this.threatLevel;
    }

    public final Boolean getVPN() {
        return this.VPN;
    }

    public int hashCode() {
        Boolean bool = this.VPN;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isCrawler;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isProxy;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isTor;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str = this.threatLevel;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isCrawler() {
        return this.isCrawler;
    }

    public final Boolean isProxy() {
        return this.isProxy;
    }

    public final Boolean isTor() {
        return this.isTor;
    }

    @NotNull
    public String toString() {
        Boolean bool = this.VPN;
        Boolean bool2 = this.isCrawler;
        Boolean bool3 = this.isProxy;
        Boolean bool4 = this.isTor;
        String str = this.threatLevel;
        StringBuilder sb = new StringBuilder("IPSecurity(VPN=");
        sb.append(bool);
        sb.append(", isCrawler=");
        sb.append(bool2);
        sb.append(", isProxy=");
        a1.z(sb, bool3, ", isTor=", bool4, ", threatLevel=");
        return l.v(sb, str, ")");
    }
}
