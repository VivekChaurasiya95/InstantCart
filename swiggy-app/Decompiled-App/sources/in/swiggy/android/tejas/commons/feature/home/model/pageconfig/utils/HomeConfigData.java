package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils;

import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/utils/HomeConfigData;", "", "pageConfig", "Lcom/swiggy/gandalf/widgets/v2/SuccessResponse$PageConfigs;", "extraData", "", "", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/SuccessResponse$PageConfigs;Ljava/util/Map;)V", "getPageConfig", "()Lcom/swiggy/gandalf/widgets/v2/SuccessResponse$PageConfigs;", "getExtraData", "()Ljava/util/Map;", "setExtraData", "(Ljava/util/Map;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HomeConfigData {
    private Map<String, ? extends Object> extraData;

    @NotNull
    private final SuccessResponse.PageConfigs pageConfig;

    public HomeConfigData(@NotNull SuccessResponse.PageConfigs pageConfigs, Map<String, ? extends Object> map) {
        pageConfigs.getClass();
        this.pageConfig = pageConfigs;
        this.extraData = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeConfigData copy$default(HomeConfigData homeConfigData, SuccessResponse.PageConfigs pageConfigs, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pageConfigs = homeConfigData.pageConfig;
        }
        if ((i2 & 2) != 0) {
            map = homeConfigData.extraData;
        }
        return homeConfigData.copy(pageConfigs, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SuccessResponse.PageConfigs getPageConfig() {
        return this.pageConfig;
    }

    public final Map<String, Object> component2() {
        return this.extraData;
    }

    @NotNull
    public final HomeConfigData copy(@NotNull SuccessResponse.PageConfigs pageConfig, Map<String, ? extends Object> extraData) {
        pageConfig.getClass();
        return new HomeConfigData(pageConfig, extraData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeConfigData)) {
            return false;
        }
        HomeConfigData homeConfigData = (HomeConfigData) other;
        return Intrinsics.e(this.pageConfig, homeConfigData.pageConfig) && Intrinsics.e(this.extraData, homeConfigData.extraData);
    }

    public final Map<String, Object> getExtraData() {
        return this.extraData;
    }

    @NotNull
    public final SuccessResponse.PageConfigs getPageConfig() {
        return this.pageConfig;
    }

    public int hashCode() {
        int iHashCode = this.pageConfig.hashCode() * 31;
        Map<String, ? extends Object> map = this.extraData;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final void setExtraData(Map<String, ? extends Object> map) {
        this.extraData = map;
    }

    @NotNull
    public String toString() {
        return "HomeConfigData(pageConfig=" + this.pageConfig + ", extraData=" + this.extraData + ")";
    }

    public /* synthetic */ HomeConfigData(SuccessResponse.PageConfigs pageConfigs, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(pageConfigs, (i2 & 2) != 0 ? null : map);
    }
}
