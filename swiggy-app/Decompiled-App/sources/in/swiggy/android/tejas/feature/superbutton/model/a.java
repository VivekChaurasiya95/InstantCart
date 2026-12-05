package in.swiggy.android.tejas.feature.superbutton.model;

import com.swiggy.gandalf.widgets.v2.SuperButtonLoaderType;
import com.swiggy.gandalf.widgets.v2.SuperButtonState;
import com.swiggy.gandalf.widgets.v2.SuperButtonType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analytics;

    @NotNull
    private final CTA cta;
    private final String startIconUrl;

    @NotNull
    private final SuperButtonLoaderType superButtonLoaderType;

    @NotNull
    private final SuperButtonState superButtonState;

    @NotNull
    private final SuperButtonType superButtonType;

    public a(CTA cta, SuperButtonType superButtonType, SuperButtonState superButtonState, SuperButtonLoaderType superButtonLoaderType, AnalyticsData analyticsData, String str) {
        superButtonType.getClass();
        superButtonState.getClass();
        superButtonLoaderType.getClass();
        this.cta = cta;
        this.superButtonType = superButtonType;
        this.superButtonState = superButtonState;
        this.superButtonLoaderType = superButtonLoaderType;
        this.analytics = analyticsData;
        this.startIconUrl = str;
    }

    public final AnalyticsData a() {
        return this.analytics;
    }

    public final CTA b() {
        return this.cta;
    }

    public final String c() {
        return this.startIconUrl;
    }

    public final SuperButtonLoaderType d() {
        return this.superButtonLoaderType;
    }

    public final SuperButtonState e() {
        return this.superButtonState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.superButtonType, aVar.superButtonType) && Intrinsics.e(this.superButtonState, aVar.superButtonState) && Intrinsics.e(this.superButtonLoaderType, aVar.superButtonLoaderType) && Intrinsics.e(this.analytics, aVar.analytics) && Intrinsics.e(this.startIconUrl, aVar.startIconUrl);
    }

    public final SuperButtonType f() {
        return this.superButtonType;
    }

    public final int hashCode() {
        int iHashCode = (this.superButtonLoaderType.hashCode() + ((this.superButtonState.hashCode() + ((this.superButtonType.hashCode() + (this.cta.hashCode() * 31)) * 31)) * 31)) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.startIconUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "SuperButtonData(cta=" + this.cta + ", superButtonType=" + this.superButtonType + ", superButtonState=" + this.superButtonState + ", superButtonLoaderType=" + this.superButtonLoaderType + ", analytics=" + this.analytics + ", startIconUrl=" + this.startIconUrl + ")";
    }
}
