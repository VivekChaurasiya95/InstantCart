package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 U2\u00020\u0001:\u0002VUBÁ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017BÃ\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001dJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001dJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001dJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001dJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001dJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001dJ\u0010\u0010.\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b.\u0010/JÊ\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010\u001dJ\u0010\u00103\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u00020\u00142\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b7\u00108J'\u0010A\u001a\u00020>2\u0006\u00109\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0001¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010B\u001a\u0004\bC\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010B\u001a\u0004\bD\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010B\u001a\u0004\bE\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010B\u001a\u0004\bF\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010B\u001a\u0004\bG\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010B\u001a\u0004\bH\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010B\u001a\u0004\bI\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010B\u001a\u0004\bJ\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010B\u001a\u0004\bK\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010B\u001a\u0004\bL\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010B\u001a\u0004\bM\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010B\u001a\u0004\bN\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010B\u001a\u0004\bO\u0010\u001dR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010B\u001a\u0004\bP\u0010\u001dR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010Q\u001a\u0004\bR\u0010,R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010B\u001a\u0004\bS\u0010\u001dR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010T\u001a\u0004\b\u0015\u0010/¨\u0006W"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DinersCartStorageData;", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "restaurantID", "partnerUserId", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "parentOrderId", "dealCategory", "serviceLine", "cartType", "totalBillAmount", "distanceFromRx", "state", "ticketCtx", "posCtx", "couponCode", "", "restaurantTip", "subscriptionPlanId", "", "isLowNetwork", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Z)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Ljava/lang/Integer;", "component16", "component17", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Z)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getRestaurantId", "getRestaurantID", "getPartnerUserId", "getTableId", "getParentOrderId", "getDealCategory", "getServiceLine", "getCartType", "getTotalBillAmount", "getDistanceFromRx", "getState", "getTicketCtx", "getPosCtx", "getCouponCode", "Ljava/lang/Integer;", "getRestaurantTip", "getSubscriptionPlanId", "Z", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PayBillCartData extends DinersCartStorageData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String cartType;
    private final String couponCode;
    private final String dealCategory;

    @NotNull
    private final String distanceFromRx;
    private final boolean isLowNetwork;
    private final String parentOrderId;

    @NotNull
    private final String partnerUserId;
    private final String posCtx;

    @NotNull
    private final String restaurantID;

    @NotNull
    private final String restaurantId;
    private final Integer restaurantTip;

    @NotNull
    private final String serviceLine;

    @NotNull
    private final String state;
    private final String subscriptionPlanId;
    private final String tableId;
    private final String ticketCtx;

    @NotNull
    private final String totalBillAmount;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return PayBillCartData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PayBillCartData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? VoucherItemKt.DINEOUT : str7, (i2 & 128) == 0 ? str8 : VoucherItemKt.DINEOUT, (i2 & 256) != 0 ? "" : str9, (i2 & 512) != 0 ? "" : str10, (i2 & 1024) == 0 ? str11 : "", (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str12, (i2 & 4096) != 0 ? null : str13, (i2 & 8192) != 0 ? null : str14, (i2 & 16384) != 0 ? null : num, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : str15, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z);
    }

    public static /* synthetic */ PayBillCartData copy$default(PayBillCartData payBillCartData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, boolean z, int i2, Object obj) {
        boolean z2;
        String str16;
        String str17 = (i2 & 1) != 0 ? payBillCartData.restaurantId : str;
        String str18 = (i2 & 2) != 0 ? payBillCartData.restaurantID : str2;
        String str19 = (i2 & 4) != 0 ? payBillCartData.partnerUserId : str3;
        String str20 = (i2 & 8) != 0 ? payBillCartData.tableId : str4;
        String str21 = (i2 & 16) != 0 ? payBillCartData.parentOrderId : str5;
        String str22 = (i2 & 32) != 0 ? payBillCartData.dealCategory : str6;
        String str23 = (i2 & 64) != 0 ? payBillCartData.serviceLine : str7;
        String str24 = (i2 & 128) != 0 ? payBillCartData.cartType : str8;
        String str25 = (i2 & 256) != 0 ? payBillCartData.totalBillAmount : str9;
        String str26 = (i2 & 512) != 0 ? payBillCartData.distanceFromRx : str10;
        String str27 = (i2 & 1024) != 0 ? payBillCartData.state : str11;
        String str28 = (i2 & Barcode.FORMAT_PDF417) != 0 ? payBillCartData.ticketCtx : str12;
        String str29 = (i2 & 4096) != 0 ? payBillCartData.posCtx : str13;
        String str30 = (i2 & 8192) != 0 ? payBillCartData.couponCode : str14;
        String str31 = str17;
        Integer num2 = (i2 & 16384) != 0 ? payBillCartData.restaurantTip : num;
        String str32 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? payBillCartData.subscriptionPlanId : str15;
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            str16 = str32;
            z2 = payBillCartData.isLowNetwork;
        } else {
            z2 = z;
            str16 = str32;
        }
        return payBillCartData.copy(str31, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, num2, str16, z2);
    }

    public static final /* synthetic */ void write$Self$swiggylynx(PayBillCartData self, b output, SerialDescriptor serialDesc) {
        DinersCartStorageData.write$Self(self, output, serialDesc);
        if (output.o(serialDesc) || !Intrinsics.e(self.restaurantId, "")) {
            output.z(serialDesc, 0, self.restaurantId);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.restaurantID, "")) {
            output.z(serialDesc, 1, self.restaurantID);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.partnerUserId, "")) {
            output.z(serialDesc, 2, self.partnerUserId);
        }
        if (output.o(serialDesc) || self.tableId != null) {
            output.i(serialDesc, 3, z1.f88597a, self.tableId);
        }
        if (output.o(serialDesc) || self.parentOrderId != null) {
            output.i(serialDesc, 4, z1.f88597a, self.parentOrderId);
        }
        if (output.o(serialDesc) || self.dealCategory != null) {
            output.i(serialDesc, 5, z1.f88597a, self.dealCategory);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.serviceLine, VoucherItemKt.DINEOUT)) {
            output.z(serialDesc, 6, self.serviceLine);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.cartType, VoucherItemKt.DINEOUT)) {
            output.z(serialDesc, 7, self.cartType);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.totalBillAmount, "")) {
            output.z(serialDesc, 8, self.totalBillAmount);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.distanceFromRx, "")) {
            output.z(serialDesc, 9, self.distanceFromRx);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.state, "")) {
            output.z(serialDesc, 10, self.state);
        }
        if (output.o(serialDesc) || self.ticketCtx != null) {
            output.i(serialDesc, 11, z1.f88597a, self.ticketCtx);
        }
        if (output.o(serialDesc) || self.posCtx != null) {
            output.i(serialDesc, 12, z1.f88597a, self.posCtx);
        }
        if (output.o(serialDesc) || self.couponCode != null) {
            output.i(serialDesc, 13, z1.f88597a, self.couponCode);
        }
        if (output.o(serialDesc) || self.restaurantTip != null) {
            output.i(serialDesc, 14, o0.f88561a, self.restaurantTip);
        }
        if (output.o(serialDesc) || self.subscriptionPlanId != null) {
            output.i(serialDesc, 15, z1.f88597a, self.subscriptionPlanId);
        }
        if (output.o(serialDesc) || self.isLowNetwork) {
            output.y(serialDesc, 16, self.isLowNetwork);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTicketCtx() {
        return this.ticketCtx;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPosCtx() {
        return this.posCtx;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getRestaurantTip() {
        return this.restaurantTip;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsLowNetwork() {
        return this.isLowNetwork;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRestaurantID() {
        return this.restaurantID;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPartnerUserId() {
        return this.partnerUserId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTableId() {
        return this.tableId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getServiceLine() {
        return this.serviceLine;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCartType() {
        return this.cartType;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTotalBillAmount() {
        return this.totalBillAmount;
    }

    @NotNull
    public final PayBillCartData copy(@NotNull String restaurantId, @NotNull String restaurantID, @NotNull String partnerUserId, String tableId, String parentOrderId, String dealCategory, @NotNull String serviceLine, @NotNull String cartType, @NotNull String totalBillAmount, @NotNull String distanceFromRx, @NotNull String state, String ticketCtx, String posCtx, String couponCode, Integer restaurantTip, String subscriptionPlanId, boolean isLowNetwork) {
        androidx.compose.ui.unit.a.w(restaurantId, restaurantID, partnerUserId, serviceLine, cartType);
        totalBillAmount.getClass();
        distanceFromRx.getClass();
        state.getClass();
        return new PayBillCartData(restaurantId, restaurantID, partnerUserId, tableId, parentOrderId, dealCategory, serviceLine, cartType, totalBillAmount, distanceFromRx, state, ticketCtx, posCtx, couponCode, restaurantTip, subscriptionPlanId, isLowNetwork);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayBillCartData)) {
            return false;
        }
        PayBillCartData payBillCartData = (PayBillCartData) other;
        return Intrinsics.e(this.restaurantId, payBillCartData.restaurantId) && Intrinsics.e(this.restaurantID, payBillCartData.restaurantID) && Intrinsics.e(this.partnerUserId, payBillCartData.partnerUserId) && Intrinsics.e(this.tableId, payBillCartData.tableId) && Intrinsics.e(this.parentOrderId, payBillCartData.parentOrderId) && Intrinsics.e(this.dealCategory, payBillCartData.dealCategory) && Intrinsics.e(this.serviceLine, payBillCartData.serviceLine) && Intrinsics.e(this.cartType, payBillCartData.cartType) && Intrinsics.e(this.totalBillAmount, payBillCartData.totalBillAmount) && Intrinsics.e(this.distanceFromRx, payBillCartData.distanceFromRx) && Intrinsics.e(this.state, payBillCartData.state) && Intrinsics.e(this.ticketCtx, payBillCartData.ticketCtx) && Intrinsics.e(this.posCtx, payBillCartData.posCtx) && Intrinsics.e(this.couponCode, payBillCartData.couponCode) && Intrinsics.e(this.restaurantTip, payBillCartData.restaurantTip) && Intrinsics.e(this.subscriptionPlanId, payBillCartData.subscriptionPlanId) && this.isLowNetwork == payBillCartData.isLowNetwork;
    }

    @NotNull
    public final String getCartType() {
        return this.cartType;
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    @NotNull
    public final String getPartnerUserId() {
        return this.partnerUserId;
    }

    public final String getPosCtx() {
        return this.posCtx;
    }

    @NotNull
    public final String getRestaurantID() {
        return this.restaurantID;
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    public final Integer getRestaurantTip() {
        return this.restaurantTip;
    }

    @NotNull
    public final String getServiceLine() {
        return this.serviceLine;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    public final String getTableId() {
        return this.tableId;
    }

    public final String getTicketCtx() {
        return this.ticketCtx;
    }

    @NotNull
    public final String getTotalBillAmount() {
        return this.totalBillAmount;
    }

    public int hashCode() {
        int iB = w.b(w.b(this.restaurantId.hashCode() * 31, 31, this.restaurantID), 31, this.partnerUserId);
        String str = this.tableId;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parentOrderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dealCategory;
        int iB2 = w.b(w.b(w.b(w.b(w.b((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.serviceLine), 31, this.cartType), 31, this.totalBillAmount), 31, this.distanceFromRx), 31, this.state);
        String str4 = this.ticketCtx;
        int iHashCode3 = (iB2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.posCtx;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.couponCode;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.restaurantTip;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.subscriptionPlanId;
        return Boolean.hashCode(this.isLowNetwork) + ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public final boolean isLowNetwork() {
        return this.isLowNetwork;
    }

    @NotNull
    public String toString() {
        String str = this.restaurantId;
        String str2 = this.restaurantID;
        String str3 = this.partnerUserId;
        String str4 = this.tableId;
        String str5 = this.parentOrderId;
        String str6 = this.dealCategory;
        String str7 = this.serviceLine;
        String str8 = this.cartType;
        String str9 = this.totalBillAmount;
        String str10 = this.distanceFromRx;
        String str11 = this.state;
        String str12 = this.ticketCtx;
        String str13 = this.posCtx;
        String str14 = this.couponCode;
        Integer num = this.restaurantTip;
        String str15 = this.subscriptionPlanId;
        boolean z = this.isLowNetwork;
        StringBuilder sbW = w.w("PayBillCartData(restaurantId=", str, ", restaurantID=", str2, ", partnerUserId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", tableId=", str4, ", parentOrderId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", dealCategory=", str6, ", serviceLine=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", cartType=", str8, ", totalBillAmount=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", distanceFromRx=", str10, ", state=");
        androidx.compose.ui.unit.a.z(sbW, str11, ", ticketCtx=", str12, ", posCtx=");
        androidx.compose.ui.unit.a.z(sbW, str13, ", couponCode=", str14, ", restaurantTip=");
        a1.y(num, ", subscriptionPlanId=", str15, ", isLowNetwork=", sbW);
        return w.q(sbW, z, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillCartData(@NotNull String str, @NotNull String str2, @NotNull String str3, String str4, String str5, String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, String str12, String str13, String str14, Integer num, String str15, boolean z) {
        super(null);
        androidx.compose.ui.unit.a.w(str, str2, str3, str7, str8);
        androidx.compose.ui.unit.a.u(str9, str10, str11);
        this.restaurantId = str;
        this.restaurantID = str2;
        this.partnerUserId = str3;
        this.tableId = str4;
        this.parentOrderId = str5;
        this.dealCategory = str6;
        this.serviceLine = str7;
        this.cartType = str8;
        this.totalBillAmount = str9;
        this.distanceFromRx = str10;
        this.state = str11;
        this.ticketCtx = str12;
        this.posCtx = str13;
        this.couponCode = str14;
        this.restaurantTip = num;
        this.subscriptionPlanId = str15;
        this.isLowNetwork = z;
    }

    public /* synthetic */ PayBillCartData(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, boolean z, u1 u1Var) {
        super(i2, u1Var);
        if ((i2 & 1) == 0) {
            this.restaurantId = "";
        } else {
            this.restaurantId = str;
        }
        if ((i2 & 2) == 0) {
            this.restaurantID = "";
        } else {
            this.restaurantID = str2;
        }
        if ((i2 & 4) == 0) {
            this.partnerUserId = "";
        } else {
            this.partnerUserId = str3;
        }
        if ((i2 & 8) == 0) {
            this.tableId = null;
        } else {
            this.tableId = str4;
        }
        if ((i2 & 16) == 0) {
            this.parentOrderId = null;
        } else {
            this.parentOrderId = str5;
        }
        if ((i2 & 32) == 0) {
            this.dealCategory = null;
        } else {
            this.dealCategory = str6;
        }
        if ((i2 & 64) == 0) {
            this.serviceLine = VoucherItemKt.DINEOUT;
        } else {
            this.serviceLine = str7;
        }
        if ((i2 & 128) == 0) {
            this.cartType = VoucherItemKt.DINEOUT;
        } else {
            this.cartType = str8;
        }
        if ((i2 & 256) == 0) {
            this.totalBillAmount = "";
        } else {
            this.totalBillAmount = str9;
        }
        if ((i2 & 512) == 0) {
            this.distanceFromRx = "";
        } else {
            this.distanceFromRx = str10;
        }
        if ((i2 & 1024) == 0) {
            this.state = "";
        } else {
            this.state = str11;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.ticketCtx = null;
        } else {
            this.ticketCtx = str12;
        }
        if ((i2 & 4096) == 0) {
            this.posCtx = null;
        } else {
            this.posCtx = str13;
        }
        if ((i2 & 8192) == 0) {
            this.couponCode = null;
        } else {
            this.couponCode = str14;
        }
        if ((i2 & 16384) == 0) {
            this.restaurantTip = null;
        } else {
            this.restaurantTip = num;
        }
        if ((32768 & i2) == 0) {
            this.subscriptionPlanId = null;
        } else {
            this.subscriptionPlanId = str15;
        }
        this.isLowNetwork = (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? false : z;
    }

    public PayBillCartData() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, false, 131071, (DefaultConstructorMarker) null);
    }
}
