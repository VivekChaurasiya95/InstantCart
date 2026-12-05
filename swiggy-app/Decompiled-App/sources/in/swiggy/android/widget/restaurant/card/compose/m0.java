package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77011a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f77012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f77013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f77014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f77015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f77016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f77017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f77018i;

    public /* synthetic */ m0(in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar, String str, String str2, boolean z, boolean z2, boolean z3, androidx.compose.ui.q qVar, int i2) {
        this.f77011a = 2;
        this.b = yVar;
        this.f77012c = str;
        this.f77016g = str2;
        this.f77013d = z;
        this.f77014e = z2;
        this.f77015f = z3;
        this.f77017h = qVar;
        this.f77018i = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77011a;
        int i3 = this.f77018i;
        Object obj3 = this.f77016g;
        Object obj4 = this.f77012c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                ((u0) obj5).t((v0) obj4, this.f77013d, this.f77014e, this.f77015f, (in.swiggy.android.widget.compose.kit.y) obj3, this.f77017h, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                ((u0) obj5).t((v0) obj4, this.f77013d, this.f77014e, this.f77015f, (in.swiggy.android.widget.compose.kit.y) obj3, this.f77017h, (androidx.compose.runtime.m) obj, iT2);
                break;
            default:
                ((Integer) obj2).intValue();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.widget.grid.open.item.v4.compose.q0.b((in.swiggy.android.widget.grid.open.item.v4.compose.factory.y) obj5, (String) obj4, (String) obj3, this.f77013d, this.f77014e, this.f77015f, this.f77017h, (androidx.compose.runtime.m) obj, iT3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m0(u0 u0Var, v0 v0Var, boolean z, boolean z2, boolean z3, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f77011a = i3;
        this.b = u0Var;
        this.f77012c = v0Var;
        this.f77013d = z;
        this.f77014e = z2;
        this.f77015f = z3;
        this.f77016g = yVar;
        this.f77017h = qVar;
        this.f77018i = i2;
    }
}
