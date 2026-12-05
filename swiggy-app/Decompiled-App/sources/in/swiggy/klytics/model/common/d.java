package in.swiggy.klytics.model.common;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f84610a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f84610a = dVar;
        l1 l1Var = new l1("in.swiggy.klytics.model.common.AnalyticsObject", dVar, 7);
        l1Var.k("e", true);
        l1Var.k("sn", false);
        l1Var.k("on", false);
        l1Var.k("ov", false);
        l1Var.k("op", true);
        l1Var.k("cx", true);
        l1Var.k("exp", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, v0.f88578a, z1Var, in.swiggy.klytics.serializers.a.f84651a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Object obj = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        long jG = 0;
        boolean z = true;
        in.swiggy.klytics.model.input.e eVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    jG = aVarB.g(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM5 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    eVar = (in.swiggy.klytics.model.input.e) aVarB.x(serialDescriptor, 6, in.swiggy.klytics.serializers.a.f84651a, eVar);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new f(i2, strM, strM2, strM3, strM4, jG, strM5, eVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        String str = fVar.f84611a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "-")) {
            bVarB.z(serialDescriptor, 0, str);
        }
        String str2 = fVar.b;
        String str3 = fVar.f84615f;
        long j2 = fVar.f84614e;
        bVarB.z(serialDescriptor, 1, str2);
        bVarB.z(serialDescriptor, 2, fVar.f84612c);
        bVarB.z(serialDescriptor, 3, fVar.f84613d);
        if (bVarB.o(serialDescriptor) || j2 != 9999) {
            bVarB.F(serialDescriptor, 4, j2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "-")) {
            bVarB.z(serialDescriptor, 5, str3);
        }
        bVarB.C(serialDescriptor, 6, in.swiggy.klytics.serializers.a.f84651a, fVar.f84616g);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
