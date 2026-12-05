package in.swiggy.matchhours.utils;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f85308a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f85308a = dVar;
        l1 l1Var = new l1("in.swiggy.matchhours.utils.IplWPConfig", dVar, 8);
        l1Var.k("polling_kill_switch", true);
        l1Var.k("menu_floaty_kill_switch", true);
        l1Var.k("cart_polling_kill_switch", true);
        l1Var.k("home_page_ipl_floaty", true);
        l1Var.k("food_page_ipl_floaty", true);
        l1Var.k("collection_page_ipl_floaty", true);
        l1Var.k("landing_collection_page_ipl_floaty", true);
        l1Var.k("multi_event_polling_enabled", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        h hVar = h.f88527a;
        return new KSerializer[]{hVar, hVar, hVar, hVar, hVar, hVar, hVar, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    z2 = aVarB.z(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    z3 = aVarB.z(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    z4 = aVarB.z(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    z5 = aVarB.z(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z6 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    z7 = aVarB.z(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    z8 = aVarB.z(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    z9 = aVarB.z(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, z2, z3, z4, z5, z6, z7, z8, z9);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        boolean z = fVar.f85315h;
        boolean z2 = fVar.f85314g;
        boolean z3 = fVar.f85313f;
        boolean z4 = fVar.f85312e;
        boolean z5 = fVar.f85311d;
        boolean z6 = fVar.f85310c;
        boolean z7 = fVar.b;
        boolean z8 = fVar.f85309a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || z8) {
            bVarB.y(serialDescriptor, 0, z8);
        }
        if (bVarB.o(serialDescriptor) || z7) {
            bVarB.y(serialDescriptor, 1, z7);
        }
        if (bVarB.o(serialDescriptor) || z6) {
            bVarB.y(serialDescriptor, 2, z6);
        }
        if (bVarB.o(serialDescriptor) || z5) {
            bVarB.y(serialDescriptor, 3, z5);
        }
        if (bVarB.o(serialDescriptor) || z4) {
            bVarB.y(serialDescriptor, 4, z4);
        }
        if (bVarB.o(serialDescriptor) || z3) {
            bVarB.y(serialDescriptor, 5, z3);
        }
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 6, z2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 7, z);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
