package kotlinx.serialization.encoding;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.o1;

/* JADX INFO: loaded from: classes3.dex */
public interface b {
    void C(SerialDescriptor serialDescriptor, int i2, h hVar, Object obj);

    void E(SerialDescriptor serialDescriptor, int i2, double d2);

    void F(SerialDescriptor serialDescriptor, int i2, long j2);

    void c(SerialDescriptor serialDescriptor);

    void g(o1 o1Var, int i2, char c2);

    void i(SerialDescriptor serialDescriptor, int i2, h hVar, Object obj);

    void j(o1 o1Var, int i2, byte b);

    Encoder k(o1 o1Var, int i2);

    default boolean o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return true;
    }

    void r(o1 o1Var, int i2, short s);

    void t(SerialDescriptor serialDescriptor, int i2, float f2);

    void u(int i2, int i3, SerialDescriptor serialDescriptor);

    void y(SerialDescriptor serialDescriptor, int i2, boolean z);

    void z(SerialDescriptor serialDescriptor, int i2, String str);
}
