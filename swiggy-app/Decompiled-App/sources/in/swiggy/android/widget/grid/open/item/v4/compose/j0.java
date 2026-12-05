package in.swiggy.android.widget.grid.open.item.v4.compose;

import android.view.Surface;
import android.view.View;
import androidx.camera.camera2.internal.u1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72601a = 1;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int[] f72602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f72603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean[] f72604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f72605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f72606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g1 f72607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f72608i;

    public /* synthetic */ j0(View view, m0 m0Var, int[] iArr, h1 h1Var, boolean[] zArr, h1 h1Var2, g1 g1Var, g1 g1Var2) {
        this.b = view;
        this.f72608i = m0Var;
        this.f72602c = iArr;
        this.f72603d = h1Var;
        this.f72604e = zArr;
        this.f72605f = h1Var2;
        this.f72606g = g1Var;
        this.f72607h = g1Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f72601a;
        Object obj2 = this.f72608i;
        switch (i2) {
            case 0:
                androidx.compose.foundation.s sVar = (androidx.compose.foundation.s) obj;
                sVar.getClass();
                sVar.b = new OpenItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1(this.f72602c, (int[]) obj2, this.b, this.f72604e, this.f72606g, this.f72607h, this.f72603d, this.f72605f, null);
                break;
            default:
                Surface surface = (Surface) obj;
                this.b.removeCallbacks((m0) obj2);
                int[] iArr = this.f72602c;
                iArr[0] = iArr[0] + 1;
                ((in.swiggy.android.widget.grid.open.item.v4.compose.factory.y) this.f72603d.getValue()).b(surface);
                if (this.f72604e[0]) {
                    u1 u1Var = q0.f72783a;
                    h1 h1Var = this.f72605f;
                    if (((Surface) h1Var.getValue()) == surface) {
                        h1Var.setValue(null);
                        ((s2) this.f72606g).j(0);
                        ((s2) this.f72607h).j(0);
                    }
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j0(int[] iArr, int[] iArr2, View view, boolean[] zArr, g1 g1Var, g1 g1Var2, h1 h1Var, h1 h1Var2) {
        this.f72602c = iArr;
        this.f72608i = iArr2;
        this.b = view;
        this.f72604e = zArr;
        this.f72606g = g1Var;
        this.f72607h = g1Var2;
        this.f72603d = h1Var;
        this.f72605f = h1Var2;
    }
}
