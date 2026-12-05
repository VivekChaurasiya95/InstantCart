package in.swiggy.android.tejas.im.feature.model.localinstamartitem;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCartAllowedQty;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCartAllowedQty$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCustomisationDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCustomisationDetails$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemDimension;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemDimension$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemInventory;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemInventory$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMeta;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMeta$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartPrintAttributes;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartPrintAttributes$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartVariationTags;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartVariationTags$$serializer;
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
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b)\b\u0087\b\u0018\u0000 }2\u00020\u0001:\u0002~}Bý\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0017\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0017¢\u0006\u0004\b#\u0010$Bó\u0001\b\u0010\u0012\u0006\u0010%\u001a\u00020\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0017\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0017\u0012\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b#\u0010(J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010,J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010,J\u0012\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010,J\u0012\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b8\u00107J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u0010,J\u0012\u0010:\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0018\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010CJ\u0018\u0010E\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\bE\u0010?J\u0012\u0010F\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0018\u0010H\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\bH\u0010?J\u008e\u0002\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00172\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0017HÆ\u0001¢\u0006\u0004\bI\u0010JJ\u0010\u0010K\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bK\u0010,J\u0010\u0010L\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\bL\u0010MJ\u001a\u0010O\u001a\u00020\u00022\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bO\u0010PJ'\u0010Y\u001a\u00020V2\u0006\u0010Q\u001a\u00020\u00002\u0006\u0010S\u001a\u00020R2\u0006\u0010U\u001a\u00020TH\u0001¢\u0006\u0004\bW\u0010XR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010Z\u001a\u0004\b[\u0010*R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\\\u001a\u0004\b]\u0010,R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\\\u001a\u0004\b^\u0010,R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\\\u001a\u0004\b_\u0010,R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010`\u001a\u0004\ba\u00100R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\\\u001a\u0004\bb\u0010,R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010c\u001a\u0004\bd\u00103R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010e\u001a\u0004\bf\u00105R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010g\u001a\u0004\bh\u00107R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010g\u001a\u0004\bi\u00107R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\\\u001a\u0004\bj\u0010,R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010k\u001a\u0004\bl\u0010;R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010m\u001a\u0004\bn\u0010=R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010o\u001a\u0004\bp\u0010?R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010q\u001a\u0004\br\u0010AR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010s\u001a\u0004\bt\u0010CR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010s\u001a\u0004\bu\u0010CR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010o\u001a\u0004\bv\u0010?R\"\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010w\u0012\u0004\by\u0010z\u001a\u0004\bx\u0010GR(\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010o\u0012\u0004\b|\u0010z\u001a\u0004\b{\u0010?¨\u0006\u007f"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;", "", "", "default", "", "id", "displayName", "spin", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;", "price", "quantity", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "inventory", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;", "cartAllowedQuantity", "", "maxAllowedQuantity", "weightInGrams", "subCategoryType", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "dimensions", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "meta", "", "images", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "skuSlotInfo", "rxRequired", "externalPharmacyItem", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartVariationTags;", "variationTags", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "printAttributes", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomisationDetails;", "customisationDetails", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;Ljava/util/List;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;", "component6", "component7", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "component8", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;", "component9", "()Ljava/lang/Integer;", "component10", "component11", "component12", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "component13", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "component14", "()Ljava/util/List;", "component15", "()Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "component16", "()Ljava/lang/Boolean;", "component17", "component18", "component19", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "component20", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;Ljava/util/List;)Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Z", "getDefault", "Ljava/lang/String;", "getId", "getDisplayName", "getSpin", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;", "getPrice", "getQuantity", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "getInventory", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCartAllowedQty;", "getCartAllowedQuantity", "Ljava/lang/Integer;", "getMaxAllowedQuantity", "getWeightInGrams", "getSubCategoryType", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "getDimensions", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "getMeta", "Ljava/util/List;", "getImages", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "getSkuSlotInfo", "Ljava/lang/Boolean;", "getRxRequired", "getExternalPharmacyItem", "getVariationTags", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "getPrintAttributes", "getPrintAttributes$annotations", "()V", "getCustomisationDetails", "getCustomisationDetails$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class LocalInstamartVariation {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("cart_allowed_quantity")
    private final InstamartItemCartAllowedQty cartAllowedQuantity;

    @SerializedName("customisation_details")
    private final List<InstamartItemCustomisationDetails> customisationDetails;

    @SerializedName("default")
    private final boolean default;

    @SerializedName("dimensions")
    private final InstamartItemDimension dimensions;

    @SerializedName("display_name")
    private final String displayName;

    @SerializedName("external_pharmacy_item")
    private final Boolean externalPharmacyItem;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("images")
    private final List<String> images;

    @SerializedName("inventory")
    private final InstamartItemInventory inventory;

    @SerializedName("max_allowed_quantity")
    private final Integer maxAllowedQuantity;

    @SerializedName("meta")
    private final InstamartItemMeta meta;

    @SerializedName("price")
    private final LocalInstamartPrice price;

    @SerializedName("print_attributes")
    private final InstamartPrintAttributes printAttributes;

    @SerializedName("quantity")
    private final String quantity;

    @SerializedName("rx_required")
    private final Boolean rxRequired;

    @SerializedName("sku_slot_info")
    private final SkuSlotInfo skuSlotInfo;

    @SerializedName("spin")
    private final String spin;

    @SerializedName("sub_category_type")
    private final String subCategoryType;

    @SerializedName("variation_tags")
    private final List<InstamartVariationTags> variationTags;

    @SerializedName("weight_in_grams")
    private final Integer weightInGrams;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return LocalInstamartVariation$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.tejas.im.feature.listing.model.a(28)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.tejas.im.feature.listing.model.a(29)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(0))};
    }

    public /* synthetic */ LocalInstamartVariation(int i2, boolean z, String str, String str2, String str3, LocalInstamartPrice localInstamartPrice, String str4, InstamartItemInventory instamartItemInventory, InstamartItemCartAllowedQty instamartItemCartAllowedQty, Integer num, Integer num2, String str5, InstamartItemDimension instamartItemDimension, InstamartItemMeta instamartItemMeta, List list, SkuSlotInfo skuSlotInfo, Boolean bool, Boolean bool2, List list2, InstamartPrintAttributes instamartPrintAttributes, List list3, u1 u1Var) {
        if (12291 != (i2 & 12291)) {
            a2.b(i2, 12291, LocalInstamartVariation$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.default = z;
        this.id = str;
        if ((i2 & 4) == 0) {
            this.displayName = null;
        } else {
            this.displayName = str2;
        }
        if ((i2 & 8) == 0) {
            this.spin = null;
        } else {
            this.spin = str3;
        }
        if ((i2 & 16) == 0) {
            this.price = null;
        } else {
            this.price = localInstamartPrice;
        }
        if ((i2 & 32) == 0) {
            this.quantity = null;
        } else {
            this.quantity = str4;
        }
        if ((i2 & 64) == 0) {
            this.inventory = null;
        } else {
            this.inventory = instamartItemInventory;
        }
        if ((i2 & 128) == 0) {
            this.cartAllowedQuantity = null;
        } else {
            this.cartAllowedQuantity = instamartItemCartAllowedQty;
        }
        if ((i2 & 256) == 0) {
            this.maxAllowedQuantity = null;
        } else {
            this.maxAllowedQuantity = num;
        }
        if ((i2 & 512) == 0) {
            this.weightInGrams = null;
        } else {
            this.weightInGrams = num2;
        }
        if ((i2 & 1024) == 0) {
            this.subCategoryType = null;
        } else {
            this.subCategoryType = str5;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.dimensions = null;
        } else {
            this.dimensions = instamartItemDimension;
        }
        this.meta = instamartItemMeta;
        this.images = list;
        if ((i2 & 16384) == 0) {
            this.skuSlotInfo = null;
        } else {
            this.skuSlotInfo = skuSlotInfo;
        }
        if ((32768 & i2) == 0) {
            this.rxRequired = null;
        } else {
            this.rxRequired = bool;
        }
        if ((65536 & i2) == 0) {
            this.externalPharmacyItem = null;
        } else {
            this.externalPharmacyItem = bool2;
        }
        if ((131072 & i2) == 0) {
            this.variationTags = null;
        } else {
            this.variationTags = list2;
        }
        if ((262144 & i2) == 0) {
            this.printAttributes = null;
        } else {
            this.printAttributes = instamartPrintAttributes;
        }
        if ((i2 & 524288) == 0) {
            this.customisationDetails = null;
        } else {
            this.customisationDetails = list3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(InstamartVariationTags$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new e(InstamartItemCustomisationDetails$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalInstamartVariation copy$default(LocalInstamartVariation localInstamartVariation, boolean z, String str, String str2, String str3, LocalInstamartPrice localInstamartPrice, String str4, InstamartItemInventory instamartItemInventory, InstamartItemCartAllowedQty instamartItemCartAllowedQty, Integer num, Integer num2, String str5, InstamartItemDimension instamartItemDimension, InstamartItemMeta instamartItemMeta, List list, SkuSlotInfo skuSlotInfo, Boolean bool, Boolean bool2, List list2, InstamartPrintAttributes instamartPrintAttributes, List list3, int i2, Object obj) {
        List list4;
        InstamartPrintAttributes instamartPrintAttributes2;
        boolean z2 = (i2 & 1) != 0 ? localInstamartVariation.default : z;
        String str6 = (i2 & 2) != 0 ? localInstamartVariation.id : str;
        String str7 = (i2 & 4) != 0 ? localInstamartVariation.displayName : str2;
        String str8 = (i2 & 8) != 0 ? localInstamartVariation.spin : str3;
        LocalInstamartPrice localInstamartPrice2 = (i2 & 16) != 0 ? localInstamartVariation.price : localInstamartPrice;
        String str9 = (i2 & 32) != 0 ? localInstamartVariation.quantity : str4;
        InstamartItemInventory instamartItemInventory2 = (i2 & 64) != 0 ? localInstamartVariation.inventory : instamartItemInventory;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty2 = (i2 & 128) != 0 ? localInstamartVariation.cartAllowedQuantity : instamartItemCartAllowedQty;
        Integer num3 = (i2 & 256) != 0 ? localInstamartVariation.maxAllowedQuantity : num;
        Integer num4 = (i2 & 512) != 0 ? localInstamartVariation.weightInGrams : num2;
        String str10 = (i2 & 1024) != 0 ? localInstamartVariation.subCategoryType : str5;
        InstamartItemDimension instamartItemDimension2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? localInstamartVariation.dimensions : instamartItemDimension;
        InstamartItemMeta instamartItemMeta2 = (i2 & 4096) != 0 ? localInstamartVariation.meta : instamartItemMeta;
        List list5 = (i2 & 8192) != 0 ? localInstamartVariation.images : list;
        boolean z3 = z2;
        SkuSlotInfo skuSlotInfo2 = (i2 & 16384) != 0 ? localInstamartVariation.skuSlotInfo : skuSlotInfo;
        Boolean bool3 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? localInstamartVariation.rxRequired : bool;
        Boolean bool4 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? localInstamartVariation.externalPharmacyItem : bool2;
        List list6 = (i2 & 131072) != 0 ? localInstamartVariation.variationTags : list2;
        InstamartPrintAttributes instamartPrintAttributes3 = (i2 & 262144) != 0 ? localInstamartVariation.printAttributes : instamartPrintAttributes;
        if ((i2 & 524288) != 0) {
            instamartPrintAttributes2 = instamartPrintAttributes3;
            list4 = localInstamartVariation.customisationDetails;
        } else {
            list4 = list3;
            instamartPrintAttributes2 = instamartPrintAttributes3;
        }
        return localInstamartVariation.copy(z3, str6, str7, str8, localInstamartPrice2, str9, instamartItemInventory2, instamartItemCartAllowedQty2, num3, num4, str10, instamartItemDimension2, instamartItemMeta2, list5, skuSlotInfo2, bool3, bool4, list6, instamartPrintAttributes2, list4);
    }

    public static /* synthetic */ void getCustomisationDetails$annotations() {
    }

    public static /* synthetic */ void getPrintAttributes$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(LocalInstamartVariation self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.y(serialDesc, 0, self.default);
        output.z(serialDesc, 1, self.id);
        if (output.o(serialDesc) || self.displayName != null) {
            output.i(serialDesc, 2, z1.f88597a, self.displayName);
        }
        if (output.o(serialDesc) || self.spin != null) {
            output.i(serialDesc, 3, z1.f88597a, self.spin);
        }
        if (output.o(serialDesc) || self.price != null) {
            output.i(serialDesc, 4, LocalInstamartPrice$$serializer.INSTANCE, self.price);
        }
        if (output.o(serialDesc) || self.quantity != null) {
            output.i(serialDesc, 5, z1.f88597a, self.quantity);
        }
        if (output.o(serialDesc) || self.inventory != null) {
            output.i(serialDesc, 6, InstamartItemInventory$$serializer.INSTANCE, self.inventory);
        }
        if (output.o(serialDesc) || self.cartAllowedQuantity != null) {
            output.i(serialDesc, 7, InstamartItemCartAllowedQty$$serializer.INSTANCE, self.cartAllowedQuantity);
        }
        if (output.o(serialDesc) || self.maxAllowedQuantity != null) {
            output.i(serialDesc, 8, o0.f88561a, self.maxAllowedQuantity);
        }
        if (output.o(serialDesc) || self.weightInGrams != null) {
            output.i(serialDesc, 9, o0.f88561a, self.weightInGrams);
        }
        if (output.o(serialDesc) || self.subCategoryType != null) {
            output.i(serialDesc, 10, z1.f88597a, self.subCategoryType);
        }
        if (output.o(serialDesc) || self.dimensions != null) {
            output.i(serialDesc, 11, InstamartItemDimension$$serializer.INSTANCE, self.dimensions);
        }
        output.i(serialDesc, 12, InstamartItemMeta$$serializer.INSTANCE, self.meta);
        output.i(serialDesc, 13, lazyArr[13].getF87262a(), self.images);
        if (output.o(serialDesc) || self.skuSlotInfo != null) {
            output.i(serialDesc, 14, SkuSlotInfo$$serializer.INSTANCE, self.skuSlotInfo);
        }
        if (output.o(serialDesc) || self.rxRequired != null) {
            output.i(serialDesc, 15, h.f88527a, self.rxRequired);
        }
        if (output.o(serialDesc) || self.externalPharmacyItem != null) {
            output.i(serialDesc, 16, h.f88527a, self.externalPharmacyItem);
        }
        if (output.o(serialDesc) || self.variationTags != null) {
            output.i(serialDesc, 17, lazyArr[17].getF87262a(), self.variationTags);
        }
        if (output.o(serialDesc) || self.printAttributes != null) {
            output.i(serialDesc, 18, InstamartPrintAttributes$$serializer.INSTANCE, self.printAttributes);
        }
        if (!output.o(serialDesc) && self.customisationDetails == null) {
            return;
        }
        output.i(serialDesc, 19, lazyArr[19].getF87262a(), self.customisationDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getWeightInGrams() {
        return this.weightInGrams;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final InstamartItemDimension getDimensions() {
        return this.dimensions;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final InstamartItemMeta getMeta() {
        return this.meta;
    }

    public final List<String> component14() {
        return this.images;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final SkuSlotInfo getSkuSlotInfo() {
        return this.skuSlotInfo;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getRxRequired() {
        return this.rxRequired;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getExternalPharmacyItem() {
        return this.externalPharmacyItem;
    }

    public final List<InstamartVariationTags> component18() {
        return this.variationTags;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final InstamartPrintAttributes getPrintAttributes() {
        return this.printAttributes;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<InstamartItemCustomisationDetails> component20() {
        return this.customisationDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSpin() {
        return this.spin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalInstamartPrice getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final InstamartItemInventory getInventory() {
        return this.inventory;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final InstamartItemCartAllowedQty getCartAllowedQuantity() {
        return this.cartAllowedQuantity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    @NotNull
    public final LocalInstamartVariation copy(boolean z, @NotNull String id, String displayName, String spin, LocalInstamartPrice price, String quantity, InstamartItemInventory inventory, InstamartItemCartAllowedQty cartAllowedQuantity, Integer maxAllowedQuantity, Integer weightInGrams, String subCategoryType, InstamartItemDimension dimensions, InstamartItemMeta meta, List<String> images, SkuSlotInfo skuSlotInfo, Boolean rxRequired, Boolean externalPharmacyItem, List<InstamartVariationTags> variationTags, InstamartPrintAttributes printAttributes, List<InstamartItemCustomisationDetails> customisationDetails) {
        id.getClass();
        return new LocalInstamartVariation(z, id, displayName, spin, price, quantity, inventory, cartAllowedQuantity, maxAllowedQuantity, weightInGrams, subCategoryType, dimensions, meta, images, skuSlotInfo, rxRequired, externalPharmacyItem, variationTags, printAttributes, customisationDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalInstamartVariation)) {
            return false;
        }
        LocalInstamartVariation localInstamartVariation = (LocalInstamartVariation) other;
        return this.default == localInstamartVariation.default && Intrinsics.e(this.id, localInstamartVariation.id) && Intrinsics.e(this.displayName, localInstamartVariation.displayName) && Intrinsics.e(this.spin, localInstamartVariation.spin) && Intrinsics.e(this.price, localInstamartVariation.price) && Intrinsics.e(this.quantity, localInstamartVariation.quantity) && Intrinsics.e(this.inventory, localInstamartVariation.inventory) && Intrinsics.e(this.cartAllowedQuantity, localInstamartVariation.cartAllowedQuantity) && Intrinsics.e(this.maxAllowedQuantity, localInstamartVariation.maxAllowedQuantity) && Intrinsics.e(this.weightInGrams, localInstamartVariation.weightInGrams) && Intrinsics.e(this.subCategoryType, localInstamartVariation.subCategoryType) && Intrinsics.e(this.dimensions, localInstamartVariation.dimensions) && Intrinsics.e(this.meta, localInstamartVariation.meta) && Intrinsics.e(this.images, localInstamartVariation.images) && Intrinsics.e(this.skuSlotInfo, localInstamartVariation.skuSlotInfo) && Intrinsics.e(this.rxRequired, localInstamartVariation.rxRequired) && Intrinsics.e(this.externalPharmacyItem, localInstamartVariation.externalPharmacyItem) && Intrinsics.e(this.variationTags, localInstamartVariation.variationTags) && Intrinsics.e(this.printAttributes, localInstamartVariation.printAttributes) && Intrinsics.e(this.customisationDetails, localInstamartVariation.customisationDetails);
    }

    public final InstamartItemCartAllowedQty getCartAllowedQuantity() {
        return this.cartAllowedQuantity;
    }

    public final List<InstamartItemCustomisationDetails> getCustomisationDetails() {
        return this.customisationDetails;
    }

    public final boolean getDefault() {
        return this.default;
    }

    public final InstamartItemDimension getDimensions() {
        return this.dimensions;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Boolean getExternalPharmacyItem() {
        return this.externalPharmacyItem;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final List<String> getImages() {
        return this.images;
    }

    public final InstamartItemInventory getInventory() {
        return this.inventory;
    }

    public final Integer getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    public final InstamartItemMeta getMeta() {
        return this.meta;
    }

    public final LocalInstamartPrice getPrice() {
        return this.price;
    }

    public final InstamartPrintAttributes getPrintAttributes() {
        return this.printAttributes;
    }

    public final String getQuantity() {
        return this.quantity;
    }

    public final Boolean getRxRequired() {
        return this.rxRequired;
    }

    public final SkuSlotInfo getSkuSlotInfo() {
        return this.skuSlotInfo;
    }

    public final String getSpin() {
        return this.spin;
    }

    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    public final List<InstamartVariationTags> getVariationTags() {
        return this.variationTags;
    }

    public final Integer getWeightInGrams() {
        return this.weightInGrams;
    }

    public int hashCode() {
        int iB = w.b(Boolean.hashCode(this.default) * 31, 31, this.id);
        String str = this.displayName;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.spin;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalInstamartPrice localInstamartPrice = this.price;
        int iHashCode3 = (iHashCode2 + (localInstamartPrice == null ? 0 : localInstamartPrice.hashCode())) * 31;
        String str3 = this.quantity;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        InstamartItemInventory instamartItemInventory = this.inventory;
        int iHashCode5 = (iHashCode4 + (instamartItemInventory == null ? 0 : instamartItemInventory.hashCode())) * 31;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty = this.cartAllowedQuantity;
        int iHashCode6 = (iHashCode5 + (instamartItemCartAllowedQty == null ? 0 : instamartItemCartAllowedQty.hashCode())) * 31;
        Integer num = this.maxAllowedQuantity;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.weightInGrams;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.subCategoryType;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        InstamartItemDimension instamartItemDimension = this.dimensions;
        int iHashCode10 = (iHashCode9 + (instamartItemDimension == null ? 0 : instamartItemDimension.hashCode())) * 31;
        InstamartItemMeta instamartItemMeta = this.meta;
        int iHashCode11 = (iHashCode10 + (instamartItemMeta == null ? 0 : instamartItemMeta.hashCode())) * 31;
        List<String> list = this.images;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        SkuSlotInfo skuSlotInfo = this.skuSlotInfo;
        int iHashCode13 = (iHashCode12 + (skuSlotInfo == null ? 0 : skuSlotInfo.hashCode())) * 31;
        Boolean bool = this.rxRequired;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.externalPharmacyItem;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<InstamartVariationTags> list2 = this.variationTags;
        int iHashCode16 = (iHashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31;
        InstamartPrintAttributes instamartPrintAttributes = this.printAttributes;
        int iHashCode17 = (iHashCode16 + (instamartPrintAttributes == null ? 0 : instamartPrintAttributes.hashCode())) * 31;
        List<InstamartItemCustomisationDetails> list3 = this.customisationDetails;
        return iHashCode17 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        boolean z = this.default;
        String str = this.id;
        String str2 = this.displayName;
        String str3 = this.spin;
        LocalInstamartPrice localInstamartPrice = this.price;
        String str4 = this.quantity;
        InstamartItemInventory instamartItemInventory = this.inventory;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty = this.cartAllowedQuantity;
        Integer num = this.maxAllowedQuantity;
        Integer num2 = this.weightInGrams;
        String str5 = this.subCategoryType;
        InstamartItemDimension instamartItemDimension = this.dimensions;
        InstamartItemMeta instamartItemMeta = this.meta;
        List<String> list = this.images;
        SkuSlotInfo skuSlotInfo = this.skuSlotInfo;
        Boolean bool = this.rxRequired;
        Boolean bool2 = this.externalPharmacyItem;
        List<InstamartVariationTags> list2 = this.variationTags;
        InstamartPrintAttributes instamartPrintAttributes = this.printAttributes;
        List<InstamartItemCustomisationDetails> list3 = this.customisationDetails;
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("LocalInstamartVariation(default=", ", id=", str, z, ", displayName=");
        androidx.compose.ui.unit.a.z(sbH, str2, ", spin=", str3, ", price=");
        sbH.append(localInstamartPrice);
        sbH.append(", quantity=");
        sbH.append(str4);
        sbH.append(", inventory=");
        sbH.append(instamartItemInventory);
        sbH.append(", cartAllowedQuantity=");
        sbH.append(instamartItemCartAllowedQty);
        sbH.append(", maxAllowedQuantity=");
        a1.A(sbH, num, ", weightInGrams=", num2, ", subCategoryType=");
        sbH.append(str5);
        sbH.append(", dimensions=");
        sbH.append(instamartItemDimension);
        sbH.append(", meta=");
        sbH.append(instamartItemMeta);
        sbH.append(", images=");
        sbH.append(list);
        sbH.append(", skuSlotInfo=");
        sbH.append(skuSlotInfo);
        sbH.append(", rxRequired=");
        sbH.append(bool);
        sbH.append(", externalPharmacyItem=");
        sbH.append(bool2);
        sbH.append(", variationTags=");
        sbH.append(list2);
        sbH.append(", printAttributes=");
        sbH.append(instamartPrintAttributes);
        sbH.append(", customisationDetails=");
        sbH.append(list3);
        sbH.append(")");
        return sbH.toString();
    }

    public LocalInstamartVariation(boolean z, @NotNull String str, String str2, String str3, LocalInstamartPrice localInstamartPrice, String str4, InstamartItemInventory instamartItemInventory, InstamartItemCartAllowedQty instamartItemCartAllowedQty, Integer num, Integer num2, String str5, InstamartItemDimension instamartItemDimension, InstamartItemMeta instamartItemMeta, List<String> list, SkuSlotInfo skuSlotInfo, Boolean bool, Boolean bool2, List<InstamartVariationTags> list2, InstamartPrintAttributes instamartPrintAttributes, List<InstamartItemCustomisationDetails> list3) {
        str.getClass();
        this.default = z;
        this.id = str;
        this.displayName = str2;
        this.spin = str3;
        this.price = localInstamartPrice;
        this.quantity = str4;
        this.inventory = instamartItemInventory;
        this.cartAllowedQuantity = instamartItemCartAllowedQty;
        this.maxAllowedQuantity = num;
        this.weightInGrams = num2;
        this.subCategoryType = str5;
        this.dimensions = instamartItemDimension;
        this.meta = instamartItemMeta;
        this.images = list;
        this.skuSlotInfo = skuSlotInfo;
        this.rxRequired = bool;
        this.externalPharmacyItem = bool2;
        this.variationTags = list2;
        this.printAttributes = instamartPrintAttributes;
        this.customisationDetails = list3;
    }

    public /* synthetic */ LocalInstamartVariation(boolean z, String str, String str2, String str3, LocalInstamartPrice localInstamartPrice, String str4, InstamartItemInventory instamartItemInventory, InstamartItemCartAllowedQty instamartItemCartAllowedQty, Integer num, Integer num2, String str5, InstamartItemDimension instamartItemDimension, InstamartItemMeta instamartItemMeta, List list, SkuSlotInfo skuSlotInfo, Boolean bool, Boolean bool2, List list2, InstamartPrintAttributes instamartPrintAttributes, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : localInstamartPrice, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : instamartItemInventory, (i2 & 128) != 0 ? null : instamartItemCartAllowedQty, (i2 & 256) != 0 ? null : num, (i2 & 512) != 0 ? null : num2, (i2 & 1024) != 0 ? null : str5, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : instamartItemDimension, instamartItemMeta, list, (i2 & 16384) != 0 ? null : skuSlotInfo, (32768 & i2) != 0 ? null : bool, (65536 & i2) != 0 ? null : bool2, (131072 & i2) != 0 ? null : list2, (262144 & i2) != 0 ? null : instamartPrintAttributes, (i2 & 524288) != 0 ? null : list3);
    }
}
