package kotlinx.serialization;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes3.dex */
public interface b {
    Object deserialize(Decoder decoder);

    SerialDescriptor getDescriptor();
}
