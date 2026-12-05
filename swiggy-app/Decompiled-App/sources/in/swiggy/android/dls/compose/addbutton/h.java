package in.swiggy.android.dls.compose.addbutton;

import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44119a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f44121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ItemButtonSize f44122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f44123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Haptic f44124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f44125h;

    public /* synthetic */ h(a aVar, int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, boolean z, Haptic haptic, int i3, int i4) {
        this.f44119a = i4;
        this.b = aVar;
        this.f44120c = i2;
        this.f44121d = qVar;
        this.f44122e = itemButtonSize;
        this.f44123f = z;
        this.f44124g = haptic;
        this.f44125h = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44119a;
        int i3 = this.f44125h;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                n.c(this.b, this.f44120c, this.f44121d, this.f44122e, this.f44123f, this.f44124g, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                p.b(this.b, this.f44120c, this.f44121d, this.f44122e, this.f44123f, this.f44124g, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
