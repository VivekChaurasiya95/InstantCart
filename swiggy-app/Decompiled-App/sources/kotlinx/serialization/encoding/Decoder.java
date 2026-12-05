package kotlinx.serialization.encoding;

import com.google.android.gms.common.api.internal.e0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public interface Decoder {
    boolean A();

    default Object D(kotlinx.serialization.b bVar) {
        bVar.getClass();
        return bVar.deserialize(this);
    }

    byte E();

    e0 a();

    a b(SerialDescriptor serialDescriptor);

    int f(SerialDescriptor serialDescriptor);

    int j();

    long l();

    Decoder p(SerialDescriptor serialDescriptor);

    short q();

    float r();

    double t();

    boolean v();

    char w();

    String y();
}
