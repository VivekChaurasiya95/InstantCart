package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.InputConfiguration;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputConfiguration f984a;

    public f(Object obj) {
        this.f984a = (InputConfiguration) obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        return Objects.equals(this.f984a, ((f) obj).f984a);
    }

    public final int hashCode() {
        return this.f984a.hashCode();
    }

    public final String toString() {
        return this.f984a.toString();
    }
}
