package in.swiggy.android.accounts.components.ui.header;

import androidx.compose.ui.graphics.a0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.widget.compose.kit.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29457a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f29460e;

    public /* synthetic */ l(androidx.compose.ui.q qVar, int i2, a0 a0Var, float f2, int i3) {
        this.f29457a = 2;
        this.f29460e = qVar;
        this.f29459d = i2;
        this.f29458c = a0Var;
        this.b = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29457a;
        int i3 = this.f29459d;
        float f2 = this.b;
        Object obj3 = this.f29458c;
        Object obj4 = this.f29460e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                g.d((in.swiggy.android.accounts.components.data.header.f) obj4, this.b, (Haptic) obj3, (androidx.compose.runtime.m) obj, iT, this.f29459d);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                t.h((in.swiggy.android.accounts.components.data.header.n) obj4, this.b, (Haptic) obj3, (androidx.compose.runtime.m) obj, iT2, this.f29459d);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.dls.compose.addbutton.n.h((androidx.compose.ui.q) obj4, this.f29459d, (a0) obj3, this.b, (androidx.compose.runtime.m) obj, iT3);
                break;
            case 3:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.deal.and.offer.compose.r.t((in.swiggy.android.widget.deal.and.offer.compose.kit.t) obj4, f2, (y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.entity.masthead.compose.m.q((androidx.compose.ui.graphics.painter.c) obj4, f2, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.cross.sell.compose.i.o((in.swiggy.android.widget.menu.cross.sell.compose.kit.m) obj4, f2, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.primary.filters.compose.l.e((in.swiggy.android.widget.primary.filters.compose.kit.d) obj4, f2, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                androidx.transition.h.r((in.swiggy.android.widget.staggered.grid.compose.kit.h) obj4, f2, (y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l(in.swiggy.android.accounts.dataModel.d dVar, float f2, Haptic haptic, int i2, int i3, int i4) {
        this.f29457a = i4;
        this.f29460e = dVar;
        this.b = f2;
        this.f29458c = haptic;
        this.f29459d = i3;
    }

    public /* synthetic */ l(Object obj, float f2, Object obj2, int i2, int i3) {
        this.f29457a = i3;
        this.f29460e = obj;
        this.b = f2;
        this.f29458c = obj2;
        this.f29459d = i2;
    }
}
