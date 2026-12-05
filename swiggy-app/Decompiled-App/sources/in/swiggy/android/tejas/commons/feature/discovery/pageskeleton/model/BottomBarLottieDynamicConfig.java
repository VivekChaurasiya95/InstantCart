package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarLottieDynamicConfig;", "Ljava/io/Serializable;", PayU3DS2Constants.KEY, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BottomBarLottieDynamicConfig implements Serializable {

    @SerializedName(PayU3DS2Constants.KEY)
    @NotNull
    private final String key;

    @SerializedName("value")
    @NotNull
    private final String value;

    public BottomBarLottieDynamicConfig(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.key = str;
        this.value = str2;
    }

    public static /* synthetic */ BottomBarLottieDynamicConfig copy$default(BottomBarLottieDynamicConfig bottomBarLottieDynamicConfig, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bottomBarLottieDynamicConfig.key;
        }
        if ((i2 & 2) != 0) {
            str2 = bottomBarLottieDynamicConfig.value;
        }
        return bottomBarLottieDynamicConfig.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final BottomBarLottieDynamicConfig copy(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        return new BottomBarLottieDynamicConfig(key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomBarLottieDynamicConfig)) {
            return false;
        }
        BottomBarLottieDynamicConfig bottomBarLottieDynamicConfig = (BottomBarLottieDynamicConfig) other;
        return Intrinsics.e(this.key, bottomBarLottieDynamicConfig.key) && Intrinsics.e(this.value, bottomBarLottieDynamicConfig.value);
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.key.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return l.q("BottomBarLottieDynamicConfig(key=", this.key, ", value=", this.value, ")");
    }
}
