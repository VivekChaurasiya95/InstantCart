package in.swiggy.android.dls.compose.addbutton;

import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44090a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f44092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ItemButtonSize f44093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Haptic f44094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f44095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f44096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f44097i;

    public /* synthetic */ b(a aVar, int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, Haptic haptic, boolean z, int i3, int i4, int i5) {
        this.f44090a = i5;
        this.b = aVar;
        this.f44091c = i2;
        this.f44092d = qVar;
        this.f44093e = itemButtonSize;
        this.f44094f = haptic;
        this.f44095g = z;
        this.f44096h = i3;
        this.f44097i = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44090a;
        int i3 = this.f44096h;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                n.b(this.b, this.f44091c, this.f44092d, this.f44093e, this.f44094f, this.f44095g, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), this.f44097i);
                break;
            default:
                ((Integer) obj2).getClass();
                p.a(this.b, this.f44091c, this.f44092d, this.f44093e, this.f44094f, this.f44095g, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), this.f44097i);
                break;
        }
        return Unit.f87273a;
    }
}
