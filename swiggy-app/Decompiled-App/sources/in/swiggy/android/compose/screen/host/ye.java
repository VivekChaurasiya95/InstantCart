package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ye implements cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35948a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f35949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f35950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f35951e;

    public ye(String str, String str2, Map map, TextColor textColor, TextColor textColor2) {
        textColor.getClass();
        textColor2.getClass();
        this.f35948a = str;
        this.b = str2;
        this.f35949c = map;
        this.f35950d = textColor;
        this.f35951e = textColor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye)) {
            return false;
        }
        ye yeVar = (ye) obj;
        return this.f35948a.equals(yeVar.f35948a) && Intrinsics.e(this.b, yeVar.b) && this.f35949c.equals(yeVar.f35949c) && this.f35950d == yeVar.f35950d && this.f35951e == yeVar.f35951e;
    }

    public final int hashCode() {
        int iHashCode = this.f35948a.hashCode() * 31;
        String str = this.b;
        return this.f35951e.hashCode() + com.swiggy.assure.v1.x0.c(this.f35950d, androidx.activity.a.d(this.f35949c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("CartReject(primaryMessage=", this.f35948a, ", secondaryMessage=", this.b, ", analyticsExtras=");
        sbW.append(this.f35949c);
        sbW.append(", primaryTextColor=");
        sbW.append(this.f35950d);
        sbW.append(", secondaryTextColor=");
        return o6.p(sbW, this.f35951e, ")");
    }
}
