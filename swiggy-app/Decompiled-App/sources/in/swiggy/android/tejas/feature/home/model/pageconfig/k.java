package in.swiggy.android.tejas.feature.home.model.pageconfig;

import com.swiggy.gandalf.widgets.v2.Cta;
import defpackage.w;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends HomeConfig {
    private final ContainerAnimation animation;
    private final String bgImage;
    private final Cta cta;
    private final String iconImage;
    private final in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a lottieCardInfo;
    private final String text;
    private final String textColor;

    public k(String str, String str2, String str3, String str4, Cta cta, in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar, ContainerAnimation containerAnimation) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        this.iconImage = str;
        this.bgImage = str2;
        this.text = str3;
        this.textColor = str4;
        this.cta = cta;
        this.lottieCardInfo = aVar;
        this.animation = containerAnimation;
    }

    public final ContainerAnimation b() {
        return this.animation;
    }

    public final Cta c() {
        return this.cta;
    }

    public final String d() {
        return this.iconImage;
    }

    public final in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a e() {
        return this.lottieCardInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.iconImage, kVar.iconImage) && Intrinsics.e(this.bgImage, kVar.bgImage) && Intrinsics.e(this.text, kVar.text) && Intrinsics.e(this.textColor, kVar.textColor) && Intrinsics.e(this.cta, kVar.cta) && Intrinsics.e(this.lottieCardInfo, kVar.lottieCardInfo) && Intrinsics.e(this.animation, kVar.animation);
    }

    public final String f() {
        return this.text;
    }

    public final String g() {
        return this.textColor;
    }

    public final int hashCode() {
        String str = this.iconImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgImage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Cta cta = this.cta;
        int iHashCode5 = (iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31;
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = this.lottieCardInfo;
        int iHashCode6 = (iHashCode5 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        ContainerAnimation containerAnimation = this.animation;
        return iHashCode6 + (containerAnimation != null ? containerAnimation.hashCode() : 0);
    }

    public final String toString() {
        String str = this.iconImage;
        String str2 = this.bgImage;
        String str3 = this.text;
        String str4 = this.textColor;
        Cta cta = this.cta;
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = this.lottieCardInfo;
        ContainerAnimation containerAnimation = this.animation;
        StringBuilder sbW = w.w("SwiggyOneEntryPoint(iconImage=", str, ", bgImage=", str2, ", text=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", textColor=", str4, ", cta=");
        sbW.append(cta);
        sbW.append(", lottieCardInfo=");
        sbW.append(aVar);
        sbW.append(", animation=");
        sbW.append(containerAnimation);
        sbW.append(")");
        return sbW.toString();
    }
}
