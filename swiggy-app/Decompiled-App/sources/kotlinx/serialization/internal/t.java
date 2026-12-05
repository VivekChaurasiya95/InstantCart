package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f88572a;

    public t(KSerializer kSerializer) {
        this.f88572a = kSerializer;
    }

    @Override // kotlinx.serialization.internal.a
    public void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        i(i2, obj, aVar.x(getDescriptor(), i2, this.f88572a, null));
    }

    public abstract void i(int i2, Object obj, Object obj2);

    @Override // kotlinx.serialization.h
    public void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.b bVarD = encoder.D(descriptor);
        Iterator itC = c(obj);
        for (int i2 = 0; i2 < iD; i2++) {
            bVarD.C(getDescriptor(), i2, this.f88572a, itC.next());
        }
        bVarD.c(descriptor);
    }
}
