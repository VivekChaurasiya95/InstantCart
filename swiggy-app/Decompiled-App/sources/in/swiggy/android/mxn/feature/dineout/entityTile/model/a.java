package in.swiggy.android.mxn.feature.dineout.entityTile.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f58492a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f58493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f58494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f58495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f58496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f58497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThemeType f58498h;

    public a(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, DoTextInfoV2 doTextInfoV4, DoTextInfoV2 doTextInfoV5, DoTextInfoV2 doTextInfoV6, List list, e eVar, ThemeType themeType) {
        list.getClass();
        themeType.getClass();
        this.f58492a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f58493c = doTextInfoV4;
        this.f58494d = doTextInfoV5;
        this.f58495e = doTextInfoV6;
        this.f58496f = list;
        this.f58497g = eVar;
        this.f58498h = themeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f58492a.equals(aVar.f58492a) && this.b.equals(aVar.b) && this.f58493c.equals(aVar.f58493c) && this.f58494d.equals(aVar.f58494d) && this.f58495e.equals(aVar.f58495e) && Intrinsics.e(this.f58496f, aVar.f58496f) && Intrinsics.e(this.f58497g, aVar.f58497g) && this.f58498h == aVar.f58498h;
    }

    public final int hashCode() {
        int iD = l.d(n0.a(this.f58495e, n0.a(this.f58494d, n0.a(this.f58493c, n0.a(this.b, this.f58492a.hashCode() * 31, 31), 31), 31), 31), 31, this.f58496f);
        e eVar = this.f58497g;
        return this.f58498h.hashCode() + ((iD + (eVar == null ? 0 : eVar.hashCode())) * 31);
    }

    public final String toString() {
        return "LargeEntityTileDataModel(primaryText=" + this.f58492a + ", secondaryText=" + this.b + ", complementarySecondaryText=" + this.f58493c + ", tertiaryText=" + this.f58494d + ", complementaryTertiaryText=" + this.f58495e + ", textContainerGradient=" + this.f58496f + ", imageData=" + this.f58497g + ", themeType=" + this.f58498h + ")";
    }
}
