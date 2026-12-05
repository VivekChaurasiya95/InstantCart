package in.swiggy.android.widget.menu.reorder.compose;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l2 f75797g;

    public m(String str, int i2, String str2) {
        str2.getClass();
        this.f75793c = str;
        this.f75794d = i2;
        this.f75795e = str2;
        this.f75796f = "MenuReorderFooterUiItem";
        this.f75797g = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f75793c, mVar.f75793c) && this.f75794d == mVar.f75794d && Intrinsics.e(this.f75795e, mVar.f75795e);
    }

    public final int hashCode() {
        return this.f75795e.hashCode() + androidx.camera.camera2.internal.l.b(this.f75794d, this.f75793c.hashCode() * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75796f;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75797g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75793c;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(androidx.activity.a.r(this.f75794d, "MenuReorderFooterUiItem(id=", this.f75793c, ", count=", ", label="), this.f75795e, ")");
    }
}
