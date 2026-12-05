package in.swiggy.android.tejas.feature.home.grid.model.stores;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String description;

    @NotNull
    private final String discountType;

    @NotNull
    private final String shortDescription;

    public a(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.description = str;
        this.shortDescription = str2;
        this.discountType = str3;
    }

    public final String a() {
        return this.discountType;
    }

    public final String b() {
        return this.shortDescription;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.description, aVar.description) && Intrinsics.e(this.shortDescription, aVar.shortDescription) && Intrinsics.e(this.discountType, aVar.discountType);
    }

    public final int hashCode() {
        return this.discountType.hashCode() + w.b(this.description.hashCode() * 31, 31, this.shortDescription);
    }

    public final String toString() {
        String str = this.description;
        String str2 = this.shortDescription;
        return l.v(w.w("Discount(description=", str, ", shortDescription=", str2, ", discountType="), this.discountType, ")");
    }
}
