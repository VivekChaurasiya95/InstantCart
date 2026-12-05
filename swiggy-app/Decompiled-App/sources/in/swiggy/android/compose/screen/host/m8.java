package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class m8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35242a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35246f;

    public m8(List list, int i2, boolean z, boolean z2, int i3, int i4) {
        list.getClass();
        this.f35242a = list;
        this.b = i2;
        this.f35243c = z;
        this.f35244d = z2;
        this.f35245e = i3;
        this.f35246f = i4;
    }

    public static m8 a(m8 m8Var, ArrayList arrayList, int i2, boolean z, boolean z2, int i3, int i4, int i5) {
        List list = arrayList;
        if ((i5 & 1) != 0) {
            list = m8Var.f35242a;
        }
        List list2 = list;
        if ((i5 & 2) != 0) {
            i2 = m8Var.b;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            z = m8Var.f35243c;
        }
        boolean z3 = z;
        if ((i5 & 8) != 0) {
            z2 = m8Var.f35244d;
        }
        boolean z4 = z2;
        if ((i5 & 16) != 0) {
            i3 = m8Var.f35245e;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = m8Var.f35246f;
        }
        m8Var.getClass();
        list2.getClass();
        return new m8(list2, i6, z3, z4, i7, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) obj;
        return Intrinsics.e(this.f35242a, m8Var.f35242a) && this.b == m8Var.b && this.f35243c == m8Var.f35243c && this.f35244d == m8Var.f35244d && this.f35245e == m8Var.f35245e && this.f35246f == m8Var.f35246f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35246f) + androidx.camera.camera2.internal.l.b(this.f35245e, defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.b, this.f35242a.hashCode() * 31, 31), 31, this.f35243c), 31, this.f35244d), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuBrandPagesUiState(stories=");
        sb.append(this.f35242a);
        sb.append(", currentStoryIndex=");
        sb.append(this.b);
        sb.append(", isMenuRevealed=");
        com.airbnb.lottie.compose.a.A(sb, this.f35243c, ", isPlaying=", this.f35244d, ", completeHeaderHeightPx=");
        return androidx.compose.ui.unit.a.h(this.f35245e, this.f35246f, ", restaurantCardHeightPx=", ")", sb);
    }

    public m8(int i2, ArrayList arrayList) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : arrayList, 0, false, false, 0, 0);
    }
}
