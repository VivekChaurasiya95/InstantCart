package in.swiggy.android.dls.filterchip.dropdown;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends com.facebook.appevents.codeless.i {
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f45058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45059d;

    public g(i iVar, List list, String str) {
        str.getClass();
        this.b = iVar;
        this.f45058c = list;
        this.f45059d = str;
    }

    public static g M(g gVar, i iVar, ArrayList arrayList, int i2) {
        if ((i2 & 1) != 0) {
            iVar = gVar.b;
        }
        List list = arrayList;
        if ((i2 & 2) != 0) {
            list = gVar.f45058c;
        }
        String str = gVar.f45059d;
        gVar.getClass();
        str.getClass();
        return new g(iVar, list, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.b.equals(gVar.b) && this.f45058c.equals(gVar.f45058c) && Intrinsics.e(this.f45059d, gVar.f45059d);
    }

    public final int hashCode() {
        return this.f45059d.hashCode() + androidx.camera.camera2.internal.l.d(this.b.hashCode() * 31, 31, this.f45058c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WithCta(radioGroup=");
        sb.append(this.b);
        sb.append(", checkboxes=");
        sb.append(this.f45058c);
        sb.append(", actionButtonText=");
        return androidx.camera.camera2.internal.l.v(sb, this.f45059d, ")");
    }
}
