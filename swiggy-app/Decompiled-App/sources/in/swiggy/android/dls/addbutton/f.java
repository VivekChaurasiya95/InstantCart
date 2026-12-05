package in.swiggy.android.dls.addbutton;

import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f43948a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f43949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f43950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ThemeColorMode f43952f;

    public f(Function0 function0, Function0 function1, Function0 function2, String str, int i2, ThemeColorMode themeColorMode, int i3) {
        i2 = (i3 & 16) != 0 ? 0 : i2;
        themeColorMode = (i3 & 64) != 0 ? null : themeColorMode;
        function0.getClass();
        function1.getClass();
        this.f43948a = function0;
        this.b = function1;
        this.f43949c = function2;
        this.f43950d = str;
        this.f43951e = i2;
        this.f43952f = themeColorMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f43948a, fVar.f43948a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f43949c, fVar.f43949c) && Intrinsics.e(this.f43950d, fVar.f43950d) && this.f43951e == fVar.f43951e && this.f43952f == fVar.f43952f;
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.b, this.f43948a.hashCode() * 31, 31);
        Function0 function0 = this.f43949c;
        int iHashCode = (iE + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str = this.f43950d;
        int iB = androidx.camera.camera2.internal.l.b(this.f43951e, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 961);
        ThemeColorMode themeColorMode = this.f43952f;
        return iB + (themeColorMode != null ? themeColorMode.hashCode() : 0);
    }

    public final String toString() {
        return "AddItemButtonDataModel(onIncrementClick=" + this.f43948a + ", onDecrementClick=" + this.b + ", onCartClick=" + this.f43949c + ", helperText=" + this.f43950d + ", initialValue=" + this.f43951e + ", lottieData=null, buttonTheme=" + this.f43952f + ")";
    }
}
