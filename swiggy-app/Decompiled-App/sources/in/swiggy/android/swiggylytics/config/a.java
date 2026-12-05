package in.swiggy.android.swiggylytics.config;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f66110a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f66110a = aVar;
        l1 l1Var = new l1("in.swiggy.android.swiggylytics.config.HighPriorityEventConfig", aVar, 9);
        l1Var.k("maxLiableLimit", false);
        l1Var.k("batchSize", false);
        l1Var.k("backgroundBatchSize", false);
        l1Var.k("maxFailureCount", false);
        l1Var.k("maxEventsList", false);
        l1Var.k("pollingDurationForTimer", false);
        l1Var.k("eventsList", false);
        l1Var.k("isEnabled", false);
        l1Var.k("schemaVersion", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = c.f66111j;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, lazyArr[6].getF87262a(), h.f88527a, z1.f88597a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f66111j;
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        int iK6 = 0;
        boolean z2 = false;
        List list = null;
        String strM = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    iK2 = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK3 = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    iK4 = aVarB.k(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    iK5 = aVarB.k(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iK6 = aVarB.k(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    list = (List) aVarB.x(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), list);
                    i2 |= 64;
                    break;
                case 7:
                    z2 = aVarB.z(serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    strM = aVarB.m(serialDescriptor, 8);
                    i2 |= 256;
                    continue;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new c(i2, iK, iK2, iK3, iK4, iK5, iK6, list, z2, strM);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f66111j;
        bVarB.u(0, cVar.f66112a, serialDescriptor);
        bVarB.u(1, cVar.b, serialDescriptor);
        bVarB.u(2, cVar.f66113c, serialDescriptor);
        bVarB.u(3, cVar.f66114d, serialDescriptor);
        bVarB.u(4, cVar.f66115e, serialDescriptor);
        bVarB.u(5, cVar.f66116f, serialDescriptor);
        bVarB.C(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), cVar.f66117g);
        bVarB.y(serialDescriptor, 7, cVar.f66118h);
        bVarB.z(serialDescriptor, 8, cVar.f66119i);
        bVarB.c(serialDescriptor);
    }
}
