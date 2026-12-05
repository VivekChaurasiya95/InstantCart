package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInformation;", "", "ipType", "", "isp", "(Ljava/lang/String;Ljava/lang/String;)V", "getIpType", "()Ljava/lang/String;", "getIsp", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NetworkInformation {
    private final String ipType;
    private final String isp;

    public NetworkInformation(String str, String str2) {
        this.ipType = str;
        this.isp = str2;
    }

    public static /* synthetic */ NetworkInformation copy$default(NetworkInformation networkInformation, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = networkInformation.ipType;
        }
        if ((i2 & 2) != 0) {
            str2 = networkInformation.isp;
        }
        return networkInformation.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIpType() {
        return this.ipType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIsp() {
        return this.isp;
    }

    @NotNull
    public final NetworkInformation copy(String ipType, String isp) {
        return new NetworkInformation(ipType, isp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkInformation)) {
            return false;
        }
        NetworkInformation networkInformation = (NetworkInformation) other;
        return Intrinsics.e(this.ipType, networkInformation.ipType) && Intrinsics.e(this.isp, networkInformation.isp);
    }

    public final String getIpType() {
        return this.ipType;
    }

    public final String getIsp() {
        return this.isp;
    }

    public int hashCode() {
        String str = this.ipType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.isp;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return l.q("NetworkInformation(ipType=", this.ipType, ", isp=", this.isp, ")");
    }
}
