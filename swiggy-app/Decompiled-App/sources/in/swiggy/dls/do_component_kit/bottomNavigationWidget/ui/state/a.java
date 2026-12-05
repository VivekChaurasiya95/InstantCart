package in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state;

import androidx.camera.camera2.internal.l;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82441a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f82442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f82443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f82444e;

    public a(List list, int i2, Function2 function2, Function2 function3, g gVar) {
        this.f82441a = list;
        this.b = i2;
        this.f82442c = function2;
        this.f82443d = function3;
        this.f82444e = gVar;
    }

    public static a a(a aVar, ArrayList arrayList, int i2, int i3) {
        List list = arrayList;
        if ((i3 & 1) != 0) {
            list = aVar.f82441a;
        }
        List list2 = list;
        if ((i3 & 2) != 0) {
            i2 = aVar.b;
        }
        return new a(list2, i2, aVar.f82442c, aVar.f82443d, aVar.f82444e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f82441a.equals(aVar.f82441a) && this.b == aVar.b && this.f82442c.equals(aVar.f82442c) && this.f82443d.equals(aVar.f82443d) && Intrinsics.e(this.f82444e, aVar.f82444e);
    }

    public final int hashCode() {
        int iHashCode = (this.f82443d.hashCode() + ((this.f82442c.hashCode() + l.b(this.b, this.f82441a.hashCode() * 31, 31)) * 31)) * 31;
        g gVar = this.f82444e;
        return iHashCode + (gVar == null ? 0 : gVar.hashCode());
    }

    public final String toString() {
        return "BottomBarState(items=" + this.f82441a + ", selectedIndex=" + this.b + ", onTabSelected=" + this.f82442c + ", onTabImpression=" + this.f82443d + ", containerStyle=" + this.f82444e + ")";
    }
}
