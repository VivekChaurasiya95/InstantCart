package in.swiggy.android.feature.collection.titleBar.models;

import defpackage.w;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48225a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f48226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f48227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeType f48228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f48229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f48230g;

    public a(String str, String str2, boolean z, ThemeType themeType, ThemeType themeType2, boolean z2, boolean z3) {
        themeType.getClass();
        themeType2.getClass();
        this.f48225a = str;
        this.b = str2;
        this.f48226c = z;
        this.f48227d = themeType;
        this.f48228e = themeType2;
        this.f48229f = z2;
        this.f48230g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f48225a, aVar.f48225a) && Intrinsics.e(this.b, aVar.b) && this.f48226c == aVar.f48226c && this.f48227d == aVar.f48227d && this.f48228e == aVar.f48228e && this.f48229f == aVar.f48229f && this.f48230g == aVar.f48230g;
    }

    public final int hashCode() {
        String str = this.f48225a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Boolean.hashCode(this.f48230g) + w.c((this.f48228e.hashCode() + ((this.f48227d.hashCode() + w.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f48226c)) * 31)) * 31, 31, this.f48229f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CollectionTitleBarPageConfig(title=", this.f48225a, ", subtitle=", this.b, ", searchVisible=");
        sbW.append(this.f48226c);
        sbW.append(", mastheadThemeType=");
        sbW.append(this.f48227d);
        sbW.append(", pageThemeType=");
        sbW.append(this.f48228e);
        sbW.append(", isLaunchedFromHome=");
        sbW.append(this.f48229f);
        sbW.append(", hideOverlays=");
        return w.q(sbW, this.f48230g, ")");
    }

    public /* synthetic */ a() {
        this(null, null, false, ThemeType.DARK, ThemeType.LIGHT, false, false);
    }
}
