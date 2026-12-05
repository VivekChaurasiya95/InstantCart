package in.swiggy.dls.do_component_kit.toptoolbarwidget.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dodigitalmenu.viewmodel.w0;
import in.swiggy.android.dodigitalmenu.viewmodel.x0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83238a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f83239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f83240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f83241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w0 f83242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x0 f83243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w0 f83244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x0 f83245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w0 f83246j;

    public c(String str, a aVar, List list, h hVar, g gVar, w0 w0Var, x0 x0Var, w0 w0Var2, x0 x0Var2, w0 w0Var3) {
        list.getClass();
        hVar.getClass();
        gVar.getClass();
        this.f83238a = str;
        this.b = aVar;
        this.f83239c = list;
        this.f83240d = hVar;
        this.f83241e = gVar;
        this.f83242f = w0Var;
        this.f83243g = x0Var;
        this.f83244h = w0Var2;
        this.f83245i = x0Var2;
        this.f83246j = w0Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return Intrinsics.e(this.f83238a, cVar.f83238a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f83239c, cVar.f83239c) && Intrinsics.e(this.f83240d, cVar.f83240d) && Intrinsics.e(this.f83241e, cVar.f83241e) && this.f83242f == cVar.f83242f && this.f83243g == cVar.f83243g && this.f83244h == cVar.f83244h && this.f83245i == cVar.f83245i && this.f83246j == cVar.f83246j;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f83238a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        a aVar = this.b;
        return this.f83246j.hashCode() + ((this.f83245i.hashCode() + ((this.f83244h.hashCode() + ((this.f83243g.hashCode() + ((this.f83242f.hashCode() + ((this.f83241e.hashCode() + ((this.f83240d.hashCode() + l.d((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31, 31, this.f83239c)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TopToolbarDataModel(ctaLabel=" + this.f83238a + ", ctaIcon=" + this.b + ", popupItems=" + this.f83239c + ", imageUrlBuilder=" + this.f83240d + ", imageLoader=" + this.f83241e + ", onCtaClick=" + this.f83242f + ", onPopupItemClick=" + this.f83243g + ", onCloseClick=" + this.f83244h + ", onPopupItemImpression=" + this.f83245i + ", onCtaImpression=" + this.f83246j + ")";
    }
}
