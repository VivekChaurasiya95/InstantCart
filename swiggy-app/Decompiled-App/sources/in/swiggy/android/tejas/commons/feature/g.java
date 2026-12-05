package in.swiggy.android.tejas.commons.feature;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/g;", "", "", "id", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "imageUri", "c", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "h", "hexColor", "a", "Lin/swiggy/android/tejas/commons/feature/f;", "price", "Lin/swiggy/android/tejas/commons/feature/f;", "e", "()Lin/swiggy/android/tejas/commons/feature/f;", "subtext", "g", "Lin/swiggy/android/tejas/commons/feature/InventoryStatus;", "inventoryStatus", "Lin/swiggy/android/tejas/commons/feature/InventoryStatus;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/feature/InventoryStatus;", "", "spinIds", "Ljava/util/List;", "f", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("hex_color")
    private final String hexColor;

    @SerializedName("id")
    private final String id;

    @SerializedName("imageUri")
    private final String imageUri;

    @SerializedName("inventory_status")
    @NotNull
    private final InventoryStatus inventoryStatus;

    @SerializedName("price")
    private final f price;

    @SerializedName("spin_ids")
    private final List<String> spinIds;

    @SerializedName("subtext")
    private final String subtext;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    public /* synthetic */ g(String str, String str2, String str3, f fVar, InventoryStatus inventoryStatus, int i2) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : "", (i2 & 16) != 0 ? null : fVar, null, (i2 & 64) != 0 ? InventoryStatus.INVENTORY_STATUS_INVALID : inventoryStatus, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHexColor() {
        return this.hexColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageUri() {
        return this.imageUri;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final InventoryStatus getInventoryStatus() {
        return this.inventoryStatus;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final f getPrice() {
        return this.price;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.id, gVar.id) && Intrinsics.e(this.imageUri, gVar.imageUri) && Intrinsics.e(this.text, gVar.text) && Intrinsics.e(this.hexColor, gVar.hexColor) && Intrinsics.e(this.price, gVar.price) && Intrinsics.e(this.subtext, gVar.subtext) && this.inventoryStatus == gVar.inventoryStatus && Intrinsics.e(this.spinIds, gVar.spinIds);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getSpinIds() {
        return this.spinIds;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageUri;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.hexColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        f fVar = this.price;
        int iHashCode5 = (iHashCode4 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str5 = this.subtext;
        int iHashCode6 = (this.inventoryStatus.hashCode() + ((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31;
        List<String> list = this.spinIds;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.imageUri;
        String str3 = this.text;
        String str4 = this.hexColor;
        f fVar = this.price;
        String str5 = this.subtext;
        InventoryStatus inventoryStatus = this.inventoryStatus;
        List<String> list = this.spinIds;
        StringBuilder sbW = w.w("VariationOption(id=", str, ", imageUri=", str2, ", text=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", hexColor=", str4, ", price=");
        sbW.append(fVar);
        sbW.append(", subtext=");
        sbW.append(str5);
        sbW.append(", inventoryStatus=");
        sbW.append(inventoryStatus);
        sbW.append(", spinIds=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }

    public g() {
        this(null, null, null, null, null, 255);
    }

    public g(String str, String str2, String str3, String str4, f fVar, String str5, InventoryStatus inventoryStatus, List list) {
        inventoryStatus.getClass();
        this.id = str;
        this.imageUri = str2;
        this.text = str3;
        this.hexColor = str4;
        this.price = fVar;
        this.subtext = str5;
        this.inventoryStatus = inventoryStatus;
        this.spinIds = list;
    }
}
