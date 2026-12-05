package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.oldapi.models.cart.i;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bH\b\u0086\b\u0018\u00002\u00020\u0001B³\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f\u0012\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0006\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010$J\u0012\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b'\u0010(J\u001e\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010$J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010$J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010$J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010$J\u0018\u00103\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b3\u00101J \u00104\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b4\u0010*J\u0010\u00105\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b9\u00101J\u0012\u0010:\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b<\u0010,J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010$J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010$J\u0010\u0010?\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b?\u00106J\u0012\u0010@\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\b@\u0010AJ¼\u0002\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fHÆ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bD\u0010$J\u0010\u0010E\u001a\u00020\nHÖ\u0001¢\u0006\u0004\bE\u0010FJ\u001a\u0010H\u001a\u00020\u00062\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bH\u0010IR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010J\u001a\u0004\bK\u0010$R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010J\u001a\u0004\bL\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010J\u001a\u0004\bM\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010N\u001a\u0004\bO\u0010(R%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010P\u001a\u0004\bQ\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010R\u001a\u0004\bS\u0010,R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\bT\u0010$R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010J\u001a\u0004\bU\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010J\u001a\u0004\bV\u0010$R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010W\u001a\u0004\bX\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010J\u001a\u0004\bY\u0010$R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010W\u001a\u0004\bZ\u00101R'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010P\u001a\u0004\b[\u0010*R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\\\u001a\u0004\b\u0015\u00106R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010]\u001a\u0004\b^\u00108R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010W\u001a\u0004\b_\u00101R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010`\u001a\u0004\ba\u0010;R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010R\u001a\u0004\b\u001b\u0010,R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010J\u001a\u0004\bb\u0010$R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\bc\u0010$R\u0017\u0010\u001e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\\\u001a\u0004\bd\u00106R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010e\u001a\u0004\bf\u0010A¨\u0006g"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroScopeMetadata;", "", "", AuthorizationResponseParser.SCOPE, "reviewedCartId", "cartSource", "", "shouldRefreshPage", "", "additionalContext", "", "subscriptionPlanId", "cartId", "cartType", "originalCartId", "", "selectedRxIds", "couponCode", "Lin/swiggy/android/tejas/oldapi/models/cart/i;", "cartUpdateCouponRequest", "cartSavedPreferences", "isIncognitoCart", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "tipDetails", "selectedDeliveryInstructions", "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "cartJourneyCtx", "isCouponValid", "discountMessage", "discountMessageType", "addressNudgeCheck", "Lin/swiggy/android/tejas/oldapi/models/cart/a;", "adsCartVoucherCrossSellWidget", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ZLin/swiggy/android/tejas/oldapi/models/cart/detip/b;Ljava/util/List;Lin/swiggy/android/tejas/oldapi/models/cart/c;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLin/swiggy/android/tejas/oldapi/models/cart/a;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Boolean;", "component5", "()Ljava/util/Map;", "component6", "()Ljava/lang/Integer;", "component7", "component8", "component9", "component10", "()Ljava/util/List;", "component11", "component12", "component13", "component14", "()Z", "component15", "()Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "component16", "component17", "()Lin/swiggy/android/tejas/oldapi/models/cart/c;", "component18", "component19", "component20", "component21", "component22", "()Lin/swiggy/android/tejas/oldapi/models/cart/a;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ZLin/swiggy/android/tejas/oldapi/models/cart/detip/b;Ljava/util/List;Lin/swiggy/android/tejas/oldapi/models/cart/c;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLin/swiggy/android/tejas/oldapi/models/cart/a;)Lin/swiggy/android/repositories/cart/services/MroScopeMetadata;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getScope", "getReviewedCartId", "getCartSource", "Ljava/lang/Boolean;", "getShouldRefreshPage", "Ljava/util/Map;", "getAdditionalContext", "Ljava/lang/Integer;", "getSubscriptionPlanId", "getCartId", "getCartType", "getOriginalCartId", "Ljava/util/List;", "getSelectedRxIds", "getCouponCode", "getCartUpdateCouponRequest", "getCartSavedPreferences", "Z", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "getTipDetails", "getSelectedDeliveryInstructions", "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "getCartJourneyCtx", "getDiscountMessage", "getDiscountMessageType", "getAddressNudgeCheck", "Lin/swiggy/android/tejas/oldapi/models/cart/a;", "getAdsCartVoucherCrossSellWidget", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroScopeMetadata {
    private final Map<String, String> additionalContext;
    private final boolean addressNudgeCheck;
    private final in.swiggy.android.tejas.oldapi.models.cart.a adsCartVoucherCrossSellWidget;
    private final String cartId;
    private final in.swiggy.android.tejas.oldapi.models.cart.c cartJourneyCtx;
    private final Map<String, String> cartSavedPreferences;
    private final String cartSource;

    @NotNull
    private final String cartType;
    private final List<i> cartUpdateCouponRequest;
    private final String couponCode;
    private final String discountMessage;
    private final String discountMessageType;
    private final Integer isCouponValid;
    private final boolean isIncognitoCart;
    private final String originalCartId;
    private final String reviewedCartId;

    @NotNull
    private final String scope;
    private final List<String> selectedDeliveryInstructions;
    private final List<String> selectedRxIds;
    private final Boolean shouldRefreshPage;
    private final Integer subscriptionPlanId;
    private final in.swiggy.android.tejas.oldapi.models.cart.detip.b tipDetails;

    public /* synthetic */ MroScopeMetadata(String str, String str2, String str3, Boolean bool, Map map, Integer num, String str4, String str5, String str6, List list, String str7, List list2, Map map2, boolean z, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, List list3, in.swiggy.android.tejas.oldapi.models.cart.c cVar, Integer num2, String str8, String str9, boolean z2, in.swiggy.android.tejas.oldapi.models.cart.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : bool, (i2 & 16) != 0 ? null : map, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? "REGULAR" : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : list, (i2 & 1024) != 0 ? null : str7, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : list2, (i2 & 4096) != 0 ? null : map2, (i2 & 8192) != 0 ? false : z, (i2 & 16384) != 0 ? null : bVar, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : list3, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : cVar, (i2 & 131072) != 0 ? null : num2, (i2 & 262144) != 0 ? null : str8, (i2 & 524288) != 0 ? null : str9, (i2 & 1048576) == 0 ? z2 : false, (i2 & 2097152) != 0 ? null : aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MroScopeMetadata copy$default(MroScopeMetadata mroScopeMetadata, String str, String str2, String str3, Boolean bool, Map map, Integer num, String str4, String str5, String str6, List list, String str7, List list2, Map map2, boolean z, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, List list3, in.swiggy.android.tejas.oldapi.models.cart.c cVar, Integer num2, String str8, String str9, boolean z2, in.swiggy.android.tejas.oldapi.models.cart.a aVar, int i2, Object obj) {
        in.swiggy.android.tejas.oldapi.models.cart.a aVar2;
        boolean z3;
        String str10 = (i2 & 1) != 0 ? mroScopeMetadata.scope : str;
        String str11 = (i2 & 2) != 0 ? mroScopeMetadata.reviewedCartId : str2;
        String str12 = (i2 & 4) != 0 ? mroScopeMetadata.cartSource : str3;
        Boolean bool2 = (i2 & 8) != 0 ? mroScopeMetadata.shouldRefreshPage : bool;
        Map map3 = (i2 & 16) != 0 ? mroScopeMetadata.additionalContext : map;
        Integer num3 = (i2 & 32) != 0 ? mroScopeMetadata.subscriptionPlanId : num;
        String str13 = (i2 & 64) != 0 ? mroScopeMetadata.cartId : str4;
        String str14 = (i2 & 128) != 0 ? mroScopeMetadata.cartType : str5;
        String str15 = (i2 & 256) != 0 ? mroScopeMetadata.originalCartId : str6;
        List list4 = (i2 & 512) != 0 ? mroScopeMetadata.selectedRxIds : list;
        String str16 = (i2 & 1024) != 0 ? mroScopeMetadata.couponCode : str7;
        List list5 = (i2 & Barcode.FORMAT_PDF417) != 0 ? mroScopeMetadata.cartUpdateCouponRequest : list2;
        Map map4 = (i2 & 4096) != 0 ? mroScopeMetadata.cartSavedPreferences : map2;
        boolean z4 = (i2 & 8192) != 0 ? mroScopeMetadata.isIncognitoCart : z;
        String str17 = str10;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar2 = (i2 & 16384) != 0 ? mroScopeMetadata.tipDetails : bVar;
        List list6 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? mroScopeMetadata.selectedDeliveryInstructions : list3;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? mroScopeMetadata.cartJourneyCtx : cVar;
        Integer num4 = (i2 & 131072) != 0 ? mroScopeMetadata.isCouponValid : num2;
        String str18 = (i2 & 262144) != 0 ? mroScopeMetadata.discountMessage : str8;
        String str19 = (i2 & 524288) != 0 ? mroScopeMetadata.discountMessageType : str9;
        boolean z5 = (i2 & 1048576) != 0 ? mroScopeMetadata.addressNudgeCheck : z2;
        if ((i2 & 2097152) != 0) {
            z3 = z5;
            aVar2 = mroScopeMetadata.adsCartVoucherCrossSellWidget;
        } else {
            aVar2 = aVar;
            z3 = z5;
        }
        return mroScopeMetadata.copy(str17, str11, str12, bool2, map3, num3, str13, str14, str15, list4, str16, list5, map4, z4, bVar2, list6, cVar2, num4, str18, str19, z3, aVar2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    public final List<String> component10() {
        return this.selectedRxIds;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    public final List<i> component12() {
        return this.cartUpdateCouponRequest;
    }

    public final Map<String, String> component13() {
        return this.cartSavedPreferences;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsIncognitoCart() {
        return this.isIncognitoCart;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final in.swiggy.android.tejas.oldapi.models.cart.detip.b getTipDetails() {
        return this.tipDetails;
    }

    public final List<String> component16() {
        return this.selectedDeliveryInstructions;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final in.swiggy.android.tejas.oldapi.models.cart.c getCartJourneyCtx() {
        return this.cartJourneyCtx;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getIsCouponValid() {
        return this.isCouponValid;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getDiscountMessage() {
        return this.discountMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReviewedCartId() {
        return this.reviewedCartId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getDiscountMessageType() {
        return this.discountMessageType;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getAddressNudgeCheck() {
        return this.addressNudgeCheck;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final in.swiggy.android.tejas.oldapi.models.cart.a getAdsCartVoucherCrossSellWidget() {
        return this.adsCartVoucherCrossSellWidget;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCartSource() {
        return this.cartSource;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getShouldRefreshPage() {
        return this.shouldRefreshPage;
    }

    public final Map<String, String> component5() {
        return this.additionalContext;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCartId() {
        return this.cartId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCartType() {
        return this.cartType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOriginalCartId() {
        return this.originalCartId;
    }

    @NotNull
    public final MroScopeMetadata copy(@NotNull String scope, String reviewedCartId, String cartSource, Boolean shouldRefreshPage, Map<String, String> additionalContext, Integer subscriptionPlanId, String cartId, @NotNull String cartType, String originalCartId, List<String> selectedRxIds, String couponCode, List<? extends i> cartUpdateCouponRequest, Map<String, String> cartSavedPreferences, boolean isIncognitoCart, in.swiggy.android.tejas.oldapi.models.cart.detip.b tipDetails, List<String> selectedDeliveryInstructions, in.swiggy.android.tejas.oldapi.models.cart.c cartJourneyCtx, Integer isCouponValid, String discountMessage, String discountMessageType, boolean addressNudgeCheck, in.swiggy.android.tejas.oldapi.models.cart.a adsCartVoucherCrossSellWidget) {
        scope.getClass();
        cartType.getClass();
        return new MroScopeMetadata(scope, reviewedCartId, cartSource, shouldRefreshPage, additionalContext, subscriptionPlanId, cartId, cartType, originalCartId, selectedRxIds, couponCode, cartUpdateCouponRequest, cartSavedPreferences, isIncognitoCart, tipDetails, selectedDeliveryInstructions, cartJourneyCtx, isCouponValid, discountMessage, discountMessageType, addressNudgeCheck, adsCartVoucherCrossSellWidget);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroScopeMetadata)) {
            return false;
        }
        MroScopeMetadata mroScopeMetadata = (MroScopeMetadata) other;
        return Intrinsics.e(this.scope, mroScopeMetadata.scope) && Intrinsics.e(this.reviewedCartId, mroScopeMetadata.reviewedCartId) && Intrinsics.e(this.cartSource, mroScopeMetadata.cartSource) && Intrinsics.e(this.shouldRefreshPage, mroScopeMetadata.shouldRefreshPage) && Intrinsics.e(this.additionalContext, mroScopeMetadata.additionalContext) && Intrinsics.e(this.subscriptionPlanId, mroScopeMetadata.subscriptionPlanId) && Intrinsics.e(this.cartId, mroScopeMetadata.cartId) && Intrinsics.e(this.cartType, mroScopeMetadata.cartType) && Intrinsics.e(this.originalCartId, mroScopeMetadata.originalCartId) && Intrinsics.e(this.selectedRxIds, mroScopeMetadata.selectedRxIds) && Intrinsics.e(this.couponCode, mroScopeMetadata.couponCode) && Intrinsics.e(this.cartUpdateCouponRequest, mroScopeMetadata.cartUpdateCouponRequest) && Intrinsics.e(this.cartSavedPreferences, mroScopeMetadata.cartSavedPreferences) && this.isIncognitoCart == mroScopeMetadata.isIncognitoCart && Intrinsics.e(this.tipDetails, mroScopeMetadata.tipDetails) && Intrinsics.e(this.selectedDeliveryInstructions, mroScopeMetadata.selectedDeliveryInstructions) && Intrinsics.e(this.cartJourneyCtx, mroScopeMetadata.cartJourneyCtx) && Intrinsics.e(this.isCouponValid, mroScopeMetadata.isCouponValid) && Intrinsics.e(this.discountMessage, mroScopeMetadata.discountMessage) && Intrinsics.e(this.discountMessageType, mroScopeMetadata.discountMessageType) && this.addressNudgeCheck == mroScopeMetadata.addressNudgeCheck && Intrinsics.e(this.adsCartVoucherCrossSellWidget, mroScopeMetadata.adsCartVoucherCrossSellWidget);
    }

    public final Map<String, String> getAdditionalContext() {
        return this.additionalContext;
    }

    public final boolean getAddressNudgeCheck() {
        return this.addressNudgeCheck;
    }

    public final in.swiggy.android.tejas.oldapi.models.cart.a getAdsCartVoucherCrossSellWidget() {
        return this.adsCartVoucherCrossSellWidget;
    }

    public final String getCartId() {
        return this.cartId;
    }

    public final in.swiggy.android.tejas.oldapi.models.cart.c getCartJourneyCtx() {
        return this.cartJourneyCtx;
    }

    public final Map<String, String> getCartSavedPreferences() {
        return this.cartSavedPreferences;
    }

    public final String getCartSource() {
        return this.cartSource;
    }

    @NotNull
    public final String getCartType() {
        return this.cartType;
    }

    public final List<i> getCartUpdateCouponRequest() {
        return this.cartUpdateCouponRequest;
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    public final String getDiscountMessage() {
        return this.discountMessage;
    }

    public final String getDiscountMessageType() {
        return this.discountMessageType;
    }

    public final String getOriginalCartId() {
        return this.originalCartId;
    }

    public final String getReviewedCartId() {
        return this.reviewedCartId;
    }

    @NotNull
    public final String getScope() {
        return this.scope;
    }

    public final List<String> getSelectedDeliveryInstructions() {
        return this.selectedDeliveryInstructions;
    }

    public final List<String> getSelectedRxIds() {
        return this.selectedRxIds;
    }

    public final Boolean getShouldRefreshPage() {
        return this.shouldRefreshPage;
    }

    public final Integer getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    public final in.swiggy.android.tejas.oldapi.models.cart.detip.b getTipDetails() {
        return this.tipDetails;
    }

    public int hashCode() {
        int iHashCode = this.scope.hashCode() * 31;
        String str = this.reviewedCartId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cartSource;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.shouldRefreshPage;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.additionalContext;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.subscriptionPlanId;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.cartId;
        int iB = w.b((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.cartType);
        String str4 = this.originalCartId;
        int iHashCode7 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.selectedRxIds;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.couponCode;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<i> list2 = this.cartUpdateCouponRequest;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, String> map2 = this.cartSavedPreferences;
        int iC = w.c((iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31, 31, this.isIncognitoCart);
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.tipDetails;
        int iHashCode11 = (iC + (bVar == null ? 0 : bVar.hashCode())) * 31;
        List<String> list3 = this.selectedDeliveryInstructions;
        int iHashCode12 = (iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = this.cartJourneyCtx;
        int iHashCode13 = (iHashCode12 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Integer num2 = this.isCouponValid;
        int iHashCode14 = (iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.discountMessage;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.discountMessageType;
        int iC2 = w.c((iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.addressNudgeCheck);
        in.swiggy.android.tejas.oldapi.models.cart.a aVar = this.adsCartVoucherCrossSellWidget;
        return iC2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final Integer isCouponValid() {
        return this.isCouponValid;
    }

    public final boolean isIncognitoCart() {
        return this.isIncognitoCart;
    }

    @NotNull
    public String toString() {
        String str = this.scope;
        String str2 = this.reviewedCartId;
        String str3 = this.cartSource;
        Boolean bool = this.shouldRefreshPage;
        Map<String, String> map = this.additionalContext;
        Integer num = this.subscriptionPlanId;
        String str4 = this.cartId;
        String str5 = this.cartType;
        String str6 = this.originalCartId;
        List<String> list = this.selectedRxIds;
        String str7 = this.couponCode;
        List<i> list2 = this.cartUpdateCouponRequest;
        Map<String, String> map2 = this.cartSavedPreferences;
        boolean z = this.isIncognitoCart;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.tipDetails;
        List<String> list3 = this.selectedDeliveryInstructions;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = this.cartJourneyCtx;
        Integer num2 = this.isCouponValid;
        String str8 = this.discountMessage;
        String str9 = this.discountMessageType;
        boolean z2 = this.addressNudgeCheck;
        in.swiggy.android.tejas.oldapi.models.cart.a aVar = this.adsCartVoucherCrossSellWidget;
        StringBuilder sbW = w.w("MroScopeMetadata(scope=", str, ", reviewedCartId=", str2, ", cartSource=");
        k.B(sbW, str3, ", shouldRefreshPage=", bool, ", additionalContext=");
        sbW.append(map);
        sbW.append(", subscriptionPlanId=");
        sbW.append(num);
        sbW.append(", cartId=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", cartType=", str5, ", originalCartId=");
        androidx.activity.a.A(sbW, str6, ", selectedRxIds=", list, ", couponCode=");
        androidx.activity.a.A(sbW, str7, ", cartUpdateCouponRequest=", list2, ", cartSavedPreferences=");
        sbW.append(map2);
        sbW.append(", isIncognitoCart=");
        sbW.append(z);
        sbW.append(", tipDetails=");
        sbW.append(bVar);
        sbW.append(", selectedDeliveryInstructions=");
        sbW.append(list3);
        sbW.append(", cartJourneyCtx=");
        sbW.append(cVar);
        sbW.append(", isCouponValid=");
        sbW.append(num2);
        sbW.append(", discountMessage=");
        androidx.compose.ui.unit.a.z(sbW, str8, ", discountMessageType=", str9, ", addressNudgeCheck=");
        sbW.append(z2);
        sbW.append(", adsCartVoucherCrossSellWidget=");
        sbW.append(aVar);
        sbW.append(")");
        return sbW.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MroScopeMetadata(@NotNull String str, String str2, String str3, Boolean bool, Map<String, String> map, Integer num, String str4, @NotNull String str5, String str6, List<String> list, String str7, List<? extends i> list2, Map<String, String> map2, boolean z, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, List<String> list3, in.swiggy.android.tejas.oldapi.models.cart.c cVar, Integer num2, String str8, String str9, boolean z2, in.swiggy.android.tejas.oldapi.models.cart.a aVar) {
        str.getClass();
        str5.getClass();
        this.scope = str;
        this.reviewedCartId = str2;
        this.cartSource = str3;
        this.shouldRefreshPage = bool;
        this.additionalContext = map;
        this.subscriptionPlanId = num;
        this.cartId = str4;
        this.cartType = str5;
        this.originalCartId = str6;
        this.selectedRxIds = list;
        this.couponCode = str7;
        this.cartUpdateCouponRequest = list2;
        this.cartSavedPreferences = map2;
        this.isIncognitoCart = z;
        this.tipDetails = bVar;
        this.selectedDeliveryInstructions = list3;
        this.cartJourneyCtx = cVar;
        this.isCouponValid = num2;
        this.discountMessage = str8;
        this.discountMessageType = str9;
        this.addressNudgeCheck = z2;
        this.adsCartVoucherCrossSellWidget = aVar;
    }

    public MroScopeMetadata() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 4194303, null);
    }
}
