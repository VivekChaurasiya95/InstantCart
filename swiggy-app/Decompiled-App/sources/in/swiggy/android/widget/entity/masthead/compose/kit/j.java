package in.swiggy.android.widget.entity.masthead.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71324a;
    public final MastheadBadgeShape b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f71326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f71327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f71328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f71329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f71330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f71331i;

    public j(String str, MastheadBadgeShape mastheadBadgeShape, String str2, List list, String str3, TextColor textColor, String str4, boolean z, boolean z2) {
        mastheadBadgeShape.getClass();
        list.getClass();
        textColor.getClass();
        this.f71324a = str;
        this.b = mastheadBadgeShape;
        this.f71325c = str2;
        this.f71326d = list;
        this.f71327e = str3;
        this.f71328f = textColor;
        this.f71329g = str4;
        this.f71330h = z;
        this.f71331i = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f71324a, jVar.f71324a) && this.b == jVar.b && Intrinsics.e(this.f71325c, jVar.f71325c) && Intrinsics.e(this.f71326d, jVar.f71326d) && this.f71327e.equals(jVar.f71327e) && this.f71328f == jVar.f71328f && Intrinsics.e(this.f71329g, jVar.f71329g) && this.f71330h == jVar.f71330h && this.f71331i == jVar.f71331i;
    }

    public final int hashCode() {
        String str = this.f71324a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.f71325c;
        int iC = x0.c(this.f71328f, w.b(androidx.camera.camera2.internal.l.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f71326d), 31, this.f71327e), 31);
        String str3 = this.f71329g;
        return Boolean.hashCode(this.f71331i) + w.c((iC + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f71330h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MastheadCalloutUi(badgeIconUrl=");
        sb.append(this.f71324a);
        sb.append(", badgeShape=");
        sb.append(this.b);
        sb.append(", badgeBackgroundColorHex=");
        androidx.activity.a.A(sb, this.f71325c, ", badgeBorderGradient=", this.f71326d, ", bannerText=");
        o6.y(sb, this.f71327e, ", bannerTextColor=", this.f71328f, ", bannerBackgroundColorHex=");
        androidx.compose.ui.unit.a.A(sb, this.f71329g, ", animateBannerText=", this.f71330h, ", animateBadge=");
        return w.q(sb, this.f71331i, ")");
    }
}
