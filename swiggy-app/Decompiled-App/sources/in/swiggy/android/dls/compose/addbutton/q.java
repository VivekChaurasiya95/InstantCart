package in.swiggy.android.dls.compose.addbutton;

import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44155a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f44157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f44159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Enum f44160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f44161h;

    public /* synthetic */ q(in.swiggy.android.dls.addbutton.g gVar, int i2, androidx.compose.ui.q qVar, Haptic haptic, String str, int i3, int i4) {
        this.f44159f = gVar;
        this.b = i2;
        this.f44157d = qVar;
        this.f44160g = haptic;
        this.f44161h = str;
        this.f44156c = i3;
        this.f44158e = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44155a;
        Object obj3 = this.f44161h;
        Enum r2 = this.f44160g;
        Object obj4 = this.f44159f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                n.d((in.swiggy.android.dls.addbutton.g) obj4, this.b, this.f44157d, (Haptic) r2, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f44156c | 1), this.f44158e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(this.f44158e | 1);
                int i3 = this.b;
                int i4 = this.f44156c;
                in.swiggy.android.widget.animated.carousel.compose.p.f((in.swiggy.android.widget.animated.carousel.compose.kit.a) obj4, i3, (ThemeColorMode) r2, i4, (Function1) obj3, this.f44157d, (androidx.compose.runtime.m) obj, iT);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ q(in.swiggy.android.widget.animated.carousel.compose.kit.a aVar, int i2, ThemeColorMode themeColorMode, int i3, Function1 function1, androidx.compose.ui.q qVar, int i4) {
        this.f44159f = aVar;
        this.b = i2;
        this.f44160g = themeColorMode;
        this.f44156c = i3;
        this.f44161h = function1;
        this.f44157d = qVar;
        this.f44158e = i4;
    }
}
