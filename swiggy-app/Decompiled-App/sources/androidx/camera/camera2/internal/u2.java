package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.media.ImageWriter;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;

/* JADX INFO: loaded from: classes3.dex */
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.l f1240a;
    public final io.ktor.client.plugins.api.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1241c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1242d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public defpackage.b f1245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.camera.core.a1 f1246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.camera.core.o1 f1247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageWriter f1248j;

    public u2(androidx.camera.camera2.internal.compat.l lVar) {
        boolean z;
        this.f1243e = false;
        this.f1244f = false;
        this.f1240a = lVar;
        int[] iArr = (int[]) lVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr == null) {
            z = false;
            break;
        }
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            } else {
                if (iArr[i2] == 4) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        this.f1243e = z;
        this.f1244f = androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(ZslDisablerQuirk.class) != null;
        this.b = new io.ktor.client.plugins.api.c(new androidx.appcompat.app.c0(14));
    }
}
