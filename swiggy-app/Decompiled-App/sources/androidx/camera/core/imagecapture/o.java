package androidx.camera.core.imagecapture;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.impl.d0;
import androidx.camera.core.p1;
import androidx.camera.core.v;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1383a;
    public final p1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f1387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f1388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1389h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.common.util.concurrent.j f1391j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1392k = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f1390i = new ArrayList();

    public o(v vVar, p1 p1Var, Rect rect, int i2, int i3, Matrix matrix, p pVar, com.google.common.util.concurrent.j jVar, int i4) {
        this.f1383a = i4;
        this.b = p1Var;
        this.f1386e = i3;
        this.f1385d = i2;
        this.f1384c = rect;
        this.f1387f = matrix;
        this.f1388g = pVar;
        this.f1389h = String.valueOf(vVar.hashCode());
        List<d0> list = vVar.f1943a;
        Objects.requireNonNull(list);
        for (d0 d0Var : list) {
            ArrayList arrayList = this.f1390i;
            d0Var.getClass();
            arrayList.add(0);
        }
        this.f1391j = jVar;
    }
}
