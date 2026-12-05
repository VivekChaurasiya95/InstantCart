package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00110\rHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u008e\u0002\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020\u00032\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020MHÖ\u0001J\t\u0010N\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b!\u0010\u001dR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\"\u0010\u001dR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b)\u0010\u001dR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b.\u0010\u001dR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b/\u0010\u001dR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010(R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 ¨\u0006O"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/CartMetaData;", "", "ageConsentProvided", "", "deliveryType", "", "contactlessDelivery", "useReusablePackaging", "owner", "preferredAddressId", "couponCode", "primaryStoreId", "storeIds", "", "useGiftBagPackaging", "includeConsents", "consents", "Lin/swiggy/android/tejas/im/feature/model/cartdata/ConsentItem;", "removedFreebieSpins", "claimedFreebieSpin", "autoLimitItemQuantity", "incognitoCart", "tab", "subscriptionPlanId", "removedSlashedDealSpins", "podMetaInfo", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAgeConsentProvided", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeliveryType", "()Ljava/lang/String;", "getContactlessDelivery", "getUseReusablePackaging", "getOwner", "getPreferredAddressId", "getCouponCode", "getPrimaryStoreId", "getStoreIds", "()Ljava/util/List;", "getUseGiftBagPackaging", "getIncludeConsents", "getConsents", "getRemovedFreebieSpins", "getClaimedFreebieSpin", "getAutoLimitItemQuantity", "getIncognitoCart", "getTab", "getSubscriptionPlanId", "getRemovedSlashedDealSpins", "getPodMetaInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/CartMetaData;", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CartMetaData {

    @SerializedName("ageConsentProvided")
    private final Boolean ageConsentProvided;

    @SerializedName("autoLimitItemQuantity")
    private final Boolean autoLimitItemQuantity;

    @SerializedName("claimedFreebieSpin")
    private final String claimedFreebieSpin;

    @SerializedName("consents")
    @NotNull
    private final List<ConsentItem> consents;

    @SerializedName("contactlessDelivery")
    private final Boolean contactlessDelivery;

    @SerializedName("couponCode")
    private final String couponCode;

    @SerializedName("deliveryType")
    private final String deliveryType;

    @SerializedName("includeConsents")
    @NotNull
    private final List<String> includeConsents;

    @SerializedName("incognitoCart")
    private final Boolean incognitoCart;

    @SerializedName("owner")
    private final String owner;

    @SerializedName("podMetaInfo")
    private final String podMetaInfo;

    @SerializedName("preferredAddressId")
    private final String preferredAddressId;

    @SerializedName("primaryStoreId")
    private final String primaryStoreId;

    @SerializedName("removedFreebieSpins")
    private final String removedFreebieSpins;

    @SerializedName("removedSlashedDealSpins")
    @NotNull
    private final List<String> removedSlashedDealSpins;

    @SerializedName("storeIds")
    @NotNull
    private final List<String> storeIds;

    @SerializedName("subscriptionPlanId")
    private final String subscriptionPlanId;

    @SerializedName("tab")
    private final String tab;

    @SerializedName("useGiftBagPackaging")
    private final Boolean useGiftBagPackaging;

    @SerializedName("useReusablePackaging")
    private final Boolean useReusablePackaging;

    public CartMetaData(Boolean bool, String str, Boolean bool2, Boolean bool3, String str2, String str3, String str4, String str5, List list, Boolean bool4, List list2, List list3, String str6, String str7, Boolean bool5, Boolean bool6, String str8, String str9, List list4, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : bool2, (i2 & 8) != 0 ? null : bool3, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? EmptyList.f87280a : list, (i2 & 512) != 0 ? null : bool4, (i2 & 1024) != 0 ? EmptyList.f87280a : list2, (i2 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list3, (i2 & 4096) != 0 ? null : str6, (i2 & 8192) != 0 ? null : str7, (i2 & 16384) != 0 ? null : bool5, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : bool6, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str8, (i2 & 131072) != 0 ? null : str9, (i2 & 262144) != 0 ? EmptyList.f87280a : list4, (i2 & 524288) != 0 ? null : str10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CartMetaData copy$default(CartMetaData cartMetaData, Boolean bool, String str, Boolean bool2, Boolean bool3, String str2, String str3, String str4, String str5, List list, Boolean bool4, List list2, List list3, String str6, String str7, Boolean bool5, Boolean bool6, String str8, String str9, List list4, String str10, int i2, Object obj) {
        String str11;
        List list5;
        Boolean bool7 = (i2 & 1) != 0 ? cartMetaData.ageConsentProvided : bool;
        String str12 = (i2 & 2) != 0 ? cartMetaData.deliveryType : str;
        Boolean bool8 = (i2 & 4) != 0 ? cartMetaData.contactlessDelivery : bool2;
        Boolean bool9 = (i2 & 8) != 0 ? cartMetaData.useReusablePackaging : bool3;
        String str13 = (i2 & 16) != 0 ? cartMetaData.owner : str2;
        String str14 = (i2 & 32) != 0 ? cartMetaData.preferredAddressId : str3;
        String str15 = (i2 & 64) != 0 ? cartMetaData.couponCode : str4;
        String str16 = (i2 & 128) != 0 ? cartMetaData.primaryStoreId : str5;
        List list6 = (i2 & 256) != 0 ? cartMetaData.storeIds : list;
        Boolean bool10 = (i2 & 512) != 0 ? cartMetaData.useGiftBagPackaging : bool4;
        List list7 = (i2 & 1024) != 0 ? cartMetaData.includeConsents : list2;
        List list8 = (i2 & Barcode.FORMAT_PDF417) != 0 ? cartMetaData.consents : list3;
        String str17 = (i2 & 4096) != 0 ? cartMetaData.removedFreebieSpins : str6;
        String str18 = (i2 & 8192) != 0 ? cartMetaData.claimedFreebieSpin : str7;
        Boolean bool11 = bool7;
        Boolean bool12 = (i2 & 16384) != 0 ? cartMetaData.autoLimitItemQuantity : bool5;
        Boolean bool13 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? cartMetaData.incognitoCart : bool6;
        String str19 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? cartMetaData.tab : str8;
        String str20 = (i2 & 131072) != 0 ? cartMetaData.subscriptionPlanId : str9;
        List list9 = (i2 & 262144) != 0 ? cartMetaData.removedSlashedDealSpins : list4;
        if ((i2 & 524288) != 0) {
            list5 = list9;
            str11 = cartMetaData.podMetaInfo;
        } else {
            str11 = str10;
            list5 = list9;
        }
        return cartMetaData.copy(bool11, str12, bool8, bool9, str13, str14, str15, str16, list6, bool10, list7, list8, str17, str18, bool12, bool13, str19, str20, list5, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAgeConsentProvided() {
        return this.ageConsentProvided;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getUseGiftBagPackaging() {
        return this.useGiftBagPackaging;
    }

    @NotNull
    public final List<String> component11() {
        return this.includeConsents;
    }

    @NotNull
    public final List<ConsentItem> component12() {
        return this.consents;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRemovedFreebieSpins() {
        return this.removedFreebieSpins;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getClaimedFreebieSpin() {
        return this.claimedFreebieSpin;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getAutoLimitItemQuantity() {
        return this.autoLimitItemQuantity;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIncognitoCart() {
        return this.incognitoCart;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTab() {
        return this.tab;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    @NotNull
    public final List<String> component19() {
        return this.removedSlashedDealSpins;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryType() {
        return this.deliveryType;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPodMetaInfo() {
        return this.podMetaInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getContactlessDelivery() {
        return this.contactlessDelivery;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getUseReusablePackaging() {
        return this.useReusablePackaging;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPreferredAddressId() {
        return this.preferredAddressId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrimaryStoreId() {
        return this.primaryStoreId;
    }

    @NotNull
    public final List<String> component9() {
        return this.storeIds;
    }

    @NotNull
    public final CartMetaData copy(Boolean ageConsentProvided, String deliveryType, Boolean contactlessDelivery, Boolean useReusablePackaging, String owner, String preferredAddressId, String couponCode, String primaryStoreId, @NotNull List<String> storeIds, Boolean useGiftBagPackaging, @NotNull List<String> includeConsents, @NotNull List<ConsentItem> consents, String removedFreebieSpins, String claimedFreebieSpin, Boolean autoLimitItemQuantity, Boolean incognitoCart, String tab, String subscriptionPlanId, @NotNull List<String> removedSlashedDealSpins, String podMetaInfo) {
        storeIds.getClass();
        includeConsents.getClass();
        consents.getClass();
        removedSlashedDealSpins.getClass();
        return new CartMetaData(ageConsentProvided, deliveryType, contactlessDelivery, useReusablePackaging, owner, preferredAddressId, couponCode, primaryStoreId, storeIds, useGiftBagPackaging, includeConsents, consents, removedFreebieSpins, claimedFreebieSpin, autoLimitItemQuantity, incognitoCart, tab, subscriptionPlanId, removedSlashedDealSpins, podMetaInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartMetaData)) {
            return false;
        }
        CartMetaData cartMetaData = (CartMetaData) other;
        return Intrinsics.e(this.ageConsentProvided, cartMetaData.ageConsentProvided) && Intrinsics.e(this.deliveryType, cartMetaData.deliveryType) && Intrinsics.e(this.contactlessDelivery, cartMetaData.contactlessDelivery) && Intrinsics.e(this.useReusablePackaging, cartMetaData.useReusablePackaging) && Intrinsics.e(this.owner, cartMetaData.owner) && Intrinsics.e(this.preferredAddressId, cartMetaData.preferredAddressId) && Intrinsics.e(this.couponCode, cartMetaData.couponCode) && Intrinsics.e(this.primaryStoreId, cartMetaData.primaryStoreId) && Intrinsics.e(this.storeIds, cartMetaData.storeIds) && Intrinsics.e(this.useGiftBagPackaging, cartMetaData.useGiftBagPackaging) && Intrinsics.e(this.includeConsents, cartMetaData.includeConsents) && Intrinsics.e(this.consents, cartMetaData.consents) && Intrinsics.e(this.removedFreebieSpins, cartMetaData.removedFreebieSpins) && Intrinsics.e(this.claimedFreebieSpin, cartMetaData.claimedFreebieSpin) && Intrinsics.e(this.autoLimitItemQuantity, cartMetaData.autoLimitItemQuantity) && Intrinsics.e(this.incognitoCart, cartMetaData.incognitoCart) && Intrinsics.e(this.tab, cartMetaData.tab) && Intrinsics.e(this.subscriptionPlanId, cartMetaData.subscriptionPlanId) && Intrinsics.e(this.removedSlashedDealSpins, cartMetaData.removedSlashedDealSpins) && Intrinsics.e(this.podMetaInfo, cartMetaData.podMetaInfo);
    }

    public final Boolean getAgeConsentProvided() {
        return this.ageConsentProvided;
    }

    public final Boolean getAutoLimitItemQuantity() {
        return this.autoLimitItemQuantity;
    }

    public final String getClaimedFreebieSpin() {
        return this.claimedFreebieSpin;
    }

    @NotNull
    public final List<ConsentItem> getConsents() {
        return this.consents;
    }

    public final Boolean getContactlessDelivery() {
        return this.contactlessDelivery;
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    public final String getDeliveryType() {
        return this.deliveryType;
    }

    @NotNull
    public final List<String> getIncludeConsents() {
        return this.includeConsents;
    }

    public final Boolean getIncognitoCart() {
        return this.incognitoCart;
    }

    public final String getOwner() {
        return this.owner;
    }

    public final String getPodMetaInfo() {
        return this.podMetaInfo;
    }

    public final String getPreferredAddressId() {
        return this.preferredAddressId;
    }

    public final String getPrimaryStoreId() {
        return this.primaryStoreId;
    }

    public final String getRemovedFreebieSpins() {
        return this.removedFreebieSpins;
    }

    @NotNull
    public final List<String> getRemovedSlashedDealSpins() {
        return this.removedSlashedDealSpins;
    }

    @NotNull
    public final List<String> getStoreIds() {
        return this.storeIds;
    }

    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    public final String getTab() {
        return this.tab;
    }

    public final Boolean getUseGiftBagPackaging() {
        return this.useGiftBagPackaging;
    }

    public final Boolean getUseReusablePackaging() {
        return this.useReusablePackaging;
    }

    public int hashCode() {
        Boolean bool = this.ageConsentProvided;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.deliveryType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.contactlessDelivery;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.useReusablePackaging;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.owner;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preferredAddressId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.couponCode;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.primaryStoreId;
        int iD = l.d((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.storeIds);
        Boolean bool4 = this.useGiftBagPackaging;
        int iD2 = l.d(l.d((iD + (bool4 == null ? 0 : bool4.hashCode())) * 31, 31, this.includeConsents), 31, this.consents);
        String str6 = this.removedFreebieSpins;
        int iHashCode8 = (iD2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.claimedFreebieSpin;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool5 = this.autoLimitItemQuantity;
        int iHashCode10 = (iHashCode9 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.incognitoCart;
        int iHashCode11 = (iHashCode10 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str8 = this.tab;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.subscriptionPlanId;
        int iD3 = l.d((iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.removedSlashedDealSpins);
        String str10 = this.podMetaInfo;
        return iD3 + (str10 != null ? str10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Boolean bool = this.ageConsentProvided;
        String str = this.deliveryType;
        Boolean bool2 = this.contactlessDelivery;
        Boolean bool3 = this.useReusablePackaging;
        String str2 = this.owner;
        String str3 = this.preferredAddressId;
        String str4 = this.couponCode;
        String str5 = this.primaryStoreId;
        List<String> list = this.storeIds;
        Boolean bool4 = this.useGiftBagPackaging;
        List<String> list2 = this.includeConsents;
        List<ConsentItem> list3 = this.consents;
        String str6 = this.removedFreebieSpins;
        String str7 = this.claimedFreebieSpin;
        Boolean bool5 = this.autoLimitItemQuantity;
        Boolean bool6 = this.incognitoCart;
        String str8 = this.tab;
        String str9 = this.subscriptionPlanId;
        List<String> list4 = this.removedSlashedDealSpins;
        String str10 = this.podMetaInfo;
        StringBuilder sb = new StringBuilder("CartMetaData(ageConsentProvided=");
        sb.append(bool);
        sb.append(", deliveryType=");
        sb.append(str);
        sb.append(", contactlessDelivery=");
        a1.z(sb, bool2, ", useReusablePackaging=", bool3, ", owner=");
        a.z(sb, str2, ", preferredAddressId=", str3, ", couponCode=");
        a.z(sb, str4, ", primaryStoreId=", str5, ", storeIds=");
        sb.append(list);
        sb.append(", useGiftBagPackaging=");
        sb.append(bool4);
        sb.append(", includeConsents=");
        com.google.android.gms.internal.ads.a.y(sb, list2, ", consents=", list3, ", removedFreebieSpins=");
        a.z(sb, str6, ", claimedFreebieSpin=", str7, ", autoLimitItemQuantity=");
        a1.z(sb, bool5, ", incognitoCart=", bool6, ", tab=");
        a.z(sb, str8, ", subscriptionPlanId=", str9, ", removedSlashedDealSpins=");
        sb.append(list4);
        sb.append(", podMetaInfo=");
        sb.append(str10);
        sb.append(")");
        return sb.toString();
    }

    public CartMetaData(Boolean bool, String str, Boolean bool2, Boolean bool3, String str2, String str3, String str4, String str5, @NotNull List<String> list, Boolean bool4, @NotNull List<String> list2, @NotNull List<ConsentItem> list3, String str6, String str7, Boolean bool5, Boolean bool6, String str8, String str9, @NotNull List<String> list4, String str10) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        this.ageConsentProvided = bool;
        this.deliveryType = str;
        this.contactlessDelivery = bool2;
        this.useReusablePackaging = bool3;
        this.owner = str2;
        this.preferredAddressId = str3;
        this.couponCode = str4;
        this.primaryStoreId = str5;
        this.storeIds = list;
        this.useGiftBagPackaging = bool4;
        this.includeConsents = list2;
        this.consents = list3;
        this.removedFreebieSpins = str6;
        this.claimedFreebieSpin = str7;
        this.autoLimitItemQuantity = bool5;
        this.incognitoCart = bool6;
        this.tab = str8;
        this.subscriptionPlanId = str9;
        this.removedSlashedDealSpins = list4;
        this.podMetaInfo = str10;
    }

    public CartMetaData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }
}
