package in.swiggy.android.repositories.cart.services;

import androidx.appcompat.widget.a1;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b<\b\u0086\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001fJ\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b&\u0010$J \u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b-\u0010$J\u0012\u0010.\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010\u001fJ\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010\u001fJ\u0010\u00104\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b4\u0010*J\u0012\u00105\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b5\u00106Jö\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u000e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b9\u0010\u001fJ\u0010\u0010:\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b:\u0010;J\u001a\u0010=\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b=\u0010>R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010\u001fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010?\u001a\u0004\bA\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\bB\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010?\u001a\u0004\bC\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010D\u001a\u0004\bE\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010?\u001a\u0004\bF\u0010\u001fR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010D\u001a\u0004\bG\u0010$R'\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010H\u001a\u0004\bI\u0010(R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010J\u001a\u0004\b\u000f\u0010*R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010K\u001a\u0004\bL\u0010,R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010D\u001a\u0004\bM\u0010$R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010N\u001a\u0004\bO\u0010/R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010P\u001a\u0004\b\u0016\u00101R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010?\u001a\u0004\bQ\u0010\u001fR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010?\u001a\u0004\bR\u0010\u001fR\u0017\u0010\u0019\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0019\u0010J\u001a\u0004\bS\u0010*R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010T\u001a\u0004\bU\u00106¨\u0006V"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "", "", "cartAddressId", "cartId", "cartType", "originalCartId", "", "selectedRxIds", "couponCode", "Lin/swiggy/android/tejas/oldapi/models/cart/i;", "cartUpdateCouponRequest", "", "cartSavedPreferences", "", "isIncognitoCart", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "tipDetails", "selectedDeliveryInstructions", "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "cartJourneyCtx", "", "isCouponValid", "discountMessage", "discountMessageType", "addressNudgeCheck", "Lin/swiggy/android/tejas/oldapi/models/cart/a;", "adsCartVoucherCrossSellWidget", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ZLin/swiggy/android/tejas/oldapi/models/cart/detip/b;Ljava/util/List;Lin/swiggy/android/tejas/oldapi/models/cart/c;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLin/swiggy/android/tejas/oldapi/models/cart/a;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "()Ljava/util/Map;", "component9", "()Z", "component10", "()Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "component11", "component12", "()Lin/swiggy/android/tejas/oldapi/models/cart/c;", "component13", "()Ljava/lang/Integer;", "component14", "component15", "component16", "component17", "()Lin/swiggy/android/tejas/oldapi/models/cart/a;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ZLin/swiggy/android/tejas/oldapi/models/cart/detip/b;Ljava/util/List;Lin/swiggy/android/tejas/oldapi/models/cart/c;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLin/swiggy/android/tejas/oldapi/models/cart/a;)Lin/swiggy/android/repositories/cart/services/MroParentCartMetadata;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCartAddressId", "getCartId", "getCartType", "getOriginalCartId", "Ljava/util/List;", "getSelectedRxIds", "getCouponCode", "getCartUpdateCouponRequest", "Ljava/util/Map;", "getCartSavedPreferences", "Z", "Lin/swiggy/android/tejas/oldapi/models/cart/detip/b;", "getTipDetails", "getSelectedDeliveryInstructions", "Lin/swiggy/android/tejas/oldapi/models/cart/c;", "getCartJourneyCtx", "Ljava/lang/Integer;", "getDiscountMessage", "getDiscountMessageType", "getAddressNudgeCheck", "Lin/swiggy/android/tejas/oldapi/models/cart/a;", "getAdsCartVoucherCrossSellWidget", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroParentCartMetadata {
    private final boolean addressNudgeCheck;
    private final in.swiggy.android.tejas.oldapi.models.cart.a adsCartVoucherCrossSellWidget;
    private final String cartAddressId;
    private final String cartId;
    private final in.swiggy.android.tejas.oldapi.models.cart.c cartJourneyCtx;
    private final Map<String, String> cartSavedPreferences;

    @NotNull
    private final String cartType;
    private final List<i> cartUpdateCouponRequest;
    private final String couponCode;
    private final String discountMessage;
    private final String discountMessageType;
    private final Integer isCouponValid;
    private final boolean isIncognitoCart;
    private final String originalCartId;
    private final List<String> selectedDeliveryInstructions;
    private final List<String> selectedRxIds;
    private final in.swiggy.android.tejas.oldapi.models.cart.detip.b tipDetails;

    public /* synthetic */ MroParentCartMetadata(String str, String str2, String str3, String str4, List list, String str5, List list2, Map map, boolean z, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, List list3, in.swiggy.android.tejas.oldapi.models.cart.c cVar, Integer num, String str6, String str7, boolean z2, in.swiggy.android.tejas.oldapi.models.cart.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? "REGULAR" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : list2, (i2 & 128) != 0 ? null : map, (i2 & 256) != 0 ? false : z, (i2 & 512) != 0 ? null : bVar, (i2 & 1024) != 0 ? null : list3, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : cVar, (i2 & 4096) != 0 ? null : num, (i2 & 8192) != 0 ? null : str6, (i2 & 16384) != 0 ? null : str7, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? false : z2, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MroParentCartMetadata copy$default(MroParentCartMetadata mroParentCartMetadata, String str, String str2, String str3, String str4, List list, String str5, List list2, Map map, boolean z, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, List list3, in.swiggy.android.tejas.oldapi.models.cart.c cVar, Integer num, String str6, String str7, boolean z2, in.swiggy.android.tejas.oldapi.models.cart.a aVar, int i2, Object obj) {
        in.swiggy.android.tejas.oldapi.models.cart.a aVar2;
        boolean z3;
        String str8 = (i2 & 1) != 0 ? mroParentCartMetadata.cartAddressId : str;
        String str9 = (i2 & 2) != 0 ? mroParentCartMetadata.cartId : str2;
        String str10 = (i2 & 4) != 0 ? mroParentCartMetadata.cartType : str3;
        String str11 = (i2 & 8) != 0 ? mroParentCartMetadata.originalCartId : str4;
        List list4 = (i2 & 16) != 0 ? mroParentCartMetadata.selectedRxIds : list;
        String str12 = (i2 & 32) != 0 ? mroParentCartMetadata.couponCode : str5;
        List list5 = (i2 & 64) != 0 ? mroParentCartMetadata.cartUpdateCouponRequest : list2;
        Map map2 = (i2 & 128) != 0 ? mroParentCartMetadata.cartSavedPreferences : map;
        boolean z4 = (i2 & 256) != 0 ? mroParentCartMetadata.isIncognitoCart : z;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar2 = (i2 & 512) != 0 ? mroParentCartMetadata.tipDetails : bVar;
        List list6 = (i2 & 1024) != 0 ? mroParentCartMetadata.selectedDeliveryInstructions : list3;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? mroParentCartMetadata.cartJourneyCtx : cVar;
        Integer num2 = (i2 & 4096) != 0 ? mroParentCartMetadata.isCouponValid : num;
        String str13 = (i2 & 8192) != 0 ? mroParentCartMetadata.discountMessage : str6;
        String str14 = str8;
        String str15 = (i2 & 16384) != 0 ? mroParentCartMetadata.discountMessageType : str7;
        boolean z5 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? mroParentCartMetadata.addressNudgeCheck : z2;
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            z3 = z5;
            aVar2 = mroParentCartMetadata.adsCartVoucherCrossSellWidget;
        } else {
            aVar2 = aVar;
            z3 = z5;
        }
        return mroParentCartMetadata.copy(str14, str9, str10, str11, list4, str12, list5, map2, z4, bVar2, list6, cVar2, num2, str13, str15, z3, aVar2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCartAddressId() {
        return this.cartAddressId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final in.swiggy.android.tejas.oldapi.models.cart.detip.b getTipDetails() {
        return this.tipDetails;
    }

    public final List<String> component11() {
        return this.selectedDeliveryInstructions;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final in.swiggy.android.tejas.oldapi.models.cart.c getCartJourneyCtx() {
        return this.cartJourneyCtx;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getIsCouponValid() {
        return this.isCouponValid;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDiscountMessage() {
        return this.discountMessage;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDiscountMessageType() {
        return this.discountMessageType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getAddressNudgeCheck() {
        return this.addressNudgeCheck;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final in.swiggy.android.tejas.oldapi.models.cart.a getAdsCartVoucherCrossSellWidget() {
        return this.adsCartVoucherCrossSellWidget;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCartId() {
        return this.cartId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCartType() {
        return this.cartType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOriginalCartId() {
        return this.originalCartId;
    }

    public final List<String> component5() {
        return this.selectedRxIds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    public final List<i> component7() {
        return this.cartUpdateCouponRequest;
    }

    public final Map<String, String> component8() {
        return this.cartSavedPreferences;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsIncognitoCart() {
        return this.isIncognitoCart;
    }

    @NotNull
    public final MroParentCartMetadata copy(String cartAddressId, String cartId, @NotNull String cartType, String originalCartId, List<String> selectedRxIds, String couponCode, List<? extends i> cartUpdateCouponRequest, Map<String, String> cartSavedPreferences, boolean isIncognitoCart, in.swiggy.android.tejas.oldapi.models.cart.detip.b tipDetails, List<String> selectedDeliveryInstructions, in.swiggy.android.tejas.oldapi.models.cart.c cartJourneyCtx, Integer isCouponValid, String discountMessage, String discountMessageType, boolean addressNudgeCheck, in.swiggy.android.tejas.oldapi.models.cart.a adsCartVoucherCrossSellWidget) {
        cartType.getClass();
        return new MroParentCartMetadata(cartAddressId, cartId, cartType, originalCartId, selectedRxIds, couponCode, cartUpdateCouponRequest, cartSavedPreferences, isIncognitoCart, tipDetails, selectedDeliveryInstructions, cartJourneyCtx, isCouponValid, discountMessage, discountMessageType, addressNudgeCheck, adsCartVoucherCrossSellWidget);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroParentCartMetadata)) {
            return false;
        }
        MroParentCartMetadata mroParentCartMetadata = (MroParentCartMetadata) other;
        return Intrinsics.e(this.cartAddressId, mroParentCartMetadata.cartAddressId) && Intrinsics.e(this.cartId, mroParentCartMetadata.cartId) && Intrinsics.e(this.cartType, mroParentCartMetadata.cartType) && Intrinsics.e(this.originalCartId, mroParentCartMetadata.originalCartId) && Intrinsics.e(this.selectedRxIds, mroParentCartMetadata.selectedRxIds) && Intrinsics.e(this.couponCode, mroParentCartMetadata.couponCode) && Intrinsics.e(this.cartUpdateCouponRequest, mroParentCartMetadata.cartUpdateCouponRequest) && Intrinsics.e(this.cartSavedPreferences, mroParentCartMetadata.cartSavedPreferences) && this.isIncognitoCart == mroParentCartMetadata.isIncognitoCart && Intrinsics.e(this.tipDetails, mroParentCartMetadata.tipDetails) && Intrinsics.e(this.selectedDeliveryInstructions, mroParentCartMetadata.selectedDeliveryInstructions) && Intrinsics.e(this.cartJourneyCtx, mroParentCartMetadata.cartJourneyCtx) && Intrinsics.e(this.isCouponValid, mroParentCartMetadata.isCouponValid) && Intrinsics.e(this.discountMessage, mroParentCartMetadata.discountMessage) && Intrinsics.e(this.discountMessageType, mroParentCartMetadata.discountMessageType) && this.addressNudgeCheck == mroParentCartMetadata.addressNudgeCheck && Intrinsics.e(this.adsCartVoucherCrossSellWidget, mroParentCartMetadata.adsCartVoucherCrossSellWidget);
    }

    public final boolean getAddressNudgeCheck() {
        return this.addressNudgeCheck;
    }

    public final in.swiggy.android.tejas.oldapi.models.cart.a getAdsCartVoucherCrossSellWidget() {
        return this.adsCartVoucherCrossSellWidget;
    }

    public final String getCartAddressId() {
        return this.cartAddressId;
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

    public final List<String> getSelectedDeliveryInstructions() {
        return this.selectedDeliveryInstructions;
    }

    public final List<String> getSelectedRxIds() {
        return this.selectedRxIds;
    }

    public final in.swiggy.android.tejas.oldapi.models.cart.detip.b getTipDetails() {
        return this.tipDetails;
    }

    public int hashCode() {
        String str = this.cartAddressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cartId;
        int iB = w.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.cartType);
        String str3 = this.originalCartId;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.selectedRxIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.couponCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<i> list2 = this.cartUpdateCouponRequest;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, String> map = this.cartSavedPreferences;
        int iC = w.c((iHashCode5 + (map == null ? 0 : map.hashCode())) * 31, 31, this.isIncognitoCart);
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.tipDetails;
        int iHashCode6 = (iC + (bVar == null ? 0 : bVar.hashCode())) * 31;
        List<String> list3 = this.selectedDeliveryInstructions;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = this.cartJourneyCtx;
        int iHashCode8 = (iHashCode7 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Integer num = this.isCouponValid;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.discountMessage;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.discountMessageType;
        int iC2 = w.c((iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.addressNudgeCheck);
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
        String str = this.cartAddressId;
        String str2 = this.cartId;
        String str3 = this.cartType;
        String str4 = this.originalCartId;
        List<String> list = this.selectedRxIds;
        String str5 = this.couponCode;
        List<i> list2 = this.cartUpdateCouponRequest;
        Map<String, String> map = this.cartSavedPreferences;
        boolean z = this.isIncognitoCart;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.tipDetails;
        List<String> list3 = this.selectedDeliveryInstructions;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = this.cartJourneyCtx;
        Integer num = this.isCouponValid;
        String str6 = this.discountMessage;
        String str7 = this.discountMessageType;
        boolean z2 = this.addressNudgeCheck;
        in.swiggy.android.tejas.oldapi.models.cart.a aVar = this.adsCartVoucherCrossSellWidget;
        StringBuilder sbW = w.w("MroParentCartMetadata(cartAddressId=", str, ", cartId=", str2, ", cartType=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", originalCartId=", str4, ", selectedRxIds=");
        androidx.activity.a.B(sbW, list, ", couponCode=", str5, ", cartUpdateCouponRequest=");
        sbW.append(list2);
        sbW.append(", cartSavedPreferences=");
        sbW.append(map);
        sbW.append(", isIncognitoCart=");
        sbW.append(z);
        sbW.append(", tipDetails=");
        sbW.append(bVar);
        sbW.append(", selectedDeliveryInstructions=");
        sbW.append(list3);
        sbW.append(", cartJourneyCtx=");
        sbW.append(cVar);
        sbW.append(", isCouponValid=");
        a1.y(num, ", discountMessage=", str6, ", discountMessageType=", sbW);
        androidx.compose.ui.unit.a.A(sbW, str7, ", addressNudgeCheck=", z2, ", adsCartVoucherCrossSellWidget=");
        sbW.append(aVar);
        sbW.append(")");
        return sbW.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MroParentCartMetadata(String str, String str2, @NotNull String str3, String str4, List<String> list, String str5, List<? extends i> list2, Map<String, String> map, boolean z, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, List<String> list3, in.swiggy.android.tejas.oldapi.models.cart.c cVar, Integer num, String str6, String str7, boolean z2, in.swiggy.android.tejas.oldapi.models.cart.a aVar) {
        str3.getClass();
        this.cartAddressId = str;
        this.cartId = str2;
        this.cartType = str3;
        this.originalCartId = str4;
        this.selectedRxIds = list;
        this.couponCode = str5;
        this.cartUpdateCouponRequest = list2;
        this.cartSavedPreferences = map;
        this.isIncognitoCart = z;
        this.tipDetails = bVar;
        this.selectedDeliveryInstructions = list3;
        this.cartJourneyCtx = cVar;
        this.isCouponValid = num;
        this.discountMessage = str6;
        this.discountMessageType = str7;
        this.addressNudgeCheck = z2;
        this.adsCartVoucherCrossSellWidget = aVar;
    }

    public MroParentCartMetadata() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, 131071, null);
    }
}
