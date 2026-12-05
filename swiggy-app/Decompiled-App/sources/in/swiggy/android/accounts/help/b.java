package in.swiggy.android.accounts.help;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29616a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f29618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f29619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IconColor f29620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f29621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f29622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f29624j;

    public b(boolean z, String str, boolean z2, boolean z3, ThemeType themeType, Function0 function0, Function0 function1, ObservableInt observableInt) {
        IconColor iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        boolean z4 = false;
        a aVar = new a(observableInt, 0);
        themeType.getClass();
        function0.getClass();
        observableInt.getClass();
        iconColor.getClass();
        this.f29616a = z;
        this.b = z2;
        this.f29617c = z3;
        this.f29618d = function0;
        this.f29619e = function1;
        this.f29620f = iconColor;
        this.f29621g = aVar;
        this.f29622h = new ObservableField(themeType);
        if (str != null && !str.equals("0")) {
            z4 = true;
        }
        this.f29623i = z4;
        this.f29624j = str == null ? "" : str;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
