package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.dovoucher.models.VoucherItem$$serializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartLocation;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartLocation$$serializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartMetaData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartMetaData$$serializer;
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
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002>=BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rBS\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJR\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u001fJ\u0010\u0010(\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010.\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00102\u0012\u0004\b4\u00101\u001a\u0004\b3\u0010\u001fR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00105\u0012\u0004\b7\u00101\u001a\u0004\b6\u0010!R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u00108\u0012\u0004\b:\u00101\u001a\u0004\b9\u0010#R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00102\u0012\u0004\b<\u00101\u001a\u0004\b;\u0010\u001f¨\u0006?"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;", FirebaseAnalytics.Param.LOCATION, "", "cartType", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "cartMetaData", "", "Lin/swiggy/android/dovoucher/models/VoucherItem;", FirebaseAnalytics.Param.ITEMS, "source", "<init>", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;", "component2", "()Ljava/lang/String;", "component3", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "component4", "()Ljava/util/List;", "component5", "copy", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;Ljava/util/List;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartLocation;", "getLocation", "getLocation$annotations", "()V", "Ljava/lang/String;", "getCartType", "getCartType$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "getCartMetaData", "getCartMetaData$annotations", "Ljava/util/List;", "getItems", "getItems$annotations", "getSource", "getSource$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class StealDealLocalCartV2 {
    private final CartMetaData cartMetaData;
    private final String cartType;
    private final List<VoucherItem> items;
    private final CartLocation location;
    private final String source;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(3)), null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealLocalCartV2;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return StealDealLocalCartV2$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ StealDealLocalCartV2(int i2, CartLocation cartLocation, String str, CartMetaData cartMetaData, List list, String str2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.location = null;
        } else {
            this.location = cartLocation;
        }
        if ((i2 & 2) == 0) {
            this.cartType = null;
        } else {
            this.cartType = str;
        }
        if ((i2 & 4) == 0) {
            this.cartMetaData = null;
        } else {
            this.cartMetaData = cartMetaData;
        }
        if ((i2 & 8) == 0) {
            this.items = null;
        } else {
            this.items = list;
        }
        if ((i2 & 16) == 0) {
            this.source = null;
        } else {
            this.source = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(VoucherItem$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StealDealLocalCartV2 copy$default(StealDealLocalCartV2 stealDealLocalCartV2, CartLocation cartLocation, String str, CartMetaData cartMetaData, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cartLocation = stealDealLocalCartV2.location;
        }
        if ((i2 & 2) != 0) {
            str = stealDealLocalCartV2.cartType;
        }
        if ((i2 & 4) != 0) {
            cartMetaData = stealDealLocalCartV2.cartMetaData;
        }
        if ((i2 & 8) != 0) {
            list = stealDealLocalCartV2.items;
        }
        if ((i2 & 16) != 0) {
            str2 = stealDealLocalCartV2.source;
        }
        String str3 = str2;
        CartMetaData cartMetaData2 = cartMetaData;
        return stealDealLocalCartV2.copy(cartLocation, str, cartMetaData2, list, str3);
    }

    public static /* synthetic */ void getCartMetaData$annotations() {
    }

    public static /* synthetic */ void getCartType$annotations() {
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    public static /* synthetic */ void getLocation$annotations() {
    }

    public static /* synthetic */ void getSource$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(StealDealLocalCartV2 self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.location != null) {
            output.i(serialDesc, 0, CartLocation$$serializer.INSTANCE, self.location);
        }
        if (output.o(serialDesc) || self.cartType != null) {
            output.i(serialDesc, 1, z1.f88597a, self.cartType);
        }
        if (output.o(serialDesc) || self.cartMetaData != null) {
            output.i(serialDesc, 2, CartMetaData$$serializer.INSTANCE, self.cartMetaData);
        }
        if (output.o(serialDesc) || self.items != null) {
            output.i(serialDesc, 3, lazyArr[3].getF87262a(), self.items);
        }
        if (!output.o(serialDesc) && self.source == null) {
            return;
        }
        output.i(serialDesc, 4, z1.f88597a, self.source);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CartLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCartType() {
        return this.cartType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CartMetaData getCartMetaData() {
        return this.cartMetaData;
    }

    public final List<VoucherItem> component4() {
        return this.items;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final StealDealLocalCartV2 copy(CartLocation location, String cartType, CartMetaData cartMetaData, List<VoucherItem> items, String source) {
        return new StealDealLocalCartV2(location, cartType, cartMetaData, items, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StealDealLocalCartV2)) {
            return false;
        }
        StealDealLocalCartV2 stealDealLocalCartV2 = (StealDealLocalCartV2) other;
        return Intrinsics.e(this.location, stealDealLocalCartV2.location) && Intrinsics.e(this.cartType, stealDealLocalCartV2.cartType) && Intrinsics.e(this.cartMetaData, stealDealLocalCartV2.cartMetaData) && Intrinsics.e(this.items, stealDealLocalCartV2.items) && Intrinsics.e(this.source, stealDealLocalCartV2.source);
    }

    public final CartMetaData getCartMetaData() {
        return this.cartMetaData;
    }

    public final String getCartType() {
        return this.cartType;
    }

    public final List<VoucherItem> getItems() {
        return this.items;
    }

    public final CartLocation getLocation() {
        return this.location;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        CartLocation cartLocation = this.location;
        int iHashCode = (cartLocation == null ? 0 : cartLocation.hashCode()) * 31;
        String str = this.cartType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CartMetaData cartMetaData = this.cartMetaData;
        int iHashCode3 = (iHashCode2 + (cartMetaData == null ? 0 : cartMetaData.hashCode())) * 31;
        List<VoucherItem> list = this.items;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.source;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        CartLocation cartLocation = this.location;
        String str = this.cartType;
        CartMetaData cartMetaData = this.cartMetaData;
        List<VoucherItem> list = this.items;
        String str2 = this.source;
        StringBuilder sb = new StringBuilder("StealDealLocalCartV2(location=");
        sb.append(cartLocation);
        sb.append(", cartType=");
        sb.append(str);
        sb.append(", cartMetaData=");
        sb.append(cartMetaData);
        sb.append(", items=");
        sb.append(list);
        sb.append(", source=");
        return l.v(sb, str2, ")");
    }

    public StealDealLocalCartV2() {
        this((CartLocation) null, (String) null, (CartMetaData) null, (List) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public StealDealLocalCartV2(CartLocation cartLocation, String str, CartMetaData cartMetaData, List<VoucherItem> list, String str2) {
        this.location = cartLocation;
        this.cartType = str;
        this.cartMetaData = cartMetaData;
        this.items = list;
        this.source = str2;
    }

    public /* synthetic */ StealDealLocalCartV2(CartLocation cartLocation, String str, CartMetaData cartMetaData, List list, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cartLocation, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : cartMetaData, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : str2);
    }
}
