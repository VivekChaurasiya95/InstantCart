package in.swiggy.android.tejas.feature.scenefloatingwidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final CTA cta;
    private final c icon;

    @NotNull
    private final String id;

    @NotNull
    private final String label;

    @NotNull
    private final String name;
    private final e text;

    public d(String str, String str2, String str3, c cVar, CTA cta, e eVar) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.id = str;
        this.name = str2;
        this.label = str3;
        this.icon = cVar;
        this.cta = cta;
        this.text = eVar;
    }

    public final CTA a() {
        return this.cta;
    }

    public final c b() {
        return this.icon;
    }

    public final String c() {
        return this.id;
    }

    public final String d() {
        return this.label;
    }

    public final String e() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.id, dVar.id) && Intrinsics.e(this.name, dVar.name) && Intrinsics.e(this.label, dVar.label) && Intrinsics.e(this.icon, dVar.icon) && Intrinsics.e(this.cta, dVar.cta) && Intrinsics.e(this.text, dVar.text);
    }

    public final e f() {
        return this.text;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.id.hashCode() * 31, 31, this.name), 31, this.label);
        c cVar = this.icon;
        int iHashCode = (iB + (cVar == null ? 0 : cVar.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        e eVar = this.text;
        return iHashCode2 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.label;
        c cVar = this.icon;
        CTA cta = this.cta;
        e eVar = this.text;
        StringBuilder sbW = w.w("Item(id=", str, ", name=", str2, ", label=");
        sbW.append(str3);
        sbW.append(", icon=");
        sbW.append(cVar);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", text=");
        sbW.append(eVar);
        sbW.append(")");
        return sbW.toString();
    }
}
