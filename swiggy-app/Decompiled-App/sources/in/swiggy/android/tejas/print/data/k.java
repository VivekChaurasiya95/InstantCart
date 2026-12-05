package in.swiggy.android.tejas.print.data;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final k INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        k kVar = new k();
        INSTANCE = kVar;
        l1 l1Var = new l1("in.swiggy.android.tejas.print.data.GeneratePreSignedURLResponse", kVar, 1);
        l1Var.k("files", false);
        descriptor = l1Var;
    }

    private k() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{m.$childSerializers[0].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = m.$childSerializers;
        boolean z = true;
        int i2 = 0;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new m(i2, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, m.$childSerializers[0].getF87262a(), mVar.files);
        bVarB.c(serialDescriptor);
    }
}
