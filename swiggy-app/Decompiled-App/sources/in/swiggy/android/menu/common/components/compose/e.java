package in.swiggy.android.menu.common.components.compose;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.k;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55746a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f55749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f55750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f55751g;

    public /* synthetic */ e(t1[] t1VarArr, a0 a0Var, int i2, int i3, b1 b1Var, int[] iArr) {
        this.f55746a = 2;
        this.b = t1VarArr;
        this.f55748d = a0Var;
        this.f55747c = i2;
        this.f55749e = i3;
        this.f55750f = b1Var;
        this.f55751g = iArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f55746a;
        int i3 = this.f55749e;
        int i4 = this.f55747c;
        int i5 = 0;
        Object obj2 = this.f55751g;
        Object obj3 = this.f55750f;
        Object obj4 = this.f55748d;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                t1 t1Var = (t1) obj5;
                t1 t1Var2 = (t1) obj4;
                t1 t1Var3 = (t1) obj3;
                t1 t1Var4 = (t1) obj2;
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                s1.k(s1Var, t1Var, 0, (i4 - t1Var.b) / 2);
                int i6 = t1Var.f7711a;
                s1.k(s1Var, t1Var2, i6, (i4 - t1Var2.b) / 2);
                int i7 = t1Var2.f7711a + i3 + i6;
                s1.k(s1Var, t1Var3, i7, (i4 - t1Var3.b) / 2);
                s1.k(s1Var, t1Var4, t1Var3.f7711a + i3 + i7, (i4 - t1Var4.b) / 2);
                break;
            case 1:
                t1 t1Var5 = (t1) obj5;
                t1 t1Var6 = (t1) obj4;
                t1 t1Var7 = (t1) obj3;
                t1 t1Var8 = (t1) obj2;
                s1 s1Var2 = (s1) obj;
                s1Var2.getClass();
                s1.k(s1Var2, t1Var5, 0, (i4 - t1Var5.b) / 2);
                int i8 = t1Var5.f7711a;
                s1.k(s1Var2, t1Var6, i8, (i4 - t1Var6.b) / 2);
                int i9 = t1Var6.f7711a + i3 + i8;
                s1.k(s1Var2, t1Var7, i9, (i4 - t1Var7.b) / 2);
                s1.k(s1Var2, t1Var8, t1Var7.f7711a + i3 + i9, (i4 - t1Var8.b) / 2);
                break;
            default:
                t1[] t1VarArr = (t1[]) obj5;
                a0 a0Var = (a0) obj4;
                b1 b1Var = (b1) obj3;
                int[] iArr = (int[]) obj2;
                s1 s1Var3 = (s1) obj;
                int length = t1VarArr.length;
                int i10 = 0;
                while (i5 < length) {
                    t1 t1Var9 = t1VarArr[i5];
                    int i11 = i10 + 1;
                    t1Var9.getClass();
                    Object objM = t1Var9.m();
                    f2 f2Var = objM instanceof f2 ? (f2) objM : null;
                    LayoutDirection layoutDirection = b1Var.getLayoutDirection();
                    k kVar = f2Var != null ? f2Var.f3568c : null;
                    int i12 = this.f55747c;
                    s1Var3.f(t1Var9, kVar != null ? kVar.e(i12, t1Var9.f7711a, layoutDirection, t1Var9, this.f55749e) : a0Var.b.a(t1Var9.f7711a, i12, layoutDirection), iArr[i10], in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i5++;
                    i10 = i11;
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(t1 t1Var, int i2, t1 t1Var2, int i3, t1 t1Var3, t1 t1Var4, int i4) {
        this.f55746a = i4;
        this.b = t1Var;
        this.f55747c = i2;
        this.f55748d = t1Var2;
        this.f55749e = i3;
        this.f55750f = t1Var3;
        this.f55751g = t1Var4;
    }
}
