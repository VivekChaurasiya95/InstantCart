package in.swiggy.android.widget.restaurant.highlights.compose.kit;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f77300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f77301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CardThemeColor f77302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CardThemeColor f77303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f77304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f77305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f77306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ThemeColorMode f77307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f77308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f77309m;

    public f(String str, ArrayList arrayList, int i2, CardThemeColor cardThemeColor, CardThemeColor cardThemeColor2, float f2, a aVar, b bVar, ThemeColorMode themeColorMode) {
        k2 k2Var = new k2(1.0f);
        cardThemeColor.getClass();
        cardThemeColor2.getClass();
        themeColorMode.getClass();
        this.f77299c = str;
        this.f77300d = arrayList;
        this.f77301e = i2;
        this.f77302f = cardThemeColor;
        this.f77303g = cardThemeColor2;
        this.f77304h = f2;
        this.f77305i = aVar;
        this.f77306j = bVar;
        this.f77307k = themeColorMode;
        this.f77308l = k2Var;
        this.f77309m = l2.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f77299c, fVar.f77299c) && Intrinsics.e(this.f77300d, fVar.f77300d) && this.f77301e == fVar.f77301e && this.f77302f == fVar.f77302f && this.f77303g == fVar.f77303g && Float.compare(this.f77304h, fVar.f77304h) == 0 && Intrinsics.e(this.f77305i, fVar.f77305i) && Intrinsics.e(this.f77306j, fVar.f77306j) && this.f77307k == fVar.f77307k && Intrinsics.e(this.f77308l, fVar.f77308l) && Intrinsics.e(this.f77309m, fVar.f77309m);
    }

    public final int hashCode() {
        return this.f77309m.hashCode() + h.c(this.f77308l, (this.f77307k.hashCode() + ((this.f77306j.hashCode() + ((this.f77305i.hashCode() + a1.c(this.f77304h, (this.f77303g.hashCode() + ((this.f77302f.hashCode() + l.b(this.f77301e, androidx.activity.a.c(this.f77300d, this.f77299c.hashCode() * 31, 31), 31)) * 31)) * 31, 31)) * 31)) * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "do_restaurant_highlights_v2";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f77309m;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77299c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77308l;
    }

    public final String toString() {
        return "RestaurantHighlightsV2UiItem(id=" + this.f77299c + ", items=" + this.f77300d + ", rowCount=" + this.f77301e + ", backgroundColor=" + this.f77302f + ", borderColor=" + this.f77303g + ", borderWidthDp=" + this.f77304h + ", cornerRadiusDp=" + this.f77305i + ", paddingDp=" + this.f77306j + ", themeColorMode=" + this.f77307k + ", widthDimension=" + this.f77308l + ", heightDimension=" + this.f77309m + ")";
    }
}
