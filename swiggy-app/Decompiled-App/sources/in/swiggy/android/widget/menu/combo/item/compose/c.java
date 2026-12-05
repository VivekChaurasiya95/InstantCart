package in.swiggy.android.widget.menu.combo.item.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.restaurant.card.compose.t1;
import in.swiggy.android.widget.restaurant.card.compose.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74917a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f74918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f74919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f74920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f74921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f74922g;

    public /* synthetic */ c(t1 t1Var, v vVar, int i2, int i3, boolean z, int i4) {
        this.f74921f = t1Var;
        this.f74922g = vVar;
        this.b = i2;
        this.f74918c = i3;
        this.f74919d = z;
        this.f74920e = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f74917a;
        int i3 = this.f74920e;
        Object obj3 = this.f74922g;
        Object obj4 = this.f74921f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.e((String) obj4, this.b, this.f74918c, (q) obj3, this.f74919d, (m) obj, j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ((t1) obj4).p((v) obj3, this.b, this.f74918c, this.f74919d, (m) obj, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(String str, int i2, int i3, q qVar, boolean z, int i4) {
        this.f74921f = str;
        this.b = i2;
        this.f74918c = i3;
        this.f74922g = qVar;
        this.f74919d = z;
        this.f74920e = i4;
    }
}
