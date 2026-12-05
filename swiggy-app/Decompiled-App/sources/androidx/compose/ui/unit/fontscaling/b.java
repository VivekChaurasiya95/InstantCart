package androidx.compose.ui.unit.fontscaling;

import androidx.collection.a1;
import androidx.collection.b1;
import androidx.compose.ui.unit.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f8726a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile a1 b = new a1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object[] f8727c;

    static {
        Object[] objArr = new Object[0];
        f8727c = objArr;
        synchronized (objArr) {
            b.d(115, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.d(130, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.d(150, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.d(180, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.d(200, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.c(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        j.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static a a(float f2) {
        float fC;
        a cVar;
        float[] fArr = f8726a;
        if (f2 < 1.03f) {
            return null;
        }
        int i2 = (int) (f2 * 100.0f);
        a aVar = (a) b.b(i2);
        if (aVar != null) {
            return aVar;
        }
        a1 a1Var = b;
        if (a1Var.f2099a) {
            b1.a(a1Var);
        }
        int iA = androidx.collection.internal.a.a(a1Var.f2101d, i2, a1Var.b);
        if (iA >= 0) {
            return (a) b.f(iA);
        }
        int i3 = -(iA + 1);
        int i4 = i3 - 1;
        if (i3 >= b.e()) {
            c cVar2 = new c(new float[]{1.0f}, new float[]{f2});
            b(f2, cVar2);
            return cVar2;
        }
        if (i4 < 0) {
            cVar = new c(fArr, fArr);
            fC = 1.0f;
        } else {
            fC = b.c(i4) / 100.0f;
            cVar = (a) b.f(i4);
        }
        float fB = in.swiggy.android.widget.grid.rxcards.view.di.b.B(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, fC, b.c(i3) / 100.0f, f2);
        a aVar2 = (a) b.f(i3);
        float[] fArr2 = new float[9];
        for (int i5 = 0; i5 < 9; i5++) {
            float f3 = fArr[i5];
            fArr2[i5] = in.swiggy.android.widget.grid.rxcards.view.di.b.S(cVar.convertSpToDp(f3), aVar2.convertSpToDp(f3), fB);
        }
        c cVar3 = new c(fArr, fArr2);
        b(f2, cVar3);
        return cVar3;
    }

    public static void b(float f2, c cVar) {
        synchronized (f8727c) {
            a1 a1VarClone = b.clone();
            a1VarClone.d((int) (f2 * 100.0f), cVar);
            b = a1VarClone;
        }
    }
}
