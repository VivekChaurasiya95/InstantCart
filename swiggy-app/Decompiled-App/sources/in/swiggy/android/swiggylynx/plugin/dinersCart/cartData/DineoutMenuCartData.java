package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem$$serializer;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b'\b\u0087\b\u0018\u0000 d2\u00020\u0001:\u0002edB\u009f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017B«\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u001e\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0010\u0010+\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001eJ\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001eJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001eJ¬\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010\u001eJ\u0010\u00103\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b8\u00109J'\u0010B\u001a\u00020?2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0001¢\u0006\u0004\b@\u0010AR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010C\u0012\u0004\bE\u0010F\u001a\u0004\bD\u0010\u001eR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010C\u0012\u0004\bH\u0010F\u001a\u0004\bG\u0010\u001eR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010C\u0012\u0004\bJ\u0010F\u001a\u0004\bI\u0010\u001eR.\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010K\u0012\u0004\bM\u0010F\u001a\u0004\bL\u0010\"R(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010N\u0012\u0004\bP\u0010F\u001a\u0004\bO\u0010$R \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010Q\u0012\u0004\bS\u0010F\u001a\u0004\bR\u0010&R\"\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010T\u0012\u0004\bV\u0010F\u001a\u0004\bU\u0010(R \u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010C\u0012\u0004\bX\u0010F\u001a\u0004\bW\u0010\u001eR \u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010C\u0012\u0004\bZ\u0010F\u001a\u0004\bY\u0010\u001eR \u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010[\u0012\u0004\b]\u0010F\u001a\u0004\b\\\u0010,R \u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010C\u0012\u0004\b_\u0010F\u001a\u0004\b^\u0010\u001eR \u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010C\u0012\u0004\ba\u0010F\u001a\u0004\b`\u0010\u001eR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010C\u0012\u0004\bc\u0010F\u001a\u0004\bb\u0010\u001e¨\u0006f"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineoutMenuCartData;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DinersCartStorageData;", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "flowType", "serviceLine", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuCartItem;", "cartItems", "", "lastSaveTimestamp", "requestTimeStamp", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "couponCode", "", "totalBillAmount", "distanceFromRx", "parentOrderId", "specialInstructions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/Map;", "component5", "()Ljava/util/List;", "component6", "()J", "component7", "()Ljava/lang/Long;", "component8", "component9", "component10", "()F", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineoutMenuCartData;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineoutMenuCartData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getRestaurantId", "getRestaurantId$annotations", "()V", "getFlowType", "getFlowType$annotations", "getServiceLine", "getServiceLine$annotations", "Ljava/util/Map;", "getItems", "getItems$annotations", "Ljava/util/List;", "getCartItems", "getCartItems$annotations", "J", "getLastSaveTimestamp", "getLastSaveTimestamp$annotations", "Ljava/lang/Long;", "getRequestTimeStamp", "getRequestTimeStamp$annotations", "getTableId", "getTableId$annotations", "getCouponCode", "getCouponCode$annotations", "F", "getTotalBillAmount", "getTotalBillAmount$annotations", "getDistanceFromRx", "getDistanceFromRx$annotations", "getParentOrderId", "getParentOrderId$annotations", "getSpecialInstructions", "getSpecialInstructions$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DineoutMenuCartData extends DinersCartStorageData {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final List<DigitalMenuCartItem> cartItems;

    @NotNull
    private final String couponCode;

    @NotNull
    private final String distanceFromRx;

    @NotNull
    private final String flowType;
    private final Map<String, CartItem> items;
    private final long lastSaveTimestamp;

    @NotNull
    private final String parentOrderId;
    private final Long requestTimeStamp;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final String serviceLine;
    private final String specialInstructions;

    @NotNull
    private final String tableId;
    private final float totalBillAmount;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineoutMenuCartData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DineoutMenuCartData;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DineoutMenuCartData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a(28)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a(29)), null, null, null, null, null, null, null, null};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutMenuCartData(int i2, String str, String str2, String str3, Map map, List list, long j2, Long l2, String str4, String str5, float f2, String str6, String str7, String str8, u1 u1Var) {
        super(i2, u1Var);
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, DineoutMenuCartData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.restaurantId = str;
        this.flowType = str2;
        if ((i2 & 4) == 0) {
            this.serviceLine = VoucherItemKt.DINEOUT;
        } else {
            this.serviceLine = str3;
        }
        if ((i2 & 8) == 0) {
            this.items = new LinkedHashMap();
        } else {
            this.items = map;
        }
        if ((i2 & 16) == 0) {
            this.cartItems = EmptyList.f87280a;
        } else {
            this.cartItems = list;
        }
        if ((i2 & 32) == 0) {
            this.lastSaveTimestamp = System.currentTimeMillis();
        } else {
            this.lastSaveTimestamp = j2;
        }
        if ((i2 & 64) == 0) {
            this.requestTimeStamp = null;
        } else {
            this.requestTimeStamp = l2;
        }
        if ((i2 & 128) == 0) {
            this.tableId = "";
        } else {
            this.tableId = str4;
        }
        if ((i2 & 256) == 0) {
            this.couponCode = "";
        } else {
            this.couponCode = str5;
        }
        if ((i2 & 512) == 0) {
            this.totalBillAmount = b.DEFAULT_ASPECT_RATIO;
        } else {
            this.totalBillAmount = f2;
        }
        if ((i2 & 1024) == 0) {
            this.distanceFromRx = "";
        } else {
            this.distanceFromRx = str6;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.parentOrderId = "";
        } else {
            this.parentOrderId = str7;
        }
        if ((i2 & 4096) == 0) {
            this.specialInstructions = "";
        } else {
            this.specialInstructions = str8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new r0(z1.f88597a, CartItem$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(DigitalMenuCartItem$$serializer.INSTANCE, 0);
    }

    public static /* synthetic */ void getCartItems$annotations() {
    }

    public static /* synthetic */ void getCouponCode$annotations() {
    }

    public static /* synthetic */ void getDistanceFromRx$annotations() {
    }

    public static /* synthetic */ void getFlowType$annotations() {
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    public static /* synthetic */ void getLastSaveTimestamp$annotations() {
    }

    public static /* synthetic */ void getParentOrderId$annotations() {
    }

    public static /* synthetic */ void getRequestTimeStamp$annotations() {
    }

    public static /* synthetic */ void getRestaurantId$annotations() {
    }

    public static /* synthetic */ void getServiceLine$annotations() {
    }

    public static /* synthetic */ void getSpecialInstructions$annotations() {
    }

    public static /* synthetic */ void getTableId$annotations() {
    }

    public static /* synthetic */ void getTotalBillAmount$annotations() {
    }

    public static final void write$Self$swiggylynx(DineoutMenuCartData self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        DinersCartStorageData.write$Self(self, output, serialDesc);
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.restaurantId);
        output.z(serialDesc, 1, self.flowType);
        if (output.o(serialDesc) || !Intrinsics.e(self.serviceLine, VoucherItemKt.DINEOUT)) {
            output.z(serialDesc, 2, self.serviceLine);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.items, new LinkedHashMap())) {
            output.i(serialDesc, 3, lazyArr[3].getF87262a(), self.items);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.cartItems, EmptyList.f87280a)) {
            output.i(serialDesc, 4, lazyArr[4].getF87262a(), self.cartItems);
        }
        if (output.o(serialDesc) || self.lastSaveTimestamp != System.currentTimeMillis()) {
            output.F(serialDesc, 5, self.lastSaveTimestamp);
        }
        if (output.o(serialDesc) || self.requestTimeStamp != null) {
            output.i(serialDesc, 6, v0.f88578a, self.requestTimeStamp);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.tableId, "")) {
            output.z(serialDesc, 7, self.tableId);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.couponCode, "")) {
            output.z(serialDesc, 8, self.couponCode);
        }
        if (output.o(serialDesc) || Float.compare(self.totalBillAmount, b.DEFAULT_ASPECT_RATIO) != 0) {
            output.t(serialDesc, 9, self.totalBillAmount);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.distanceFromRx, "")) {
            output.z(serialDesc, 10, self.distanceFromRx);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.parentOrderId, "")) {
            output.z(serialDesc, 11, self.parentOrderId);
        }
        if (!output.o(serialDesc) && Intrinsics.e(self.specialInstructions, "")) {
            return;
        }
        output.i(serialDesc, 12, z1.f88597a, self.specialInstructions);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getTotalBillAmount() {
        return this.totalBillAmount;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSpecialInstructions() {
        return this.specialInstructions;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFlowType() {
        return this.flowType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getServiceLine() {
        return this.serviceLine;
    }

    public final Map<String, CartItem> component4() {
        return this.items;
    }

    public final List<DigitalMenuCartItem> component5() {
        return this.cartItems;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getLastSaveTimestamp() {
        return this.lastSaveTimestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getRequestTimeStamp() {
        return this.requestTimeStamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTableId() {
        return this.tableId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    @NotNull
    public final DineoutMenuCartData copy(@NotNull String restaurantId, @NotNull String flowType, @NotNull String serviceLine, Map<String, CartItem> items, List<DigitalMenuCartItem> cartItems, long lastSaveTimestamp, Long requestTimeStamp, @NotNull String tableId, @NotNull String couponCode, float totalBillAmount, @NotNull String distanceFromRx, @NotNull String parentOrderId, String specialInstructions) {
        androidx.compose.ui.unit.a.w(restaurantId, flowType, serviceLine, tableId, couponCode);
        distanceFromRx.getClass();
        parentOrderId.getClass();
        return new DineoutMenuCartData(restaurantId, flowType, serviceLine, items, cartItems, lastSaveTimestamp, requestTimeStamp, tableId, couponCode, totalBillAmount, distanceFromRx, parentOrderId, specialInstructions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutMenuCartData)) {
            return false;
        }
        DineoutMenuCartData dineoutMenuCartData = (DineoutMenuCartData) other;
        return Intrinsics.e(this.restaurantId, dineoutMenuCartData.restaurantId) && Intrinsics.e(this.flowType, dineoutMenuCartData.flowType) && Intrinsics.e(this.serviceLine, dineoutMenuCartData.serviceLine) && Intrinsics.e(this.items, dineoutMenuCartData.items) && Intrinsics.e(this.cartItems, dineoutMenuCartData.cartItems) && this.lastSaveTimestamp == dineoutMenuCartData.lastSaveTimestamp && Intrinsics.e(this.requestTimeStamp, dineoutMenuCartData.requestTimeStamp) && Intrinsics.e(this.tableId, dineoutMenuCartData.tableId) && Intrinsics.e(this.couponCode, dineoutMenuCartData.couponCode) && Float.compare(this.totalBillAmount, dineoutMenuCartData.totalBillAmount) == 0 && Intrinsics.e(this.distanceFromRx, dineoutMenuCartData.distanceFromRx) && Intrinsics.e(this.parentOrderId, dineoutMenuCartData.parentOrderId) && Intrinsics.e(this.specialInstructions, dineoutMenuCartData.specialInstructions);
    }

    public final List<DigitalMenuCartItem> getCartItems() {
        return this.cartItems;
    }

    @NotNull
    public final String getCouponCode() {
        return this.couponCode;
    }

    @NotNull
    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    @NotNull
    public final String getFlowType() {
        return this.flowType;
    }

    public final Map<String, CartItem> getItems() {
        return this.items;
    }

    public final long getLastSaveTimestamp() {
        return this.lastSaveTimestamp;
    }

    @NotNull
    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    public final Long getRequestTimeStamp() {
        return this.requestTimeStamp;
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final String getServiceLine() {
        return this.serviceLine;
    }

    public final String getSpecialInstructions() {
        return this.specialInstructions;
    }

    @NotNull
    public final String getTableId() {
        return this.tableId;
    }

    public final float getTotalBillAmount() {
        return this.totalBillAmount;
    }

    public int hashCode() {
        int iB = w.b(w.b(this.restaurantId.hashCode() * 31, 31, this.flowType), 31, this.serviceLine);
        Map<String, CartItem> map = this.items;
        int iHashCode = (iB + (map == null ? 0 : map.hashCode())) * 31;
        List<DigitalMenuCartItem> list = this.cartItems;
        int iC = l.c((iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31, this.lastSaveTimestamp);
        Long l2 = this.requestTimeStamp;
        int iB2 = w.b(w.b(a1.c(this.totalBillAmount, w.b(w.b((iC + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.tableId), 31, this.couponCode), 31), 31, this.distanceFromRx), 31, this.parentOrderId);
        String str = this.specialInstructions;
        return iB2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.restaurantId;
        String str2 = this.flowType;
        String str3 = this.serviceLine;
        Map<String, CartItem> map = this.items;
        List<DigitalMenuCartItem> list = this.cartItems;
        long j2 = this.lastSaveTimestamp;
        Long l2 = this.requestTimeStamp;
        String str4 = this.tableId;
        String str5 = this.couponCode;
        float f2 = this.totalBillAmount;
        String str6 = this.distanceFromRx;
        String str7 = this.parentOrderId;
        String str8 = this.specialInstructions;
        StringBuilder sbW = w.w("DineoutMenuCartData(restaurantId=", str, ", flowType=", str2, ", serviceLine=");
        sbW.append(str3);
        sbW.append(", items=");
        sbW.append(map);
        sbW.append(", cartItems=");
        sbW.append(list);
        sbW.append(", lastSaveTimestamp=");
        sbW.append(j2);
        sbW.append(", requestTimeStamp=");
        sbW.append(l2);
        sbW.append(", tableId=");
        sbW.append(str4);
        sbW.append(", couponCode=");
        sbW.append(str5);
        sbW.append(", totalBillAmount=");
        sbW.append(f2);
        androidx.compose.ui.unit.a.z(sbW, ", distanceFromRx=", str6, ", parentOrderId=", str7);
        return w.p(sbW, ", specialInstructions=", str8, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutMenuCartData(@NotNull String str, @NotNull String str2, @NotNull String str3, Map<String, CartItem> map, List<DigitalMenuCartItem> list, long j2, Long l2, @NotNull String str4, @NotNull String str5, float f2, @NotNull String str6, @NotNull String str7, String str8) {
        super(null);
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        this.restaurantId = str;
        this.flowType = str2;
        this.serviceLine = str3;
        this.items = map;
        this.cartItems = list;
        this.lastSaveTimestamp = j2;
        this.requestTimeStamp = l2;
        this.tableId = str4;
        this.couponCode = str5;
        this.totalBillAmount = f2;
        this.distanceFromRx = str6;
        this.parentOrderId = str7;
        this.specialInstructions = str8;
    }

    public DineoutMenuCartData(String str, String str2, String str3, Map map, List list, long j2, Long l2, String str4, String str5, float f2, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? VoucherItemKt.DINEOUT : str3, (i2 & 8) != 0 ? new LinkedHashMap() : map, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? System.currentTimeMillis() : j2, (i2 & 64) != 0 ? null : l2, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? 0.0f : f2, (i2 & 1024) != 0 ? "" : str6, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str7, (i2 & 4096) != 0 ? "" : str8);
    }
}
