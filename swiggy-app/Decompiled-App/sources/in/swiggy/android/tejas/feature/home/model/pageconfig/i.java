package in.swiggy.android.tejas.feature.home.model.pageconfig;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends HomeConfig {
    private final boolean isMenuRedirectionDisabled;

    public i(boolean z) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        this.isMenuRedirectionDisabled = z;
    }

    public final boolean b() {
        return this.isMenuRedirectionDisabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.isMenuRedirectionDisabled == ((i) obj).isMenuRedirectionDisabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isMenuRedirectionDisabled);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("RedirectionPageConfig(isMenuRedirectionDisabled=", ")", this.isMenuRedirectionDisabled);
    }

    public i() {
        this(false);
    }
}
