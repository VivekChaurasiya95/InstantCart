package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem$$serializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.GsonJsonObjectSerializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealLocalCartV2;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealLocalCartV2$$serializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a;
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
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b3\b\u0087\b\u0018\u0000 ~2\u00020\u0001:\u0002\u007f~Bë\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fBÛ\u0001\b\u0010\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u001e\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010&J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010&J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010&J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010&J\u0012\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010&J\u0018\u00106\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b6\u0010-J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010&J\u0012\u00108\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b<\u00104J\u0012\u0010=\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b=\u00104J\u0012\u0010>\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b>\u0010(Jô\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bA\u0010&J\u0010\u0010B\u001a\u00020 HÖ\u0001¢\u0006\u0004\bB\u0010CJ\u001a\u0010F\u001a\u00020\u00042\b\u0010E\u001a\u0004\u0018\u00010DHÖ\u0003¢\u0006\u0004\bF\u0010GJ'\u0010P\u001a\u00020M2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020KH\u0001¢\u0006\u0004\bN\u0010OR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010Q\u0012\u0004\bS\u0010T\u001a\u0004\bR\u0010&R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010U\u0012\u0004\bW\u0010T\u001a\u0004\bV\u0010(R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010X\u0012\u0004\bZ\u0010T\u001a\u0004\bY\u0010*R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010Q\u0012\u0004\b\\\u0010T\u001a\u0004\b[\u0010&R(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010]\u0012\u0004\b_\u0010T\u001a\u0004\b^\u0010-R\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010`\u0012\u0004\bb\u0010T\u001a\u0004\ba\u0010/R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010Q\u0012\u0004\bd\u0010T\u001a\u0004\bc\u0010&R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010Q\u0012\u0004\bf\u0010T\u001a\u0004\be\u0010&R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010Q\u0012\u0004\bh\u0010T\u001a\u0004\bg\u0010&R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010i\u0012\u0004\bk\u0010T\u001a\u0004\bj\u00104R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010Q\u0012\u0004\bm\u0010T\u001a\u0004\bl\u0010&R(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010]\u0012\u0004\bo\u0010T\u001a\u0004\bn\u0010-R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010Q\u0012\u0004\bq\u0010T\u001a\u0004\bp\u0010&R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010r\u0012\u0004\bt\u0010T\u001a\u0004\bs\u00109R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010u\u0012\u0004\bw\u0010T\u001a\u0004\bv\u0010;R\"\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010i\u0012\u0004\by\u0010T\u001a\u0004\bx\u00104R\"\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010i\u0012\u0004\b{\u0010T\u001a\u0004\bz\u00104R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010U\u0012\u0004\b}\u0010T\u001a\u0004\b|\u0010(¨\u0006\u0080\u0001"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersCartPayLoad;", "Lcom/swiggy/lynx/model/request/f;", "", "flowType", "", "forceRefresh", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "cartMetaData", "cartType", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;", FirebaseAnalytics.Param.ITEMS, "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;", FirebaseAnalytics.Param.LOCATION, "distanceFromRx", "source", "parentOrderId", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuCartItem;", "cartItems", "specialInstructions", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "localCart", "Lcom/google/gson/JsonObject;", "latestCartResponse", "cartResponseThresholdInMs", "latestCartCallTimestamp", "useV2Structure", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;Lcom/google/gson/JsonObject;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Boolean;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;Lcom/google/gson/JsonObject;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "component4", "component5", "()Ljava/util/List;", "component6", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;", "component7", "component8", "component9", "component10", "()Ljava/lang/Long;", "component11", "component12", "component13", "component14", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "component15", "()Lcom/google/gson/JsonObject;", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;Lcom/google/gson/JsonObject;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersCartPayLoad;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersCartPayLoad;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getFlowType", "getFlowType$annotations", "()V", "Ljava/lang/Boolean;", "getForceRefresh", "getForceRefresh$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "getCartMetaData", "getCartMetaData$annotations", "getCartType", "getCartType$annotations", "Ljava/util/List;", "getItems", "getItems$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;", "getLocation", "getLocation$annotations", "getDistanceFromRx", "getDistanceFromRx$annotations", "getSource", "getSource$annotations", "getParentOrderId", "getParentOrderId$annotations", "Ljava/lang/Long;", "getRestaurantId", "getRestaurantId$annotations", "getTableId", "getTableId$annotations", "getCartItems", "getCartItems$annotations", "getSpecialInstructions", "getSpecialInstructions$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "getLocalCart", "getLocalCart$annotations", "Lcom/google/gson/JsonObject;", "getLatestCartResponse", "getLatestCartResponse$annotations", "getCartResponseThresholdInMs", "getCartResponseThresholdInMs$annotations", "getLatestCartCallTimestamp", "getLatestCartCallTimestamp$annotations", "getUseV2Structure", "getUseV2Structure$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DinersCartPayLoad extends f {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final List<DigitalMenuCartItem> cartItems;
    private final CartMetaData cartMetaData;
    private final Long cartResponseThresholdInMs;
    private final String cartType;
    private final String distanceFromRx;
    private final String flowType;
    private final Boolean forceRefresh;
    private final List<CartItem> items;
    private final Long latestCartCallTimestamp;
    private final JsonObject latestCartResponse;
    private final StealDealLocalCartV2 localCart;
    private final CartLocation location;
    private final String parentOrderId;
    private final Long restaurantId;
    private final String source;
    private final String specialInstructions;
    private final String tableId;
    private final Boolean useV2Structure;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersCartPayLoad$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersCartPayLoad;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DinersCartPayLoad$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(10)), null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(11)), null, null, null, null, null, null};
    }

    public /* synthetic */ DinersCartPayLoad(String str, Boolean bool, CartMetaData cartMetaData, String str2, List list, CartLocation cartLocation, String str3, String str4, String str5, Long l2, String str6, List list2, String str7, StealDealLocalCartV2 stealDealLocalCartV2, JsonObject jsonObject, Long l3, Long l4, Boolean bool2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : cartMetaData, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : cartLocation, (i2 & 64) != 0 ? null : str3, (i2 & 128) != 0 ? null : str4, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? null : l2, (i2 & 1024) != 0 ? null : str6, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : list2, (i2 & 4096) != 0 ? "" : str7, (i2 & 8192) != 0 ? null : stealDealLocalCartV2, (i2 & 16384) != 0 ? null : jsonObject, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : l3, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : l4, (i2 & 131072) != 0 ? null : bool2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(CartItem$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(DigitalMenuCartItem$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DinersCartPayLoad copy$default(DinersCartPayLoad dinersCartPayLoad, String str, Boolean bool, CartMetaData cartMetaData, String str2, List list, CartLocation cartLocation, String str3, String str4, String str5, Long l2, String str6, List list2, String str7, StealDealLocalCartV2 stealDealLocalCartV2, JsonObject jsonObject, Long l3, Long l4, Boolean bool2, int i2, Object obj) {
        Boolean bool3;
        Long l5;
        String str8 = (i2 & 1) != 0 ? dinersCartPayLoad.flowType : str;
        Boolean bool4 = (i2 & 2) != 0 ? dinersCartPayLoad.forceRefresh : bool;
        CartMetaData cartMetaData2 = (i2 & 4) != 0 ? dinersCartPayLoad.cartMetaData : cartMetaData;
        String str9 = (i2 & 8) != 0 ? dinersCartPayLoad.cartType : str2;
        List list3 = (i2 & 16) != 0 ? dinersCartPayLoad.items : list;
        CartLocation cartLocation2 = (i2 & 32) != 0 ? dinersCartPayLoad.location : cartLocation;
        String str10 = (i2 & 64) != 0 ? dinersCartPayLoad.distanceFromRx : str3;
        String str11 = (i2 & 128) != 0 ? dinersCartPayLoad.source : str4;
        String str12 = (i2 & 256) != 0 ? dinersCartPayLoad.parentOrderId : str5;
        Long l6 = (i2 & 512) != 0 ? dinersCartPayLoad.restaurantId : l2;
        String str13 = (i2 & 1024) != 0 ? dinersCartPayLoad.tableId : str6;
        List list4 = (i2 & Barcode.FORMAT_PDF417) != 0 ? dinersCartPayLoad.cartItems : list2;
        String str14 = (i2 & 4096) != 0 ? dinersCartPayLoad.specialInstructions : str7;
        StealDealLocalCartV2 stealDealLocalCartV3 = (i2 & 8192) != 0 ? dinersCartPayLoad.localCart : stealDealLocalCartV2;
        String str15 = str8;
        JsonObject jsonObject2 = (i2 & 16384) != 0 ? dinersCartPayLoad.latestCartResponse : jsonObject;
        Long l7 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? dinersCartPayLoad.cartResponseThresholdInMs : l3;
        Long l8 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? dinersCartPayLoad.latestCartCallTimestamp : l4;
        if ((i2 & 131072) != 0) {
            l5 = l8;
            bool3 = dinersCartPayLoad.useV2Structure;
        } else {
            bool3 = bool2;
            l5 = l8;
        }
        return dinersCartPayLoad.copy(str15, bool4, cartMetaData2, str9, list3, cartLocation2, str10, str11, str12, l6, str13, list4, str14, stealDealLocalCartV3, jsonObject2, l7, l5, bool3);
    }

    public static /* synthetic */ void getCartItems$annotations() {
    }

    public static /* synthetic */ void getCartMetaData$annotations() {
    }

    public static /* synthetic */ void getCartResponseThresholdInMs$annotations() {
    }

    public static /* synthetic */ void getCartType$annotations() {
    }

    public static /* synthetic */ void getDistanceFromRx$annotations() {
    }

    public static /* synthetic */ void getFlowType$annotations() {
    }

    public static /* synthetic */ void getForceRefresh$annotations() {
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    public static /* synthetic */ void getLatestCartCallTimestamp$annotations() {
    }

    @g(with = GsonJsonObjectSerializer.class)
    public static /* synthetic */ void getLatestCartResponse$annotations() {
    }

    public static /* synthetic */ void getLocalCart$annotations() {
    }

    public static /* synthetic */ void getLocation$annotations() {
    }

    public static /* synthetic */ void getParentOrderId$annotations() {
    }

    public static /* synthetic */ void getRestaurantId$annotations() {
    }

    public static /* synthetic */ void getSource$annotations() {
    }

    public static /* synthetic */ void getSpecialInstructions$annotations() {
    }

    public static /* synthetic */ void getTableId$annotations() {
    }

    public static /* synthetic */ void getUseV2Structure$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(DinersCartPayLoad self, b output, SerialDescriptor serialDesc) {
        f.write$Self(self, output, serialDesc);
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.flowType != null) {
            output.i(serialDesc, 0, z1.f88597a, self.flowType);
        }
        if (output.o(serialDesc) || self.forceRefresh != null) {
            output.i(serialDesc, 1, h.f88527a, self.forceRefresh);
        }
        if (output.o(serialDesc) || self.cartMetaData != null) {
            output.i(serialDesc, 2, CartMetaData$$serializer.INSTANCE, self.cartMetaData);
        }
        if (output.o(serialDesc) || self.cartType != null) {
            output.i(serialDesc, 3, z1.f88597a, self.cartType);
        }
        if (output.o(serialDesc) || self.items != null) {
            output.i(serialDesc, 4, lazyArr[4].getF87262a(), self.items);
        }
        if (output.o(serialDesc) || self.location != null) {
            output.i(serialDesc, 5, CartLocation$$serializer.INSTANCE, self.location);
        }
        if (output.o(serialDesc) || self.distanceFromRx != null) {
            output.i(serialDesc, 6, z1.f88597a, self.distanceFromRx);
        }
        if (output.o(serialDesc) || self.source != null) {
            output.i(serialDesc, 7, z1.f88597a, self.source);
        }
        if (output.o(serialDesc) || self.parentOrderId != null) {
            output.i(serialDesc, 8, z1.f88597a, self.parentOrderId);
        }
        if (output.o(serialDesc) || self.restaurantId != null) {
            output.i(serialDesc, 9, v0.f88578a, self.restaurantId);
        }
        if (output.o(serialDesc) || self.tableId != null) {
            output.i(serialDesc, 10, z1.f88597a, self.tableId);
        }
        if (output.o(serialDesc) || self.cartItems != null) {
            output.i(serialDesc, 11, lazyArr[11].getF87262a(), self.cartItems);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.specialInstructions, "")) {
            output.i(serialDesc, 12, z1.f88597a, self.specialInstructions);
        }
        if (output.o(serialDesc) || self.localCart != null) {
            output.i(serialDesc, 13, StealDealLocalCartV2$$serializer.INSTANCE, self.localCart);
        }
        if (output.o(serialDesc) || self.latestCartResponse != null) {
            output.i(serialDesc, 14, GsonJsonObjectSerializer.INSTANCE, self.latestCartResponse);
        }
        if (output.o(serialDesc) || self.cartResponseThresholdInMs != null) {
            output.i(serialDesc, 15, v0.f88578a, self.cartResponseThresholdInMs);
        }
        if (output.o(serialDesc) || self.latestCartCallTimestamp != null) {
            output.i(serialDesc, 16, v0.f88578a, self.latestCartCallTimestamp);
        }
        if (!output.o(serialDesc) && self.useV2Structure == null) {
            return;
        }
        output.i(serialDesc, 17, h.f88527a, self.useV2Structure);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getRestaurantId() {
        return this.restaurantId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTableId() {
        return this.tableId;
    }

    public final List<DigitalMenuCartItem> component12() {
        return this.cartItems;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSpecialInstructions() {
        return this.specialInstructions;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final StealDealLocalCartV2 getLocalCart() {
        return this.localCart;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final JsonObject getLatestCartResponse() {
        return this.latestCartResponse;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getCartResponseThresholdInMs() {
        return this.cartResponseThresholdInMs;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getLatestCartCallTimestamp() {
        return this.latestCartCallTimestamp;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getUseV2Structure() {
        return this.useV2Structure;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getForceRefresh() {
        return this.forceRefresh;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CartMetaData getCartMetaData() {
        return this.cartMetaData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCartType() {
        return this.cartType;
    }

    public final List<CartItem> component5() {
        return this.items;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CartLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    @NotNull
    public final DinersCartPayLoad copy(String flowType, Boolean forceRefresh, CartMetaData cartMetaData, String cartType, List<CartItem> items, CartLocation location, String distanceFromRx, String source, String parentOrderId, Long restaurantId, String tableId, List<DigitalMenuCartItem> cartItems, String specialInstructions, StealDealLocalCartV2 localCart, JsonObject latestCartResponse, Long cartResponseThresholdInMs, Long latestCartCallTimestamp, Boolean useV2Structure) {
        return new DinersCartPayLoad(flowType, forceRefresh, cartMetaData, cartType, items, location, distanceFromRx, source, parentOrderId, restaurantId, tableId, cartItems, specialInstructions, localCart, latestCartResponse, cartResponseThresholdInMs, latestCartCallTimestamp, useV2Structure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinersCartPayLoad)) {
            return false;
        }
        DinersCartPayLoad dinersCartPayLoad = (DinersCartPayLoad) other;
        return Intrinsics.e(this.flowType, dinersCartPayLoad.flowType) && Intrinsics.e(this.forceRefresh, dinersCartPayLoad.forceRefresh) && Intrinsics.e(this.cartMetaData, dinersCartPayLoad.cartMetaData) && Intrinsics.e(this.cartType, dinersCartPayLoad.cartType) && Intrinsics.e(this.items, dinersCartPayLoad.items) && Intrinsics.e(this.location, dinersCartPayLoad.location) && Intrinsics.e(this.distanceFromRx, dinersCartPayLoad.distanceFromRx) && Intrinsics.e(this.source, dinersCartPayLoad.source) && Intrinsics.e(this.parentOrderId, dinersCartPayLoad.parentOrderId) && Intrinsics.e(this.restaurantId, dinersCartPayLoad.restaurantId) && Intrinsics.e(this.tableId, dinersCartPayLoad.tableId) && Intrinsics.e(this.cartItems, dinersCartPayLoad.cartItems) && Intrinsics.e(this.specialInstructions, dinersCartPayLoad.specialInstructions) && Intrinsics.e(this.localCart, dinersCartPayLoad.localCart) && Intrinsics.e(this.latestCartResponse, dinersCartPayLoad.latestCartResponse) && Intrinsics.e(this.cartResponseThresholdInMs, dinersCartPayLoad.cartResponseThresholdInMs) && Intrinsics.e(this.latestCartCallTimestamp, dinersCartPayLoad.latestCartCallTimestamp) && Intrinsics.e(this.useV2Structure, dinersCartPayLoad.useV2Structure);
    }

    public final List<DigitalMenuCartItem> getCartItems() {
        return this.cartItems;
    }

    public final CartMetaData getCartMetaData() {
        return this.cartMetaData;
    }

    public final Long getCartResponseThresholdInMs() {
        return this.cartResponseThresholdInMs;
    }

    public final String getCartType() {
        return this.cartType;
    }

    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    public final String getFlowType() {
        return this.flowType;
    }

    public final Boolean getForceRefresh() {
        return this.forceRefresh;
    }

    public final List<CartItem> getItems() {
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

    public final CartLocation getLocation() {
        return this.location;
    }

    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    public final Long getRestaurantId() {
        return this.restaurantId;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSpecialInstructions() {
        return this.specialInstructions;
    }

    public final String getTableId() {
        return this.tableId;
    }

    public final Boolean getUseV2Structure() {
        return this.useV2Structure;
    }

    public int hashCode() {
        String str = this.flowType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.forceRefresh;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        CartMetaData cartMetaData = this.cartMetaData;
        int iHashCode3 = (iHashCode2 + (cartMetaData == null ? 0 : cartMetaData.hashCode())) * 31;
        String str2 = this.cartType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CartItem> list = this.items;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        CartLocation cartLocation = this.location;
        int iHashCode6 = (iHashCode5 + (cartLocation == null ? 0 : cartLocation.hashCode())) * 31;
        String str3 = this.distanceFromRx;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.source;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.parentOrderId;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l2 = this.restaurantId;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str6 = this.tableId;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<DigitalMenuCartItem> list2 = this.cartItems;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str7 = this.specialInstructions;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        StealDealLocalCartV2 stealDealLocalCartV2 = this.localCart;
        int iHashCode14 = (iHashCode13 + (stealDealLocalCartV2 == null ? 0 : stealDealLocalCartV2.hashCode())) * 31;
        JsonObject jsonObject = this.latestCartResponse;
        int iHashCode15 = (iHashCode14 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        Long l3 = this.cartResponseThresholdInMs;
        int iHashCode16 = (iHashCode15 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.latestCartCallTimestamp;
        int iHashCode17 = (iHashCode16 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Boolean bool2 = this.useV2Structure;
        return iHashCode17 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.flowType;
        Boolean bool = this.forceRefresh;
        CartMetaData cartMetaData = this.cartMetaData;
        String str2 = this.cartType;
        List<CartItem> list = this.items;
        CartLocation cartLocation = this.location;
        String str3 = this.distanceFromRx;
        String str4 = this.source;
        String str5 = this.parentOrderId;
        Long l2 = this.restaurantId;
        String str6 = this.tableId;
        List<DigitalMenuCartItem> list2 = this.cartItems;
        String str7 = this.specialInstructions;
        StealDealLocalCartV2 stealDealLocalCartV2 = this.localCart;
        JsonObject jsonObject = this.latestCartResponse;
        Long l3 = this.cartResponseThresholdInMs;
        Long l4 = this.latestCartCallTimestamp;
        Boolean bool2 = this.useV2Structure;
        StringBuilder sb = new StringBuilder("DinersCartPayLoad(flowType=");
        sb.append(str);
        sb.append(", forceRefresh=");
        sb.append(bool);
        sb.append(", cartMetaData=");
        sb.append(cartMetaData);
        sb.append(", cartType=");
        sb.append(str2);
        sb.append(", items=");
        sb.append(list);
        sb.append(", location=");
        sb.append(cartLocation);
        sb.append(", distanceFromRx=");
        androidx.compose.ui.unit.a.z(sb, str3, ", source=", str4, ", parentOrderId=");
        sb.append(str5);
        sb.append(", restaurantId=");
        sb.append(l2);
        sb.append(", tableId=");
        androidx.activity.a.A(sb, str6, ", cartItems=", list2, ", specialInstructions=");
        sb.append(str7);
        sb.append(", localCart=");
        sb.append(stealDealLocalCartV2);
        sb.append(", latestCartResponse=");
        sb.append(jsonObject);
        sb.append(", cartResponseThresholdInMs=");
        sb.append(l3);
        sb.append(", latestCartCallTimestamp=");
        sb.append(l4);
        sb.append(", useV2Structure=");
        sb.append(bool2);
        sb.append(")");
        return sb.toString();
    }

    public DinersCartPayLoad(int i2, String str, Boolean bool, CartMetaData cartMetaData, String str2, List list, CartLocation cartLocation, String str3, String str4, String str5, Long l2, String str6, List list2, String str7, StealDealLocalCartV2 stealDealLocalCartV2, JsonObject jsonObject, Long l3, Long l4, Boolean bool2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.flowType = null;
        } else {
            this.flowType = str;
        }
        if ((i2 & 2) == 0) {
            this.forceRefresh = null;
        } else {
            this.forceRefresh = bool;
        }
        if ((i2 & 4) == 0) {
            this.cartMetaData = null;
        } else {
            this.cartMetaData = cartMetaData;
        }
        if ((i2 & 8) == 0) {
            this.cartType = null;
        } else {
            this.cartType = str2;
        }
        if ((i2 & 16) == 0) {
            this.items = null;
        } else {
            this.items = list;
        }
        if ((i2 & 32) == 0) {
            this.location = null;
        } else {
            this.location = cartLocation;
        }
        if ((i2 & 64) == 0) {
            this.distanceFromRx = null;
        } else {
            this.distanceFromRx = str3;
        }
        if ((i2 & 128) == 0) {
            this.source = null;
        } else {
            this.source = str4;
        }
        if ((i2 & 256) == 0) {
            this.parentOrderId = null;
        } else {
            this.parentOrderId = str5;
        }
        if ((i2 & 512) == 0) {
            this.restaurantId = null;
        } else {
            this.restaurantId = l2;
        }
        if ((i2 & 1024) == 0) {
            this.tableId = null;
        } else {
            this.tableId = str6;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.cartItems = null;
        } else {
            this.cartItems = list2;
        }
        this.specialInstructions = (i2 & 4096) == 0 ? "" : str7;
        if ((i2 & 8192) == 0) {
            this.localCart = null;
        } else {
            this.localCart = stealDealLocalCartV2;
        }
        if ((i2 & 16384) == 0) {
            this.latestCartResponse = null;
        } else {
            this.latestCartResponse = jsonObject;
        }
        if ((32768 & i2) == 0) {
            this.cartResponseThresholdInMs = null;
        } else {
            this.cartResponseThresholdInMs = l3;
        }
        if ((65536 & i2) == 0) {
            this.latestCartCallTimestamp = null;
        } else {
            this.latestCartCallTimestamp = l4;
        }
        if ((i2 & 131072) == 0) {
            this.useV2Structure = null;
        } else {
            this.useV2Structure = bool2;
        }
    }

    public DinersCartPayLoad(String str, Boolean bool, CartMetaData cartMetaData, String str2, List<CartItem> list, CartLocation cartLocation, String str3, String str4, String str5, Long l2, String str6, List<DigitalMenuCartItem> list2, String str7, StealDealLocalCartV2 stealDealLocalCartV2, JsonObject jsonObject, Long l3, Long l4, Boolean bool2) {
        this.flowType = str;
        this.forceRefresh = bool;
        this.cartMetaData = cartMetaData;
        this.cartType = str2;
        this.items = list;
        this.location = cartLocation;
        this.distanceFromRx = str3;
        this.source = str4;
        this.parentOrderId = str5;
        this.restaurantId = l2;
        this.tableId = str6;
        this.cartItems = list2;
        this.specialInstructions = str7;
        this.localCart = stealDealLocalCartV2;
        this.latestCartResponse = jsonObject;
        this.cartResponseThresholdInMs = l3;
        this.latestCartCallTimestamp = l4;
        this.useV2Structure = bool2;
    }

    public DinersCartPayLoad() {
        this((String) null, (Boolean) null, (CartMetaData) null, (String) null, (List) null, (CartLocation) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (List) null, (String) null, (StealDealLocalCartV2) null, (JsonObject) null, (Long) null, (Long) null, (Boolean) null, 262143, (DefaultConstructorMarker) null);
    }
}
