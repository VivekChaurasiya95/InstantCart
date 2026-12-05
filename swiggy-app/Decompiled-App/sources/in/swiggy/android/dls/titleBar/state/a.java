package in.swiggy.android.dls.titleBar.state;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.widget.clustercard.di.a {
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f45297c;

    public a(TextColor textColor, o oVar) {
        textColor.getClass();
        this.b = textColor;
        this.f45297c = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && Intrinsics.e(this.f45297c, aVar.f45297c);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45297c.f45308a) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Solid(color=" + this.b + ", shadow=" + this.f45297c + ")";
    }
}
