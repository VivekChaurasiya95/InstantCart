package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002<;B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eBq\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJl\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u001eJ\u0010\u0010*\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b3\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b4\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b5\u0010\u001eR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b8\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b9\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b:\u0010\u001e¨\u0006="}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DealCartData;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DinersCartStorageData;", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "mataType", "dealCategory", "serviceLine", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;", FirebaseAnalytics.Param.ITEMS, "cartType", "referrer", "referrerId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DealCartData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DealCartData;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRestaurantId", "getMataType", "getDealCategory", "getServiceLine", "Ljava/util/List;", "getItems", "getCartType", "getReferrer", "getReferrerId", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DealCartData extends DinersCartStorageData {

    @NotNull
    private final String cartType;

    @NotNull
    private final String dealCategory;
    private final List<CartItem> items;

    @NotNull
    private final String mataType;
    private final String referrer;
    private final String referrerId;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final String serviceLine;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a(24)), null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DealCartData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DealCartData;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DealCartData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DealCartData(int i2, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, u1 u1Var) {
        super(i2, u1Var);
        if (5 != (i2 & 5)) {
            a2.b(i2, 5, DealCartData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.restaurantId = str;
        if ((i2 & 2) == 0) {
            this.mataType = "DineoutCartMetaData";
        } else {
            this.mataType = str2;
        }
        this.dealCategory = str3;
        if ((i2 & 8) == 0) {
            this.serviceLine = VoucherItemKt.DINEOUT;
        } else {
            this.serviceLine = str4;
        }
        if ((i2 & 16) == 0) {
            this.items = null;
        } else {
            this.items = list;
        }
        if ((i2 & 32) == 0) {
            this.cartType = "DEAL_TICKET_PURCHASE";
        } else {
            this.cartType = str5;
        }
        if ((i2 & 64) == 0) {
            this.referrer = null;
        } else {
            this.referrer = str6;
        }
        if ((i2 & 128) == 0) {
            this.referrerId = null;
        } else {
            this.referrerId = str7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(CartItem$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DealCartData copy$default(DealCartData dealCartData, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dealCartData.restaurantId;
        }
        if ((i2 & 2) != 0) {
            str2 = dealCartData.mataType;
        }
        if ((i2 & 4) != 0) {
            str3 = dealCartData.dealCategory;
        }
        if ((i2 & 8) != 0) {
            str4 = dealCartData.serviceLine;
        }
        if ((i2 & 16) != 0) {
            list = dealCartData.items;
        }
        if ((i2 & 32) != 0) {
            str5 = dealCartData.cartType;
        }
        if ((i2 & 64) != 0) {
            str6 = dealCartData.referrer;
        }
        if ((i2 & 128) != 0) {
            str7 = dealCartData.referrerId;
        }
        String str8 = str6;
        String str9 = str7;
        List list2 = list;
        String str10 = str5;
        return dealCartData.copy(str, str2, str3, str4, list2, str10, str8, str9);
    }

    public static final /* synthetic */ void write$Self$swiggylynx(DealCartData self, b output, SerialDescriptor serialDesc) {
        DinersCartStorageData.write$Self(self, output, serialDesc);
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.restaurantId);
        if (output.o(serialDesc) || !Intrinsics.e(self.mataType, "DineoutCartMetaData")) {
            output.z(serialDesc, 1, self.mataType);
        }
        output.z(serialDesc, 2, self.dealCategory);
        if (output.o(serialDesc) || !Intrinsics.e(self.serviceLine, VoucherItemKt.DINEOUT)) {
            output.z(serialDesc, 3, self.serviceLine);
        }
        if (output.o(serialDesc) || self.items != null) {
            output.i(serialDesc, 4, lazyArr[4].getF87262a(), self.items);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.cartType, "DEAL_TICKET_PURCHASE")) {
            output.z(serialDesc, 5, self.cartType);
        }
        if (output.o(serialDesc) || self.referrer != null) {
            output.i(serialDesc, 6, z1.f88597a, self.referrer);
        }
        if (!output.o(serialDesc) && self.referrerId == null) {
            return;
        }
        output.i(serialDesc, 7, z1.f88597a, self.referrerId);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMataType() {
        return this.mataType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getServiceLine() {
        return this.serviceLine;
    }

    public final List<CartItem> component5() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCartType() {
        return this.cartType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    public final DealCartData copy(@NotNull String restaurantId, @NotNull String mataType, @NotNull String dealCategory, @NotNull String serviceLine, List<CartItem> items, @NotNull String cartType, String referrer, String referrerId) {
        restaurantId.getClass();
        mataType.getClass();
        dealCategory.getClass();
        serviceLine.getClass();
        cartType.getClass();
        return new DealCartData(restaurantId, mataType, dealCategory, serviceLine, items, cartType, referrer, referrerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealCartData)) {
            return false;
        }
        DealCartData dealCartData = (DealCartData) other;
        return Intrinsics.e(this.restaurantId, dealCartData.restaurantId) && Intrinsics.e(this.mataType, dealCartData.mataType) && Intrinsics.e(this.dealCategory, dealCartData.dealCategory) && Intrinsics.e(this.serviceLine, dealCartData.serviceLine) && Intrinsics.e(this.items, dealCartData.items) && Intrinsics.e(this.cartType, dealCartData.cartType) && Intrinsics.e(this.referrer, dealCartData.referrer) && Intrinsics.e(this.referrerId, dealCartData.referrerId);
    }

    @NotNull
    public final String getCartType() {
        return this.cartType;
    }

    @NotNull
    public final String getDealCategory() {
        return this.dealCategory;
    }

    public final List<CartItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getMataType() {
        return this.mataType;
    }

    public final String getReferrer() {
        return this.referrer;
    }

    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final String getServiceLine() {
        return this.serviceLine;
    }

    public int hashCode() {
        int iB = w.b(w.b(w.b(this.restaurantId.hashCode() * 31, 31, this.mataType), 31, this.dealCategory), 31, this.serviceLine);
        List<CartItem> list = this.items;
        int iB2 = w.b((iB + (list == null ? 0 : list.hashCode())) * 31, 31, this.cartType);
        String str = this.referrer;
        int iHashCode = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.referrerId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.restaurantId;
        String str2 = this.mataType;
        String str3 = this.dealCategory;
        String str4 = this.serviceLine;
        List<CartItem> list = this.items;
        String str5 = this.cartType;
        String str6 = this.referrer;
        String str7 = this.referrerId;
        StringBuilder sbW = w.w("DealCartData(restaurantId=", str, ", mataType=", str2, ", dealCategory=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", serviceLine=", str4, ", items=");
        androidx.activity.a.B(sbW, list, ", cartType=", str5, ", referrer=");
        return l.w(sbW, str6, ", referrerId=", str7, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealCartData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, List<CartItem> list, @NotNull String str5, String str6, String str7) {
        super(null);
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.restaurantId = str;
        this.mataType = str2;
        this.dealCategory = str3;
        this.serviceLine = str4;
        this.items = list;
        this.cartType = str5;
        this.referrer = str6;
        this.referrerId = str7;
    }

    public /* synthetic */ DealCartData(String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "DineoutCartMetaData" : str2, str3, (i2 & 8) != 0 ? VoucherItemKt.DINEOUT : str4, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? "DEAL_TICKET_PURCHASE" : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7);
    }
}
