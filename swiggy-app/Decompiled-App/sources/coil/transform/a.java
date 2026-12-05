package coil.transform;

import androidx.appcompat.widget.a1;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f13405a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f13406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f13407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f13408e;

    public a(float f2) {
        this.f13405a = f2;
        this.b = f2;
        this.f13406c = f2;
        this.f13407d = f2;
        if (f2 < b.DEFAULT_ASPECT_RATIO || f2 < b.DEFAULT_ASPECT_RATIO || f2 < b.DEFAULT_ASPECT_RATIO || f2 < b.DEFAULT_ASPECT_RATIO) {
            c.t("All radii must be >= 0.");
            throw null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) a.class.getName());
        sb.append('-');
        sb.append(f2);
        sb.append(',');
        sb.append(f2);
        sb.append(',');
        sb.append(f2);
        sb.append(',');
        sb.append(f2);
        this.f13408e = sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f13405a == aVar.f13405a && this.b == aVar.b && this.f13406c == aVar.f13406c && this.f13407d == aVar.f13407d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13407d) + a1.c(this.f13406c, a1.c(this.b, Float.hashCode(this.f13405a) * 31, 31), 31);
    }
}
