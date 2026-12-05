package in.swiggy.android.feature.landing.croutonbanner;

import androidx.appcompat.widget.a1;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49251a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f49252c;

    public a(String str, Function0 function0, Map map) {
        str.getClass();
        this.f49251a = str;
        this.b = function0;
        this.f49252c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f49251a, aVar.f49251a) && this.b.equals(aVar.b) && this.f49252c.equals(aVar.f49252c);
    }

    public final int hashCode() {
        return this.f49252c.hashCode() + androidx.activity.a.e(this.b, this.f49251a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CartCroutonBannerImpressionParams(screenName=");
        sb.append(this.f49251a);
        sb.append(", isMroCartSession=");
        sb.append(this.b);
        sb.append(", sourceExtras=");
        return a1.n(sb, this.f49252c, ")");
    }
}
