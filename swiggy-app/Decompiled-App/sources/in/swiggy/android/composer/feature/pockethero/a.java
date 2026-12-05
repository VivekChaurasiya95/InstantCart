package in.swiggy.android.composer.feature.pockethero;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38128a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f38131e;

    public a(String str, ArrayList arrayList, String str2, String str3, boolean z) {
        this.f38128a = str;
        this.b = arrayList;
        this.f38129c = str2;
        this.f38130d = str3;
        this.f38131e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f38128a.equals(aVar.f38128a) && Intrinsics.e(this.b, aVar.b) && this.f38129c.equals(aVar.f38129c) && this.f38130d.equals(aVar.f38130d) && this.f38131e == aVar.f38131e;
    }

    public final int hashCode() {
        int iHashCode = this.f38128a.hashCode() * 31;
        List list = this.b;
        return Boolean.hashCode(this.f38131e) + w.b(w.b((iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31, this.f38129c), 31, this.f38130d);
    }

    public final String toString() {
        StringBuilder sbQ = a1.q("PocketHeroMenuPopUpUIState(bannerImage=", this.f38128a, ", offers=", this.b, ", bottomText=");
        androidx.compose.ui.unit.a.z(sbQ, this.f38129c, ", ctaText=", this.f38130d, ", isTablet=");
        return w.q(sbQ, this.f38131e, ")");
    }
}
