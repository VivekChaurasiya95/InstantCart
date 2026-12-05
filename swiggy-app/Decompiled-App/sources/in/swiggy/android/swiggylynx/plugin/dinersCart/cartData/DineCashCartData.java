package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.dovoucher.models.VoucherItem$$serializer;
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
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002EDB\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011B\u0085\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0088\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u001aJ\u0010\u0010'\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-J'\u00106\u001a\u0002032\u0006\u0010.\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b4\u00105R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b;\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b<\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b=\u0010\u001aR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010>\u001a\u0004\b?\u0010\u001fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b@\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\bA\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\bB\u0010\u001aR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u00109\u001a\u0004\bC\u0010\u001a¨\u0006F"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineCashCartData;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DinersCartStorageData;", "", "requestTimeStamp", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "metaType", "dealCategory", "requestType", "", "Lin/swiggy/android/dovoucher/models/VoucherItem;", FirebaseAnalytics.Param.ITEMS, "clientId", "childItemId", "type", "itemId", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineCashCartData;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineCashCartData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/Long;", "getRequestTimeStamp", "Ljava/lang/String;", "getRestaurantId", "getMetaType", "getDealCategory", "getRequestType", "Ljava/util/List;", "getItems", "getClientId", "getChildItemId", "getType", "getItemId", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DineCashCartData extends DinersCartStorageData {
    private final String childItemId;
    private final String clientId;

    @NotNull
    private final String dealCategory;
    private final String itemId;
    private final List<VoucherItem> items;

    @NotNull
    private final String metaType;
    private final Long requestTimeStamp;

    @NotNull
    private final String requestType;
    private final String restaurantId;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a(27)), null, null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineCashCartData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineCashCartData;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DineCashCartData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ DineCashCartData(int i2, Long l2, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, u1 u1Var) {
        super(i2, u1Var);
        if ((i2 & 1) == 0) {
            this.requestTimeStamp = null;
        } else {
            this.requestTimeStamp = l2;
        }
        if ((i2 & 2) == 0) {
            this.restaurantId = null;
        } else {
            this.restaurantId = str;
        }
        if ((i2 & 4) == 0) {
            this.metaType = "DineoutCartMetaData";
        } else {
            this.metaType = str2;
        }
        if ((i2 & 8) == 0) {
            this.dealCategory = "dine_cash_coupon";
        } else {
            this.dealCategory = str3;
        }
        if ((i2 & 16) == 0) {
            this.requestType = "DEAL_TICKET_PURCHASE";
        } else {
            this.requestType = str4;
        }
        if ((i2 & 32) == 0) {
            this.items = null;
        } else {
            this.items = list;
        }
        if ((i2 & 64) == 0) {
            this.clientId = "android";
        } else {
            this.clientId = str5;
        }
        if ((i2 & 128) == 0) {
            this.childItemId = null;
        } else {
            this.childItemId = str6;
        }
        if ((i2 & 256) == 0) {
            this.type = null;
        } else {
            this.type = str7;
        }
        if ((i2 & 512) == 0) {
            this.itemId = null;
        } else {
            this.itemId = str8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(VoucherItem$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DineCashCartData copy$default(DineCashCartData dineCashCartData, Long l2, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = dineCashCartData.requestTimeStamp;
        }
        if ((i2 & 2) != 0) {
            str = dineCashCartData.restaurantId;
        }
        if ((i2 & 4) != 0) {
            str2 = dineCashCartData.metaType;
        }
        if ((i2 & 8) != 0) {
            str3 = dineCashCartData.dealCategory;
        }
        if ((i2 & 16) != 0) {
            str4 = dineCashCartData.requestType;
        }
        if ((i2 & 32) != 0) {
            list = dineCashCartData.items;
        }
        if ((i2 & 64) != 0) {
            str5 = dineCashCartData.clientId;
        }
        if ((i2 & 128) != 0) {
            str6 = dineCashCartData.childItemId;
        }
        if ((i2 & 256) != 0) {
            str7 = dineCashCartData.type;
        }
        if ((i2 & 512) != 0) {
            str8 = dineCashCartData.itemId;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        List list2 = list;
        return dineCashCartData.copy(l2, str, str2, str3, str13, list2, str11, str12, str9, str10);
    }

    public static final /* synthetic */ void write$Self$swiggylynx(DineCashCartData self, b output, SerialDescriptor serialDesc) {
        DinersCartStorageData.write$Self(self, output, serialDesc);
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.requestTimeStamp != null) {
            output.i(serialDesc, 0, v0.f88578a, self.requestTimeStamp);
        }
        if (output.o(serialDesc) || self.restaurantId != null) {
            output.i(serialDesc, 1, z1.f88597a, self.restaurantId);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.metaType, "DineoutCartMetaData")) {
            output.z(serialDesc, 2, self.metaType);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.dealCategory, "dine_cash_coupon")) {
            output.z(serialDesc, 3, self.dealCategory);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.requestType, "DEAL_TICKET_PURCHASE")) {
            output.z(serialDesc, 4, self.requestType);
        }
        if (output.o(serialDesc) || self.items != null) {
            output.i(serialDesc, 5, lazyArr[5].getF87262a(), self.items);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.clientId, "android")) {
            output.i(serialDesc, 6, z1.f88597a, self.clientId);
        }
        if (output.o(serialDesc) || self.childItemId != null) {
            output.i(serialDesc, 7, z1.f88597a, self.childItemId);
        }
        if (output.o(serialDesc) || self.type != null) {
            output.i(serialDesc, 8, z1.f88597a, self.type);
        }
        if (!output.o(serialDesc) && self.itemId == null) {
            return;
        }
        output.i(serialDesc, 9, z1.f88597a, self.itemId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getRequestTimeStamp() {
        return this.requestTimeStamp;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMetaType() {
        return this.metaType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRequestType() {
        return this.requestType;
    }

    public final List<VoucherItem> component6() {
        return this.items;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getChildItemId() {
        return this.childItemId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final DineCashCartData copy(Long requestTimeStamp, String restaurantId, @NotNull String metaType, @NotNull String dealCategory, @NotNull String requestType, List<VoucherItem> items, String clientId, String childItemId, String type, String itemId) {
        metaType.getClass();
        dealCategory.getClass();
        requestType.getClass();
        return new DineCashCartData(requestTimeStamp, restaurantId, metaType, dealCategory, requestType, items, clientId, childItemId, type, itemId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineCashCartData)) {
            return false;
        }
        DineCashCartData dineCashCartData = (DineCashCartData) other;
        return Intrinsics.e(this.requestTimeStamp, dineCashCartData.requestTimeStamp) && Intrinsics.e(this.restaurantId, dineCashCartData.restaurantId) && Intrinsics.e(this.metaType, dineCashCartData.metaType) && Intrinsics.e(this.dealCategory, dineCashCartData.dealCategory) && Intrinsics.e(this.requestType, dineCashCartData.requestType) && Intrinsics.e(this.items, dineCashCartData.items) && Intrinsics.e(this.clientId, dineCashCartData.clientId) && Intrinsics.e(this.childItemId, dineCashCartData.childItemId) && Intrinsics.e(this.type, dineCashCartData.type) && Intrinsics.e(this.itemId, dineCashCartData.itemId);
    }

    public final String getChildItemId() {
        return this.childItemId;
    }

    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getDealCategory() {
        return this.dealCategory;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final List<VoucherItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getMetaType() {
        return this.metaType;
    }

    public final Long getRequestTimeStamp() {
        return this.requestTimeStamp;
    }

    @NotNull
    public final String getRequestType() {
        return this.requestType;
    }

    public final String getRestaurantId() {
        return this.restaurantId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Long l2 = this.requestTimeStamp;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.restaurantId;
        int iB = w.b(w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.metaType), 31, this.dealCategory), 31, this.requestType);
        List<VoucherItem> list = this.items;
        int iHashCode2 = (iB + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.clientId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.childItemId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemId;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Long l2 = this.requestTimeStamp;
        String str = this.restaurantId;
        String str2 = this.metaType;
        String str3 = this.dealCategory;
        String str4 = this.requestType;
        List<VoucherItem> list = this.items;
        String str5 = this.clientId;
        String str6 = this.childItemId;
        String str7 = this.type;
        String str8 = this.itemId;
        StringBuilder sb = new StringBuilder("DineCashCartData(requestTimeStamp=");
        sb.append(l2);
        sb.append(", restaurantId=");
        sb.append(str);
        sb.append(", metaType=");
        androidx.compose.ui.unit.a.z(sb, str2, ", dealCategory=", str3, ", requestType=");
        androidx.activity.a.A(sb, str4, ", items=", list, ", clientId=");
        androidx.compose.ui.unit.a.z(sb, str5, ", childItemId=", str6, ", type=");
        return l.w(sb, str7, ", itemId=", str8, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineCashCartData(Long l2, String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, List<VoucherItem> list, String str5, String str6, String str7, String str8) {
        super(null);
        androidx.compose.ui.unit.a.u(str2, str3, str4);
        this.requestTimeStamp = l2;
        this.restaurantId = str;
        this.metaType = str2;
        this.dealCategory = str3;
        this.requestType = str4;
        this.items = list;
        this.clientId = str5;
        this.childItemId = str6;
        this.type = str7;
        this.itemId = str8;
    }

    public DineCashCartData() {
        this((Long) null, (String) null, (String) null, (String) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, 1023, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ DineCashCartData(Long l2, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l2, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? "DineoutCartMetaData" : str2, (i2 & 8) != 0 ? "dine_cash_coupon" : str3, (i2 & 16) != 0 ? "DEAL_TICKET_PURCHASE" : str4, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? "android" : str5, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : str7, (i2 & 512) != 0 ? null : str8);
    }
}
