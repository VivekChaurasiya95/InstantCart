package in.swiggy.android.dls.compose.addbutton;

import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f44081a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f44082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f44084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ItemEmphasis f44085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThemeColorMode f44086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f44087h;

    public a(Function0 function0, Function0 function1, Function0 function2, String str, int i2, ItemEmphasis itemEmphasis, ThemeColorMode themeColorMode, boolean z, int i3) {
        i2 = (i3 & 16) != 0 ? 0 : i2;
        itemEmphasis = (i3 & 32) != 0 ? ItemEmphasis.HIGH : itemEmphasis;
        themeColorMode = (i3 & 64) != 0 ? null : themeColorMode;
        z = (i3 & 128) != 0 ? true : z;
        function0.getClass();
        function1.getClass();
        itemEmphasis.getClass();
        this.f44081a = function0;
        this.b = function1;
        this.f44082c = function2;
        this.f44083d = str;
        this.f44084e = i2;
        this.f44085f = itemEmphasis;
        this.f44086g = themeColorMode;
        this.f44087h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f44081a, aVar.f44081a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f44082c, aVar.f44082c) && Intrinsics.e(this.f44083d, aVar.f44083d) && this.f44084e == aVar.f44084e && this.f44085f == aVar.f44085f && this.f44086g == aVar.f44086g && this.f44087h == aVar.f44087h;
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.b, this.f44081a.hashCode() * 31, 31);
        Function0 function0 = this.f44082c;
        int iHashCode = (iE + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str = this.f44083d;
        int iHashCode2 = (this.f44085f.hashCode() + androidx.camera.camera2.internal.l.b(this.f44084e, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31;
        ThemeColorMode themeColorMode = this.f44086g;
        return Boolean.hashCode(this.f44087h) + ((iHashCode2 + (themeColorMode != null ? themeColorMode.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AddItemButtonDataModel(onIncrementClick=" + this.f44081a + ", onDecrementClick=" + this.b + ", onCartClick=" + this.f44082c + ", helperText=" + this.f44083d + ", initialValue=" + this.f44084e + ", emphasis=" + this.f44085f + ", buttonTheme=" + this.f44086g + ", shouldDropShadow=" + this.f44087h + ")";
    }
}
