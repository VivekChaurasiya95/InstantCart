package in.swiggy.android.tejas.commons.feature.menu.orderability.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/CommsStyling;", "Ljava/io/Serializable;", "slaTextColour", "", "slaIcon", "freeDeliveryTextColor", "offerTextColor", "offerBackgroundImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSlaTextColour", "()Ljava/lang/String;", "getSlaIcon", "getFreeDeliveryTextColor", "getOfferTextColor", "getOfferBackgroundImage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CommsStyling implements Serializable {
    private final String freeDeliveryTextColor;
    private final String offerBackgroundImage;
    private final String offerTextColor;
    private final String slaIcon;
    private final String slaTextColour;

    public /* synthetic */ CommsStyling(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ CommsStyling copy$default(CommsStyling commsStyling, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = commsStyling.slaTextColour;
        }
        if ((i2 & 2) != 0) {
            str2 = commsStyling.slaIcon;
        }
        if ((i2 & 4) != 0) {
            str3 = commsStyling.freeDeliveryTextColor;
        }
        if ((i2 & 8) != 0) {
            str4 = commsStyling.offerTextColor;
        }
        if ((i2 & 16) != 0) {
            str5 = commsStyling.offerBackgroundImage;
        }
        String str6 = str5;
        String str7 = str3;
        return commsStyling.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSlaTextColour() {
        return this.slaTextColour;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSlaIcon() {
        return this.slaIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFreeDeliveryTextColor() {
        return this.freeDeliveryTextColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferTextColor() {
        return this.offerTextColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOfferBackgroundImage() {
        return this.offerBackgroundImage;
    }

    @NotNull
    public final CommsStyling copy(String slaTextColour, String slaIcon, String freeDeliveryTextColor, String offerTextColor, String offerBackgroundImage) {
        return new CommsStyling(slaTextColour, slaIcon, freeDeliveryTextColor, offerTextColor, offerBackgroundImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommsStyling)) {
            return false;
        }
        CommsStyling commsStyling = (CommsStyling) other;
        return Intrinsics.e(this.slaTextColour, commsStyling.slaTextColour) && Intrinsics.e(this.slaIcon, commsStyling.slaIcon) && Intrinsics.e(this.freeDeliveryTextColor, commsStyling.freeDeliveryTextColor) && Intrinsics.e(this.offerTextColor, commsStyling.offerTextColor) && Intrinsics.e(this.offerBackgroundImage, commsStyling.offerBackgroundImage);
    }

    public final String getFreeDeliveryTextColor() {
        return this.freeDeliveryTextColor;
    }

    public final String getOfferBackgroundImage() {
        return this.offerBackgroundImage;
    }

    public final String getOfferTextColor() {
        return this.offerTextColor;
    }

    public final String getSlaIcon() {
        return this.slaIcon;
    }

    public final String getSlaTextColour() {
        return this.slaTextColour;
    }

    public int hashCode() {
        String str = this.slaTextColour;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.slaIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.freeDeliveryTextColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.offerTextColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.offerBackgroundImage;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.slaTextColour;
        String str2 = this.slaIcon;
        String str3 = this.freeDeliveryTextColor;
        String str4 = this.offerTextColor;
        String str5 = this.offerBackgroundImage;
        StringBuilder sbW = w.w("CommsStyling(slaTextColour=", str, ", slaIcon=", str2, ", freeDeliveryTextColor=");
        a.z(sbW, str3, ", offerTextColor=", str4, ", offerBackgroundImage=");
        return l.v(sbW, str5, ")");
    }

    public CommsStyling(String str, String str2, String str3, String str4, String str5) {
        this.slaTextColour = str;
        this.slaIcon = str2;
        this.freeDeliveryTextColor = str3;
        this.offerTextColor = str4;
        this.offerBackgroundImage = str5;
    }

    public CommsStyling() {
        this(null, null, null, null, null, 31, null);
    }
}
