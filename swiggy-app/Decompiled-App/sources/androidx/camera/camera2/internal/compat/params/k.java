package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f990a;

    public k(Object obj) {
        this.f990a = obj;
    }

    public void a(Surface surface) {
        if (((OutputConfiguration) c()).getSurface() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!e()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    public void b() {
        ((j) this.f990a).f988c = true;
    }

    public Object c() {
        Object obj = this.f990a;
        in.swiggy.android.feature.logout.a.i(obj instanceof j);
        return ((j) obj).f987a;
    }

    public String d() {
        return ((j) this.f990a).b;
    }

    public boolean e() {
        return ((j) this.f990a).f988c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        return this.f990a.equals(((k) obj).f990a);
    }

    public void f(long j2) {
        ((j) this.f990a).f989d = j2;
    }

    public void h(String str) {
        ((j) this.f990a).b = str;
    }

    public final int hashCode() {
        return this.f990a.hashCode();
    }

    public void g(int i2) {
    }

    public void i(long j2) {
    }
}
