package in.swiggy.android.widget.grid.open.item.v4.compose;

import android.view.View;
import androidx.camera.camera2.internal.u1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n0 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f72765a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean[] f72766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f72767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f72768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f72769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f72770g;

    public /* synthetic */ n0(int[] iArr, View view, boolean[] zArr, int i2, int[] iArr2, g1 g1Var, g1 g1Var2) {
        this.f72765a = iArr;
        this.b = view;
        this.f72766c = zArr;
        this.f72767d = i2;
        this.f72768e = iArr2;
        this.f72769f = g1Var;
        this.f72770g = g1Var2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        final int[] iArr = this.f72765a;
        iArr[0] = iIntValue;
        iArr[1] = iIntValue2;
        final boolean[] zArr = this.f72766c;
        final int i2 = this.f72767d;
        final int[] iArr2 = this.f72768e;
        final g1 g1Var = this.f72769f;
        final g1 g1Var2 = this.f72770g;
        this.b.post(new Runnable() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.o0
            @Override // java.lang.Runnable
            public final void run() {
                if (zArr[0]) {
                    if (i2 != iArr2[0]) {
                        return;
                    }
                    int[] iArr3 = iArr;
                    int i3 = iArr3[0];
                    u1 u1Var = q0.f72783a;
                    ((s2) g1Var).j(i3);
                    ((s2) g1Var2).j(iArr3[1]);
                }
            }
        });
        return Unit.f87273a;
    }
}
