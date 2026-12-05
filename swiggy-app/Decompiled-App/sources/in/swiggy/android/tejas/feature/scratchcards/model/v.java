package in.swiggy.android.tejas.feature.scratchcards.model;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final v INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        v vVar = new v();
        INSTANCE = vVar;
        l1 l1Var = new l1("in.swiggy.android.tejas.feature.scratchcards.model.RewardComm", vVar, 5);
        l1Var.k("callout", false);
        l1Var.k("tnc", false);
        l1Var.k("claim_details", false);
        l1Var.k("faqs", false);
        l1Var.k("cta", false);
        descriptor = l1Var;
    }

    private v() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = x.$childSerializers;
        return new KSerializer[]{d.INSTANCE, lazyArr[1].getF87262a(), lazyArr[2].getF87262a(), lazyArr[3].getF87262a(), g.INSTANCE};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = x.$childSerializers;
        boolean z = true;
        int i2 = 0;
        f fVar = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        i iVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                fVar = (f) aVarB.x(serialDescriptor, 0, d.INSTANCE, fVar);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                i2 |= 2;
            } else if (iO == 2) {
                list2 = (List) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list2);
                i2 |= 4;
            } else if (iO == 3) {
                list3 = (List) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), list3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iVar = (i) aVarB.x(serialDescriptor, 4, g.INSTANCE, iVar);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new x(i2, fVar, list, list2, list3, iVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        x xVar = (x) obj;
        xVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        x.b(xVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
