package in.swiggy.android.widget.rdp.footer.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.dls.common_component_kit.model.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f76704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f76705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f76706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThemeColorMode f76707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76709i;

    public c(String str, a aVar, a aVar2, k kVar, ThemeColorMode themeColorMode) {
        k2 k2Var = new k2(1.0f);
        str.getClass();
        themeColorMode.getClass();
        this.f76703c = str;
        this.f76704d = aVar;
        this.f76705e = aVar2;
        this.f76706f = kVar;
        this.f76707g = themeColorMode;
        this.f76708h = k2Var;
        this.f76709i = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f76703c, cVar.f76703c) && Intrinsics.e(this.f76704d, cVar.f76704d) && Intrinsics.e(this.f76705e, cVar.f76705e) && Intrinsics.e(this.f76706f, cVar.f76706f) && this.f76707g == cVar.f76707g && Intrinsics.e(this.f76708h, cVar.f76708h) && Intrinsics.e(this.f76709i, cVar.f76709i);
    }

    public final int hashCode() {
        int iHashCode = this.f76703c.hashCode() * 31;
        a aVar = this.f76704d;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.f76705e;
        int iHashCode3 = (iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        k kVar = this.f76706f;
        return this.f76709i.hashCode() + h.c(this.f76708h, (this.f76707g.hashCode() + ((iHashCode3 + (kVar != null ? kVar.hashCode() : 0)) * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "do_rdp_footer_cta";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76709i;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76703c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76708h;
    }

    public final String toString() {
        return "RdpFooterUiItem(id=" + this.f76703c + ", firstCta=" + this.f76704d + ", secondCta=" + this.f76705e + ", nudge=" + this.f76706f + ", themeColorMode=" + this.f76707g + ", widthDimension=" + this.f76708h + ", heightDimension=" + this.f76709i + ")";
    }
}
