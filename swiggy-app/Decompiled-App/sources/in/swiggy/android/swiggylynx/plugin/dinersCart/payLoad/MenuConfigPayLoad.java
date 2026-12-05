package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import androidx.compose.ui.unit.a;
import com.payu.threeDS2.constants.LoggingConstants;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nBI\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJH\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010)\u0012\u0004\b.\u0010,\u001a\u0004\b-\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b0\u0010,\u001a\u0004\b/\u0010\u001aR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00101\u0012\u0004\b2\u0010,\u001a\u0004\b\u0007\u0010\u001eR \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00101\u0012\u0004\b3\u0010,\u001a\u0004\b\b\u0010\u001e¨\u00066"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/MenuConfigPayLoad;", "Lcom/swiggy/lynx/model/request/f;", "", LoggingConstants.VERSION_KEY, "menuLayout", "themeInfo", "", "isNewPinFlow", "isNewPaymentFlow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/MenuConfigPayLoad;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/MenuConfigPayLoad;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVersion", "getVersion$annotations", "()V", "getMenuLayout", "getMenuLayout$annotations", "getThemeInfo", "getThemeInfo$annotations", "Z", "isNewPinFlow$annotations", "isNewPaymentFlow$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MenuConfigPayLoad extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isNewPaymentFlow;
    private final boolean isNewPinFlow;
    private final String menuLayout;
    private final String themeInfo;
    private final String version;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/MenuConfigPayLoad$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/MenuConfigPayLoad;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MenuConfigPayLoad$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public MenuConfigPayLoad(int i2, String str, String str2, String str3, boolean z, boolean z2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.version = null;
        } else {
            this.version = str;
        }
        if ((i2 & 2) == 0) {
            this.menuLayout = null;
        } else {
            this.menuLayout = str2;
        }
        if ((i2 & 4) == 0) {
            this.themeInfo = null;
        } else {
            this.themeInfo = str3;
        }
        if ((i2 & 8) == 0) {
            this.isNewPinFlow = false;
        } else {
            this.isNewPinFlow = z;
        }
        if ((i2 & 16) == 0) {
            this.isNewPaymentFlow = false;
        } else {
            this.isNewPaymentFlow = z2;
        }
    }

    public static /* synthetic */ MenuConfigPayLoad copy$default(MenuConfigPayLoad menuConfigPayLoad, String str, String str2, String str3, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = menuConfigPayLoad.version;
        }
        if ((i2 & 2) != 0) {
            str2 = menuConfigPayLoad.menuLayout;
        }
        if ((i2 & 4) != 0) {
            str3 = menuConfigPayLoad.themeInfo;
        }
        if ((i2 & 8) != 0) {
            z = menuConfigPayLoad.isNewPinFlow;
        }
        if ((i2 & 16) != 0) {
            z2 = menuConfigPayLoad.isNewPaymentFlow;
        }
        boolean z3 = z2;
        String str4 = str3;
        return menuConfigPayLoad.copy(str, str2, str4, z, z3);
    }

    public static /* synthetic */ void getMenuLayout$annotations() {
    }

    public static /* synthetic */ void getThemeInfo$annotations() {
    }

    public static /* synthetic */ void getVersion$annotations() {
    }

    public static /* synthetic */ void isNewPaymentFlow$annotations() {
    }

    public static /* synthetic */ void isNewPinFlow$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(MenuConfigPayLoad self, b output, SerialDescriptor serialDesc) {
        f.write$Self(self, output, serialDesc);
        if (output.o(serialDesc) || self.version != null) {
            output.i(serialDesc, 0, z1.f88597a, self.version);
        }
        if (output.o(serialDesc) || self.menuLayout != null) {
            output.i(serialDesc, 1, z1.f88597a, self.menuLayout);
        }
        if (output.o(serialDesc) || self.themeInfo != null) {
            output.i(serialDesc, 2, z1.f88597a, self.themeInfo);
        }
        if (output.o(serialDesc) || self.isNewPinFlow) {
            output.y(serialDesc, 3, self.isNewPinFlow);
        }
        if (output.o(serialDesc) || self.isNewPaymentFlow) {
            output.y(serialDesc, 4, self.isNewPaymentFlow);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMenuLayout() {
        return this.menuLayout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThemeInfo() {
        return this.themeInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNewPinFlow() {
        return this.isNewPinFlow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsNewPaymentFlow() {
        return this.isNewPaymentFlow;
    }

    @NotNull
    public final MenuConfigPayLoad copy(String version, String menuLayout, String themeInfo, boolean isNewPinFlow, boolean isNewPaymentFlow) {
        return new MenuConfigPayLoad(version, menuLayout, themeInfo, isNewPinFlow, isNewPaymentFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuConfigPayLoad)) {
            return false;
        }
        MenuConfigPayLoad menuConfigPayLoad = (MenuConfigPayLoad) other;
        return Intrinsics.e(this.version, menuConfigPayLoad.version) && Intrinsics.e(this.menuLayout, menuConfigPayLoad.menuLayout) && Intrinsics.e(this.themeInfo, menuConfigPayLoad.themeInfo) && this.isNewPinFlow == menuConfigPayLoad.isNewPinFlow && this.isNewPaymentFlow == menuConfigPayLoad.isNewPaymentFlow;
    }

    public final String getMenuLayout() {
        return this.menuLayout;
    }

    public final String getThemeInfo() {
        return this.themeInfo;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.menuLayout;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.themeInfo;
        return Boolean.hashCode(this.isNewPaymentFlow) + w.c((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.isNewPinFlow);
    }

    public final boolean isNewPaymentFlow() {
        return this.isNewPaymentFlow;
    }

    public final boolean isNewPinFlow() {
        return this.isNewPinFlow;
    }

    @NotNull
    public String toString() {
        String str = this.version;
        String str2 = this.menuLayout;
        String str3 = this.themeInfo;
        boolean z = this.isNewPinFlow;
        boolean z2 = this.isNewPaymentFlow;
        StringBuilder sbW = w.w("MenuConfigPayLoad(version=", str, ", menuLayout=", str2, ", themeInfo=");
        a.A(sbW, str3, ", isNewPinFlow=", z, ", isNewPaymentFlow=");
        return w.q(sbW, z2, ")");
    }

    public MenuConfigPayLoad() {
        this((String) null, (String) null, (String) null, false, false, 31, (DefaultConstructorMarker) null);
    }

    public MenuConfigPayLoad(String str, String str2, String str3, boolean z, boolean z2) {
        this.version = str;
        this.menuLayout = str2;
        this.themeInfo = str3;
        this.isNewPinFlow = z;
        this.isNewPaymentFlow = z2;
    }

    public /* synthetic */ MenuConfigPayLoad(String str, String str2, String str3, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2);
    }
}
