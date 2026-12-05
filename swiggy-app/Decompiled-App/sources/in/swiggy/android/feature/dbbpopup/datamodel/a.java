package in.swiggy.android.feature.dbbpopup.datamodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f48288a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f48289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f48290d;

    public a(Function0 function0, Function0 function1, Function1 function2, Function1 function3) {
        this.f48288a = function0;
        this.b = function1;
        this.f48289c = function2;
        this.f48290d = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f48288a.equals(aVar.f48288a) && this.b.equals(aVar.b) && this.f48289c.equals(aVar.f48289c) && this.f48290d.equals(aVar.f48290d);
    }

    public final int hashCode() {
        return this.f48290d.hashCode() + androidx.activity.a.b(androidx.activity.a.e(this.b, this.f48288a.hashCode() * 31, 31), 31, this.f48289c);
    }

    public final String toString() {
        return "AnalyticsCallback(widgetImpression=" + this.f48288a + ", closeClick=" + this.b + ", bannerImpression=" + this.f48289c + ", bannerActionClick=" + this.f48290d + ")";
    }
}
