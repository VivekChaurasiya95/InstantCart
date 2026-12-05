package in.swiggy.android.dls.compose.filterchip.model;

import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.multisizemxn.item.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.commons.utils.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f44267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f44268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f44269g;

    public b(String str, n nVar, String str2, TextColor textColor) {
        str2.getClass();
        this.f44266d = str;
        this.f44267e = nVar;
        this.f44268f = str2;
        this.f44269g = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f44266d, bVar.f44266d) && Intrinsics.e(this.f44267e, bVar.f44267e) && Intrinsics.e(this.f44268f, bVar.f44268f) && this.f44269g == bVar.f44269g;
    }

    public final int hashCode() {
        String str = this.f44266d;
        int iB = w.b((this.f44267e.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.f44268f);
        TextColor textColor = this.f44269g;
        return iB + (textColor != null ? textColor.hashCode() : 0);
    }

    public final String toString() {
        return "InlineWithLogo(label=" + this.f44266d + ", logo=" + this.f44267e + ", logoDescription=" + this.f44268f + ", color=" + this.f44269g + ")";
    }
}
