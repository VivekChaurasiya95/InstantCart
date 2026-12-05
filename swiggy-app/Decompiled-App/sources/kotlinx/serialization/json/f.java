package kotlinx.serialization.json;

import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f88612a = new f();
    public static final e b = e.b;

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        in.swiggy.android.network.interceptors.v.d(decoder);
        return new d((List) new kotlinx.serialization.internal.e(n.f88699a, 0).e(decoder));
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        in.swiggy.android.network.interceptors.v.e(encoder);
        n nVar = n.f88699a;
        SerialDescriptor descriptor = nVar.getDescriptor();
        descriptor.getClass();
        kotlinx.serialization.internal.d dVar2 = new kotlinx.serialization.internal.d(descriptor, 0);
        int size = dVar.size();
        kotlinx.serialization.encoding.b bVarD = encoder.D(dVar2);
        Iterator<l> it = dVar.iterator();
        for (int i2 = 0; i2 < size; i2++) {
            bVarD.C(dVar2, i2, nVar, it.next());
        }
        bVarD.c(dVar2);
    }
}
