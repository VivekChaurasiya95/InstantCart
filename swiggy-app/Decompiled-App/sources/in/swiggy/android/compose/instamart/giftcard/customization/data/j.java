package in.swiggy.android.compose.instamart.giftcard.customization.data;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33212a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33213c;

    public /* synthetic */ j(float f2, int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f33212a = null;
        } else {
            this.f33212a = str;
        }
        this.b = (i2 & 2) == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        if ((i2 & 4) == 0) {
            this.f33213c = null;
        } else {
            this.f33213c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f33212a, jVar.f33212a) && Float.compare(this.b, jVar.b) == 0 && Intrinsics.e(this.f33213c, jVar.f33213c);
    }

    public final int hashCode() {
        String str = this.f33212a;
        int iC = a1.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.f33213c;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(com.google.android.gms.internal.ads.a.j("DimensionDto(type=", this.f33212a, ", value=", this.b, ", reference="), this.f33213c, ")");
    }
}
