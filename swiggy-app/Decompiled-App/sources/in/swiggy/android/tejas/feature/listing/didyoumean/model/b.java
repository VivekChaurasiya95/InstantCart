package in.swiggy.android.tejas.feature.listing.didyoumean.model;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final Cta cta;

    @NotNull
    private final List<f> subtitle;

    @NotNull
    private final List<f> title;

    public b(ArrayList arrayList, ArrayList arrayList2, Cta cta) {
        this.title = arrayList;
        this.subtitle = arrayList2;
        this.cta = cta;
    }

    public final Cta a() {
        return this.cta;
    }

    public final List b() {
        return this.subtitle;
    }

    public final List c() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.subtitle, bVar.subtitle) && Intrinsics.e(this.cta, bVar.cta);
    }

    public final int hashCode() {
        int iD = l.d(this.title.hashCode() * 31, 31, this.subtitle);
        Cta cta = this.cta;
        return iD + (cta == null ? 0 : cta.hashCode());
    }

    public final String toString() {
        List<f> list = this.title;
        List<f> list2 = this.subtitle;
        Cta cta = this.cta;
        StringBuilder sbN = k.n(list, list2, "DidYouMeanItem(title=", ", subtitle=", ", cta=");
        sbN.append(cta);
        sbN.append(")");
        return sbN.toString();
    }
}
