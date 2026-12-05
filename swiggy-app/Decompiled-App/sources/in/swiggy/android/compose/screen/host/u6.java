package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u6 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35693a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f35694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35696e;

    public /* synthetic */ u6(int i2, String str, int i3, androidx.compose.ui.q qVar, int i4) {
        this.f35695d = i2;
        this.b = str;
        this.f35696e = i3;
        this.f35694c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35693a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                j7.h(this.f35695d, this.b, this.f35696e, this.f35694c, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.K(androidx.compose.runtime.j.t(this.f35695d | 1), this.f35696e, (androidx.compose.runtime.m) obj, this.f35694c, this.b);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ u6(String str, androidx.compose.ui.q qVar, int i2, int i3) {
        this.b = str;
        this.f35694c = qVar;
        this.f35695d = i2;
        this.f35696e = i3;
    }
}
