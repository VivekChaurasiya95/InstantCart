package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.feature.common.a;
import in.swiggy.android.tejas.feature.landing.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b6\b\u0087\b\u0018\u0000 \u0081\u00012\u00020\u0001:\u0004\u0082\u0001\u0081\u0001Bñ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eBá\u0001\b\u0010\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001d\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010'J\u0012\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b.\u0010'J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010'J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010'J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010'J\u0012\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b4\u0010'J\u0012\u00105\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b5\u00103J\u0012\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u0010'J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u0010'J\u0012\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b:\u0010'J\u0012\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b;\u0010'J\u0012\u0010<\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b<\u0010'J\u0012\u0010=\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b=\u0010>Jþ\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bA\u0010'J\u0010\u0010B\u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\bB\u0010CJ\u001a\u0010F\u001a\u00020E2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bF\u0010GJ'\u0010P\u001a\u00020M2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020KH\u0001¢\u0006\u0004\bN\u0010OR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010Q\u0012\u0004\bS\u0010T\u001a\u0004\bR\u0010%R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010U\u0012\u0004\bW\u0010T\u001a\u0004\bV\u0010'R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010U\u0012\u0004\bY\u0010T\u001a\u0004\bX\u0010'R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010U\u0012\u0004\b[\u0010T\u001a\u0004\bZ\u0010'R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\\\u0012\u0004\b^\u0010T\u001a\u0004\b]\u0010+R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010_\u0012\u0004\ba\u0010T\u001a\u0004\b`\u0010-R\"\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010U\u0012\u0004\bc\u0010T\u001a\u0004\bb\u0010'R\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010U\u0012\u0004\be\u0010T\u001a\u0004\bd\u0010'R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010U\u0012\u0004\bg\u0010T\u001a\u0004\bf\u0010'R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010U\u0012\u0004\bi\u0010T\u001a\u0004\bh\u0010'R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010j\u0012\u0004\bl\u0010T\u001a\u0004\bk\u00103R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010U\u0012\u0004\bn\u0010T\u001a\u0004\bm\u0010'R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010j\u0012\u0004\bp\u0010T\u001a\u0004\bo\u00103R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010q\u0012\u0004\bs\u0010T\u001a\u0004\br\u00107R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010U\u0012\u0004\bu\u0010T\u001a\u0004\bt\u0010'R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010U\u0012\u0004\bw\u0010T\u001a\u0004\bv\u0010'R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010U\u0012\u0004\by\u0010T\u001a\u0004\bx\u0010'R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010U\u0012\u0004\b{\u0010T\u001a\u0004\bz\u0010'R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010U\u0012\u0004\b}\u0010T\u001a\u0004\b|\u0010'R#\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\u0013\n\u0004\b\u001c\u0010~\u0012\u0005\b\u0080\u0001\u0010T\u001a\u0004\b\u007f\u0010>¨\u0006\u0083\u0001"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "", "", "requestTimestamp", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "type", "dealCategory", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "ticketCtx", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PosContext;", "posCtx", "couponCode", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "referrer", "referrerId", "", "totalBillAmount", "billAmount", "restaurantTip", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;", "rewardsWidget", "subscriptionPlanId", "distanceFromRx", "specialInstructions", "clientId", "parentOrderId", "Lin/swiggy/android/tejas/feature/common/a;", d.COMMON_HEADERS_KEY, "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PosContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/common/a;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PosContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/common/a;Lkotlinx/serialization/internal/u1;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "component6", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PosContext;", "component7", "component8", "component9", "component10", "component11", "()Ljava/lang/Float;", "component12", "component13", "component14", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;", "component15", "component16", "component17", "component18", "component19", "component20", "()Lin/swiggy/android/tejas/feature/common/a;", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PosContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/common/a;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "J", "getRequestTimestamp", "getRequestTimestamp$annotations", "()V", "Ljava/lang/String;", "getRestaurantId", "getRestaurantId$annotations", "getType", "getType$annotations", "getDealCategory", "getDealCategory$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/TicketContext;", "getTicketCtx", "getTicketCtx$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PosContext;", "getPosCtx", "getPosCtx$annotations", "getCouponCode", "getCouponCode$annotations", "getTableId", "getTableId$annotations", "getReferrer", "getReferrer$annotations", "getReferrerId", "getReferrerId$annotations", "Ljava/lang/Float;", "getTotalBillAmount", "getTotalBillAmount$annotations", "getBillAmount", "getBillAmount$annotations", "getRestaurantTip", "getRestaurantTip$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/RewardsWidget;", "getRewardsWidget", "getRewardsWidget$annotations", "getSubscriptionPlanId", "getSubscriptionPlanId$annotations", "getDistanceFromRx", "getDistanceFromRx$annotations", "getSpecialInstructions", "getSpecialInstructions$annotations", "getClientId", "getClientId$annotations", "getParentOrderId", "getParentOrderId$annotations", "Lin/swiggy/android/tejas/feature/common/a;", "getCommonHeaders", "getCommonHeaders$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CartMetaData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String billAmount;
    private final String clientId;
    private final a commonHeaders;
    private final String couponCode;
    private final String dealCategory;
    private final String distanceFromRx;
    private final String parentOrderId;
    private final PosContext posCtx;
    private final String referrer;
    private final String referrerId;
    private final long requestTimestamp;
    private final String restaurantId;
    private final Float restaurantTip;
    private final RewardsWidget rewardsWidget;
    private final String specialInstructions;
    private final String subscriptionPlanId;
    private final String tableId;
    private final TicketContext ticketCtx;
    private final Float totalBillAmount;
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CartMetaData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CartMetaData(int i2, long j2, String str, String str2, String str3, TicketContext ticketContext, PosContext posContext, String str4, String str5, String str6, String str7, Float f2, String str8, Float f3, RewardsWidget rewardsWidget, String str9, String str10, String str11, String str12, String str13, a aVar, u1 u1Var) {
        if (65 != (i2 & 65)) {
            a2.b(i2, 65, CartMetaData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.requestTimestamp = j2;
        if ((i2 & 2) == 0) {
            this.restaurantId = null;
        } else {
            this.restaurantId = str;
        }
        if ((i2 & 4) == 0) {
            this.type = null;
        } else {
            this.type = str2;
        }
        if ((i2 & 8) == 0) {
            this.dealCategory = null;
        } else {
            this.dealCategory = str3;
        }
        if ((i2 & 16) == 0) {
            this.ticketCtx = null;
        } else {
            this.ticketCtx = ticketContext;
        }
        if ((i2 & 32) == 0) {
            this.posCtx = null;
        } else {
            this.posCtx = posContext;
        }
        this.couponCode = str4;
        if ((i2 & 128) == 0) {
            this.tableId = null;
        } else {
            this.tableId = str5;
        }
        if ((i2 & 256) == 0) {
            this.referrer = null;
        } else {
            this.referrer = str6;
        }
        if ((i2 & 512) == 0) {
            this.referrerId = null;
        } else {
            this.referrerId = str7;
        }
        if ((i2 & 1024) == 0) {
            this.totalBillAmount = null;
        } else {
            this.totalBillAmount = f2;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.billAmount = null;
        } else {
            this.billAmount = str8;
        }
        if ((i2 & 4096) == 0) {
            this.restaurantTip = null;
        } else {
            this.restaurantTip = f3;
        }
        if ((i2 & 8192) == 0) {
            this.rewardsWidget = null;
        } else {
            this.rewardsWidget = rewardsWidget;
        }
        if ((i2 & 16384) == 0) {
            this.subscriptionPlanId = null;
        } else {
            this.subscriptionPlanId = str9;
        }
        if ((32768 & i2) == 0) {
            this.distanceFromRx = null;
        } else {
            this.distanceFromRx = str10;
        }
        if ((65536 & i2) == 0) {
            this.specialInstructions = null;
        } else {
            this.specialInstructions = str11;
        }
        this.clientId = (131072 & i2) == 0 ? "android" : str12;
        if ((262144 & i2) == 0) {
            this.parentOrderId = null;
        } else {
            this.parentOrderId = str13;
        }
        if ((i2 & 524288) == 0) {
            this.commonHeaders = null;
        } else {
            this.commonHeaders = aVar;
        }
    }

    public static /* synthetic */ CartMetaData copy$default(CartMetaData cartMetaData, long j2, String str, String str2, String str3, TicketContext ticketContext, PosContext posContext, String str4, String str5, String str6, String str7, Float f2, String str8, Float f3, RewardsWidget rewardsWidget, String str9, String str10, String str11, String str12, String str13, a aVar, int i2, Object obj) {
        a aVar2;
        String str14;
        long j3 = (i2 & 1) != 0 ? cartMetaData.requestTimestamp : j2;
        String str15 = (i2 & 2) != 0 ? cartMetaData.restaurantId : str;
        String str16 = (i2 & 4) != 0 ? cartMetaData.type : str2;
        String str17 = (i2 & 8) != 0 ? cartMetaData.dealCategory : str3;
        TicketContext ticketContext2 = (i2 & 16) != 0 ? cartMetaData.ticketCtx : ticketContext;
        PosContext posContext2 = (i2 & 32) != 0 ? cartMetaData.posCtx : posContext;
        String str18 = (i2 & 64) != 0 ? cartMetaData.couponCode : str4;
        String str19 = (i2 & 128) != 0 ? cartMetaData.tableId : str5;
        String str20 = (i2 & 256) != 0 ? cartMetaData.referrer : str6;
        String str21 = (i2 & 512) != 0 ? cartMetaData.referrerId : str7;
        Float f4 = (i2 & 1024) != 0 ? cartMetaData.totalBillAmount : f2;
        String str22 = (i2 & Barcode.FORMAT_PDF417) != 0 ? cartMetaData.billAmount : str8;
        Float f5 = (i2 & 4096) != 0 ? cartMetaData.restaurantTip : f3;
        long j4 = j3;
        RewardsWidget rewardsWidget2 = (i2 & 8192) != 0 ? cartMetaData.rewardsWidget : rewardsWidget;
        String str23 = (i2 & 16384) != 0 ? cartMetaData.subscriptionPlanId : str9;
        String str24 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? cartMetaData.distanceFromRx : str10;
        String str25 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? cartMetaData.specialInstructions : str11;
        String str26 = (i2 & 131072) != 0 ? cartMetaData.clientId : str12;
        String str27 = (i2 & 262144) != 0 ? cartMetaData.parentOrderId : str13;
        if ((i2 & 524288) != 0) {
            str14 = str27;
            aVar2 = cartMetaData.commonHeaders;
        } else {
            aVar2 = aVar;
            str14 = str27;
        }
        return cartMetaData.copy(j4, str15, str16, str17, ticketContext2, posContext2, str18, str19, str20, str21, f4, str22, f5, rewardsWidget2, str23, str24, str25, str26, str14, aVar2);
    }

    public static /* synthetic */ void getBillAmount$annotations() {
    }

    public static /* synthetic */ void getClientId$annotations() {
    }

    public static /* synthetic */ void getCommonHeaders$annotations() {
    }

    public static /* synthetic */ void getCouponCode$annotations() {
    }

    public static /* synthetic */ void getDealCategory$annotations() {
    }

    public static /* synthetic */ void getDistanceFromRx$annotations() {
    }

    public static /* synthetic */ void getParentOrderId$annotations() {
    }

    public static /* synthetic */ void getPosCtx$annotations() {
    }

    public static /* synthetic */ void getReferrer$annotations() {
    }

    public static /* synthetic */ void getReferrerId$annotations() {
    }

    public static /* synthetic */ void getRequestTimestamp$annotations() {
    }

    public static /* synthetic */ void getRestaurantId$annotations() {
    }

    public static /* synthetic */ void getRestaurantTip$annotations() {
    }

    public static /* synthetic */ void getRewardsWidget$annotations() {
    }

    public static /* synthetic */ void getSpecialInstructions$annotations() {
    }

    public static /* synthetic */ void getSubscriptionPlanId$annotations() {
    }

    public static /* synthetic */ void getTableId$annotations() {
    }

    public static /* synthetic */ void getTicketCtx$annotations() {
    }

    public static /* synthetic */ void getTotalBillAmount$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(CartMetaData self, b output, SerialDescriptor serialDesc) {
        output.F(serialDesc, 0, self.requestTimestamp);
        if (output.o(serialDesc) || self.restaurantId != null) {
            output.i(serialDesc, 1, z1.f88597a, self.restaurantId);
        }
        if (output.o(serialDesc) || self.type != null) {
            output.i(serialDesc, 2, z1.f88597a, self.type);
        }
        if (output.o(serialDesc) || self.dealCategory != null) {
            output.i(serialDesc, 3, z1.f88597a, self.dealCategory);
        }
        if (output.o(serialDesc) || self.ticketCtx != null) {
            output.i(serialDesc, 4, TicketContext$$serializer.INSTANCE, self.ticketCtx);
        }
        if (output.o(serialDesc) || self.posCtx != null) {
            output.i(serialDesc, 5, PosContext$$serializer.INSTANCE, self.posCtx);
        }
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 6, z1Var, self.couponCode);
        if (output.o(serialDesc) || self.tableId != null) {
            output.i(serialDesc, 7, z1Var, self.tableId);
        }
        if (output.o(serialDesc) || self.referrer != null) {
            output.i(serialDesc, 8, z1Var, self.referrer);
        }
        if (output.o(serialDesc) || self.referrerId != null) {
            output.i(serialDesc, 9, z1Var, self.referrerId);
        }
        if (output.o(serialDesc) || self.totalBillAmount != null) {
            output.i(serialDesc, 10, e0.f88518a, self.totalBillAmount);
        }
        if (output.o(serialDesc) || self.billAmount != null) {
            output.i(serialDesc, 11, z1Var, self.billAmount);
        }
        if (output.o(serialDesc) || self.restaurantTip != null) {
            output.i(serialDesc, 12, e0.f88518a, self.restaurantTip);
        }
        if (output.o(serialDesc) || self.rewardsWidget != null) {
            output.i(serialDesc, 13, RewardsWidget$$serializer.INSTANCE, self.rewardsWidget);
        }
        if (output.o(serialDesc) || self.subscriptionPlanId != null) {
            output.i(serialDesc, 14, z1Var, self.subscriptionPlanId);
        }
        if (output.o(serialDesc) || self.distanceFromRx != null) {
            output.i(serialDesc, 15, z1Var, self.distanceFromRx);
        }
        if (output.o(serialDesc) || self.specialInstructions != null) {
            output.i(serialDesc, 16, z1Var, self.specialInstructions);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.clientId, "android")) {
            output.i(serialDesc, 17, z1Var, self.clientId);
        }
        if (output.o(serialDesc) || self.parentOrderId != null) {
            output.i(serialDesc, 18, z1Var, self.parentOrderId);
        }
        if (!output.o(serialDesc) && self.commonHeaders == null) {
            return;
        }
        output.i(serialDesc, 19, a.C0107a.INSTANCE, self.commonHeaders);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Float getTotalBillAmount() {
        return this.totalBillAmount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBillAmount() {
        return this.billAmount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Float getRestaurantTip() {
        return this.restaurantTip;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final RewardsWidget getRewardsWidget() {
        return this.rewardsWidget;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSpecialInstructions() {
        return this.specialInstructions;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final a getCommonHeaders() {
        return this.commonHeaders;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDealCategory() {
        return this.dealCategory;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TicketContext getTicketCtx() {
        return this.ticketCtx;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PosContext getPosCtx() {
        return this.posCtx;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTableId() {
        return this.tableId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    @NotNull
    public final CartMetaData copy(long requestTimestamp, String restaurantId, String type, String dealCategory, TicketContext ticketCtx, PosContext posCtx, String couponCode, String tableId, String referrer, String referrerId, Float totalBillAmount, String billAmount, Float restaurantTip, RewardsWidget rewardsWidget, String subscriptionPlanId, String distanceFromRx, String specialInstructions, String clientId, String parentOrderId, a commonHeaders) {
        return new CartMetaData(requestTimestamp, restaurantId, type, dealCategory, ticketCtx, posCtx, couponCode, tableId, referrer, referrerId, totalBillAmount, billAmount, restaurantTip, rewardsWidget, subscriptionPlanId, distanceFromRx, specialInstructions, clientId, parentOrderId, commonHeaders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartMetaData)) {
            return false;
        }
        CartMetaData cartMetaData = (CartMetaData) other;
        return this.requestTimestamp == cartMetaData.requestTimestamp && Intrinsics.e(this.restaurantId, cartMetaData.restaurantId) && Intrinsics.e(this.type, cartMetaData.type) && Intrinsics.e(this.dealCategory, cartMetaData.dealCategory) && Intrinsics.e(this.ticketCtx, cartMetaData.ticketCtx) && Intrinsics.e(this.posCtx, cartMetaData.posCtx) && Intrinsics.e(this.couponCode, cartMetaData.couponCode) && Intrinsics.e(this.tableId, cartMetaData.tableId) && Intrinsics.e(this.referrer, cartMetaData.referrer) && Intrinsics.e(this.referrerId, cartMetaData.referrerId) && Intrinsics.e(this.totalBillAmount, cartMetaData.totalBillAmount) && Intrinsics.e(this.billAmount, cartMetaData.billAmount) && Intrinsics.e(this.restaurantTip, cartMetaData.restaurantTip) && Intrinsics.e(this.rewardsWidget, cartMetaData.rewardsWidget) && Intrinsics.e(this.subscriptionPlanId, cartMetaData.subscriptionPlanId) && Intrinsics.e(this.distanceFromRx, cartMetaData.distanceFromRx) && Intrinsics.e(this.specialInstructions, cartMetaData.specialInstructions) && Intrinsics.e(this.clientId, cartMetaData.clientId) && Intrinsics.e(this.parentOrderId, cartMetaData.parentOrderId) && Intrinsics.e(this.commonHeaders, cartMetaData.commonHeaders);
    }

    public final String getBillAmount() {
        return this.billAmount;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final a getCommonHeaders() {
        return this.commonHeaders;
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    public final String getDealCategory() {
        return this.dealCategory;
    }

    public final String getDistanceFromRx() {
        return this.distanceFromRx;
    }

    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    public final PosContext getPosCtx() {
        return this.posCtx;
    }

    public final String getReferrer() {
        return this.referrer;
    }

    public final String getReferrerId() {
        return this.referrerId;
    }

    public final long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    public final String getRestaurantId() {
        return this.restaurantId;
    }

    public final Float getRestaurantTip() {
        return this.restaurantTip;
    }

    public final RewardsWidget getRewardsWidget() {
        return this.rewardsWidget;
    }

    public final String getSpecialInstructions() {
        return this.specialInstructions;
    }

    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    public final String getTableId() {
        return this.tableId;
    }

    public final TicketContext getTicketCtx() {
        return this.ticketCtx;
    }

    public final Float getTotalBillAmount() {
        return this.totalBillAmount;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.requestTimestamp) * 31;
        String str = this.restaurantId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dealCategory;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TicketContext ticketContext = this.ticketCtx;
        int iHashCode5 = (iHashCode4 + (ticketContext == null ? 0 : ticketContext.hashCode())) * 31;
        PosContext posContext = this.posCtx;
        int iHashCode6 = (iHashCode5 + (posContext == null ? 0 : posContext.hashCode())) * 31;
        String str4 = this.couponCode;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tableId;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.referrer;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.referrerId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f2 = this.totalBillAmount;
        int iHashCode11 = (iHashCode10 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str8 = this.billAmount;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f3 = this.restaurantTip;
        int iHashCode13 = (iHashCode12 + (f3 == null ? 0 : f3.hashCode())) * 31;
        RewardsWidget rewardsWidget = this.rewardsWidget;
        int iHashCode14 = (iHashCode13 + (rewardsWidget == null ? 0 : rewardsWidget.hashCode())) * 31;
        String str9 = this.subscriptionPlanId;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.distanceFromRx;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.specialInstructions;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.clientId;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.parentOrderId;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        a aVar = this.commonHeaders;
        return iHashCode19 + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        long j2 = this.requestTimestamp;
        String str = this.restaurantId;
        String str2 = this.type;
        String str3 = this.dealCategory;
        TicketContext ticketContext = this.ticketCtx;
        PosContext posContext = this.posCtx;
        String str4 = this.couponCode;
        String str5 = this.tableId;
        String str6 = this.referrer;
        String str7 = this.referrerId;
        Float f2 = this.totalBillAmount;
        String str8 = this.billAmount;
        Float f3 = this.restaurantTip;
        RewardsWidget rewardsWidget = this.rewardsWidget;
        String str9 = this.subscriptionPlanId;
        String str10 = this.distanceFromRx;
        String str11 = this.specialInstructions;
        String str12 = this.clientId;
        String str13 = this.parentOrderId;
        a aVar = this.commonHeaders;
        StringBuilder sb = new StringBuilder("CartMetaData(requestTimestamp=");
        sb.append(j2);
        sb.append(", restaurantId=");
        sb.append(str);
        androidx.compose.ui.unit.a.z(sb, ", type=", str2, ", dealCategory=", str3);
        sb.append(", ticketCtx=");
        sb.append(ticketContext);
        sb.append(", posCtx=");
        sb.append(posContext);
        androidx.compose.ui.unit.a.z(sb, ", couponCode=", str4, ", tableId=", str5);
        androidx.compose.ui.unit.a.z(sb, ", referrer=", str6, ", referrerId=", str7);
        sb.append(", totalBillAmount=");
        sb.append(f2);
        sb.append(", billAmount=");
        sb.append(str8);
        sb.append(", restaurantTip=");
        sb.append(f3);
        sb.append(", rewardsWidget=");
        sb.append(rewardsWidget);
        androidx.compose.ui.unit.a.z(sb, ", subscriptionPlanId=", str9, ", distanceFromRx=", str10);
        androidx.compose.ui.unit.a.z(sb, ", specialInstructions=", str11, ", clientId=", str12);
        sb.append(", parentOrderId=");
        sb.append(str13);
        sb.append(", commonHeaders=");
        sb.append(aVar);
        sb.append(")");
        return sb.toString();
    }

    public CartMetaData(long j2, String str, String str2, String str3, TicketContext ticketContext, PosContext posContext, String str4, String str5, String str6, String str7, Float f2, String str8, Float f3, RewardsWidget rewardsWidget, String str9, String str10, String str11, String str12, String str13, a aVar) {
        this.requestTimestamp = j2;
        this.restaurantId = str;
        this.type = str2;
        this.dealCategory = str3;
        this.ticketCtx = ticketContext;
        this.posCtx = posContext;
        this.couponCode = str4;
        this.tableId = str5;
        this.referrer = str6;
        this.referrerId = str7;
        this.totalBillAmount = f2;
        this.billAmount = str8;
        this.restaurantTip = f3;
        this.rewardsWidget = rewardsWidget;
        this.subscriptionPlanId = str9;
        this.distanceFromRx = str10;
        this.specialInstructions = str11;
        this.clientId = str12;
        this.parentOrderId = str13;
        this.commonHeaders = aVar;
    }

    public /* synthetic */ CartMetaData(long j2, String str, String str2, String str3, TicketContext ticketContext, PosContext posContext, String str4, String str5, String str6, String str7, Float f2, String str8, Float f3, RewardsWidget rewardsWidget, String str9, String str10, String str11, String str12, String str13, a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : ticketContext, (i2 & 32) != 0 ? null : posContext, str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : f2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str8, (i2 & 4096) != 0 ? null : f3, (i2 & 8192) != 0 ? null : rewardsWidget, (i2 & 16384) != 0 ? null : str9, (32768 & i2) != 0 ? null : str10, (65536 & i2) != 0 ? null : str11, (131072 & i2) != 0 ? "android" : str12, (262144 & i2) != 0 ? null : str13, (i2 & 524288) != 0 ? null : aVar);
    }
}
