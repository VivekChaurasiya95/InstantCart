package in.swiggy.android.widget.menu.horizontal.carousel.compose.kit;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f75696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k2 f75697g = new k2(1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l2 f75698h = l2.b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f75699i = "MenuHorizontalCarouselUiItem";

    public c(String str, String str2, String str3, ArrayList arrayList) {
        this.f75693c = str;
        this.f75694d = str2;
        this.f75695e = str3;
        this.f75696f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f75693c, cVar.f75693c) && Intrinsics.e(this.f75694d, cVar.f75694d) && Intrinsics.e(this.f75695e, cVar.f75695e) && Intrinsics.e(this.f75696f, cVar.f75696f);
    }

    public final int hashCode() {
        int iB = w.b(this.f75693c.hashCode() * 31, 31, this.f75694d);
        String str = this.f75695e;
        return this.f75696f.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75699i;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75698h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75693c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f75697g;
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuHorizontalCarouselUiItem(id=", this.f75693c, ", title=", this.f75694d, ", subtitle=");
        sbW.append(this.f75695e);
        sbW.append(", items=");
        sbW.append(this.f75696f);
        sbW.append(")");
        return sbW.toString();
    }
}
