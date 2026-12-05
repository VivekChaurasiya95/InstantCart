package in.swiggy.android.composer.common.generictextfield.data;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37697a;

    public b(int i2) {
        this.f37697a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f37697a == ((b) obj).f37697a;
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.f37697a) * 31) - 2103831700) * 31) - 1396433984;
    }

    public final String toString() {
        return l.j(this.f37697a, "CustomRHS(drawableRes=", ", identifier=RHS_Phone, a11y=Phone Picker)");
    }
}
