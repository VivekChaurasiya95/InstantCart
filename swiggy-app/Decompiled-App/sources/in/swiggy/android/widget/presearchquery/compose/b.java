package in.swiggy.android.widget.presearchquery.compose;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76145a;
    public final a b;

    public b(String str, a aVar) {
        str.getClass();
        this.f76145a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        Object obj2 = 1;
        if (this != obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!Intrinsics.e(this.f76145a, bVar.f76145a) || !this.b.equals(bVar.b) || !obj2.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Integer num = 1;
        return defpackage.w.c((num.hashCode() + ((this.b.hashCode() + (this.f76145a.hashCode() * 31)) * 31)) * 31, 961, true);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GradientInlineChipUiModel(label=");
        sb.append(this.f76145a);
        sb.append(", filterType=");
        sb.append(this.b);
        sb.append(", borderWidth=");
        return a1.l(sb, 1, ", isBorderWithGradient=true, prefixIconUrl=null, suffixIconUrl=null)");
    }
}
