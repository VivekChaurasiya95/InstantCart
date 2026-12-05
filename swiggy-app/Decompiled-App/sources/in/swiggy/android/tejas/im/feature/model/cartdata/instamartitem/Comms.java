package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.im.feature.listing.model.a;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.CouponLessNudgeComms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.CouponLessNudgeComms$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.CouponLessOffer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.CouponLessOffer$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.StealDealOffer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.StealDealOffer$$serializer;
import java.util.List;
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
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0002RQB©\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004\u0012\"\b\u0002\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u00ad\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004\u0012 \u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ*\u0010\"\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u001e\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b&\u0010'J²\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\"\b\u0002\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\u00042\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101J'\u0010:\u001a\u0002072\u0006\u00102\u001a\u00020\u00002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b8\u00109R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010;\u0012\u0004\b=\u0010>\u001a\u0004\b<\u0010\u001cR.\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010?\u0012\u0004\bA\u0010>\u001a\u0004\b@\u0010\u001eR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010B\u0012\u0004\bD\u0010>\u001a\u0004\bC\u0010 R.\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010?\u0012\u0004\bF\u0010>\u001a\u0004\bE\u0010\u001eR:\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010?\u0012\u0004\bH\u0010>\u001a\u0004\bG\u0010\u001eR.\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010?\u0012\u0004\bJ\u0010>\u001a\u0004\bI\u0010\u001eR(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010K\u0012\u0004\bM\u0010>\u001a\u0004\bL\u0010%R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010N\u0012\u0004\bP\u0010>\u001a\u0004\bO\u0010'¨\u0006S"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;", "nudge", "", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessOffer;", "couponLessOffersComms", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;", "couponLessNudgeComm", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/StealDealOffer;", "stealDealOffersComms", "rupeeXOfferComms", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/BxGyOfferComm;", "bxGyComms", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ToastComm;", "toastComms", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;", "croutonComms", "<init>", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;Ljava/util/Map;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;Ljava/util/Map;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;Lkotlinx/serialization/internal/u1;)V", "component1", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;", "component2", "()Ljava/util/Map;", "component3", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;", "copy", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;Ljava/util/Map;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;", "getNudge", "getNudge$annotations", "()V", "Ljava/util/Map;", "getCouponLessOffersComms", "getCouponLessOffersComms$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/couponlessoffers/CouponLessNudgeComms;", "getCouponLessNudgeComm", "getCouponLessNudgeComm$annotations", "getStealDealOffersComms", "getStealDealOffersComms$annotations", "getRupeeXOfferComms", "getRupeeXOfferComms$annotations", "getBxGyComms", "getBxGyComms$annotations", "Ljava/util/List;", "getToastComms", "getToastComms$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;", "getCroutonComms", "getCroutonComms$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Comms {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("bxGyComms")
    private final Map<String, BxGyOfferComm> bxGyComms;

    @SerializedName("couponlessNudgeComm")
    private final CouponLessNudgeComms couponLessNudgeComm;

    @SerializedName("couponlessOffersComms")
    private final Map<String, CouponLessOffer> couponLessOffersComms;

    @SerializedName("croutonComms")
    private final CroutonComms croutonComms;

    @SerializedName("nudgeComms")
    private final NudgeComms nudge;

    @SerializedName("rupeeXOfferComms")
    private final Map<String, Map<String, StealDealOffer>> rupeeXOfferComms;

    @SerializedName("stealDealOffersComms")
    private final Map<String, StealDealOffer> stealDealOffersComms;

    @SerializedName("toastComms")
    private final List<ToastComm> toastComms;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Comms$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(12)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(13)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(14)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(15)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(16)), null};
    }

    public /* synthetic */ Comms(int i2, NudgeComms nudgeComms, Map map, CouponLessNudgeComms couponLessNudgeComms, Map map2, Map map3, Map map4, List list, CroutonComms croutonComms, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.nudge = null;
        } else {
            this.nudge = nudgeComms;
        }
        if ((i2 & 2) == 0) {
            this.couponLessOffersComms = null;
        } else {
            this.couponLessOffersComms = map;
        }
        if ((i2 & 4) == 0) {
            this.couponLessNudgeComm = null;
        } else {
            this.couponLessNudgeComm = couponLessNudgeComms;
        }
        if ((i2 & 8) == 0) {
            this.stealDealOffersComms = null;
        } else {
            this.stealDealOffersComms = map2;
        }
        if ((i2 & 16) == 0) {
            this.rupeeXOfferComms = null;
        } else {
            this.rupeeXOfferComms = map3;
        }
        if ((i2 & 32) == 0) {
            this.bxGyComms = null;
        } else {
            this.bxGyComms = map4;
        }
        if ((i2 & 64) == 0) {
            this.toastComms = null;
        } else {
            this.toastComms = list;
        }
        if ((i2 & 128) == 0) {
            this.croutonComms = null;
        } else {
            this.croutonComms = croutonComms;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new r0(z1.f88597a, CouponLessOffer$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new r0(z1.f88597a, StealDealOffer$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        z1 z1Var = z1.f88597a;
        return new r0(z1Var, new r0(z1Var, StealDealOffer$$serializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new r0(z1.f88597a, BxGyOfferComm$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new e(ToastComm$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Comms copy$default(Comms comms, NudgeComms nudgeComms, Map map, CouponLessNudgeComms couponLessNudgeComms, Map map2, Map map3, Map map4, List list, CroutonComms croutonComms, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nudgeComms = comms.nudge;
        }
        if ((i2 & 2) != 0) {
            map = comms.couponLessOffersComms;
        }
        if ((i2 & 4) != 0) {
            couponLessNudgeComms = comms.couponLessNudgeComm;
        }
        if ((i2 & 8) != 0) {
            map2 = comms.stealDealOffersComms;
        }
        if ((i2 & 16) != 0) {
            map3 = comms.rupeeXOfferComms;
        }
        if ((i2 & 32) != 0) {
            map4 = comms.bxGyComms;
        }
        if ((i2 & 64) != 0) {
            list = comms.toastComms;
        }
        if ((i2 & 128) != 0) {
            croutonComms = comms.croutonComms;
        }
        List list2 = list;
        CroutonComms croutonComms2 = croutonComms;
        Map map5 = map3;
        Map map6 = map4;
        return comms.copy(nudgeComms, map, couponLessNudgeComms, map2, map5, map6, list2, croutonComms2);
    }

    public static /* synthetic */ void getBxGyComms$annotations() {
    }

    public static /* synthetic */ void getCouponLessNudgeComm$annotations() {
    }

    public static /* synthetic */ void getCouponLessOffersComms$annotations() {
    }

    public static /* synthetic */ void getCroutonComms$annotations() {
    }

    public static /* synthetic */ void getNudge$annotations() {
    }

    public static /* synthetic */ void getRupeeXOfferComms$annotations() {
    }

    public static /* synthetic */ void getStealDealOffersComms$annotations() {
    }

    public static /* synthetic */ void getToastComms$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(Comms self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.nudge != null) {
            output.i(serialDesc, 0, NudgeComms$$serializer.INSTANCE, self.nudge);
        }
        if (output.o(serialDesc) || self.couponLessOffersComms != null) {
            output.i(serialDesc, 1, lazyArr[1].getF87262a(), self.couponLessOffersComms);
        }
        if (output.o(serialDesc) || self.couponLessNudgeComm != null) {
            output.i(serialDesc, 2, CouponLessNudgeComms$$serializer.INSTANCE, self.couponLessNudgeComm);
        }
        if (output.o(serialDesc) || self.stealDealOffersComms != null) {
            output.i(serialDesc, 3, lazyArr[3].getF87262a(), self.stealDealOffersComms);
        }
        if (output.o(serialDesc) || self.rupeeXOfferComms != null) {
            output.i(serialDesc, 4, lazyArr[4].getF87262a(), self.rupeeXOfferComms);
        }
        if (output.o(serialDesc) || self.bxGyComms != null) {
            output.i(serialDesc, 5, lazyArr[5].getF87262a(), self.bxGyComms);
        }
        if (output.o(serialDesc) || self.toastComms != null) {
            output.i(serialDesc, 6, lazyArr[6].getF87262a(), self.toastComms);
        }
        if (!output.o(serialDesc) && self.croutonComms == null) {
            return;
        }
        output.i(serialDesc, 7, CroutonComms$$serializer.INSTANCE, self.croutonComms);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NudgeComms getNudge() {
        return this.nudge;
    }

    public final Map<String, CouponLessOffer> component2() {
        return this.couponLessOffersComms;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CouponLessNudgeComms getCouponLessNudgeComm() {
        return this.couponLessNudgeComm;
    }

    public final Map<String, StealDealOffer> component4() {
        return this.stealDealOffersComms;
    }

    public final Map<String, Map<String, StealDealOffer>> component5() {
        return this.rupeeXOfferComms;
    }

    public final Map<String, BxGyOfferComm> component6() {
        return this.bxGyComms;
    }

    public final List<ToastComm> component7() {
        return this.toastComms;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CroutonComms getCroutonComms() {
        return this.croutonComms;
    }

    @NotNull
    public final Comms copy(NudgeComms nudge, Map<String, CouponLessOffer> couponLessOffersComms, CouponLessNudgeComms couponLessNudgeComm, Map<String, StealDealOffer> stealDealOffersComms, Map<String, ? extends Map<String, StealDealOffer>> rupeeXOfferComms, Map<String, BxGyOfferComm> bxGyComms, List<ToastComm> toastComms, CroutonComms croutonComms) {
        return new Comms(nudge, couponLessOffersComms, couponLessNudgeComm, stealDealOffersComms, rupeeXOfferComms, bxGyComms, toastComms, croutonComms);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Comms)) {
            return false;
        }
        Comms comms = (Comms) other;
        return Intrinsics.e(this.nudge, comms.nudge) && Intrinsics.e(this.couponLessOffersComms, comms.couponLessOffersComms) && Intrinsics.e(this.couponLessNudgeComm, comms.couponLessNudgeComm) && Intrinsics.e(this.stealDealOffersComms, comms.stealDealOffersComms) && Intrinsics.e(this.rupeeXOfferComms, comms.rupeeXOfferComms) && Intrinsics.e(this.bxGyComms, comms.bxGyComms) && Intrinsics.e(this.toastComms, comms.toastComms) && Intrinsics.e(this.croutonComms, comms.croutonComms);
    }

    public final Map<String, BxGyOfferComm> getBxGyComms() {
        return this.bxGyComms;
    }

    public final CouponLessNudgeComms getCouponLessNudgeComm() {
        return this.couponLessNudgeComm;
    }

    public final Map<String, CouponLessOffer> getCouponLessOffersComms() {
        return this.couponLessOffersComms;
    }

    public final CroutonComms getCroutonComms() {
        return this.croutonComms;
    }

    public final NudgeComms getNudge() {
        return this.nudge;
    }

    public final Map<String, Map<String, StealDealOffer>> getRupeeXOfferComms() {
        return this.rupeeXOfferComms;
    }

    public final Map<String, StealDealOffer> getStealDealOffersComms() {
        return this.stealDealOffersComms;
    }

    public final List<ToastComm> getToastComms() {
        return this.toastComms;
    }

    public int hashCode() {
        NudgeComms nudgeComms = this.nudge;
        int iHashCode = (nudgeComms == null ? 0 : nudgeComms.hashCode()) * 31;
        Map<String, CouponLessOffer> map = this.couponLessOffersComms;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        CouponLessNudgeComms couponLessNudgeComms = this.couponLessNudgeComm;
        int iHashCode3 = (iHashCode2 + (couponLessNudgeComms == null ? 0 : couponLessNudgeComms.hashCode())) * 31;
        Map<String, StealDealOffer> map2 = this.stealDealOffersComms;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Map<String, StealDealOffer>> map3 = this.rupeeXOfferComms;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, BxGyOfferComm> map4 = this.bxGyComms;
        int iHashCode6 = (iHashCode5 + (map4 == null ? 0 : map4.hashCode())) * 31;
        List<ToastComm> list = this.toastComms;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        CroutonComms croutonComms = this.croutonComms;
        return iHashCode7 + (croutonComms != null ? croutonComms.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Comms(nudge=" + this.nudge + ", couponLessOffersComms=" + this.couponLessOffersComms + ", couponLessNudgeComm=" + this.couponLessNudgeComm + ", stealDealOffersComms=" + this.stealDealOffersComms + ", rupeeXOfferComms=" + this.rupeeXOfferComms + ", bxGyComms=" + this.bxGyComms + ", toastComms=" + this.toastComms + ", croutonComms=" + this.croutonComms + ")";
    }

    public Comms() {
        this((NudgeComms) null, (Map) null, (CouponLessNudgeComms) null, (Map) null, (Map) null, (Map) null, (List) null, (CroutonComms) null, 255, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Comms(NudgeComms nudgeComms, Map<String, CouponLessOffer> map, CouponLessNudgeComms couponLessNudgeComms, Map<String, StealDealOffer> map2, Map<String, ? extends Map<String, StealDealOffer>> map3, Map<String, BxGyOfferComm> map4, List<ToastComm> list, CroutonComms croutonComms) {
        this.nudge = nudgeComms;
        this.couponLessOffersComms = map;
        this.couponLessNudgeComm = couponLessNudgeComms;
        this.stealDealOffersComms = map2;
        this.rupeeXOfferComms = map3;
        this.bxGyComms = map4;
        this.toastComms = list;
        this.croutonComms = croutonComms;
    }

    public /* synthetic */ Comms(NudgeComms nudgeComms, Map map, CouponLessNudgeComms couponLessNudgeComms, Map map2, Map map3, Map map4, List list, CroutonComms croutonComms, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : nudgeComms, (i2 & 2) != 0 ? null : map, (i2 & 4) != 0 ? null : couponLessNudgeComms, (i2 & 8) != 0 ? null : map2, (i2 & 16) != 0 ? null : map3, (i2 & 32) != 0 ? null : map4, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : croutonComms);
    }
}
