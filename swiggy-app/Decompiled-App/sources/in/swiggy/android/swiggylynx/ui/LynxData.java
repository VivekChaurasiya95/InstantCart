package in.swiggy.android.swiggylynx.ui;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.collections.p0;
import kotlin.collections.z0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0001CBy\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0014J\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u001c\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003¢\u0006\u0004\b#\u0010!J\u0080\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b'\u0010\u0014J\u001a\u0010*\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÂ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\rHÂ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010\u0014R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010!R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00108R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b:\u0010\u001eR#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b;\u0010!R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8F¢\u0006\u0006\u001a\u0004\b<\u0010-R\u0017\u0010A\u001a\u00020\u00048F¢\u0006\f\u0012\u0004\b?\u0010@\u001a\u0004\b>\u0010\u001e¨\u0006D"}, d2 = {"Lin/swiggy/android/swiggylynx/ui/LynxData;", "Landroid/os/Parcelable;", "", PaymentConstants.URL, "", "addDefaultHeaders", "", "requestCode", "", "headers", "", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "plugins", "Landroid/content/Intent;", "switchToNativeIntent", "forceRefresh", "extraParameters", "<init>", "(Ljava/lang/String;ZILjava/util/Map;Ljava/util/Set;Landroid/content/Intent;ZLjava/util/Map;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "()Ljava/util/Map;", "component7", "component8", "copy", "(Ljava/lang/String;ZILjava/util/Map;Ljava/util/Set;Landroid/content/Intent;ZLjava/util/Map;)Lin/swiggy/android/swiggylynx/ui/LynxData;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "component5", "()Ljava/util/Set;", "component6", "()Landroid/content/Intent;", "Ljava/lang/String;", "getUrl", "Z", "getAddDefaultHeaders", "I", "getRequestCode", "Ljava/util/Map;", "getHeaders", "Ljava/util/Set;", "Landroid/content/Intent;", "getForceRefresh", "getExtraParameters", "getPluginSet", "pluginSet", "getInitiatePhonePeSDK", "getInitiatePhonePeSDK$annotations", "()V", "initiatePhonePeSDK", "Companion", "in/swiggy/android/swiggylynx/ui/o", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LynxData implements Parcelable {

    @NotNull
    public static final String DEFAULT_URL = "https://www.swiggy.com";
    private final boolean addDefaultHeaders;

    @NotNull
    private final Map<String, String> extraParameters;
    private final boolean forceRefresh;

    @NotNull
    private final Map<String, String> headers;

    @NotNull
    private final Set<SwiggyLynxPluginData> plugins;
    private final int requestCode;
    private final Intent switchToNativeIntent;

    @NotNull
    private final String url;

    @NotNull
    public static final o Companion = new o();

    @NotNull
    public static final Parcelable.Creator<LynxData> CREATOR = new p(0);

    public LynxData(String str, boolean z, int i2, Map map, Set set, Intent intent, boolean z2, Map map2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? DEFAULT_URL : str, (i3 & 2) != 0 ? true : z, (i3 & 4) != 0 ? -9 : i2, (i3 & 8) != 0 ? p0.c() : map, (i3 & 16) != 0 ? EmptySet.f87282a : set, (i3 & 32) != 0 ? null : intent, (i3 & 64) != 0 ? false : z2, (i3 & 128) != 0 ? p0.c() : map2);
    }

    private final Set<SwiggyLynxPluginData> component5() {
        return this.plugins;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final Intent getSwitchToNativeIntent() {
        return this.switchToNativeIntent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LynxData copy$default(LynxData lynxData, String str, boolean z, int i2, Map map, Set set, Intent intent, boolean z2, Map map2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = lynxData.url;
        }
        if ((i3 & 2) != 0) {
            z = lynxData.addDefaultHeaders;
        }
        if ((i3 & 4) != 0) {
            i2 = lynxData.requestCode;
        }
        if ((i3 & 8) != 0) {
            map = lynxData.headers;
        }
        if ((i3 & 16) != 0) {
            set = lynxData.plugins;
        }
        if ((i3 & 32) != 0) {
            intent = lynxData.switchToNativeIntent;
        }
        if ((i3 & 64) != 0) {
            z2 = lynxData.forceRefresh;
        }
        if ((i3 & 128) != 0) {
            map2 = lynxData.extraParameters;
        }
        boolean z3 = z2;
        Map map3 = map2;
        Set set2 = set;
        Intent intent2 = intent;
        return lynxData.copy(str, z, i2, map, set2, intent2, z3, map3);
    }

    public static /* synthetic */ void getInitiatePhonePeSDK$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAddDefaultHeaders() {
        return this.addDefaultHeaders;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRequestCode() {
        return this.requestCode;
    }

    @NotNull
    public final Map<String, String> component4() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    @NotNull
    public final Map<String, String> component8() {
        return this.extraParameters;
    }

    @NotNull
    public final LynxData copy(@NotNull String url, boolean addDefaultHeaders, int requestCode, @NotNull Map<String, String> headers, @NotNull Set<? extends SwiggyLynxPluginData> plugins, Intent switchToNativeIntent, boolean forceRefresh, @NotNull Map<String, String> extraParameters) {
        url.getClass();
        headers.getClass();
        plugins.getClass();
        extraParameters.getClass();
        return new LynxData(url, addDefaultHeaders, requestCode, headers, plugins, switchToNativeIntent, forceRefresh, extraParameters);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LynxData)) {
            return false;
        }
        LynxData lynxData = (LynxData) other;
        return Intrinsics.e(this.url, lynxData.url) && this.addDefaultHeaders == lynxData.addDefaultHeaders && this.requestCode == lynxData.requestCode && Intrinsics.e(this.headers, lynxData.headers) && Intrinsics.e(this.plugins, lynxData.plugins) && Intrinsics.e(this.switchToNativeIntent, lynxData.switchToNativeIntent) && this.forceRefresh == lynxData.forceRefresh && Intrinsics.e(this.extraParameters, lynxData.extraParameters);
    }

    public final boolean getAddDefaultHeaders() {
        return this.addDefaultHeaders;
    }

    @NotNull
    public final Map<String, String> getExtraParameters() {
        return this.extraParameters;
    }

    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final boolean getInitiatePhonePeSDK() {
        Iterator<T> it = this.plugins.iterator();
        while (it.hasNext()) {
            if (((SwiggyLynxPluginData) it.next()) instanceof SwiggyLynxPluginData.PaymentLynxPluginData) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final Set<SwiggyLynxPluginData> getPluginSet() {
        return z0.i(kotlin.collections.x.U(new SwiggyLynxPluginData[]{new SwiggyLynxPluginData.SwiggyLynxCorePluginData(this.switchToNativeIntent, this.headers), SwiggyLynxPluginData.PermissionPluginData.f64932a, SwiggyLynxPluginData.LocationPluginData.f64929a, SwiggyLynxPluginData.MenuListPluginData.f64930a, SwiggyLynxPluginData.IrctcPluginData.f64928a, SwiggyLynxPluginData.AppScannerPluginData.f64922a}), this.plugins);
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iC = androidx.compose.ui.unit.a.c(this.plugins, androidx.activity.a.d(this.headers, androidx.camera.camera2.internal.l.b(this.requestCode, defpackage.w.c(this.url.hashCode() * 31, 31, this.addDefaultHeaders), 31), 31), 31);
        Intent intent = this.switchToNativeIntent;
        return this.extraParameters.hashCode() + defpackage.w.c((iC + (intent == null ? 0 : intent.hashCode())) * 31, 31, this.forceRefresh);
    }

    @NotNull
    public String toString() {
        String str = this.url;
        boolean z = this.addDefaultHeaders;
        int i2 = this.requestCode;
        Map<String, String> map = this.headers;
        Set<SwiggyLynxPluginData> set = this.plugins;
        Intent intent = this.switchToNativeIntent;
        boolean z2 = this.forceRefresh;
        Map<String, String> map2 = this.extraParameters;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("LynxData(url=", str, ", addDefaultHeaders=", z, ", requestCode=");
        sbR.append(i2);
        sbR.append(", headers=");
        sbR.append(map);
        sbR.append(", plugins=");
        sbR.append(set);
        sbR.append(", switchToNativeIntent=");
        sbR.append(intent);
        sbR.append(", forceRefresh=");
        sbR.append(z2);
        sbR.append(", extraParameters=");
        sbR.append(map2);
        sbR.append(")");
        return sbR.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.url);
        dest.writeInt(this.addDefaultHeaders ? 1 : 0);
        dest.writeInt(this.requestCode);
        Map<String, String> map = this.headers;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Set<SwiggyLynxPluginData> set = this.plugins;
        dest.writeInt(set.size());
        Iterator<SwiggyLynxPluginData> it = set.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
        dest.writeParcelable(this.switchToNativeIntent, flags);
        dest.writeInt(this.forceRefresh ? 1 : 0);
        Map<String, String> map2 = this.extraParameters;
        dest.writeInt(map2.size());
        for (Map.Entry<String, String> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeString(entry2.getValue());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxData(@NotNull String str) {
        this(str, false, 0, null, null, null, false, null, 254, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxData(@NotNull String str, boolean z) {
        this(str, z, 0, null, null, null, false, null, 252, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxData(@NotNull String str, boolean z, int i2) {
        this(str, z, i2, null, null, null, false, null, 248, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxData(@NotNull String str, boolean z, int i2, @NotNull Map<String, String> map) {
        this(str, z, i2, map, null, null, false, null, 240, null);
        str.getClass();
        map.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxData(@NotNull String str, boolean z, int i2, @NotNull Map<String, String> map, @NotNull Set<? extends SwiggyLynxPluginData> set) {
        this(str, z, i2, map, set, null, false, null, 224, null);
        str.getClass();
        map.getClass();
        set.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxData(@NotNull String str, boolean z, int i2, @NotNull Map<String, String> map, @NotNull Set<? extends SwiggyLynxPluginData> set, Intent intent) {
        this(str, z, i2, map, set, intent, false, null, 192, null);
        str.getClass();
        map.getClass();
        set.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxData(@NotNull String str, boolean z, int i2, @NotNull Map<String, String> map, @NotNull Set<? extends SwiggyLynxPluginData> set, Intent intent, boolean z2) {
        this(str, z, i2, map, set, intent, z2, null, 128, null);
        str.getClass();
        map.getClass();
        set.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LynxData(@NotNull String str, boolean z, int i2, @NotNull Map<String, String> map, @NotNull Set<? extends SwiggyLynxPluginData> set, Intent intent, boolean z2, @NotNull Map<String, String> map2) {
        str.getClass();
        map.getClass();
        set.getClass();
        map2.getClass();
        this.url = str;
        this.addDefaultHeaders = z;
        this.requestCode = i2;
        this.headers = map;
        this.plugins = set;
        this.switchToNativeIntent = intent;
        this.forceRefresh = z2;
        this.extraParameters = map2;
    }

    public LynxData() {
        this(null, false, 0, null, null, null, false, null, 255, null);
    }
}
