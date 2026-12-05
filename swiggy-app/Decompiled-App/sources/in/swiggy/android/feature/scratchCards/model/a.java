package in.swiggy.android.feature.scratchCards.model;

import java.util.List;
import kotlin.Lazy;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f50071a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f50071a = aVar;
        l1 l1Var = new l1("in.swiggy.android.feature.scratchCards.model.OverlayV2TiltConfig", aVar, 11);
        l1Var.k("isEnabled", true);
        l1Var.k("intensity", true);
        l1Var.k("sensitivity", true);
        l1Var.k("enableX", true);
        l1Var.k("enableY", true);
        l1Var.k("smoothing", true);
        l1Var.k("holographicColors", true);
        l1Var.k("glareIntensity", true);
        l1Var.k("glareWidth", true);
        l1Var.k("angle", true);
        l1Var.k("speed", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = c.f50072l;
        h hVar = h.f88527a;
        e0 e0Var = e0.f88518a;
        return new KSerializer[]{hVar, e0Var, e0Var, hVar, hVar, e0Var, lazyArr[6].getF87262a(), e0Var, e0Var, e0Var, e0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f50072l;
        Object obj = null;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        float fS5 = 0.0f;
        float fS6 = 0.0f;
        float fS7 = 0.0f;
        List list = null;
        boolean z4 = true;
        while (z4) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z4 = false;
                    continue;
                case 0:
                    z = aVarB.z(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    fS = aVarB.s(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    fS2 = aVarB.s(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    z2 = aVarB.z(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z3 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    fS3 = aVarB.s(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    list = (List) aVarB.x(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), list);
                    i2 |= 64;
                    break;
                case 7:
                    fS4 = aVarB.s(serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    fS5 = aVarB.s(serialDescriptor, 8);
                    i2 |= 256;
                    continue;
                case 9:
                    fS6 = aVarB.s(serialDescriptor, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    fS7 = aVarB.s(serialDescriptor, 10);
                    i2 |= 1024;
                    continue;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new c(i2, z, fS, fS2, z2, z3, fS3, list, fS4, fS5, fS6, fS7);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        float f2 = cVar.f50082k;
        float f3 = cVar.f50081j;
        float f4 = cVar.f50080i;
        float f5 = cVar.f50079h;
        List list = cVar.f50078g;
        float f6 = cVar.f50077f;
        boolean z = cVar.f50076e;
        boolean z2 = cVar.f50075d;
        float f7 = cVar.f50074c;
        float f8 = cVar.b;
        boolean z3 = cVar.f50073a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f50072l;
        if (bVarB.o(serialDescriptor) || !z3) {
            bVarB.y(serialDescriptor, 0, z3);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f8, 15.0f) != 0) {
            bVarB.t(serialDescriptor, 1, f8);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f7, 0.7f) != 0) {
            bVarB.t(serialDescriptor, 2, f7);
        }
        if (bVarB.o(serialDescriptor) || !z2) {
            bVarB.y(serialDescriptor, 3, z2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 4, z);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f6, 0.15f) != 0) {
            bVarB.t(serialDescriptor, 5, f6);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, z.c("#4DFFFFFF"))) {
            bVarB.C(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f5, 1.2f) != 0) {
            bVarB.t(serialDescriptor, 7, f5);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f4, 1.0f) != 0) {
            bVarB.t(serialDescriptor, 8, f4);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f3, 135.0f) != 0) {
            bVarB.t(serialDescriptor, 9, f3);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f2, 0.4f) != 0) {
            bVarB.t(serialDescriptor, 10, f2);
        }
        bVarB.c(serialDescriptor);
    }
}
