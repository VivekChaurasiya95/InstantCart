package kotlinx.datetime.serializers;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.datetime.v;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f88422a = new i();
    public static final Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new v(16));

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.a aVarB = decoder.b(descriptor);
        long jG = 0;
        boolean z = false;
        while (true) {
            i iVar = f88422a;
            int iO = aVarB.o(iVar.getDescriptor());
            if (iO == -1) {
                aVarB.c(descriptor);
                if (z) {
                    return new kotlinx.datetime.i(jG);
                }
                throw new MissingFieldException("nanoseconds", getDescriptor().i());
            }
            if (iO != 0) {
                org.jsoup.internal.a.c(iO);
                throw null;
            }
            jG = aVarB.g(iVar.getDescriptor(), 0);
            z = true;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) b.getF87262a();
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.datetime.i iVar = (kotlinx.datetime.i) obj;
        iVar.getClass();
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.b bVarB = encoder.b(descriptor);
        bVarB.F(f88422a.getDescriptor(), 0, iVar.b);
        bVarB.c(descriptor);
    }
}
