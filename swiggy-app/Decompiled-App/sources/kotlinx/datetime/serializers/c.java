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
public final class c implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f88416a = new c();
    public static final Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new v(14));

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.a aVarB = decoder.b(descriptor);
        boolean z = false;
        int iK = 0;
        while (true) {
            c cVar = f88416a;
            int iO = aVarB.o(cVar.getDescriptor());
            if (iO == -1) {
                aVarB.c(descriptor);
                if (z) {
                    return new kotlinx.datetime.e(iK);
                }
                throw new MissingFieldException("days", getDescriptor().i());
            }
            if (iO != 0) {
                org.jsoup.internal.a.c(iO);
                throw null;
            }
            iK = aVarB.k(cVar.getDescriptor(), 0);
            z = true;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) b.getF87262a();
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.datetime.e eVar = (kotlinx.datetime.e) obj;
        eVar.getClass();
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.b bVarB = encoder.b(descriptor);
        bVarB.u(0, eVar.b, f88416a.getDescriptor());
        bVarB.c(descriptor);
    }
}
