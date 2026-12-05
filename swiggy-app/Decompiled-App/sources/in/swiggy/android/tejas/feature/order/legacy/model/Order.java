package in.swiggy.android.tejas.feature.order.legacy.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.payment.AmazonPaymentMeta;
import in.swiggy.android.tejas.oldapi.models.order.t;
import in.swiggy.android.tejas.oldapi.models.tracknew.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002Ö\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR$\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\"\u00102\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010*\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R$\u00106\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010C\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0004\u001a\u0004\bD\u0010\u0006\"\u0004\bE\u0010\bR$\u0010F\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0004\u001a\u0004\bG\u0010\u0006\"\u0004\bH\u0010\bR$\u0010I\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0004\u001a\u0004\bJ\u0010\u0006\"\u0004\bK\u0010\bR*\u0010M\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010\u0014\u001a\u0004\bN\u0010\u0016\"\u0004\bO\u0010\u0018R(\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010\u0014\u001a\u0004\bR\u0010\u0016\"\u0004\bS\u0010\u0018R$\u0010T\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010\u0004\u001a\u0004\bU\u0010\u0006\"\u0004\bV\u0010\bR$\u0010W\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010\u0004\u001a\u0004\bX\u0010\u0006\"\u0004\bY\u0010\bR$\u0010Z\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010\u0004\u001a\u0004\b[\u0010\u0006\"\u0004\b\\\u0010\bR$\u0010]\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010\u0004\u001a\u0004\b^\u0010\u0006\"\u0004\b_\u0010\bR$\u0010a\u001a\u0004\u0018\u00010`8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010g\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010\u0004\u001a\u0004\bh\u0010\u0006\"\u0004\bi\u0010\bR$\u0010j\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010\u0004\u001a\u0004\bk\u0010\u0006\"\u0004\bl\u0010\bR\"\u0010m\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010\u000e\u001a\u0004\bn\u0010\u000f\"\u0004\bo\u0010\u0011R\"\u0010p\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010\u000e\u001a\u0004\bp\u0010\u000f\"\u0004\bq\u0010\u0011R\"\u0010r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010\u000e\u001a\u0004\br\u0010\u000f\"\u0004\bs\u0010\u0011R\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\"\u0010{\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b{\u0010\u000e\u001a\u0004\b{\u0010\u000f\"\u0004\b|\u0010\u0011R)\u0010~\u001a\b\u0012\u0004\u0012\u00020}0\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0013\n\u0004\b~\u0010\u0014\u001a\u0004\b\u007f\u0010\u0016\"\u0005\b\u0080\u0001\u0010\u0018R(\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010\u0004\u001a\u0005\b\u0082\u0001\u0010\u0006\"\u0005\b\u0083\u0001\u0010\bR(\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010\u0004\u001a\u0005\b\u0085\u0001\u0010\u0006\"\u0005\b\u0086\u0001\u0010\bR(\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010\u0004\u001a\u0005\b\u0088\u0001\u0010\u0006\"\u0005\b\u0089\u0001\u0010\bR&\u0010\u008a\u0001\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010\u000e\u001a\u0005\b\u008b\u0001\u0010\u000f\"\u0005\b\u008c\u0001\u0010\u0011R,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R,\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R&\u0010¢\u0001\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010\u000e\u001a\u0005\b¢\u0001\u0010\u000f\"\u0005\b£\u0001\u0010\u0011R(\u0010¤\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b¤\u0001\u0010\u0004\u001a\u0005\b¥\u0001\u0010\u0006\"\u0005\b¦\u0001\u0010\bR(\u0010§\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b§\u0001\u0010\u0004\u001a\u0005\b¨\u0001\u0010\u0006\"\u0005\b©\u0001\u0010\bR(\u0010ª\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\bª\u0001\u0010\u0004\u001a\u0005\b«\u0001\u0010\u0006\"\u0005\b¬\u0001\u0010\bR(\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u0010\u0004\u001a\u0005\b®\u0001\u0010\u0006\"\u0005\b¯\u0001\u0010\bR,\u0010±\u0001\u001a\u0005\u0018\u00010°\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R\"\u0010¸\u0001\u001a\u0005\u0018\u00010·\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R\"\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u001f\u0010Á\u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bÁ\u0001\u0010\u0004\u001a\u0005\bÂ\u0001\u0010\u0006R&\u0010Ä\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ã\u0001\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bÄ\u0001\u0010\u0014\u001a\u0005\bÅ\u0001\u0010\u0016R&\u0010Ç\u0001\u001a\u000b\u0012\u0005\u0012\u00030Æ\u0001\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bÇ\u0001\u0010\u0014\u001a\u0005\bÈ\u0001\u0010\u0016R&\u0010É\u0001\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÉ\u0001\u0010*\u001a\u0005\bÊ\u0001\u0010,\"\u0005\bË\u0001\u0010.R&\u0010Ì\u0001\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÌ\u0001\u0010*\u001a\u0005\bÍ\u0001\u0010,\"\u0005\bÎ\u0001\u0010.R*\u0010Ð\u0001\u001a\u00030Ï\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001¨\u0006×\u0001"}, d2 = {"Lin/swiggy/android/tejas/feature/order/legacy/model/Order;", "", "", "orderId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "parentOrderId", "getParentOrderId", "setParentOrderId", "", "isBulkOrder", "Z", "()Z", "setBulkOrder", "(Z)V", "", "childOrders", "Ljava/util/List;", "getChildOrders", "()Ljava/util/List;", "setChildOrders", "(Ljava/util/List;)V", "storeName", "getStoreName", "setStoreName", "storeId", "f", "setStoreId", "storeAddress", "getStoreAddress", "setStoreAddress", "storeCoverImageId", "getStoreCoverImageId", "setStoreCoverImageId", "storeArea", "e", "setStoreArea", "", "orderTime", "J", "getOrderTime", "()J", "setOrderTime", "(J)V", "deliveredTime", "getDeliveredTime", "setDeliveredTime", "cancellationTime", "getCancellationTime", "setCancellationTime", "Lin/swiggy/android/tejas/feature/address/model/Address;", "deliveryAddress", "Lin/swiggy/android/tejas/feature/address/model/Address;", "getDeliveryAddress", "()Lin/swiggy/android/tejas/feature/address/model/Address;", "setDeliveryAddress", "(Lin/swiggy/android/tejas/feature/address/model/Address;)V", "", "totalAmount", "D", "g", "()D", "setTotalAmount", "(D)V", "paymentMethod", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setPaymentMethod", "mOrderPaymentMethod", "getMOrderPaymentMethod", "setMOrderPaymentMethod", "paymentStatus", "getPaymentStatus", "setPaymentStatus", "Lin/swiggy/android/tejas/feature/order/legacy/model/c;", "mealItems", "getMealItems", "setMealItems", "Lin/swiggy/android/tejas/feature/order/legacy/model/e;", "orderItems", "c", "setOrderItems", "couponApplied", "a", "setCouponApplied", "orderType", "getOrderType", "setOrderType", "storeCoverageArea", "getStoreCoverageArea", "setStoreCoverageArea", "orderDeliveryStatus", "getOrderDeliveryStatus", "setOrderDeliveryStatus", "Lin/swiggy/android/tejas/feature/order/legacy/model/a;", "deliveryBoy", "Lin/swiggy/android/tejas/feature/order/legacy/model/a;", "getDeliveryBoy", "()Lin/swiggy/android/tejas/feature/order/legacy/model/a;", "setDeliveryBoy", "(Lin/swiggy/android/tejas/feature/order/legacy/model/a;)V", "orderStatus", "getOrderStatus", "setOrderStatus", "postStatus", "getPostStatus", "setPostStatus", "onTime", "getOnTime", "setOnTime", "isDormantUser", "setDormantUser", "isRefundInitiated", "setRefundInitiated", "", "orderPlacementStatus", "I", "getOrderPlacementStatus", "()I", "setOrderPlacementStatus", "(I)V", "isSwiggyAssured", "setSwiggyAssured", "Lin/swiggy/android/tejas/oldapi/models/order/t;", "renderingDetailItems", "getRenderingDetailItems", "setRenderingDetailItems", "successTitle", "getSuccessTitle", "setSuccessTitle", "successMessage", "getSuccessMessage", "setSuccessMessage", "successMessageInfo", "getSuccessMessageInfo", "setSuccessMessageInfo", "isFirstOrder", "h", "setFirstOrder", "Lin/swiggy/android/tejas/feature/payment/f;", "phonePePreRequisites", "Lin/swiggy/android/tejas/feature/payment/f;", "getPhonePePreRequisites", "()Lin/swiggy/android/tejas/feature/payment/f;", "setPhonePePreRequisites", "(Lin/swiggy/android/tejas/feature/payment/f;)V", "Lin/swiggy/android/tejas/feature/order/legacy/model/b;", "orderConfiguration", "Lin/swiggy/android/tejas/feature/order/legacy/model/b;", "getOrderConfiguration", "()Lin/swiggy/android/tejas/feature/order/legacy/model/b;", "setOrderConfiguration", "(Lin/swiggy/android/tejas/feature/order/legacy/model/b;)V", "Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;", "amazonPaymentMeta", "Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;", "getAmazonPaymentMeta", "()Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;", "setAmazonPaymentMeta", "(Lin/swiggy/android/tejas/feature/payment/AmazonPaymentMeta;)V", "isCancellable", "setCancellable", "paasId", "getPaasId", "setPaasId", "upiIntentUrl", "getUpiIntentUrl", "setUpiIntentUrl", "upiConfirmationTime", "getUpiConfirmationTime", "setUpiConfirmationTime", "upiIntentConfirmationTimer", "getUpiIntentConfirmationTimer", "setUpiIntentConfirmationTimer", "Lin/swiggy/android/tejas/oldapi/models/order/a;", "cafeData", "Lin/swiggy/android/tejas/oldapi/models/order/a;", "getCafeData", "()Lin/swiggy/android/tejas/oldapi/models/order/a;", "setCafeData", "(Lin/swiggy/android/tejas/oldapi/models/order/a;)V", "Lin/swiggy/android/tejas/feature/order/g;", "juspayMeta", "Lin/swiggy/android/tejas/feature/order/g;", "getJuspayMeta", "()Lin/swiggy/android/tejas/feature/order/g;", "Lin/swiggy/android/tejas/feature/payment/b;", "juspayWalletMeta", "Lin/swiggy/android/tejas/feature/payment/b;", "getJuspayWalletMeta", "()Lin/swiggy/android/tejas/feature/payment/b;", "orderDeliveryCharge", "getOrderDeliveryCharge", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/a;", "dashOrders", "getDashOrders", "Lin/swiggy/android/tejas/feature/payment/c;", "paymentTransactions", "getPaymentTransactions", "mDeliveredTimeMS", "getMDeliveredTimeMS", "setMDeliveredTimeMS", "mOrderTimeMS", "getMOrderTimeMS", "setMOrderTimeMS", "Lin/swiggy/android/tejas/feature/order/legacy/model/Order$State;", "mOrderState", "Lin/swiggy/android/tejas/feature/order/legacy/model/Order$State;", "getMOrderState", "()Lin/swiggy/android/tejas/feature/order/legacy/model/Order$State;", "setMOrderState", "(Lin/swiggy/android/tejas/feature/order/legacy/model/Order$State;)V", "State", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Order {

    @SerializedName(alternate = {"paymentMethodMeta"}, value = "payment_method_meta")
    private AmazonPaymentMeta amazonPaymentMeta;

    @SerializedName(alternate = {"cafeData"}, value = "cafe_data")
    private in.swiggy.android.tejas.oldapi.models.order.a cafeData;

    @SerializedName("mCancellationTime")
    private long cancellationTime;

    @SerializedName(alternate = {"childOrders"}, value = "child_orders")
    private List<Order> childOrders;

    @SerializedName(alternate = {"couponApplied"}, value = "coupon_applied")
    private String couponApplied;

    @SerializedName("orders")
    private final List<in.swiggy.android.tejas.feature.order.model.network.serialized.a> dashOrders;

    @SerializedName(alternate = {"deliveredTimeInSeconds"}, value = "delivered_time_in_seconds")
    private long deliveredTime;

    @SerializedName(alternate = {"deliveryAddress"}, value = "delivery_address")
    private Address deliveryAddress;

    @SerializedName(alternate = {"deliveryBoy"}, value = "delivery_boy")
    private a deliveryBoy;

    @SerializedName(alternate = {"isBulkOrder"}, value = "is_bulk_order")
    private boolean isBulkOrder;

    @SerializedName(alternate = {"isCancellable"}, value = "is_cancellable")
    private boolean isCancellable;

    @SerializedName(alternate = {"isDormantUser"}, value = "is_dormant_user")
    private boolean isDormantUser;

    @SerializedName(alternate = {"firstOrder"}, value = "first_order")
    private boolean isFirstOrder;

    @SerializedName(alternate = {"isRefundInitiated"}, value = "is_refund_initiated")
    private boolean isRefundInitiated;

    @SerializedName(alternate = {"isAssured"}, value = "is_assured")
    private boolean isSwiggyAssured;

    @SerializedName(alternate = {"juspayMeta"}, value = "juspay_meta")
    private final in.swiggy.android.tejas.feature.order.g juspayMeta;

    @SerializedName(alternate = {"juspayWalletRedirectMeta"}, value = "juspay_wallet_redirect_meta")
    private final in.swiggy.android.tejas.feature.payment.b juspayWalletMeta;
    private long mDeliveredTimeMS;

    @SerializedName(alternate = {"orderPaymentMethod"}, value = "order_payment_method")
    private String mOrderPaymentMethod;

    @NotNull
    private State mOrderState;
    private long mOrderTimeMS;

    @SerializedName(alternate = {"orderMeals"}, value = "order_meals")
    private List<c> mealItems;

    @SerializedName(alternate = {"onTime"}, value = "on_time")
    private boolean onTime;

    @SerializedName("configurations")
    private b orderConfiguration;

    @SerializedName(alternate = {"orderDeliveryCharge"}, value = "order_delivery_charge")
    private final String orderDeliveryCharge;

    @SerializedName(alternate = {"orderDeliveryStatus"}, value = "order_delivery_status")
    private String orderDeliveryStatus;

    @SerializedName(alternate = {"orderId"}, value = "order_id")
    private String orderId;

    @SerializedName(alternate = {"orderItems"}, value = "order_items")
    @NotNull
    private List<e> orderItems;

    @SerializedName(alternate = {"orderPlacementStatus"}, value = "order_placement_status")
    private int orderPlacementStatus;

    @SerializedName(alternate = {"orderStatus"}, value = o.ORDER_STATE_MESSAGE_KEY)
    private String orderStatus;

    @SerializedName(alternate = {"orderedTimeInSeconds"}, value = "ordered_time_in_seconds")
    private long orderTime;

    @SerializedName(alternate = {"orderType"}, value = DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    private String orderType;

    @SerializedName(alternate = {"paasId"}, value = "paas_id")
    private String paasId;

    @SerializedName(alternate = {"parentOrderId"}, value = "parent_order_id")
    private String parentOrderId;

    @SerializedName(alternate = {"paymentMethod"}, value = "payment_method")
    private String paymentMethod;

    @SerializedName("payment")
    private String paymentStatus;

    @SerializedName(alternate = {"paymentTransactions"}, value = "payment_transactions")
    private final List<in.swiggy.android.tejas.feature.payment.c> paymentTransactions;

    @SerializedName(alternate = {"phonepeDebitRequisites"}, value = "phonepe_debit_requisites")
    private in.swiggy.android.tejas.feature.payment.f phonePePreRequisites;

    @SerializedName(alternate = {"postStatus"}, value = "post_status")
    private String postStatus;

    @SerializedName(alternate = {"renderingDetails"}, value = "rendering_details")
    @NotNull
    private List<t> renderingDetailItems;

    @SerializedName(alternate = {"restaurantAddress"}, value = "restaurant_address")
    private String storeAddress;

    @SerializedName(alternate = {"restaurantArea"}, value = "restaurant_area")
    private String storeArea;

    @SerializedName(alternate = {"restaurantCoverImageId"}, value = "restaurant_cover_image_id")
    private String storeCoverImageId;

    @SerializedName(alternate = {"restaurantCoverageArea"}, value = "restaurant_coverage_area")
    private String storeCoverageArea;

    @SerializedName(alternate = {DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID}, value = CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    private String storeId;

    @SerializedName(alternate = {EntityTileTextContainer.RX_NAME}, value = "restaurant_name")
    private String storeName;

    @SerializedName(alternate = {"successMessage"}, value = "success_message")
    private String successMessage;

    @SerializedName(alternate = {"successMessageInfo"}, value = "success_message_info")
    private String successMessageInfo;

    @SerializedName(alternate = {"successTitle"}, value = "success_title")
    private String successTitle;

    @SerializedName(alternate = {"orderTotal"}, value = "order_total")
    private double totalAmount;

    @SerializedName(alternate = {"confirmationTimeMinutes"}, value = "confirmation_time_minutes")
    private String upiConfirmationTime;

    @SerializedName(alternate = {"upiIntentConfirmTimeInMs"}, value = "upi_intent_confirm_time_in_ms")
    private String upiIntentConfirmationTimer;

    @SerializedName(alternate = {"upiIntentUrl"}, value = "upi_intent_url")
    private String upiIntentUrl;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/order/legacy/model/Order$State;", "", "<init>", "(Ljava/lang/String;I)V", "PLACED_AT_RESTAURANT", "ARRIVED_AT_RESTAURANT", "DISPATCHED", "DELIVERED", "CANCELED_BY_SWIGGY", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum State {
        PLACED_AT_RESTAURANT,
        ARRIVED_AT_RESTAURANT,
        DISPATCHED,
        DELIVERED,
        CANCELED_BY_SWIGGY;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }
    }

    public Order() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.orderId = null;
        this.parentOrderId = null;
        this.isBulkOrder = false;
        this.childOrders = null;
        this.storeName = null;
        this.storeId = null;
        this.storeAddress = null;
        this.storeCoverImageId = null;
        this.storeArea = null;
        this.orderTime = 0L;
        this.deliveredTime = 0L;
        this.cancellationTime = 0L;
        this.deliveryAddress = null;
        this.totalAmount = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.paymentMethod = null;
        this.mOrderPaymentMethod = null;
        this.paymentStatus = null;
        this.mealItems = arrayList;
        this.orderItems = arrayList2;
        this.couponApplied = null;
        this.orderType = null;
        this.storeCoverageArea = null;
        this.orderDeliveryStatus = null;
        this.deliveryBoy = null;
        this.orderStatus = null;
        this.postStatus = null;
        this.onTime = false;
        this.isDormantUser = false;
        this.isRefundInitiated = false;
        this.orderPlacementStatus = 0;
        this.isSwiggyAssured = false;
        this.renderingDetailItems = arrayList3;
        this.successTitle = null;
        this.successMessage = null;
        this.successMessageInfo = null;
        this.isFirstOrder = false;
        this.phonePePreRequisites = null;
        this.orderConfiguration = null;
        this.amazonPaymentMeta = null;
        this.isCancellable = false;
        this.paasId = null;
        this.upiIntentUrl = null;
        this.upiConfirmationTime = null;
        this.upiIntentConfirmationTimer = null;
        this.cafeData = null;
        this.juspayMeta = null;
        this.juspayWalletMeta = null;
        this.orderDeliveryCharge = null;
        this.dashOrders = null;
        this.paymentTransactions = null;
        this.mOrderState = State.PLACED_AT_RESTAURANT;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCouponApplied() {
        return this.couponApplied;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getOrderItems() {
        return this.orderItems;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStoreArea() {
        return this.storeArea;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Order)) {
            return false;
        }
        Order order = (Order) obj;
        return Intrinsics.e(this.orderId, order.orderId) && Intrinsics.e(this.parentOrderId, order.parentOrderId) && this.isBulkOrder == order.isBulkOrder && Intrinsics.e(this.childOrders, order.childOrders) && Intrinsics.e(this.storeName, order.storeName) && Intrinsics.e(this.storeId, order.storeId) && Intrinsics.e(this.storeAddress, order.storeAddress) && Intrinsics.e(this.storeCoverImageId, order.storeCoverImageId) && Intrinsics.e(this.storeArea, order.storeArea) && this.orderTime == order.orderTime && this.deliveredTime == order.deliveredTime && this.cancellationTime == order.cancellationTime && Intrinsics.e(this.deliveryAddress, order.deliveryAddress) && Double.compare(this.totalAmount, order.totalAmount) == 0 && Intrinsics.e(this.paymentMethod, order.paymentMethod) && Intrinsics.e(this.mOrderPaymentMethod, order.mOrderPaymentMethod) && Intrinsics.e(this.paymentStatus, order.paymentStatus) && Intrinsics.e(this.mealItems, order.mealItems) && Intrinsics.e(this.orderItems, order.orderItems) && Intrinsics.e(this.couponApplied, order.couponApplied) && Intrinsics.e(this.orderType, order.orderType) && Intrinsics.e(this.storeCoverageArea, order.storeCoverageArea) && Intrinsics.e(this.orderDeliveryStatus, order.orderDeliveryStatus) && Intrinsics.e(this.deliveryBoy, order.deliveryBoy) && Intrinsics.e(this.orderStatus, order.orderStatus) && Intrinsics.e(this.postStatus, order.postStatus) && this.onTime == order.onTime && this.isDormantUser == order.isDormantUser && this.isRefundInitiated == order.isRefundInitiated && this.orderPlacementStatus == order.orderPlacementStatus && this.isSwiggyAssured == order.isSwiggyAssured && Intrinsics.e(this.renderingDetailItems, order.renderingDetailItems) && Intrinsics.e(this.successTitle, order.successTitle) && Intrinsics.e(this.successMessage, order.successMessage) && Intrinsics.e(this.successMessageInfo, order.successMessageInfo) && this.isFirstOrder == order.isFirstOrder && Intrinsics.e(this.phonePePreRequisites, order.phonePePreRequisites) && Intrinsics.e(this.orderConfiguration, order.orderConfiguration) && Intrinsics.e(this.amazonPaymentMeta, order.amazonPaymentMeta) && this.isCancellable == order.isCancellable && Intrinsics.e(this.paasId, order.paasId) && Intrinsics.e(this.upiIntentUrl, order.upiIntentUrl) && Intrinsics.e(this.upiConfirmationTime, order.upiConfirmationTime) && Intrinsics.e(this.upiIntentConfirmationTimer, order.upiIntentConfirmationTimer) && Intrinsics.e(this.cafeData, order.cafeData) && Intrinsics.e(this.juspayMeta, order.juspayMeta) && Intrinsics.e(this.juspayWalletMeta, order.juspayWalletMeta) && Intrinsics.e(this.orderDeliveryCharge, order.orderDeliveryCharge) && Intrinsics.e(this.dashOrders, order.dashOrders) && Intrinsics.e(this.paymentTransactions, order.paymentTransactions);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final double getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsFirstOrder() {
        return this.isFirstOrder;
    }

    public final int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parentOrderId;
        int iC = w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isBulkOrder);
        List<Order> list = this.childOrders;
        int iHashCode2 = (iC + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.storeName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.storeId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.storeAddress;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.storeCoverImageId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.storeArea;
        int iC2 = l.c(l.c(l.c((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.orderTime), 31, this.deliveredTime), 31, this.cancellationTime);
        Address address = this.deliveryAddress;
        int iB = a1.b(this.totalAmount, (iC2 + (address == null ? 0 : address.hashCode())) * 31, 31);
        String str8 = this.paymentMethod;
        int iHashCode7 = (iB + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mOrderPaymentMethod;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.paymentStatus;
        int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<c> list2 = this.mealItems;
        int iD = l.d((iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31, 31, this.orderItems);
        String str11 = this.couponApplied;
        int iHashCode10 = (iD + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.orderType;
        int iHashCode11 = (iHashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.storeCoverageArea;
        int iHashCode12 = (iHashCode11 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.orderDeliveryStatus;
        int iHashCode13 = (iHashCode12 + (str14 == null ? 0 : str14.hashCode())) * 31;
        a aVar = this.deliveryBoy;
        int iHashCode14 = (iHashCode13 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str15 = this.orderStatus;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.postStatus;
        int iD2 = l.d(w.c(l.b(this.orderPlacementStatus, w.c(w.c(w.c((iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31, 31, this.onTime), 31, this.isDormantUser), 31, this.isRefundInitiated), 31), 31, this.isSwiggyAssured), 31, this.renderingDetailItems);
        String str17 = this.successTitle;
        int iHashCode16 = (iD2 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.successMessage;
        int iHashCode17 = (iHashCode16 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.successMessageInfo;
        int iC3 = w.c((iHashCode17 + (str19 == null ? 0 : str19.hashCode())) * 31, 31, this.isFirstOrder);
        in.swiggy.android.tejas.feature.payment.f fVar = this.phonePePreRequisites;
        int iHashCode18 = (iC3 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        b bVar = this.orderConfiguration;
        int iHashCode19 = (iHashCode18 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        AmazonPaymentMeta amazonPaymentMeta = this.amazonPaymentMeta;
        int iC4 = w.c((iHashCode19 + (amazonPaymentMeta == null ? 0 : amazonPaymentMeta.hashCode())) * 31, 31, this.isCancellable);
        String str20 = this.paasId;
        int iHashCode20 = (iC4 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.upiIntentUrl;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.upiConfirmationTime;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.upiIntentConfirmationTimer;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        in.swiggy.android.tejas.oldapi.models.order.a aVar2 = this.cafeData;
        int iHashCode24 = (iHashCode23 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        in.swiggy.android.tejas.feature.order.g gVar = this.juspayMeta;
        int iHashCode25 = (iHashCode24 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.payment.b bVar2 = this.juspayWalletMeta;
        int iHashCode26 = (iHashCode25 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        String str24 = this.orderDeliveryCharge;
        int iHashCode27 = (iHashCode26 + (str24 == null ? 0 : str24.hashCode())) * 31;
        List<in.swiggy.android.tejas.feature.order.model.network.serialized.a> list3 = this.dashOrders;
        int iHashCode28 = (iHashCode27 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<in.swiggy.android.tejas.feature.payment.c> list4 = this.paymentTransactions;
        return iHashCode28 + (list4 != null ? list4.hashCode() : 0);
    }

    public final void i() {
        State state = State.PLACED_AT_RESTAURANT;
        this.mOrderState = state;
        if ("assigned".equals(this.orderDeliveryStatus) || "confirmed".equals(this.orderDeliveryStatus) || "assigned".equals(this.orderDeliveryStatus)) {
            this.mOrderState = state;
        } else if ("arrived".equals(this.orderDeliveryStatus)) {
            this.mOrderState = State.ARRIVED_AT_RESTAURANT;
        } else if ("pickedup".equals(this.orderDeliveryStatus)) {
            this.mOrderState = State.DISPATCHED;
        } else if (in.swiggy.android.tejas.oldapi.models.order.Order.ORDER_STATUS_DELIVERED.equals(this.orderDeliveryStatus)) {
            this.mOrderState = State.DELIVERED;
        }
        this.mOrderTimeMS = this.orderTime * 1000;
        this.mDeliveredTimeMS = this.deliveredTime * 1000;
    }

    public final String j() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public final String toString() {
        String str = this.orderId;
        String str2 = this.parentOrderId;
        boolean z = this.isBulkOrder;
        List<Order> list = this.childOrders;
        String str3 = this.storeName;
        String str4 = this.storeId;
        String str5 = this.storeAddress;
        String str6 = this.storeCoverImageId;
        String str7 = this.storeArea;
        long j2 = this.orderTime;
        long j3 = this.deliveredTime;
        long j4 = this.cancellationTime;
        Address address = this.deliveryAddress;
        double d2 = this.totalAmount;
        String str8 = this.paymentMethod;
        String str9 = this.mOrderPaymentMethod;
        String str10 = this.paymentStatus;
        List<c> list2 = this.mealItems;
        List<e> list3 = this.orderItems;
        String str11 = this.couponApplied;
        String str12 = this.orderType;
        String str13 = this.storeCoverageArea;
        String str14 = this.orderDeliveryStatus;
        a aVar = this.deliveryBoy;
        String str15 = this.orderStatus;
        String str16 = this.postStatus;
        boolean z2 = this.onTime;
        boolean z3 = this.isDormantUser;
        boolean z4 = this.isRefundInitiated;
        int i2 = this.orderPlacementStatus;
        boolean z5 = this.isSwiggyAssured;
        List<t> list4 = this.renderingDetailItems;
        String str17 = this.successTitle;
        String str18 = this.successMessage;
        String str19 = this.successMessageInfo;
        boolean z6 = this.isFirstOrder;
        in.swiggy.android.tejas.feature.payment.f fVar = this.phonePePreRequisites;
        b bVar = this.orderConfiguration;
        AmazonPaymentMeta amazonPaymentMeta = this.amazonPaymentMeta;
        boolean z7 = this.isCancellable;
        String str20 = this.paasId;
        String str21 = this.upiIntentUrl;
        String str22 = this.upiConfirmationTime;
        String str23 = this.upiIntentConfirmationTimer;
        in.swiggy.android.tejas.oldapi.models.order.a aVar2 = this.cafeData;
        in.swiggy.android.tejas.feature.order.g gVar = this.juspayMeta;
        in.swiggy.android.tejas.feature.payment.b bVar2 = this.juspayWalletMeta;
        String str24 = this.orderDeliveryCharge;
        List<in.swiggy.android.tejas.feature.order.model.network.serialized.a> list5 = this.dashOrders;
        List<in.swiggy.android.tejas.feature.payment.c> list6 = this.paymentTransactions;
        StringBuilder sbW = w.w("Order(orderId=", str, ", parentOrderId=", str2, ", isBulkOrder=");
        com.airbnb.lottie.compose.a.z(sbW, z, ", childOrders=", list, ", storeName=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", storeId=", str4, ", storeAddress=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", storeCoverImageId=", str6, ", storeArea=");
        k.r(j2, str7, ", orderTime=", sbW);
        l.C(j3, ", deliveredTime=", ", cancellationTime=", sbW);
        sbW.append(j4);
        sbW.append(", deliveryAddress=");
        sbW.append(address);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbW, ", totalAmount=", d2, ", paymentMethod=");
        androidx.compose.ui.unit.a.z(sbW, str8, ", mOrderPaymentMethod=", str9, ", paymentStatus=");
        androidx.activity.a.A(sbW, str10, ", mealItems=", list2, ", orderItems=");
        androidx.activity.a.B(sbW, list3, ", couponApplied=", str11, ", orderType=");
        androidx.compose.ui.unit.a.z(sbW, str12, ", storeCoverageArea=", str13, ", orderDeliveryStatus=");
        sbW.append(str14);
        sbW.append(", deliveryBoy=");
        sbW.append(aVar);
        sbW.append(", orderStatus=");
        androidx.compose.ui.unit.a.z(sbW, str15, ", postStatus=", str16, ", onTime=");
        com.airbnb.lottie.compose.a.A(sbW, z2, ", isDormantUser=", z3, ", isRefundInitiated=");
        com.swiggy.gandalf.widgets.v2.h.C(sbW, z4, ", orderPlacementStatus=", i2, ", isSwiggyAssured=");
        com.airbnb.lottie.compose.a.z(sbW, z5, ", renderingDetailItems=", list4, ", successTitle=");
        androidx.compose.ui.unit.a.z(sbW, str17, ", successMessage=", str18, ", successMessageInfo=");
        androidx.compose.ui.unit.a.A(sbW, str19, ", isFirstOrder=", z6, ", phonePePreRequisites=");
        sbW.append(fVar);
        sbW.append(", orderConfiguration=");
        sbW.append(bVar);
        sbW.append(", amazonPaymentMeta=");
        sbW.append(amazonPaymentMeta);
        sbW.append(", isCancellable=");
        sbW.append(z7);
        sbW.append(", paasId=");
        androidx.compose.ui.unit.a.z(sbW, str20, ", upiIntentUrl=", str21, ", upiConfirmationTime=");
        androidx.compose.ui.unit.a.z(sbW, str22, ", upiIntentConfirmationTimer=", str23, ", cafeData=");
        sbW.append(aVar2);
        sbW.append(", juspayMeta=");
        sbW.append(gVar);
        sbW.append(", juspayWalletMeta=");
        sbW.append(bVar2);
        sbW.append(", orderDeliveryCharge=");
        sbW.append(str24);
        sbW.append(", dashOrders=");
        sbW.append(list5);
        sbW.append(", paymentTransactions=");
        sbW.append(list6);
        sbW.append(")");
        return sbW.toString();
    }
}
