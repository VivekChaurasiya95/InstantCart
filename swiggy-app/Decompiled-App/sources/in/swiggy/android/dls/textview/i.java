package in.swiggy.android.dls.textview;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f45213a;
    public final float[] b;

    public i(float[] fArr, int[] iArr) {
        fArr.getClass();
        this.f45213a = iArr;
        this.b = fArr;
    }

    public final int[] a() {
        return this.f45213a;
    }

    public final float[] b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f45213a.equals(iVar.f45213a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.f45213a) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("GradientRenderConfig(colors=", Arrays.toString(this.f45213a), ", stops=", Arrays.toString(this.b), ")");
    }
}
