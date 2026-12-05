package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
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
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.q;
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
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 P2\u00020\u0001:\u0002QPB\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014B\u008f\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u001dJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0094\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001bJ\u0010\u0010-\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103J'\u0010<\u001a\u0002092\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b:\u0010;R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\b@\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\bA\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010=\u001a\u0004\bB\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\bC\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\bD\u0010\u001bR(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010E\u0012\u0004\bG\u0010H\u001a\u0004\bF\u0010#R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010I\u0012\u0004\bK\u0010H\u001a\u0004\bJ\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\bL\u0010\u001dR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\bM\u0010\u001dR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010N\u001a\u0004\bO\u0010)¨\u0006R"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DinersCartStorageData;", "", "couponCode", "", "requestTimeStamp", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "metaType", "dealCategory", "requestType", "", "Lin/swiggy/android/dovoucher/models/VoucherItem;", FirebaseAnalytics.Param.ITEMS, "Lcom/google/gson/JsonObject;", "latestCartResponse", "cartResponseThresholdInMs", "latestCartCallTimestamp", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "localCart", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/google/gson/JsonObject;Ljava/lang/Long;Ljava/lang/Long;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/google/gson/JsonObject;Ljava/lang/Long;Ljava/lang/Long;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "()Lcom/google/gson/JsonObject;", "component9", "component10", "component11", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/google/gson/JsonObject;Ljava/lang/Long;Ljava/lang/Long;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getCouponCode", "Ljava/lang/Long;", "getRequestTimeStamp", "getRestaurantId", "getMetaType", "getDealCategory", "getRequestType", "Ljava/util/List;", "getItems", "getItems$annotations", "()V", "Lcom/google/gson/JsonObject;", "getLatestCartResponse", "getLatestCartResponse$annotations", "getCartResponseThresholdInMs", "getLatestCartCallTimestamp", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "getLocalCart", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class StealDealCartData extends DinersCartStorageData {
    private final Long cartResponseThresholdInMs;
    private final String couponCode;

    @NotNull
    private final String dealCategory;
    private final List<VoucherItem> items;
    private final Long latestCartCallTimestamp;
    private final JsonObject latestCartResponse;
    private final StealDealLocalCartV2 localCart;

    @NotNull
    private final String metaType;
    private final Long requestTimeStamp;

    @NotNull
    private final String requestType;
    private final String restaurantId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(2)), null, null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return StealDealCartData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ StealDealCartData(int i2, String str, Long l2, String str2, String str3, String str4, String str5, List list, JsonObject jsonObject, Long l3, Long l4, StealDealLocalCartV2 stealDealLocalCartV2, u1 u1Var) {
        super(i2, u1Var);
        if ((i2 & 1) == 0) {
            this.couponCode = null;
        } else {
            this.couponCode = str;
        }
        if ((i2 & 2) == 0) {
            this.requestTimeStamp = null;
        } else {
            this.requestTimeStamp = l2;
        }
        if ((i2 & 4) == 0) {
            this.restaurantId = null;
        } else {
            this.restaurantId = str2;
        }
        if ((i2 & 8) == 0) {
            this.metaType = "DineoutCartMetaData";
        } else {
            this.metaType = str3;
        }
        if ((i2 & 16) == 0) {
            this.dealCategory = "Prebook-Prepaid";
        } else {
            this.dealCategory = str4;
        }
        if ((i2 & 32) == 0) {
            this.requestType = "DEAL_TICKET_PURCHASE";
        } else {
            this.requestType = str5;
        }
        if ((i2 & 64) == 0) {
            this.items = null;
        } else {
            this.items = list;
        }
        if ((i2 & 128) == 0) {
            this.latestCartResponse = null;
        } else {
            this.latestCartResponse = jsonObject;
        }
        if ((i2 & 256) == 0) {
            this.cartResponseThresholdInMs = null;
        } else {
            this.cartResponseThresholdInMs = l3;
        }
        if ((i2 & 512) == 0) {
            this.latestCartCallTimestamp = null;
        } else {
            this.latestCartCallTimestamp = l4;
        }
        if ((i2 & 1024) == 0) {
            this.localCart = null;
        } else {
            this.localCart = stealDealLocalCartV2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        f fVarA = q.a(List.class);
        VoucherItem$$serializer voucherItem$$serializer = VoucherItem$$serializer.INSTANCE;
        return new kotlinx.serialization.a(fVarA, j.x(new e(voucherItem$$serializer, 0)), new KSerializer[]{voucherItem$$serializer});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StealDealCartData copy$default(StealDealCartData stealDealCartData, String str, Long l2, String str2, String str3, String str4, String str5, List list, JsonObject jsonObject, Long l3, Long l4, StealDealLocalCartV2 stealDealLocalCartV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stealDealCartData.couponCode;
        }
        if ((i2 & 2) != 0) {
            l2 = stealDealCartData.requestTimeStamp;
        }
        if ((i2 & 4) != 0) {
            str2 = stealDealCartData.restaurantId;
        }
        if ((i2 & 8) != 0) {
            str3 = stealDealCartData.metaType;
        }
        if ((i2 & 16) != 0) {
            str4 = stealDealCartData.dealCategory;
        }
        if ((i2 & 32) != 0) {
            str5 = stealDealCartData.requestType;
        }
        if ((i2 & 64) != 0) {
            list = stealDealCartData.items;
        }
        if ((i2 & 128) != 0) {
            jsonObject = stealDealCartData.latestCartResponse;
        }
        if ((i2 & 256) != 0) {
            l3 = stealDealCartData.cartResponseThresholdInMs;
        }
        if ((i2 & 512) != 0) {
            l4 = stealDealCartData.latestCartCallTimestamp;
        }
        if ((i2 & 1024) != 0) {
            stealDealLocalCartV2 = stealDealCartData.localCart;
        }
        Long l5 = l4;
        StealDealLocalCartV2 stealDealLocalCartV3 = stealDealLocalCartV2;
        JsonObject jsonObject2 = jsonObject;
        Long l6 = l3;
        String str6 = str5;
        List list2 = list;
        String str7 = str4;
        String str8 = str2;
        return stealDealCartData.copy(str, l2, str8, str3, str7, str6, list2, jsonObject2, l6, l5, stealDealLocalCartV3);
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    @g(with = GsonJsonObjectSerializer.class)
    public static /* synthetic */ void getLatestCartResponse$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(StealDealCartData self, b output, SerialDescriptor serialDesc) {
        DinersCartStorageData.write$Self(self, output, serialDesc);
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.couponCode != null) {
            output.i(serialDesc, 0, z1.f88597a, self.couponCode);
        }
        if (output.o(serialDesc) || self.requestTimeStamp != null) {
            output.i(serialDesc, 1, v0.f88578a, self.requestTimeStamp);
        }
        if (output.o(serialDesc) || self.restaurantId != null) {
            output.i(serialDesc, 2, z1.f88597a, self.restaurantId);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.metaType, "DineoutCartMetaData")) {
            output.z(serialDesc, 3, self.metaType);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.dealCategory, "Prebook-Prepaid")) {
            output.z(serialDesc, 4, self.dealCategory);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.requestType, "DEAL_TICKET_PURCHASE")) {
            output.z(serialDesc, 5, self.requestType);
        }
        if (output.o(serialDesc) || self.items != null) {
            output.i(serialDesc, 6, lazyArr[6].getF87262a(), self.items);
        }
        if (output.o(serialDesc) || self.latestCartResponse != null) {
            output.i(serialDesc, 7, GsonJsonObjectSerializer.INSTANCE, self.latestCartResponse);
        }
        if (output.o(serialDesc) || self.cartResponseThresholdInMs != null) {
            output.i(serialDesc, 8, v0.f88578a, self.cartResponseThresholdInMs);
        }
        if (output.o(serialDesc) || self.latestCartCallTimestamp != null) {
            output.i(serialDesc, 9, v0.f88578a, self.latestCartCallTimestamp);
        }
        if (!output.o(serialDesc) && self.localCart == null) {
            return;
        }
        output.i(serialDesc, 10, StealDealLocalCartV2$$serializer.INSTANCE, self.localCart);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getLatestCartCallTimestamp() {
        return this.latestCartCallTimestamp;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final StealDealLocalCartV2 getLocalCart() {
        return this.localCart;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getRequestTimeStamp() {
        return this.requestTimeStamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMetaType() {
        return this.metaType;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestType() {
        return this.requestType;
    }

    public final List<VoucherItem> component7() {
        return this.items;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final JsonObject getLatestCartResponse() {
        return this.latestCartResponse;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getCartResponseThresholdInMs() {
        return this.cartResponseThresholdInMs;
    }

    @NotNull
    public final StealDealCartData copy(String couponCode, Long requestTimeStamp, String restaurantId, @NotNull String metaType, @NotNull String dealCategory, @NotNull String requestType, List<VoucherItem> items, JsonObject latestCartResponse, Long cartResponseThresholdInMs, Long latestCartCallTimestamp, StealDealLocalCartV2 localCart) {
        metaType.getClass();
        dealCategory.getClass();
        requestType.getClass();
        return new StealDealCartData(couponCode, requestTimeStamp, restaurantId, metaType, dealCategory, requestType, items, latestCartResponse, cartResponseThresholdInMs, latestCartCallTimestamp, localCart);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StealDealCartData)) {
            return false;
        }
        StealDealCartData stealDealCartData = (StealDealCartData) other;
        return Intrinsics.e(this.couponCode, stealDealCartData.couponCode) && Intrinsics.e(this.requestTimeStamp, stealDealCartData.requestTimeStamp) && Intrinsics.e(this.restaurantId, stealDealCartData.restaurantId) && Intrinsics.e(this.metaType, stealDealCartData.metaType) && Intrinsics.e(this.dealCategory, stealDealCartData.dealCategory) && Intrinsics.e(this.requestType, stealDealCartData.requestType) && Intrinsics.e(this.items, stealDealCartData.items) && Intrinsics.e(this.latestCartResponse, stealDealCartData.latestCartResponse) && Intrinsics.e(this.cartResponseThresholdInMs, stealDealCartData.cartResponseThresholdInMs) && Intrinsics.e(this.latestCartCallTimestamp, stealDealCartData.latestCartCallTimestamp) && Intrinsics.e(this.localCart, stealDealCartData.localCart);
    }

    public final Long getCartResponseThresholdInMs() {
        return this.cartResponseThresholdInMs;
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    @NotNull
    public final String getDealCategory() {
        return this.dealCategory;
    }

    public final List<VoucherItem> getItems() {
        return this.items;
    }

    public final Long getLatestCartCallTimestamp() {
        return this.latestCartCallTimestamp;
    }

    public final JsonObject getLatestCartResponse() {
        return this.latestCartResponse;
    }

    public final StealDealLocalCartV2 getLocalCart() {
        return this.localCart;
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

    public int hashCode() {
        String str = this.couponCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l2 = this.requestTimeStamp;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.restaurantId;
        int iB = w.b(w.b(w.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.metaType), 31, this.dealCategory), 31, this.requestType);
        List<VoucherItem> list = this.items;
        int iHashCode3 = (iB + (list == null ? 0 : list.hashCode())) * 31;
        JsonObject jsonObject = this.latestCartResponse;
        int iHashCode4 = (iHashCode3 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        Long l3 = this.cartResponseThresholdInMs;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.latestCartCallTimestamp;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        StealDealLocalCartV2 stealDealLocalCartV2 = this.localCart;
        return iHashCode6 + (stealDealLocalCartV2 != null ? stealDealLocalCartV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.couponCode;
        Long l2 = this.requestTimeStamp;
        String str2 = this.restaurantId;
        String str3 = this.metaType;
        String str4 = this.dealCategory;
        String str5 = this.requestType;
        List<VoucherItem> list = this.items;
        JsonObject jsonObject = this.latestCartResponse;
        Long l3 = this.cartResponseThresholdInMs;
        Long l4 = this.latestCartCallTimestamp;
        StealDealLocalCartV2 stealDealLocalCartV2 = this.localCart;
        StringBuilder sb = new StringBuilder("StealDealCartData(couponCode=");
        sb.append(str);
        sb.append(", requestTimeStamp=");
        sb.append(l2);
        sb.append(", restaurantId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", metaType=", str3, ", dealCategory=");
        androidx.compose.ui.unit.a.z(sb, str4, ", requestType=", str5, ", items=");
        sb.append(list);
        sb.append(", latestCartResponse=");
        sb.append(jsonObject);
        sb.append(", cartResponseThresholdInMs=");
        sb.append(l3);
        sb.append(", latestCartCallTimestamp=");
        sb.append(l4);
        sb.append(", localCart=");
        sb.append(stealDealLocalCartV2);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StealDealCartData(String str, Long l2, String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, List<VoucherItem> list, JsonObject jsonObject, Long l3, Long l4, StealDealLocalCartV2 stealDealLocalCartV2) {
        super(null);
        androidx.compose.ui.unit.a.u(str3, str4, str5);
        this.couponCode = str;
        this.requestTimeStamp = l2;
        this.restaurantId = str2;
        this.metaType = str3;
        this.dealCategory = str4;
        this.requestType = str5;
        this.items = list;
        this.latestCartResponse = jsonObject;
        this.cartResponseThresholdInMs = l3;
        this.latestCartCallTimestamp = l4;
        this.localCart = stealDealLocalCartV2;
    }

    public StealDealCartData() {
        this((String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (List) null, (JsonObject) null, (Long) null, (Long) null, (StealDealLocalCartV2) null, 2047, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ StealDealCartData(String str, Long l2, String str2, String str3, String str4, String str5, List list, JsonObject jsonObject, Long l3, Long l4, StealDealLocalCartV2 stealDealLocalCartV2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : l2, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? "DineoutCartMetaData" : str3, (i2 & 16) != 0 ? "Prebook-Prepaid" : str4, (i2 & 32) != 0 ? "DEAL_TICKET_PURCHASE" : str5, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : jsonObject, (i2 & 256) != 0 ? null : l3, (i2 & 512) != 0 ? null : l4, (i2 & 1024) != 0 ? null : stealDealLocalCartV2);
    }
}
