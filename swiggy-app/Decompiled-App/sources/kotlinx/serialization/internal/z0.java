package kotlinx.serialization.internal;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z0 implements SerialDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88595a;
    public final SerialDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SerialDescriptor f88596c;

    public z0(String str, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2) {
        this.f88595a = str;
        this.b = serialDescriptor;
        this.f88596c = serialDescriptor2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        Integer intOrNull = StringsKt.toIntOrNull(str);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.o(str, " is not a valid map index"));
        return 0;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final com.facebook.appevents.internal.e d() {
        return kotlinx.serialization.descriptors.j.f88494d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f88595a.equals(z0Var.f88595a) && this.b.equals(z0Var.b) && this.f88596c.equals(z0Var.f88596c);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        return String.valueOf(i2);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        if (i2 >= 0) {
            return EmptyList.f87280a;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.v(defpackage.w.r(i2, "Illegal index ", ", "), this.f88595a, " expects only non-negative indices"));
        return null;
    }

    @NotNull
    public final SerialDescriptor getValueDescriptor() {
        return this.f88596c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor h(int i2) {
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.v(defpackage.w.r(i2, "Illegal index ", ", "), this.f88595a, " expects only non-negative indices"));
            return null;
        }
        int i3 = i2 % 2;
        if (i3 == 0) {
            return this.b;
        }
        if (i3 == 1) {
            return this.f88596c;
        }
        defpackage.e.f("Unreached");
        return null;
    }

    public final int hashCode() {
        return this.f88596c.hashCode() + ((this.b.hashCode() + (this.f88595a.hashCode() * 31)) * 31);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String i() {
        return this.f88595a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i2) {
        if (i2 >= 0) {
            return false;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.v(defpackage.w.r(i2, "Illegal index ", ", "), this.f88595a, " expects only non-negative indices"));
        return false;
    }

    public final String toString() {
        return this.f88595a + '(' + this.b + ", " + this.f88596c + ')';
    }
}
