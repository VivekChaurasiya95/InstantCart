package in.swiggy.android.search.navigation.tabs.compose;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63397a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f63398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f63399d;

    public c(String str, String str2, TextColor textColor, TextColor textColor2) {
        str.getClass();
        str2.getClass();
        textColor.getClass();
        textColor2.getClass();
        this.f63397a = str;
        this.b = str2;
        this.f63398c = textColor;
        this.f63399d = textColor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f63397a, cVar.f63397a) && Intrinsics.e(this.b, cVar.b) && this.f63398c == cVar.f63398c && this.f63399d == cVar.f63399d;
    }

    public final int hashCode() {
        return this.f63399d.hashCode() + x0.c(this.f63398c, w.b(this.f63397a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SimpleSearchNavigationTab(rawId=", this.f63397a, ", title=", this.b, ", selectedTextColor=");
        sbW.append(this.f63398c);
        sbW.append(", unselectedTextColor=");
        sbW.append(this.f63399d);
        sbW.append(")");
        return sbW.toString();
    }
}
