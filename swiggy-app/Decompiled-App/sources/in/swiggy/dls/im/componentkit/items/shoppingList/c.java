package in.swiggy.dls.im.componentkit.items.shoppingList;

import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84012a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f84014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f84015e;

    public c(String str, String str2, boolean z, Function0 function0, boolean z2) {
        str.getClass();
        str2.getClass();
        this.f84012a = str;
        this.b = str2;
        this.f84013c = z;
        this.f84014d = function0;
        this.f84015e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f84012a, cVar.f84012a) && Intrinsics.e(this.b, cVar.b) && this.f84013c == cVar.f84013c && this.f84014d.equals(cVar.f84014d) && this.f84015e == cVar.f84015e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f84015e) + androidx.activity.a.e(this.f84014d, w.c(w.b(this.f84012a.hashCode() * 31, 31, this.b), 31, this.f84013c), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SelectButton(selectText=", this.f84012a, ", selectedText=", this.b, ", isSelected=");
        sbW.append(this.f84013c);
        sbW.append(", onSelectClick=");
        sbW.append(this.f84014d);
        sbW.append(", isMultipleVariantsAvailable=");
        return w.q(sbW, this.f84015e, ")");
    }
}
