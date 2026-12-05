package in.swiggy.android.widget.menu.header.compose.kit;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f75522a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f75523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuHeaderGradientDirection f75524d;

    public g(ArrayList arrayList, String str, List list, MenuHeaderGradientDirection menuHeaderGradientDirection) {
        list.getClass();
        menuHeaderGradientDirection.getClass();
        this.f75522a = arrayList;
        this.b = str;
        this.f75523c = list;
        this.f75524d = menuHeaderGradientDirection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f75522a.equals(gVar.f75522a) && this.b.equals(gVar.b) && Intrinsics.e(this.f75523c, gVar.f75523c) && this.f75524d == gVar.f75524d;
    }

    public final int hashCode() {
        return this.f75524d.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(this.f75522a.hashCode() * 31, 31, this.b), 31, this.f75523c);
    }

    public final String toString() {
        return "MenuHeaderChinUiData(tokens=" + this.f75522a + ", badgeImageId=" + this.b + ", gradientColors=" + this.f75523c + ", gradientDirection=" + this.f75524d + ")";
    }
}
