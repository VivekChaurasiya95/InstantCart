package in.swiggy.dls.common_component_kit.model;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79648a;
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f79649c;

    public h(in.swiggy.android.dls.imageloading.e eVar, TextColor textColor, String str) {
        this.f79648a = str;
        this.b = eVar;
        this.f79649c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f79648a.equals(hVar.f79648a) && this.b.equals(hVar.b) && this.f79649c == hVar.f79649c;
    }

    public final int hashCode() {
        int iA = o6.a(this.f79648a.hashCode() * 31, 31, this.b);
        TextColor textColor = this.f79649c;
        return iA + (textColor == null ? 0 : textColor.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DoLogoCtx(title=");
        sb.append(this.f79648a);
        sb.append(", logo=");
        sb.append(this.b);
        sb.append(", color=");
        return o6.p(sb, this.f79649c, ")");
    }
}
