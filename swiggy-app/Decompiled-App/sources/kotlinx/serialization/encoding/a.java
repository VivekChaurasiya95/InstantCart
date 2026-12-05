package kotlinx.serialization.encoding;

import com.google.android.gms.common.api.internal.e0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.o1;

/* JADX INFO: loaded from: classes3.dex */
public interface a {
    Decoder B(o1 o1Var, int i2);

    double C(SerialDescriptor serialDescriptor, int i2);

    e0 a();

    void c(SerialDescriptor serialDescriptor);

    char e(o1 o1Var, int i2);

    long g(SerialDescriptor serialDescriptor, int i2);

    byte h(o1 o1Var, int i2);

    int k(SerialDescriptor serialDescriptor, int i2);

    String m(SerialDescriptor serialDescriptor, int i2);

    Object n(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.b bVar, Object obj);

    int o(SerialDescriptor serialDescriptor);

    float s(SerialDescriptor serialDescriptor, int i2);

    short u(o1 o1Var, int i2);

    Object x(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.b bVar, Object obj);

    boolean z(SerialDescriptor serialDescriptor, int i2);
}
