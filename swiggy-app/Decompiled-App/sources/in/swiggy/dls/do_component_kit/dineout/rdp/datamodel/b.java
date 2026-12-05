package in.swiggy.dls.do_component_kit.dineout.rdp.datamodel;

import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.l;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f82757a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardThemeColor f82759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CardThemeColor f82760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f82761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f82762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CornerRadius f82763h;

    public b(ArrayList arrayList, int i2, int i3, CardThemeColor cardThemeColor, CardThemeColor cardThemeColor2, int i4, l lVar, CornerRadius cornerRadius) {
        cardThemeColor.getClass();
        cardThemeColor2.getClass();
        this.f82757a = arrayList;
        this.b = i2;
        this.f82758c = i3;
        this.f82759d = cardThemeColor;
        this.f82760e = cardThemeColor2;
        this.f82761f = i4;
        this.f82762g = lVar;
        this.f82763h = cornerRadius;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f82757a.equals(bVar.f82757a) && this.b == bVar.b && this.f82758c == bVar.f82758c && this.f82759d == bVar.f82759d && this.f82760e == bVar.f82760e && this.f82761f == bVar.f82761f && this.f82762g.equals(bVar.f82762g) && this.f82763h.equals(bVar.f82763h);
    }

    public final int hashCode() {
        return this.f82763h.hashCode() + ((this.f82762g.hashCode() + androidx.camera.camera2.internal.l.b(this.f82761f, (this.f82760e.hashCode() + ((this.f82759d.hashCode() + androidx.camera.camera2.internal.l.b(this.f82758c, androidx.camera.camera2.internal.l.b(this.b, this.f82757a.hashCode() * 31, 31), 31)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "DineoutRestaurantHighlightDataModelV2(contents=" + this.f82757a + ", rows=" + this.b + ", cols=" + this.f82758c + ", backgroundColor=" + this.f82759d + ", borderColor=" + this.f82760e + ", borderWidth=" + this.f82761f + ", widgetPadding=" + this.f82762g + ", cornerRadius=" + this.f82763h + ")";
    }
}
