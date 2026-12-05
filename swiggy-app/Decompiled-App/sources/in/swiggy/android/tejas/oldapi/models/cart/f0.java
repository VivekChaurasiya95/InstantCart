package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/f0;", "", "", "id", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "name", "getName", "lat", "getLat", "lng", "getLng", "phoneNo", "getPhoneNo", "address", "getAddress", "slug", "getSlug", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "getCity", "areaName", "getAreaName", "cloudinaryImageId", "getCloudinaryImageId", "thirdPartyVendorType", "getThirdPartyVendorType", "", "closingInMs", "J", "getClosingInMs", "()J", "", "specialInstructionsOpted", "Z", "getSpecialInstructionsOpted", "()Z", "restaurantSpecialInstruction", "getRestaurantSpecialInstruction", "Lin/swiggy/android/tejas/oldapi/models/cart/g0;", "sla", "Lin/swiggy/android/tejas/oldapi/models/cart/g0;", "getSla", "()Lin/swiggy/android/tejas/oldapi/models/cart/g0;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f0 {

    @SerializedName("id")
    private final String id = null;

    @SerializedName("name")
    private final String name = null;

    @SerializedName("lat")
    private final String lat = null;

    @SerializedName("lng")
    private final String lng = null;

    @SerializedName("phone_no")
    private final String phoneNo = null;

    @SerializedName("address")
    private final String address = null;

    @SerializedName("slug")
    private final String slug = null;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    private final String city = null;

    @SerializedName("area_name")
    private final String areaName = null;

    @SerializedName("cloudinary_image_id")
    private final String cloudinaryImageId = null;

    @SerializedName("third_party_vendor_type")
    private final String thirdPartyVendorType = null;

    @SerializedName("closing_in_ms")
    private final long closingInMs = 0;

    @SerializedName("special_instructions_opted")
    private final boolean specialInstructionsOpted = false;

    @SerializedName("restaurant_special_instruction")
    private final String restaurantSpecialInstruction = null;

    @SerializedName("sla")
    private final g0 sla = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.id, f0Var.id) && Intrinsics.e(this.name, f0Var.name) && Intrinsics.e(this.lat, f0Var.lat) && Intrinsics.e(this.lng, f0Var.lng) && Intrinsics.e(this.phoneNo, f0Var.phoneNo) && Intrinsics.e(this.address, f0Var.address) && Intrinsics.e(this.slug, f0Var.slug) && Intrinsics.e(this.city, f0Var.city) && Intrinsics.e(this.areaName, f0Var.areaName) && Intrinsics.e(this.cloudinaryImageId, f0Var.cloudinaryImageId) && Intrinsics.e(this.thirdPartyVendorType, f0Var.thirdPartyVendorType) && this.closingInMs == f0Var.closingInMs && this.specialInstructionsOpted == f0Var.specialInstructionsOpted && Intrinsics.e(this.restaurantSpecialInstruction, f0Var.restaurantSpecialInstruction) && Intrinsics.e(this.sla, f0Var.sla);
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lat;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lng;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.phoneNo;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.address;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.slug;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.city;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.areaName;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.cloudinaryImageId;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.thirdPartyVendorType;
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.c((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.closingInMs), 31, this.specialInstructionsOpted);
        String str12 = this.restaurantSpecialInstruction;
        int iHashCode11 = (iC + (str12 == null ? 0 : str12.hashCode())) * 31;
        g0 g0Var = this.sla;
        return iHashCode11 + (g0Var != null ? g0Var.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.lat;
        String str4 = this.lng;
        String str5 = this.phoneNo;
        String str6 = this.address;
        String str7 = this.slug;
        String str8 = this.city;
        String str9 = this.areaName;
        String str10 = this.cloudinaryImageId;
        String str11 = this.thirdPartyVendorType;
        long j2 = this.closingInMs;
        boolean z = this.specialInstructionsOpted;
        String str12 = this.restaurantSpecialInstruction;
        g0 g0Var = this.sla;
        StringBuilder sbW = defpackage.w.w("MroRestaurantDetails(id=", str, ", name=", str2, ", lat=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", lng=", str4, ", phoneNo=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", address=", str6, ", slug=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", city=", str8, ", areaName=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", cloudinaryImageId=", str10, ", thirdPartyVendorType=");
        com.appsflyer.internal.k.r(j2, str11, ", closingInMs=", sbW);
        sbW.append(", specialInstructionsOpted=");
        sbW.append(z);
        sbW.append(", restaurantSpecialInstruction=");
        sbW.append(str12);
        sbW.append(", sla=");
        sbW.append(g0Var);
        sbW.append(")");
        return sbW.toString();
    }
}
