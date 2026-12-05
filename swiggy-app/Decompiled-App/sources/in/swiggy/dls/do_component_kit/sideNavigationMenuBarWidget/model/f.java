package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model;

import in.swiggy.android.commonsui.utils.dls.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f83216a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f83217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f83218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f83219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f83220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f83221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function2 f83222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f83223i;

    public f(List list, g gVar, g gVar2, e eVar, j jVar, in.swiggy.android.dls.imageloading.g gVar3, Function1 function1, Function2 function2, Function1 function3) {
        jVar.getClass();
        this.f83216a = list;
        this.b = gVar;
        this.f83217c = gVar2;
        this.f83218d = eVar;
        this.f83219e = jVar;
        this.f83220f = gVar3;
        this.f83221g = function1;
        this.f83222h = function2;
        this.f83223i = function3;
    }

    public static f a(f fVar, ArrayList arrayList) {
        g gVar = fVar.b;
        g gVar2 = fVar.f83217c;
        e eVar = fVar.f83218d;
        j jVar = fVar.f83219e;
        in.swiggy.android.dls.imageloading.g gVar3 = fVar.f83220f;
        fVar.getClass();
        Function1 function1 = fVar.f83221g;
        Function2 function2 = fVar.f83222h;
        Function1 function3 = fVar.f83223i;
        fVar.getClass();
        jVar.getClass();
        return new f(arrayList, gVar, gVar2, eVar, jVar, gVar3, function1, function2, function3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f83216a.equals(fVar.f83216a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f83217c, fVar.f83217c) && Intrinsics.e(this.f83218d, fVar.f83218d) && Intrinsics.e(this.f83219e, fVar.f83219e) && this.f83220f.equals(fVar.f83220f) && this.f83221g.equals(fVar.f83221g) && this.f83222h.equals(fVar.f83222h) && this.f83223i.equals(fVar.f83223i);
    }

    public final int hashCode() {
        int iHashCode = this.f83216a.hashCode() * 31;
        g gVar = this.b;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        g gVar2 = this.f83217c;
        int iHashCode3 = (iHashCode2 + (gVar2 == null ? 0 : gVar2.hashCode())) * 31;
        e eVar = this.f83218d;
        return this.f83223i.hashCode() + ((this.f83222h.hashCode() + androidx.activity.a.b((this.f83220f.hashCode() + ((this.f83219e.hashCode() + ((iHashCode3 + (eVar != null ? eVar.hashCode() : 0)) * 31)) * 31)) * 961, 31, this.f83221g)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SideNavigationDataModel(parentTypes=");
        sb.append(this.f83216a);
        sb.append(", selectedStrokeConfig=");
        sb.append(this.b);
        sb.append(", unselectedStrokeConfig=");
        sb.append(this.f83217c);
        sb.append(", containerStyle=");
        sb.append(this.f83218d);
        sb.append(", imageUrlBuilder=");
        sb.append(this.f83219e);
        sb.append(", imageLoader=");
        sb.append(this.f83220f);
        sb.append(", analytics=null, onCategoryClick=");
        sb.append(this.f83221g);
        sb.append(", onParentTypeImpression=");
        sb.append(this.f83222h);
        sb.append(", onCategoriesVisible=");
        return androidx.activity.a.q(sb, this.f83223i, ")");
    }
}
