package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import defpackage.w;
import in.swiggy.android.tejas.im.feature.listing.model.a;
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
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b,\b\u0087\b\u0018\u0000 i2\u00020\u0001:\u0002jiBÍ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018BÁ\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0017\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b-\u0010,J\u0012\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b.\u0010,J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001eJ\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001eJ\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010\u001eJÖ\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b4\u0010\u001eJ\u0010\u00105\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u00108\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b8\u00109J'\u0010B\u001a\u00020?2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0001¢\u0006\u0004\b@\u0010AR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010C\u0012\u0004\bE\u0010F\u001a\u0004\bD\u0010\u001eR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010C\u0012\u0004\bH\u0010F\u001a\u0004\bG\u0010\u001eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010I\u0012\u0004\bK\u0010F\u001a\u0004\bJ\u0010!R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010I\u0012\u0004\bM\u0010F\u001a\u0004\bL\u0010!R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010C\u0012\u0004\bO\u0010F\u001a\u0004\bN\u0010\u001eR\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010C\u0012\u0004\bQ\u0010F\u001a\u0004\bP\u0010\u001eR(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010R\u0012\u0004\bT\u0010F\u001a\u0004\bS\u0010&R\"\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010C\u0012\u0004\bV\u0010F\u001a\u0004\bU\u0010\u001eR\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010C\u0012\u0004\bX\u0010F\u001a\u0004\bW\u0010\u001eR\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010Y\u0012\u0004\b[\u0010F\u001a\u0004\bZ\u0010*R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\\\u0012\u0004\b^\u0010F\u001a\u0004\b]\u0010,R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\\\u0012\u0004\b`\u0010F\u001a\u0004\b_\u0010,R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\\\u0012\u0004\bb\u0010F\u001a\u0004\ba\u0010,R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010C\u0012\u0004\bd\u0010F\u001a\u0004\bc\u0010\u001eR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010C\u0012\u0004\bf\u0010F\u001a\u0004\be\u0010\u001eR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010C\u0012\u0004\bh\u0010F\u001a\u0004\bg\u0010\u001e¨\u0006k"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem;", "", "", "itemId", "itemVariantId", "", "quantity", "storeId", "shipmentId", "shipmentIdV2", "", "imageIds", "type", "name", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;", "metadata", "", "outOfStock", "stockLimited", "freebie", "itemType", "freebieType", "adTrackingId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "component10", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;", "component11", "()Ljava/lang/Boolean;", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getItemId", "getItemId$annotations", "()V", "getItemVariantId", "getItemVariantId$annotations", "Ljava/lang/Integer;", "getQuantity", "getQuantity$annotations", "getStoreId", "getStoreId$annotations", "getShipmentId", "getShipmentId$annotations", "getShipmentIdV2", "getShipmentIdV2$annotations", "Ljava/util/List;", "getImageIds", "getImageIds$annotations", "getType", "getType$annotations", "getName", "getName$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;", "getMetadata", "getMetadata$annotations", "Ljava/lang/Boolean;", "getOutOfStock", "getOutOfStock$annotations", "getStockLimited", "getStockLimited$annotations", "getFreebie", "getFreebie$annotations", "getItemType", "getItemType$annotations", "getFreebieType", "getFreebieType$annotations", "getAdTrackingId", "getAdTrackingId$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItem {

    @SerializedName("adTrackingId")
    private final String adTrackingId;

    @SerializedName("freebie")
    private final Boolean freebie;

    @SerializedName("freebieType")
    private final String freebieType;

    @SerializedName("imageIds")
    private final List<String> imageIds;

    @SerializedName("itemId")
    private final String itemId;

    @SerializedName("itemType")
    private final String itemType;

    @SerializedName("itemVariantId")
    private final String itemVariantId;

    @SerializedName("metadata")
    private final InstamartItemMetadata metadata;

    @SerializedName("name")
    private final String name;

    @SerializedName("outOfStock")
    private final Boolean outOfStock;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("shipmentId")
    private final String shipmentId;

    @SerializedName("shipmentIdV2")
    private final String shipmentIdV2;

    @SerializedName("stockLimited")
    private final Boolean stockLimited;

    @SerializedName("storeId")
    private final Integer storeId;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(19)), null, null, null, null, null, null, null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartItem(String str, String str2, Integer num, Integer num2, String str3, String str4, List list, String str5, String str6, InstamartItemMetadata instamartItemMetadata, Boolean bool, Boolean bool2, Boolean bool3, String str7, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : instamartItemMetadata, (i2 & 1024) != 0 ? null : bool, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : bool2, (i2 & 4096) != 0 ? null : bool3, (i2 & 8192) != 0 ? null : str7, (i2 & 16384) != 0 ? null : str8, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : str9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    public static /* synthetic */ void getAdTrackingId$annotations() {
    }

    public static /* synthetic */ void getFreebie$annotations() {
    }

    public static /* synthetic */ void getFreebieType$annotations() {
    }

    public static /* synthetic */ void getImageIds$annotations() {
    }

    public static /* synthetic */ void getItemId$annotations() {
    }

    public static /* synthetic */ void getItemType$annotations() {
    }

    public static /* synthetic */ void getItemVariantId$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getOutOfStock$annotations() {
    }

    public static /* synthetic */ void getQuantity$annotations() {
    }

    public static /* synthetic */ void getShipmentId$annotations() {
    }

    public static /* synthetic */ void getShipmentIdV2$annotations() {
    }

    public static /* synthetic */ void getStockLimited$annotations() {
    }

    public static /* synthetic */ void getStoreId$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItem self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.itemId != null) {
            output.i(serialDesc, 0, z1.f88597a, self.itemId);
        }
        if (output.o(serialDesc) || self.itemVariantId != null) {
            output.i(serialDesc, 1, z1.f88597a, self.itemVariantId);
        }
        if (output.o(serialDesc) || self.quantity != null) {
            output.i(serialDesc, 2, o0.f88561a, self.quantity);
        }
        if (output.o(serialDesc) || self.storeId != null) {
            output.i(serialDesc, 3, o0.f88561a, self.storeId);
        }
        if (output.o(serialDesc) || self.shipmentId != null) {
            output.i(serialDesc, 4, z1.f88597a, self.shipmentId);
        }
        if (output.o(serialDesc) || self.shipmentIdV2 != null) {
            output.i(serialDesc, 5, z1.f88597a, self.shipmentIdV2);
        }
        if (output.o(serialDesc) || self.imageIds != null) {
            output.i(serialDesc, 6, lazyArr[6].getF87262a(), self.imageIds);
        }
        if (output.o(serialDesc) || self.type != null) {
            output.i(serialDesc, 7, z1.f88597a, self.type);
        }
        if (output.o(serialDesc) || self.name != null) {
            output.i(serialDesc, 8, z1.f88597a, self.name);
        }
        if (output.o(serialDesc) || self.metadata != null) {
            output.i(serialDesc, 9, InstamartItemMetadata$$serializer.INSTANCE, self.metadata);
        }
        if (output.o(serialDesc) || self.outOfStock != null) {
            output.i(serialDesc, 10, h.f88527a, self.outOfStock);
        }
        if (output.o(serialDesc) || self.stockLimited != null) {
            output.i(serialDesc, 11, h.f88527a, self.stockLimited);
        }
        if (output.o(serialDesc) || self.freebie != null) {
            output.i(serialDesc, 12, h.f88527a, self.freebie);
        }
        if (output.o(serialDesc) || self.itemType != null) {
            output.i(serialDesc, 13, z1.f88597a, self.itemType);
        }
        if (output.o(serialDesc) || self.freebieType != null) {
            output.i(serialDesc, 14, z1.f88597a, self.freebieType);
        }
        if (!output.o(serialDesc) && self.adTrackingId == null) {
            return;
        }
        output.i(serialDesc, 15, z1.f88597a, self.adTrackingId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final InstamartItemMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getOutOfStock() {
        return this.outOfStock;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getStockLimited() {
        return this.stockLimited;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getFreebie() {
        return this.freebie;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getItemType() {
        return this.itemType;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getFreebieType() {
        return this.freebieType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemVariantId() {
        return this.itemVariantId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getStoreId() {
        return this.storeId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShipmentId() {
        return this.shipmentId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShipmentIdV2() {
        return this.shipmentIdV2;
    }

    public final List<String> component7() {
        return this.imageIds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final InstamartItem copy(String itemId, String itemVariantId, Integer quantity, Integer storeId, String shipmentId, String shipmentIdV2, List<String> imageIds, String type, String name, InstamartItemMetadata metadata, Boolean outOfStock, Boolean stockLimited, Boolean freebie, String itemType, String freebieType, String adTrackingId) {
        return new InstamartItem(itemId, itemVariantId, quantity, storeId, shipmentId, shipmentIdV2, imageIds, type, name, metadata, outOfStock, stockLimited, freebie, itemType, freebieType, adTrackingId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItem)) {
            return false;
        }
        InstamartItem instamartItem = (InstamartItem) other;
        return Intrinsics.e(this.itemId, instamartItem.itemId) && Intrinsics.e(this.itemVariantId, instamartItem.itemVariantId) && Intrinsics.e(this.quantity, instamartItem.quantity) && Intrinsics.e(this.storeId, instamartItem.storeId) && Intrinsics.e(this.shipmentId, instamartItem.shipmentId) && Intrinsics.e(this.shipmentIdV2, instamartItem.shipmentIdV2) && Intrinsics.e(this.imageIds, instamartItem.imageIds) && Intrinsics.e(this.type, instamartItem.type) && Intrinsics.e(this.name, instamartItem.name) && Intrinsics.e(this.metadata, instamartItem.metadata) && Intrinsics.e(this.outOfStock, instamartItem.outOfStock) && Intrinsics.e(this.stockLimited, instamartItem.stockLimited) && Intrinsics.e(this.freebie, instamartItem.freebie) && Intrinsics.e(this.itemType, instamartItem.itemType) && Intrinsics.e(this.freebieType, instamartItem.freebieType) && Intrinsics.e(this.adTrackingId, instamartItem.adTrackingId);
    }

    public final String getAdTrackingId() {
        return this.adTrackingId;
    }

    public final Boolean getFreebie() {
        return this.freebie;
    }

    public final String getFreebieType() {
        return this.freebieType;
    }

    public final List<String> getImageIds() {
        return this.imageIds;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final String getItemVariantId() {
        return this.itemVariantId;
    }

    public final InstamartItemMetadata getMetadata() {
        return this.metadata;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getOutOfStock() {
        return this.outOfStock;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final String getShipmentId() {
        return this.shipmentId;
    }

    public final String getShipmentIdV2() {
        return this.shipmentIdV2;
    }

    public final Boolean getStockLimited() {
        return this.stockLimited;
    }

    public final Integer getStoreId() {
        return this.storeId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemVariantId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.storeId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.shipmentId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shipmentIdV2;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.imageIds;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.type;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.name;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        InstamartItemMetadata instamartItemMetadata = this.metadata;
        int iHashCode10 = (iHashCode9 + (instamartItemMetadata == null ? 0 : instamartItemMetadata.hashCode())) * 31;
        Boolean bool = this.outOfStock;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.stockLimited;
        int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.freebie;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str7 = this.itemType;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.freebieType;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.adTrackingId;
        return iHashCode15 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.itemId;
        String str2 = this.itemVariantId;
        Integer num = this.quantity;
        Integer num2 = this.storeId;
        String str3 = this.shipmentId;
        String str4 = this.shipmentIdV2;
        List<String> list = this.imageIds;
        String str5 = this.type;
        String str6 = this.name;
        InstamartItemMetadata instamartItemMetadata = this.metadata;
        Boolean bool = this.outOfStock;
        Boolean bool2 = this.stockLimited;
        Boolean bool3 = this.freebie;
        String str7 = this.itemType;
        String str8 = this.freebieType;
        String str9 = this.adTrackingId;
        StringBuilder sbW = w.w("InstamartItem(itemId=", str, ", itemVariantId=", str2, ", quantity=");
        a1.A(sbW, num, ", storeId=", num2, ", shipmentId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", shipmentIdV2=", str4, ", imageIds=");
        androidx.activity.a.B(sbW, list, ", type=", str5, ", name=");
        sbW.append(str6);
        sbW.append(", metadata=");
        sbW.append(instamartItemMetadata);
        sbW.append(", outOfStock=");
        a1.z(sbW, bool, ", stockLimited=", bool2, ", freebie=");
        k.A(sbW, bool3, ", itemType=", str7, ", freebieType=");
        return l.w(sbW, str8, ", adTrackingId=", str9, ")");
    }

    public /* synthetic */ InstamartItem(int i2, String str, String str2, Integer num, Integer num2, String str3, String str4, List list, String str5, String str6, InstamartItemMetadata instamartItemMetadata, Boolean bool, Boolean bool2, Boolean bool3, String str7, String str8, String str9, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.itemId = null;
        } else {
            this.itemId = str;
        }
        if ((i2 & 2) == 0) {
            this.itemVariantId = null;
        } else {
            this.itemVariantId = str2;
        }
        if ((i2 & 4) == 0) {
            this.quantity = null;
        } else {
            this.quantity = num;
        }
        if ((i2 & 8) == 0) {
            this.storeId = null;
        } else {
            this.storeId = num2;
        }
        if ((i2 & 16) == 0) {
            this.shipmentId = null;
        } else {
            this.shipmentId = str3;
        }
        if ((i2 & 32) == 0) {
            this.shipmentIdV2 = null;
        } else {
            this.shipmentIdV2 = str4;
        }
        if ((i2 & 64) == 0) {
            this.imageIds = null;
        } else {
            this.imageIds = list;
        }
        if ((i2 & 128) == 0) {
            this.type = null;
        } else {
            this.type = str5;
        }
        if ((i2 & 256) == 0) {
            this.name = null;
        } else {
            this.name = str6;
        }
        if ((i2 & 512) == 0) {
            this.metadata = null;
        } else {
            this.metadata = instamartItemMetadata;
        }
        if ((i2 & 1024) == 0) {
            this.outOfStock = null;
        } else {
            this.outOfStock = bool;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.stockLimited = null;
        } else {
            this.stockLimited = bool2;
        }
        if ((i2 & 4096) == 0) {
            this.freebie = null;
        } else {
            this.freebie = bool3;
        }
        if ((i2 & 8192) == 0) {
            this.itemType = null;
        } else {
            this.itemType = str7;
        }
        if ((i2 & 16384) == 0) {
            this.freebieType = null;
        } else {
            this.freebieType = str8;
        }
        if ((i2 & MessageValidator.MAX_MESSAGE_LEN) == 0) {
            this.adTrackingId = null;
        } else {
            this.adTrackingId = str9;
        }
    }

    public InstamartItem(String str, String str2, Integer num, Integer num2, String str3, String str4, List<String> list, String str5, String str6, InstamartItemMetadata instamartItemMetadata, Boolean bool, Boolean bool2, Boolean bool3, String str7, String str8, String str9) {
        this.itemId = str;
        this.itemVariantId = str2;
        this.quantity = num;
        this.storeId = num2;
        this.shipmentId = str3;
        this.shipmentIdV2 = str4;
        this.imageIds = list;
        this.type = str5;
        this.name = str6;
        this.metadata = instamartItemMetadata;
        this.outOfStock = bool;
        this.stockLimited = bool2;
        this.freebie = bool3;
        this.itemType = str7;
        this.freebieType = str8;
        this.adTrackingId = str9;
    }

    public InstamartItem() {
        this((String) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (List) null, (String) null, (String) null, (InstamartItemMetadata) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, (DefaultConstructorMarker) null);
    }
}
