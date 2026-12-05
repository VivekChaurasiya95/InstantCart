package in.swiggy.kmm.asseturlbuilder.v2.transformer.utils;

import androidx.work.impl.model.p;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.NetworkQuality;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f84763d = a0.j(320, 480, 640, 960, 1280, 1920);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f84764e = a0.j(Float.valueOf(50.0f), Float.valueOf(100.0f), Float.valueOf(300.0f), Float.valueOf(400.0f), Float.valueOf(500.0f), Float.valueOf(600.0f), Float.valueOf(700.0f));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b f84765a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f84766c;

    public b(in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar) {
        bVar.getClass();
        this.f84765a = bVar;
        this.b = f84763d;
        this.f84766c = f84764e;
    }

    public final int a(int i2, NetworkQuality networkQuality, int i3) {
        float f2;
        if (i2 <= 0) {
            return 0;
        }
        if (this.f84765a.f84733g) {
            int i4 = a.b[networkQuality.ordinal()];
            if (i4 == 1) {
                f2 = 1.66f;
            } else if (i4 == 2 || i4 == 3) {
                f2 = 1.33f;
            } else {
                if (i4 != 4 && i4 != 5) {
                    p.j();
                    return 0;
                }
                f2 = 1.0f;
            }
            i2 = (int) (i2 / f2);
        }
        return Math.min(i2, i3);
    }
}
