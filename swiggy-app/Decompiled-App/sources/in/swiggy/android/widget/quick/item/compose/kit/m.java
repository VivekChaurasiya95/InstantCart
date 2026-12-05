package in.swiggy.android.widget.quick.item.compose.kit;

import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f76565f;

    public m(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, l lVar) {
        this.f76562c = str;
        this.f76563d = aVar;
        this.f76564e = aVar2;
        this.f76565f = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f76562c, mVar.f76562c) && Intrinsics.e(this.f76563d, mVar.f76563d) && Intrinsics.e(this.f76564e, mVar.f76564e) && Intrinsics.e(this.f76565f, mVar.f76565f);
    }

    public final int hashCode() {
        return this.f76565f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f76564e, com.swiggy.gandalf.widgets.v2.h.c(this.f76563d, this.f76562c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76564e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76562c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76563d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("QuickItemUiItem(id=", this.f76562c, ", widthDimension=", this.f76563d, ", heightDimension=");
        sbW.append(this.f76564e);
        sbW.append(", data=");
        sbW.append(this.f76565f);
        sbW.append(")");
        return sbW.toString();
    }
}
