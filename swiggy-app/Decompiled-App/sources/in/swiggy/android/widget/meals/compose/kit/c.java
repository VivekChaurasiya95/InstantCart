package in.swiggy.android.widget.meals.compose.kit;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.layout.c0;
import in.swiggy.android.widget.compose.kit.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74885a;
    public final c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74886c;

    public c(String str, c0 c0Var, String str2) {
        str.getClass();
        c0Var.getClass();
        str2.getClass();
        this.f74885a = str;
        this.b = c0Var;
        this.f74886c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f74885a, cVar.f74885a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f74886c, cVar.f74886c);
    }

    public final int hashCode() {
        return this.f74886c.hashCode() + ((this.b.hashCode() + (this.f74885a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MealTooltipAnchorHostEvent(tooltipId=");
        sb.append(this.f74885a);
        sb.append(", anchorCoordinates=");
        sb.append(this.b);
        sb.append(", screenName=");
        return l.v(sb, this.f74886c, ")");
    }
}
