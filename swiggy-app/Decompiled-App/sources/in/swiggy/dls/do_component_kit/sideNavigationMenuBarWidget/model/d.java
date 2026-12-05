package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83213a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f83214c;

    public d(String str, String str2, List list) {
        str.getClass();
        str2.getClass();
        this.f83213a = str;
        this.b = str2;
        this.f83214c = list;
    }

    public static d a(d dVar, ArrayList arrayList) {
        String str = dVar.f83213a;
        String str2 = dVar.b;
        str.getClass();
        str2.getClass();
        return new d(str, str2, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f83213a, dVar.f83213a) && Intrinsics.e(this.b, dVar.b) && this.f83214c.equals(dVar.f83214c);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + l.d(w.b(this.f83213a.hashCode() * 31, 31, this.b), 31, this.f83214c);
    }

    public final String toString() {
        return a1.m(w.w("ParentType(id=", this.f83213a, ", name=", this.b, ", categories="), this.f83214c, ", isSelected=false)");
    }
}
