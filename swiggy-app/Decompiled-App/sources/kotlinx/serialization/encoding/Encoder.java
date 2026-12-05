package kotlinx.serialization.encoding;

import com.google.android.gms.common.api.internal.e0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.h;

/* JADX INFO: loaded from: classes3.dex */
public interface Encoder {
    void B(int i2);

    default b D(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return b(serialDescriptor);
    }

    void G(String str);

    e0 a();

    b b(SerialDescriptor serialDescriptor);

    default void e(h hVar, Object obj) {
        hVar.getClass();
        hVar.serialize(this, obj);
    }

    void f(double d2);

    void h(byte b);

    void l(SerialDescriptor serialDescriptor, int i2);

    Encoder m(SerialDescriptor serialDescriptor);

    void n(long j2);

    void p();

    void q(short s);

    void s(boolean z);

    void v(float f2);

    void w(char c2);

    default void x() {
    }
}
