package in.swiggy.address.v5.data;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28971a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f28971a = aVar;
        l1 l1Var = new l1("in.swiggy.address.v5.data.AddressPinPageConfig", aVar, 11);
        l1Var.k("initialZoom", true);
        l1Var.k("defaultZoom", true);
        l1Var.k("animateZoom", true);
        l1Var.k("gpsTimeout", true);
        l1Var.k("gpsRetryCount", true);
        l1Var.k("gpsAccuracy", true);
        l1Var.k("inaccuracyThreshold", true);
        l1Var.k("zoomInThreshold", true);
        l1Var.k("distanceLowerLimitThreshold", true);
        l1Var.k("distanceUpperLimitThreshold", true);
        l1Var.k("isBuildingEnabled", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        e0 e0Var = e0.f88518a;
        o0 o0Var = o0.f88561a;
        x xVar = x.f88583a;
        return new KSerializer[]{e0Var, e0Var, e0Var, v0.f88578a, o0Var, xVar, xVar, e0Var, o0Var, o0Var, h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        boolean z = false;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        long jG = 0;
        double dC = 0.0d;
        double dC2 = 0.0d;
        boolean z2 = true;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z2 = false;
                    break;
                case 0:
                    fS = aVarB.s(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    fS2 = aVarB.s(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    fS3 = aVarB.s(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    jG = aVarB.g(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    iK = aVarB.k(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    dC = aVarB.C(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    dC2 = aVarB.C(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    fS4 = aVarB.s(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    iK2 = aVarB.k(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    iK3 = aVarB.k(serialDescriptor, 9);
                    i2 |= 512;
                    break;
                case 10:
                    z = aVarB.z(serialDescriptor, 10);
                    i2 |= 1024;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, fS, fS2, fS3, jG, iK, dC, dC2, fS4, iK2, iK3, z);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        boolean z;
        c cVar = (c) obj;
        cVar.getClass();
        boolean z2 = cVar.f28981k;
        int i2 = cVar.f28980j;
        int i3 = cVar.f28979i;
        float f2 = cVar.f28978h;
        double d2 = cVar.f28977g;
        double d3 = cVar.f28976f;
        int i4 = cVar.f28975e;
        long j2 = cVar.f28974d;
        float f3 = cVar.f28973c;
        float f4 = cVar.b;
        float f5 = cVar.f28972a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || Float.compare(f5, 16.0f) != 0) {
            bVarB.t(serialDescriptor, 0, f5);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f4, 16.0f) != 0) {
            bVarB.t(serialDescriptor, 1, f4);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f3, 18.0f) != 0) {
            bVarB.t(serialDescriptor, 2, f3);
        }
        if (bVarB.o(serialDescriptor) || j2 != 2500) {
            bVarB.F(serialDescriptor, 3, j2);
        }
        if (bVarB.o(serialDescriptor) || i4 != 1) {
            bVarB.u(4, i4, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d3, 500.0d) != 0) {
            bVarB.E(serialDescriptor, 5, d3);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d2, 100.0d) != 0) {
            bVarB.E(serialDescriptor, 6, d2);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f2, 17.0f) != 0) {
            bVarB.t(serialDescriptor, 7, f2);
        }
        if (bVarB.o(serialDescriptor) || i3 != 10) {
            bVarB.u(8, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != 200) {
            bVarB.u(9, i2, serialDescriptor);
        }
        if (!bVarB.o(serialDescriptor)) {
            z = z2;
            if (!z) {
            }
            bVarB.c(serialDescriptor);
        }
        z = z2;
        bVarB.y(serialDescriptor, 10, z);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
