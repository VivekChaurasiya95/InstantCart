package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f69926a;
    public final GridEntity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f69927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f69928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeCategories f69929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w0 f69930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f69931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f69932h;

    public m(h hVar, GridEntity gridEntity, Map map, List list, ThemeCategories themeCategories, w0 w0Var, boolean z, int i2) {
        themeCategories = (i2 & 16) != 0 ? ThemeCategories.THEME_DEFAULT : themeCategories;
        w0Var = (i2 & 32) != 0 ? null : w0Var;
        z = (i2 & 64) != 0 ? false : z;
        Function0 function0 = hVar.f69887l;
        map.getClass();
        list.getClass();
        themeCategories.getClass();
        function0.getClass();
        this.f69926a = hVar;
        this.b = gridEntity;
        this.f69927c = map;
        this.f69928d = list;
        this.f69929e = themeCategories;
        this.f69930f = w0Var;
        this.f69931g = z;
        this.f69932h = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f69926a, mVar.f69926a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f69927c, mVar.f69927c) && Intrinsics.e(this.f69928d, mVar.f69928d) && this.f69929e == mVar.f69929e && Intrinsics.e(this.f69930f, mVar.f69930f) && this.f69931g == mVar.f69931g && Intrinsics.e(this.f69932h, mVar.f69932h);
    }

    public final int hashCode() {
        int iHashCode = (this.f69929e.hashCode() + androidx.camera.camera2.internal.l.d(androidx.activity.a.d(this.f69927c, (this.b.hashCode() + (this.f69926a.hashCode() * 31)) * 31, 31), 31, this.f69928d)) * 31;
        w0 w0Var = this.f69930f;
        return Boolean.hashCode(false) + androidx.activity.a.e(this.f69932h, defpackage.w.c((iHashCode + (w0Var == null ? 0 : w0Var.hashCode())) * 31, 31, this.f69931g), 31);
    }

    public final String toString() {
        return "GridEntityFactoryParams(parentWidgetParams=" + this.f69926a + ", gridEntity=" + this.b + ", extras=" + this.f69927c + ", sharedProducts=" + this.f69928d + ", themeCategories=" + this.f69929e + ", stackedAnalyticsContext=" + this.f69930f + ", forceAdaptiveFavourite=" + this.f69931g + ", timerOwnerIsActive=" + this.f69932h + ", isStackedContainer=false)";
    }
}
