package in.swiggy.dls.im.componentkit.models;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f84229a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f84232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f84233f;

    public j(List list, i iVar, int i2, int i3, int i4, int i5) {
        list.getClass();
        this.f84229a = list;
        this.b = iVar;
        this.f84230c = i2;
        this.f84231d = i3;
        this.f84232e = i4;
        this.f84233f = i5;
    }

    public static j a(j jVar, ArrayList arrayList, i iVar) {
        int i2 = jVar.f84230c;
        int i3 = jVar.f84231d;
        int i4 = jVar.f84232e;
        int i5 = jVar.f84233f;
        jVar.getClass();
        return new j(arrayList, iVar, i2, i3, i4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f84229a, jVar.f84229a) && Intrinsics.e(this.b, jVar.b) && this.f84230c == jVar.f84230c && this.f84231d == jVar.f84231d && this.f84232e == jVar.f84232e && this.f84233f == jVar.f84233f;
    }

    public final int hashCode() {
        int iHashCode = this.f84229a.hashCode() * 31;
        i iVar = this.b;
        return Integer.hashCode(this.f84233f) + l.b(this.f84232e, l.b(this.f84231d, l.b(this.f84230c, (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SwiggyFlowDataModel(items=");
        sb.append(this.f84229a);
        sb.append(", overflowContainerData=");
        sb.append(this.b);
        sb.append(", maxWidth=");
        l.B(this.f84230c, this.f84231d, ", itemSpacing=", ", lineSpacing=", sb);
        return androidx.compose.ui.unit.a.h(this.f84232e, this.f84233f, ", maxLines=", ")", sb);
    }

    public /* synthetic */ j(List list, i iVar, int i2, int i3, int i4) {
        this(list, (i4 & 2) != 0 ? null : iVar, i2, i3, 0, 1);
    }
}
