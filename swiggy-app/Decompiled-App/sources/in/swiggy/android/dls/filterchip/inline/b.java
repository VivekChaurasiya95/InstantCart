package in.swiggy.android.dls.filterchip.inline;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.nux.loginlimit.h {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.utils.f f45095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f45097e;

    public b(String str, in.swiggy.android.swiggylynx.utils.f fVar, String str2, TextColor textColor) {
        str2.getClass();
        this.b = str;
        this.f45095c = fVar;
        this.f45096d = str2;
        this.f45097e = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f45095c, bVar.f45095c) && Intrinsics.e(this.f45096d, bVar.f45096d) && this.f45097e == bVar.f45097e;
    }

    public final int hashCode() {
        String str = this.b;
        int iB = defpackage.w.b((this.f45095c.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.f45096d);
        TextColor textColor = this.f45097e;
        return iB + (textColor != null ? textColor.hashCode() : 0);
    }

    public final String toString() {
        return "InlineWithLogo(label=" + this.b + ", logo=" + this.f45095c + ", logoDescription=" + this.f45096d + ", color=" + this.f45097e + ")";
    }
}
