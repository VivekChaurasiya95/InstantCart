package in.swiggy.address.v5.ui.map;

import androidx.compose.ui.graphics.z0;
import in.swiggy.android.dish.dishviewmodels.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29161a = 4;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f29162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f29165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f29166g;

    public /* synthetic */ f(float f2, float f3, int i2, androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, int i3) {
        this.b = f2;
        this.f29162c = f3;
        this.f29163d = i2;
        this.f29165f = qVar;
        this.f29166g = fVar;
        this.f29164e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29161a;
        int i3 = this.f29163d;
        Object obj3 = this.f29166g;
        Object obj4 = this.f29165f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                float f2 = this.b;
                c.b(f2, (androidx.compose.ui.q) obj4, this.f29162c, (z0) obj3, (androidx.compose.runtime.m) obj, iT, this.f29164e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                float f3 = this.b;
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.m(f3, (Float) obj4, (androidx.compose.ui.unit.g) obj3, this.f29162c, (androidx.compose.runtime.m) obj, iT2, this.f29164e);
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.foodcartcommons.services.c.b((String) obj4, this.b, this.f29162c, (androidx.compose.ui.layout.p) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), this.f29164e);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                float f4 = this.b;
                in.swiggy.android.widget.menu.cross.sell.compose.i.h((String) obj3, f4, (androidx.compose.ui.q) obj4, this.f29162c, (androidx.compose.runtime.m) obj, iT3, this.f29164e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(this.f29164e | 1);
                float f5 = this.b;
                float f6 = this.f29162c;
                int i4 = this.f29163d;
                s.d(f5, f6, i4, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, iT4);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(float f2, androidx.compose.ui.q qVar, float f3, z0 z0Var, int i2, int i3) {
        this.b = f2;
        this.f29165f = qVar;
        this.f29162c = f3;
        this.f29166g = z0Var;
        this.f29163d = i2;
        this.f29164e = i3;
    }

    public /* synthetic */ f(float f2, Float f3, androidx.compose.ui.unit.g gVar, float f4, int i2, int i3) {
        this.b = f2;
        this.f29165f = f3;
        this.f29166g = gVar;
        this.f29162c = f4;
        this.f29163d = i2;
        this.f29164e = i3;
    }

    public /* synthetic */ f(String str, float f2, float f3, androidx.compose.ui.layout.p pVar, int i2, int i3) {
        this.f29165f = str;
        this.b = f2;
        this.f29162c = f3;
        this.f29166g = pVar;
        this.f29163d = i2;
        this.f29164e = i3;
    }

    public /* synthetic */ f(String str, float f2, androidx.compose.ui.q qVar, float f3, int i2, int i3) {
        this.f29166g = str;
        this.b = f2;
        this.f29165f = qVar;
        this.f29162c = f3;
        this.f29163d = i2;
        this.f29164e = i3;
    }
}
