package in.swiggy.android.swiggylynx.plugin.cart.getcart.response;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0010\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eR(\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0004\u0012\u0004\b\u000e\u0010\n\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\bR(\u0010\u0018\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\n\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u0004\u0012\u0004\b\u001c\u0010\n\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\b¨\u0006 "}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartAddon;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setMGroupId", "(Ljava/lang/String;)V", "getMGroupId$annotations", "()V", "mGroupId", "getMChoiceId", "setMChoiceId", "getMChoiceId$annotations", "mChoiceId", "", "c", "D", "getMPrice", "()D", "setMPrice", "(D)V", "getMPrice$annotations", "mPrice", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getMName", "setMName", "getMName$annotations", "mName", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class CartAddon {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(FirebaseAnalytics.Param.GROUP_ID)
    @NotNull
    private String mGroupId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("choice_id")
    private String mChoiceId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("price")
    private double mPrice;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("name")
    private String mName;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartAddon$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartAddon;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CartAddon$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CartAddon(int i2, String str, String str2, double d2, String str3) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, CartAddon$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.mGroupId = str;
        if ((i2 & 2) == 0) {
            this.mChoiceId = null;
        } else {
            this.mChoiceId = str2;
        }
        if ((i2 & 4) == 0) {
            this.mPrice = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.mPrice = d2;
        }
        if ((i2 & 8) == 0) {
            this.mName = null;
        } else {
            this.mName = str3;
        }
    }

    public static final /* synthetic */ void c(CartAddon cartAddon, b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, cartAddon.mGroupId);
        if (bVar.o(serialDescriptor) || cartAddon.mChoiceId != null) {
            bVar.i(serialDescriptor, 1, z1.f88597a, cartAddon.mChoiceId);
        }
        if (bVar.o(serialDescriptor) || Double.compare(cartAddon.mPrice, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVar.E(serialDescriptor, 2, cartAddon.mPrice);
        }
        if (!bVar.o(serialDescriptor) && cartAddon.mName == null) {
            return;
        }
        bVar.i(serialDescriptor, 3, z1.f88597a, cartAddon.mName);
    }

    public final Addon a() {
        Addon addon = new Addon();
        addon.mId = this.mChoiceId;
        addon.mName = this.mName;
        addon.mPrice = this.mPrice;
        return addon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMGroupId() {
        return this.mGroupId;
    }

    public CartAddon(String str, String str2, double d2, String str3) {
        this.mGroupId = str;
        this.mChoiceId = str2;
        this.mPrice = d2;
        this.mName = str3;
    }
}
