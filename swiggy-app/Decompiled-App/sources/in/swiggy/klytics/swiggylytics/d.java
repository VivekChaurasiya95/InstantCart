package in.swiggy.klytics.swiggylytics;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f84657a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f84657a = dVar;
        l1 l1Var = new l1("in.swiggy.klytics.swiggylytics.ConfigData", dVar, 4);
        l1Var.k("global_config", false);
        l1Var.k("real_time_event_list", false);
        l1Var.k("drop_event_list", false);
        l1Var.k("config_version", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = f.f84658e;
        return new KSerializer[]{com.facebook.appevents.j.x(g.f84662a), lazyArr[1].getF87262a(), lazyArr[2].getF87262a(), o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = f.f84658e;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        i iVar = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iVar = (i) aVarB.n(serialDescriptor, 0, g.f84662a, iVar);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                i2 |= 2;
            } else if (iO == 2) {
                list2 = (List) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK = aVarB.k(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, iVar, list, list2, iK);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = f.f84658e;
        bVarB.i(serialDescriptor, 0, g.f84662a, fVar.f84659a);
        bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), fVar.b);
        bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), fVar.f84660c);
        bVarB.u(3, fVar.f84661d, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
