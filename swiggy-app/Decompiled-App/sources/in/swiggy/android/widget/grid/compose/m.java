package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71661a;
    public final in.swiggy.android.widget.griddishfirst.view.di.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71663d;

    public m(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str2) {
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f71661a = str;
        this.b = aVar;
        this.f71662c = aVar2;
        this.f71663d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f71661a, mVar.f71661a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f71662c, mVar.f71662c) && this.f71663d.equals(mVar.f71663d);
    }

    public final int hashCode() {
        return this.f71663d.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f71662c, com.swiggy.gandalf.widgets.v2.h.c(this.b, this.f71661a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = in.swiggy.android.dagger.n0.w("GridChildLayoutHint(id=", this.f71661a, ", widthDimension=", this.b, ", heightDimension=");
        sbW.append(this.f71662c);
        sbW.append(", contentType=");
        sbW.append(this.f71663d);
        sbW.append(")");
        return sbW.toString();
    }
}
