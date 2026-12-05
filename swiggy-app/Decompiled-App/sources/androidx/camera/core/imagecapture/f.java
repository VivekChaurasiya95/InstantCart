package androidx.camera.core.imagecapture;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.appcompat.widget.a1;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.p1;
import androidx.camera.core.q0;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1352a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f1353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p1 f1354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f1355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f1356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f1360j;

    public f(Executor executor, q0 q0Var, p1 p1Var, Rect rect, Matrix matrix, int i2, int i3, int i4, List list) {
        this.f1352a = ((CaptureFailedRetryQuirk) androidx.camera.core.internal.compat.quirk.a.f1656a.b(CaptureFailedRetryQuirk.class)) == null ? 0 : 1;
        if (executor == null) {
            com.google.gson.internal.c.s("Null appExecutor");
            throw null;
        }
        this.b = executor;
        this.f1353c = q0Var;
        this.f1354d = p1Var;
        this.f1355e = rect;
        if (matrix == null) {
            com.google.gson.internal.c.s("Null sensorToBufferTransform");
            throw null;
        }
        this.f1356f = matrix;
        this.f1357g = i2;
        this.f1358h = i3;
        this.f1359i = i4;
        if (list != null) {
            this.f1360j = list;
        } else {
            com.google.gson.internal.c.s("Null sessionConfigCameraCaptureCallbacks");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.b.equals(fVar.b)) {
                q0 q0Var = fVar.f1353c;
                q0 q0Var2 = this.f1353c;
                if (q0Var2 != null ? q0Var2.equals(q0Var) : q0Var == null) {
                    p1 p1Var = fVar.f1354d;
                    p1 p1Var2 = this.f1354d;
                    if (p1Var2 != null ? p1Var2.equals(p1Var) : p1Var == null) {
                        if (this.f1355e.equals(fVar.f1355e) && this.f1356f.equals(fVar.f1356f) && this.f1357g == fVar.f1357g && this.f1358h == fVar.f1358h && this.f1359i == fVar.f1359i && this.f1360j.equals(fVar.f1360j)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() ^ 1000003) * (-721379959);
        q0 q0Var = this.f1353c;
        int iHashCode2 = (iHashCode ^ (q0Var == null ? 0 : q0Var.hashCode())) * 1000003;
        p1 p1Var = this.f1354d;
        return this.f1360j.hashCode() ^ ((((((((((((iHashCode2 ^ (p1Var != null ? p1Var.hashCode() : 0)) * 1000003) ^ this.f1355e.hashCode()) * 1000003) ^ this.f1356f.hashCode()) * 1000003) ^ this.f1357g) * 1000003) ^ this.f1358h) * 1000003) ^ this.f1359i) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TakePictureRequest{appExecutor=");
        sb.append(this.b);
        sb.append(", inMemoryCallback=null, onDiskCallback=");
        sb.append(this.f1353c);
        sb.append(", outputFileOptions=");
        sb.append(this.f1354d);
        sb.append(", cropRect=");
        sb.append(this.f1355e);
        sb.append(", sensorToBufferTransform=");
        sb.append(this.f1356f);
        sb.append(", rotationDegrees=");
        sb.append(this.f1357g);
        sb.append(", jpegQuality=");
        sb.append(this.f1358h);
        sb.append(", captureMode=");
        sb.append(this.f1359i);
        sb.append(", sessionConfigCameraCaptureCallbacks=");
        return a1.m(sb, this.f1360j, "}");
    }
}
