package androidx.camera.core.impl;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f1427i = new c("camerax.core.captureConfig.rotation", Integer.TYPE, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f1428j = new c("camerax.core.captureConfig.jpegQuality", Integer.class, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f1429k = new c("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1430a;
    public final a1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s1 f1435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f1436h;

    public c0(ArrayList arrayList, a1 a1Var, int i2, boolean z, ArrayList arrayList2, boolean z2, s1 s1Var, m mVar) {
        this.f1430a = arrayList;
        this.b = a1Var;
        this.f1431c = i2;
        this.f1433e = Collections.unmodifiableList(arrayList2);
        this.f1434f = z2;
        this.f1435g = s1Var;
        this.f1436h = mVar;
        this.f1432d = z;
    }

    public final int a() {
        Object obj = this.f1435g.f1534a.get("CAPTURE_CONFIG_ID_KEY");
        if (obj == null) {
            return -1;
        }
        return ((Integer) obj).intValue();
    }

    public final int b() {
        Object objE = 0;
        try {
            objE = this.b.e(w1.G0);
        } catch (IllegalArgumentException unused) {
        }
        Integer num = (Integer) objE;
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public final int c() {
        Object objE = 0;
        try {
            objE = this.b.e(w1.H0);
        } catch (IllegalArgumentException unused) {
        }
        Integer num = (Integer) objE;
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
