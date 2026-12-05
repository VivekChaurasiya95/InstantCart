package in.swiggy.android.swiggylynx.plugin.cart.getcart.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! R*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0012\u0010\n\u001a\u0004\b\u0003\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u0015\u0012\u0004\b\u001a\u0010\n\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u000e\u0012\u0004\b\u001e\u0010\n\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001c\u0010\u0011¨\u0006\""}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/GroupVariation2;", "", "", "a", "Ljava/lang/Double;", "getPrice", "()Ljava/lang/Double;", "f", "(Ljava/lang/Double;)V", "getPrice$annotations", "()V", "price", "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "c", "(Ljava/lang/Long;)V", "getMGroupId$annotations", "mGroupId", "", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "getName$annotations", "name", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getMVariationId", "getMVariationId$annotations", "mVariationId", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class GroupVariation2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("price")
    private Double price;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    private Long mGroupId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("name")
    private String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("variation_id")
    private Long mVariationId;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/GroupVariation2$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/GroupVariation2;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GroupVariation2$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GroupVariation2(int i2, Double d2, Long l2, String str, Long l3) {
        this.price = (i2 & 1) == 0 ? Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : d2;
        if ((i2 & 2) == 0) {
            this.mGroupId = 0L;
        } else {
            this.mGroupId = l2;
        }
        if ((i2 & 4) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i2 & 8) == 0) {
            this.mVariationId = 0L;
        } else {
            this.mVariationId = l3;
        }
    }

    public static final /* synthetic */ void g(GroupVariation2 groupVariation2, b bVar, SerialDescriptor serialDescriptor) {
        Long l2;
        Long l3;
        if (bVar.o(serialDescriptor) || !Intrinsics.e(groupVariation2.price, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            bVar.i(serialDescriptor, 0, x.f88583a, groupVariation2.price);
        }
        if (bVar.o(serialDescriptor) || (l3 = groupVariation2.mGroupId) == null || l3.longValue() != 0) {
            bVar.i(serialDescriptor, 1, v0.f88578a, groupVariation2.mGroupId);
        }
        if (bVar.o(serialDescriptor) || groupVariation2.name != null) {
            bVar.i(serialDescriptor, 2, z1.f88597a, groupVariation2.name);
        }
        if (bVar.o(serialDescriptor) || (l2 = groupVariation2.mVariationId) == null || l2.longValue() != 0) {
            bVar.i(serialDescriptor, 3, v0.f88578a, groupVariation2.mVariationId);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getMGroupId() {
        return this.mGroupId;
    }

    public final Variation b() {
        Variation variation = new Variation();
        variation.mId = String.valueOf(this.mVariationId);
        variation.mName = this.name;
        Double d2 = this.price;
        d2.getClass();
        variation.mPrice = d2.doubleValue();
        return variation;
    }

    public final void c(Long l2) {
        this.mGroupId = l2;
    }

    public final void d(Long l2) {
        this.mVariationId = l2;
    }

    public final void e(String str) {
        this.name = str;
    }

    public final void f(Double d2) {
        this.price = d2;
    }

    public GroupVariation2(int i2) {
        this.price = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.mGroupId = 0L;
        this.name = null;
        this.mVariationId = 0L;
    }

    public GroupVariation2() {
        this(0);
    }
}
