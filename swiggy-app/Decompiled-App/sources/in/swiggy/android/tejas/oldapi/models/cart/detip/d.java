package in.swiggy.android.tejas.oldapi.models.cart.detip;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/detip/d;", "", "", "imageId", "Ljava/lang/String;", "getImageId", "()Ljava/lang/String;", "head", "getHead", "linkName", "getLinkName", "longMessage", "getLongMessage", "checkBoxMessage", "getCheckBoxMessage", "clearTipButtonName", "getClearTipButtonName", "addedTipText", "getAddedTipText", "manualAmountButtonName", "getManualAmountButtonName", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/DETipHalfCardData;", "halfCard", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/DETipHalfCardData;", "getHalfCard", "()Lin/swiggy/android/tejas/oldapi/models/cart/detip/DETipHalfCardData;", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/f;", "deTipWarningMessage", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/f;", "getDeTipWarningMessage", "()Lin/swiggy/android/tejas/oldapi/models/cart/detip/f;", "setDeTipWarningMessage", "(Lin/swiggy/android/tejas/oldapi/models/cart/detip/f;)V", "mostTippedText", "getMostTippedText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("imageId")
    private final String imageId = null;

    @SerializedName("head")
    private final String head = null;

    @SerializedName("linkName")
    private final String linkName = null;

    @SerializedName("longMessage")
    private final String longMessage = null;

    @SerializedName("checkBoxMessage")
    private final String checkBoxMessage = null;

    @SerializedName("clearTipButtonName")
    private final String clearTipButtonName = null;

    @SerializedName("manualTipText")
    private final String addedTipText = null;

    @SerializedName("manualAmountButtonName")
    private final String manualAmountButtonName = null;

    @SerializedName("halfCard")
    private final DETipHalfCardData halfCard = null;

    @SerializedName("tipWarnMessage")
    private f deTipWarningMessage = null;

    @SerializedName("mostTippedText")
    private final String mostTippedText = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.imageId, dVar.imageId) && Intrinsics.e(this.head, dVar.head) && Intrinsics.e(this.linkName, dVar.linkName) && Intrinsics.e(this.longMessage, dVar.longMessage) && Intrinsics.e(this.checkBoxMessage, dVar.checkBoxMessage) && Intrinsics.e(this.clearTipButtonName, dVar.clearTipButtonName) && Intrinsics.e(this.addedTipText, dVar.addedTipText) && Intrinsics.e(this.manualAmountButtonName, dVar.manualAmountButtonName) && Intrinsics.e(this.halfCard, dVar.halfCard) && Intrinsics.e(this.deTipWarningMessage, dVar.deTipWarningMessage) && Intrinsics.e(this.mostTippedText, dVar.mostTippedText);
    }

    public final int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.head;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.linkName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.longMessage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.checkBoxMessage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.clearTipButtonName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.addedTipText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.manualAmountButtonName;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        DETipHalfCardData dETipHalfCardData = this.halfCard;
        int iHashCode9 = (iHashCode8 + (dETipHalfCardData == null ? 0 : dETipHalfCardData.hashCode())) * 31;
        f fVar = this.deTipWarningMessage;
        int iHashCode10 = (iHashCode9 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str9 = this.mostTippedText;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        String str = this.imageId;
        String str2 = this.head;
        String str3 = this.linkName;
        String str4 = this.longMessage;
        String str5 = this.checkBoxMessage;
        String str6 = this.clearTipButtonName;
        String str7 = this.addedTipText;
        String str8 = this.manualAmountButtonName;
        DETipHalfCardData dETipHalfCardData = this.halfCard;
        f fVar = this.deTipWarningMessage;
        String str9 = this.mostTippedText;
        StringBuilder sbW = w.w("DETipMessagesData(imageId=", str, ", head=", str2, ", linkName=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", longMessage=", str4, ", checkBoxMessage=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", clearTipButtonName=", str6, ", addedTipText=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", manualAmountButtonName=", str8, ", halfCard=");
        sbW.append(dETipHalfCardData);
        sbW.append(", deTipWarningMessage=");
        sbW.append(fVar);
        sbW.append(", mostTippedText=");
        return l.v(sbW, str9, ")");
    }
}
