package in.swiggy.android.dodineoutwidgets.models.bigtile;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f46620a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f46623e;

    public c(e eVar, Integer num, int i2, int i3, DoTextInfoV2 doTextInfoV2) {
        this.f46620a = eVar;
        this.b = num;
        this.f46621c = i2;
        this.f46622d = i3;
        this.f46623e = doTextInfoV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f46620a, cVar.f46620a) && Intrinsics.e(this.b, cVar.b) && this.f46621c == cVar.f46621c && this.f46622d == cVar.f46622d && this.f46623e.equals(cVar.f46623e);
    }

    public final int hashCode() {
        e eVar = this.f46620a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        Integer num = this.b;
        return this.f46623e.hashCode() + l.b(this.f46622d, l.b(this.f46621c, (iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DescriptionRowUi(icon=");
        sb.append(this.f46620a);
        sb.append(", iconPlaceholderRes=");
        sb.append(this.b);
        sb.append(", iconWidthDp=");
        l.B(this.f46621c, this.f46622d, ", iconHeightDp=", ", text=", sb);
        sb.append(this.f46623e);
        sb.append(")");
        return sb.toString();
    }
}
