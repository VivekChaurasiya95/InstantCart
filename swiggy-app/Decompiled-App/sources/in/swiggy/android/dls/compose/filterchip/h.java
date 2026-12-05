package in.swiggy.android.dls.compose.filterchip;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.instamart.discovery.landing.compose.screen.d0;
import in.swiggy.android.widget.stacked.widget.compose.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44257a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f44258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f44259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44260e;

    public /* synthetic */ h(boolean z, boolean z2, q qVar, int i2) {
        this.f44257a = 1;
        this.b = z;
        this.f44258c = z2;
        this.f44260e = qVar;
        this.f44259d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44257a;
        int i3 = this.f44259d;
        boolean z = this.f44258c;
        boolean z2 = this.b;
        Object obj3 = this.f44260e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.griddishfirst.view.di.a.e((String) obj3, z2, z, (m) obj, j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                d0.d(z2, z, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                v.i((in.swiggy.android.widget.stacked.widget.compose.kit.g) obj3, z2, z, (m) obj, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h(int i2, int i3, Object obj, boolean z, boolean z2) {
        this.f44257a = i3;
        this.f44260e = obj;
        this.b = z;
        this.f44258c = z2;
        this.f44259d = i2;
    }
}
