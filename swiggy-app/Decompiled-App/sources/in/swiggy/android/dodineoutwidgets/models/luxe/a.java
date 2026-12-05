package in.swiggy.android.dodineoutwidgets.models.luxe;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f46660a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f46663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DoTextInfoV2 f46664f;

    public a(e eVar, int i2, int i3, String str, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3) {
        str.getClass();
        this.f46660a = eVar;
        this.b = i2;
        this.f46661c = i3;
        this.f46662d = str;
        this.f46663e = doTextInfoV2;
        this.f46664f = doTextInfoV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f46660a, aVar.f46660a) && this.b == aVar.b && this.f46661c == aVar.f46661c && Intrinsics.e(this.f46662d, aVar.f46662d) && this.f46663e.equals(aVar.f46663e) && this.f46664f.equals(aVar.f46664f);
    }

    public final int hashCode() {
        e eVar = this.f46660a;
        return this.f46664f.hashCode() + n0.a(this.f46663e, w.b(l.b(this.f46661c, l.b(this.b, (eVar == null ? 0 : eVar.hashCode()) * 31, 31), 31), 31, this.f46662d), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LuxeDescriptionBlockUi(icon=");
        sb.append(this.f46660a);
        sb.append(", iconWidthDp=");
        sb.append(this.b);
        sb.append(", iconHeightDp=");
        androidx.compose.ui.unit.a.x(sb, this.f46661c, ", iconColor=", this.f46662d, ", label=");
        sb.append(this.f46663e);
        sb.append(", text=");
        sb.append(this.f46664f);
        sb.append(")");
        return sb.toString();
    }
}
