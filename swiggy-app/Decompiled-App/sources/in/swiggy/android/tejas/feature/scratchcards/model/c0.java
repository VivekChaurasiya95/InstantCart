package in.swiggy.android.tejas.feature.scratchcards.model;

import io.michaelrocks.paranoid.DeobfuscatorHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class c0 {

    @NotNull
    public static final b0 Companion = new b0(0);

    @NotNull
    private final c benefit;

    @NotNull
    private final String brandId;

    @NotNull
    private final String consumerId;

    @NotNull
    private final k0 createdAt;

    @NotNull
    private final l discoveryMedium;

    @NotNull
    private final String id;

    @NotNull
    private final String orderId;

    @NotNull
    private final String rewardCampaignId;

    @NotNull
    private final x rewardComm;
    private final int state;
    private final int type;

    @NotNull
    private final k0 updatedAt;

    @NotNull
    private final n0 validity;

    public /* synthetic */ c0(int i2, String str, int i3, int i4, n0 n0Var, c cVar, l lVar, x xVar, String str2, String str3, String str4, String str5, k0 k0Var, k0 k0Var2) {
        if (8191 != (i2 & DeobfuscatorHelper.MAX_CHUNK_LENGTH)) {
            a2.b(i2, DeobfuscatorHelper.MAX_CHUNK_LENGTH, a0.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.type = i3;
        this.state = i4;
        this.validity = n0Var;
        this.benefit = cVar;
        this.discoveryMedium = lVar;
        this.rewardComm = xVar;
        this.brandId = str2;
        this.rewardCampaignId = str3;
        this.consumerId = str4;
        this.orderId = str5;
        this.createdAt = k0Var;
        this.updatedAt = k0Var2;
    }

    public static final /* synthetic */ void a(c0 c0Var, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, c0Var.id);
        bVar.u(1, c0Var.type, serialDescriptor);
        bVar.u(2, c0Var.state, serialDescriptor);
        bVar.C(serialDescriptor, 3, l0.INSTANCE, c0Var.validity);
        bVar.C(serialDescriptor, 4, a.INSTANCE, c0Var.benefit);
        bVar.C(serialDescriptor, 5, j.INSTANCE, c0Var.discoveryMedium);
        bVar.C(serialDescriptor, 6, v.INSTANCE, c0Var.rewardComm);
        bVar.z(serialDescriptor, 7, c0Var.brandId);
        bVar.z(serialDescriptor, 8, c0Var.rewardCampaignId);
        bVar.z(serialDescriptor, 9, c0Var.consumerId);
        bVar.z(serialDescriptor, 10, c0Var.orderId);
        i0 i0Var = i0.INSTANCE;
        bVar.C(serialDescriptor, 11, i0Var, c0Var.createdAt);
        bVar.C(serialDescriptor, 12, i0Var, c0Var.updatedAt);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.id, c0Var.id) && this.type == c0Var.type && this.state == c0Var.state && Intrinsics.e(this.validity, c0Var.validity) && Intrinsics.e(this.benefit, c0Var.benefit) && Intrinsics.e(this.discoveryMedium, c0Var.discoveryMedium) && Intrinsics.e(this.rewardComm, c0Var.rewardComm) && Intrinsics.e(this.brandId, c0Var.brandId) && Intrinsics.e(this.rewardCampaignId, c0Var.rewardCampaignId) && Intrinsics.e(this.consumerId, c0Var.consumerId) && Intrinsics.e(this.orderId, c0Var.orderId) && Intrinsics.e(this.createdAt, c0Var.createdAt) && Intrinsics.e(this.updatedAt, c0Var.updatedAt);
    }

    public final int hashCode() {
        return this.updatedAt.hashCode() + ((this.createdAt.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.rewardComm.hashCode() + ((this.discoveryMedium.hashCode() + ((this.benefit.hashCode() + ((this.validity.hashCode() + androidx.camera.camera2.internal.l.b(this.state, androidx.camera.camera2.internal.l.b(this.type, this.id.hashCode() * 31, 31), 31)) * 31)) * 31)) * 31)) * 31, 31, this.brandId), 31, this.rewardCampaignId), 31, this.consumerId), 31, this.orderId)) * 31);
    }

    public final String toString() {
        String str = this.id;
        int i2 = this.type;
        int i3 = this.state;
        n0 n0Var = this.validity;
        c cVar = this.benefit;
        l lVar = this.discoveryMedium;
        x xVar = this.rewardComm;
        String str2 = this.brandId;
        String str3 = this.rewardCampaignId;
        String str4 = this.consumerId;
        String str5 = this.orderId;
        k0 k0Var = this.createdAt;
        k0 k0Var2 = this.updatedAt;
        StringBuilder sbR = androidx.activity.a.r(i2, "RewardOfferSerializable(id=", str, ", type=", ", state=");
        sbR.append(i3);
        sbR.append(", validity=");
        sbR.append(n0Var);
        sbR.append(", benefit=");
        sbR.append(cVar);
        sbR.append(", discoveryMedium=");
        sbR.append(lVar);
        sbR.append(", rewardComm=");
        sbR.append(xVar);
        sbR.append(", brandId=");
        sbR.append(str2);
        sbR.append(", rewardCampaignId=");
        androidx.compose.ui.unit.a.z(sbR, str3, ", consumerId=", str4, ", orderId=");
        sbR.append(str5);
        sbR.append(", createdAt=");
        sbR.append(k0Var);
        sbR.append(", updatedAt=");
        sbR.append(k0Var2);
        sbR.append(")");
        return sbR.toString();
    }

    public c0(String str, int i2, int i3, n0 n0Var, c cVar, l lVar, x xVar, String str2, String str3, String str4, String str5, k0 k0Var, k0 k0Var2) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.id = str;
        this.type = i2;
        this.state = i3;
        this.validity = n0Var;
        this.benefit = cVar;
        this.discoveryMedium = lVar;
        this.rewardComm = xVar;
        this.brandId = str2;
        this.rewardCampaignId = str3;
        this.consumerId = str4;
        this.orderId = str5;
        this.createdAt = k0Var;
        this.updatedAt = k0Var2;
    }
}
