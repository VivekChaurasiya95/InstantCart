package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.TicketContext;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.TicketContext$$serializer;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0087\b\u0018\u0000 \\2\u00020\u0001:\u0002]\\B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019B·\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0018\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010 J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010 J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0010\u00100\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010 J\u0010\u00103\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b3\u00104Jº\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0016HÆ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b7\u0010 J\u0010\u00108\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010<\u001a\u00020\u00162\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b<\u0010=J'\u0010F\u001a\u00020C2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0001¢\u0006\u0004\bD\u0010ER\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010G\u001a\u0004\bI\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010G\u001a\u0004\bJ\u0010 R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010G\u001a\u0004\bK\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010L\u001a\u0004\bM\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bN\u0010 R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bO\u0010 R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010P\u001a\u0004\bQ\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010R\u001a\u0004\bS\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010T\u001a\u0004\bU\u0010-R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010G\u001a\u0004\bV\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010G\u001a\u0004\bW\u0010 R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010X\u001a\u0004\bY\u00101R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010G\u001a\u0004\bZ\u0010 R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010[\u001a\u0004\b\u0017\u00104¨\u0006^"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DinersCartStorageData;", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "metaType", "dealCategory", "serviceLine", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "ticketCtx", "eventId", "requestType", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsCartItem;", "selectedTicketInfo", "", "lastSaveTimestamp", "requestTimeStamp", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "couponCode", "", "totalBillAmount", "distanceFromRx", "", "isNativeScreen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Z)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZLkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "component6", "component7", "component8", "()Ljava/util/Map;", "component9", "()J", "component10", "()Ljava/lang/Long;", "component11", "component12", "component13", "()F", "component14", "component15", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Z)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getRestaurantId", "getMetaType", "getDealCategory", "getServiceLine", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "getTicketCtx", "getEventId", "getRequestType", "Ljava/util/Map;", "getSelectedTicketInfo", "J", "getLastSaveTimestamp", "Ljava/lang/Long;", "getRequestTimeStamp", "getTableId", "getCouponCode", "F", "getTotalBillAmount", "getDistanceFromRx", "Z", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class EventsTicketCartData extends DinersCartStorageData {
    private final String couponCode;

    @NotNull
    private final String dealCategory;

    @NotNull
    private final String distanceFromRx;
    private final String eventId;
    private final boolean isNativeScreen;
    private final long lastSaveTimestamp;

    @NotNull
    private final String metaType;
    private final Long requestTimeStamp;

    @NotNull
    private final String requestType;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final Map<String, EventsCartItem> selectedTicketInfo;

    @NotNull
    private final String serviceLine;

    @NotNull
    private final String tableId;
    private final TicketContext ticketCtx;
    private final float totalBillAmount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(1)), null, null, null, null, null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return EventsTicketCartData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EventsTicketCartData(int i2, String str, String str2, String str3, String str4, TicketContext ticketContext, String str5, String str6, Map map, long j2, Long l2, String str7, String str8, float f2, String str9, boolean z, u1 u1Var) {
        super(i2, u1Var);
        if (385 != (i2 & 385)) {
            a2.b(i2, 385, EventsTicketCartData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.restaurantId = str;
        if ((i2 & 2) == 0) {
            this.metaType = "DineoutCartMetaData";
        } else {
            this.metaType = str2;
        }
        if ((i2 & 4) == 0) {
            this.dealCategory = "EVENTS";
        } else {
            this.dealCategory = str3;
        }
        if ((i2 & 8) == 0) {
            this.serviceLine = VoucherItemKt.DINEOUT;
        } else {
            this.serviceLine = str4;
        }
        if ((i2 & 16) == 0) {
            this.ticketCtx = null;
        } else {
            this.ticketCtx = ticketContext;
        }
        if ((i2 & 32) == 0) {
            this.eventId = null;
        } else {
            this.eventId = str5;
        }
        if ((i2 & 64) == 0) {
            this.requestType = "DEAL_TICKET_PAYMENT";
        } else {
            this.requestType = str6;
        }
        this.selectedTicketInfo = map;
        this.lastSaveTimestamp = j2;
        if ((i2 & 512) == 0) {
            this.requestTimeStamp = null;
        } else {
            this.requestTimeStamp = l2;
        }
        if ((i2 & 1024) == 0) {
            this.tableId = "";
        } else {
            this.tableId = str7;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.couponCode = null;
        } else {
            this.couponCode = str8;
        }
        this.totalBillAmount = (i2 & 4096) == 0 ? b.DEFAULT_ASPECT_RATIO : f2;
        if ((i2 & 8192) == 0) {
            this.distanceFromRx = "";
        } else {
            this.distanceFromRx = str9;
        }
        this.isNativeScreen = (i2 & 16384) == 0 ? false : z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new r0(z1.f88597a, EventsCartItem$$serializer.INSTANCE);
    }

    public static final /* synthetic */ void write$Self$swiggylynx(EventsTicketCartData self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        DinersCartStorageData.write$Self(self, output, serialDesc);
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.restaurantId);
        if (output.o(serialDesc) || !Intrinsics.e(self.metaType, "DineoutCartMetaData")) {
            output.z(serialDesc, 1, self.metaType);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.dealCategory, "EVENTS")) {
            output.z(serialDesc, 2, self.dealCategory);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.serviceLine, VoucherItemKt.DINEOUT)) {
            output.z(serialDesc, 3, self.serviceLine);
        }
        if (output.o(serialDesc) || self.ticketCtx != null) {
            output.i(serialDesc, 4, TicketContext$$serializer.INSTANCE, self.ticketCtx);
        }
        if (output.o(serialDesc) || self.eventId != null) {
            output.i(serialDesc, 5, z1.f88597a, self.eventId);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.requestType, "DEAL_TICKET_PAYMENT")) {
            output.z(serialDesc, 6, self.requestType);
        }
        output.C(serialDesc, 7, lazyArr[7].getF87262a(), self.selectedTicketInfo);
        output.F(serialDesc, 8, self.lastSaveTimestamp);
        if (output.o(serialDesc) || self.requestTimeStamp != null) {
            output.i(serialDesc, 9, v0.f88578a, self.requestTimeStamp);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.tableId, "")) {
            output.z(serialDesc, 10, self.tableId);
        }
        if (output.o(serialDesc) || self.couponCode != null) {
            output.i(serialDesc, 11, z1.f88597a, self.couponCode);
        }
        if (output.o(serialDesc) || Float.compare(self.totalBillAmount, b.DEFAULT_ASPECT_RATIO) != 0) {
            output.t(serialDesc, 12, self.totalBillAmount);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.distanceFromRx, "")) {
            output.z(serialDesc, 13, self.distanceFromRx);
        }
        if (output.o(serialDesc) || self.isNativeScreen) {
            output.y(serialDesc, 14, self.isNativeScreen);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getRequestTimeStamp() {
        return this.requestTimeStamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTableId() {
        return this.tableId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getTotalBillAmount() {
        return this.totalBillAmount;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsNativeScreen() {
        return this.isNativeScreen;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMetaType() {
        return this.metaType;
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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TicketContext getTicketCtx() {
        return this.ticketCtx;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRequestType() {
        return this.requestType;
    }

    @NotNull
    public final Map<String, EventsCartItem> component8() {
        return this.selectedTicketInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getLastSaveTimestamp() {
        return this.lastSaveTimestamp;
    }

    @NotNull
    public final EventsTicketCartData copy(@NotNull String restaurantId, @NotNull String metaType, @NotNull String dealCategory, @NotNull String serviceLine, TicketContext ticketCtx, String eventId, @NotNull String requestType, @NotNull Map<String, EventsCartItem> selectedTicketInfo, long lastSaveTimestamp, Long requestTimeStamp, @NotNull String tableId, String couponCode, float totalBillAmount, @NotNull String distanceFromRx, boolean isNativeScreen) {
        androidx.compose.ui.unit.a.w(restaurantId, metaType, dealCategory, serviceLine, requestType);
        selectedTicketInfo.getClass();
        tableId.getClass();
        distanceFromRx.getClass();
        return new EventsTicketCartData(restaurantId, metaType, dealCategory, serviceLine, ticketCtx, eventId, requestType, selectedTicketInfo, lastSaveTimestamp, requestTimeStamp, tableId, couponCode, totalBillAmount, distanceFromRx, isNativeScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventsTicketCartData)) {
            return false;
        }
        EventsTicketCartData eventsTicketCartData = (EventsTicketCartData) other;
        return Intrinsics.e(this.restaurantId, eventsTicketCartData.restaurantId) && Intrinsics.e(this.metaType, eventsTicketCartData.metaType) && Intrinsics.e(this.dealCategory, eventsTicketCartData.dealCategory) && Intrinsics.e(this.serviceLine, eventsTicketCartData.serviceLine) && Intrinsics.e(this.ticketCtx, eventsTicketCartData.ticketCtx) && Intrinsics.e(this.eventId, eventsTicketCartData.eventId) && Intrinsics.e(this.requestType, eventsTicketCartData.requestType) && Intrinsics.e(this.selectedTicketInfo, eventsTicketCartData.selectedTicketInfo) && this.lastSaveTimestamp == eventsTicketCartData.lastSaveTimestamp && Intrinsics.e(this.requestTimeStamp, eventsTicketCartData.requestTimeStamp) && Intrinsics.e(this.tableId, eventsTicketCartData.tableId) && Intrinsics.e(this.couponCode, eventsTicketCartData.couponCode) && Float.compare(this.totalBillAmount, eventsTicketCartData.totalBillAmount) == 0 && Intrinsics.e(this.distanceFromRx, eventsTicketCartData.distanceFromRx) && this.isNativeScreen == eventsTicketCartData.isNativeScreen;
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    @NotNull
    public final String getDealCategory() {
        return this.dealCategory;
    }

    @NotNull
    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final long getLastSaveTimestamp() {
        return this.lastSaveTimestamp;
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

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final Map<String, EventsCartItem> getSelectedTicketInfo() {
        return this.selectedTicketInfo;
    }

    @NotNull
    public final String getServiceLine() {
        return this.serviceLine;
    }

    @NotNull
    public final String getTableId() {
        return this.tableId;
    }

    public final TicketContext getTicketCtx() {
        return this.ticketCtx;
    }

    public final float getTotalBillAmount() {
        return this.totalBillAmount;
    }

    public int hashCode() {
        int iB = w.b(w.b(w.b(this.restaurantId.hashCode() * 31, 31, this.metaType), 31, this.dealCategory), 31, this.serviceLine);
        TicketContext ticketContext = this.ticketCtx;
        int iHashCode = (iB + (ticketContext == null ? 0 : ticketContext.hashCode())) * 31;
        String str = this.eventId;
        int iC = l.c(androidx.activity.a.d(this.selectedTicketInfo, w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.requestType), 31), 31, this.lastSaveTimestamp);
        Long l2 = this.requestTimeStamp;
        int iB2 = w.b((iC + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.tableId);
        String str2 = this.couponCode;
        return Boolean.hashCode(this.isNativeScreen) + w.b(a1.c(this.totalBillAmount, (iB2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.distanceFromRx);
    }

    public final boolean isNativeScreen() {
        return this.isNativeScreen;
    }

    @NotNull
    public String toString() {
        String str = this.restaurantId;
        String str2 = this.metaType;
        String str3 = this.dealCategory;
        String str4 = this.serviceLine;
        TicketContext ticketContext = this.ticketCtx;
        String str5 = this.eventId;
        String str6 = this.requestType;
        Map<String, EventsCartItem> map = this.selectedTicketInfo;
        long j2 = this.lastSaveTimestamp;
        Long l2 = this.requestTimeStamp;
        String str7 = this.tableId;
        String str8 = this.couponCode;
        float f2 = this.totalBillAmount;
        String str9 = this.distanceFromRx;
        boolean z = this.isNativeScreen;
        StringBuilder sbW = w.w("EventsTicketCartData(restaurantId=", str, ", metaType=", str2, ", dealCategory=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", serviceLine=", str4, ", ticketCtx=");
        sbW.append(ticketContext);
        sbW.append(", eventId=");
        sbW.append(str5);
        sbW.append(", requestType=");
        sbW.append(str6);
        sbW.append(", selectedTicketInfo=");
        sbW.append(map);
        sbW.append(", lastSaveTimestamp=");
        sbW.append(j2);
        sbW.append(", requestTimeStamp=");
        sbW.append(l2);
        androidx.compose.ui.unit.a.z(sbW, ", tableId=", str7, ", couponCode=", str8);
        sbW.append(", totalBillAmount=");
        sbW.append(f2);
        sbW.append(", distanceFromRx=");
        sbW.append(str9);
        return com.airbnb.lottie.compose.a.q(sbW, ", isNativeScreen=", z, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsTicketCartData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, TicketContext ticketContext, String str5, @NotNull String str6, @NotNull Map<String, EventsCartItem> map, long j2, Long l2, @NotNull String str7, String str8, float f2, @NotNull String str9, boolean z) {
        super(null);
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str6);
        map.getClass();
        str7.getClass();
        str9.getClass();
        this.restaurantId = str;
        this.metaType = str2;
        this.dealCategory = str3;
        this.serviceLine = str4;
        this.ticketCtx = ticketContext;
        this.eventId = str5;
        this.requestType = str6;
        this.selectedTicketInfo = map;
        this.lastSaveTimestamp = j2;
        this.requestTimeStamp = l2;
        this.tableId = str7;
        this.couponCode = str8;
        this.totalBillAmount = f2;
        this.distanceFromRx = str9;
        this.isNativeScreen = z;
    }

    public /* synthetic */ EventsTicketCartData(String str, String str2, String str3, String str4, TicketContext ticketContext, String str5, String str6, Map map, long j2, Long l2, String str7, String str8, float f2, String str9, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "DineoutCartMetaData" : str2, (i2 & 4) != 0 ? "EVENTS" : str3, (i2 & 8) != 0 ? VoucherItemKt.DINEOUT : str4, (i2 & 16) != 0 ? null : ticketContext, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? "DEAL_TICKET_PAYMENT" : str6, map, j2, (i2 & 512) != 0 ? null : l2, (i2 & 1024) != 0 ? "" : str7, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str8, (i2 & 4096) != 0 ? 0.0f : f2, (i2 & 8192) != 0 ? "" : str9, (i2 & 16384) != 0 ? false : z);
    }
}
