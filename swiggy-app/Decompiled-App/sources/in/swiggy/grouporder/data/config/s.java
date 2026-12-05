package in.swiggy.grouporder.data.config;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f84458a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        s sVar = new s();
        f84458a = sVar;
        l1 l1Var = new l1("in.swiggy.grouporder.data.config.GroupCartConfig", sVar, 12);
        l1Var.k(PaymentConstants.Category.CONFIG, false);
        l1Var.k("cart_nudge", false);
        l1Var.k("create_group_half_card", false);
        l1Var.k("delete_group_half_card", false);
        l1Var.k("errors", false);
        l1Var.k("loaders", false);
        l1Var.k("home_crouton", false);
        l1Var.k("join_group_half_card", false);
        l1Var.k("leave_group_half_card", false);
        l1Var.k("menu_crouton", false);
        l1Var.k("menu_header", false);
        l1Var.k("toast", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{d.f84411a, a.f84395a, g.f84424a, j.f84430a, m.f84440a, e0.f84417a, v.f84472a, y.f84478a, b0.f84404a, h0.f84426a, k0.f84434a, q0.f84451a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        s0 s0Var = null;
        m0 m0Var = null;
        j0 j0Var = null;
        boolean z = true;
        d0 d0Var = null;
        int i2 = 0;
        f fVar = null;
        c cVar = null;
        i iVar = null;
        l lVar = null;
        o oVar = null;
        g0 g0Var = null;
        x xVar = null;
        a0 a0Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    s0Var = s0Var;
                    break;
                case 0:
                    fVar = (f) aVarB.x(serialDescriptor, 0, d.f84411a, fVar);
                    i2 |= 1;
                    z = z;
                    s0Var = s0Var;
                    break;
                case 1:
                    cVar = (c) aVarB.x(serialDescriptor, 1, a.f84395a, cVar);
                    i2 |= 2;
                    z = z;
                    fVar = fVar;
                    break;
                case 2:
                    iVar = (i) aVarB.x(serialDescriptor, 2, g.f84424a, iVar);
                    i2 |= 4;
                    z = z;
                    fVar = fVar;
                    break;
                case 3:
                    lVar = (l) aVarB.x(serialDescriptor, 3, j.f84430a, lVar);
                    i2 |= 8;
                    z = z;
                    fVar = fVar;
                    break;
                case 4:
                    oVar = (o) aVarB.x(serialDescriptor, 4, m.f84440a, oVar);
                    i2 |= 16;
                    z = z;
                    fVar = fVar;
                    break;
                case 5:
                    g0Var = (g0) aVarB.x(serialDescriptor, 5, e0.f84417a, g0Var);
                    i2 |= 32;
                    z = z;
                    fVar = fVar;
                    break;
                case 6:
                    xVar = (x) aVarB.x(serialDescriptor, 6, v.f84472a, xVar);
                    i2 |= 64;
                    z = z;
                    fVar = fVar;
                    break;
                case 7:
                    a0Var = (a0) aVarB.x(serialDescriptor, 7, y.f84478a, a0Var);
                    i2 |= 128;
                    z = z;
                    fVar = fVar;
                    break;
                case 8:
                    d0Var = (d0) aVarB.x(serialDescriptor, 8, b0.f84404a, d0Var);
                    i2 |= 256;
                    z = z;
                    fVar = fVar;
                    break;
                case 9:
                    j0Var = (j0) aVarB.x(serialDescriptor, 9, h0.f84426a, j0Var);
                    i2 |= 512;
                    z = z;
                    fVar = fVar;
                    break;
                case 10:
                    m0Var = (m0) aVarB.x(serialDescriptor, 10, k0.f84434a, m0Var);
                    i2 |= 1024;
                    z = z;
                    fVar = fVar;
                    break;
                case 11:
                    s0Var = (s0) aVarB.x(serialDescriptor, 11, q0.f84451a, s0Var);
                    i2 |= Barcode.FORMAT_PDF417;
                    z = z;
                    fVar = fVar;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new u(i2, fVar, cVar, iVar, lVar, oVar, g0Var, xVar, a0Var, d0Var, j0Var, m0Var, s0Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        u uVar = (u) obj;
        uVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, d.f84411a, uVar.f84461a);
        bVarB.C(serialDescriptor, 1, a.f84395a, uVar.b);
        bVarB.C(serialDescriptor, 2, g.f84424a, uVar.f84462c);
        bVarB.C(serialDescriptor, 3, j.f84430a, uVar.f84463d);
        bVarB.C(serialDescriptor, 4, m.f84440a, uVar.f84464e);
        bVarB.C(serialDescriptor, 5, e0.f84417a, uVar.f84465f);
        bVarB.C(serialDescriptor, 6, v.f84472a, uVar.f84466g);
        bVarB.C(serialDescriptor, 7, y.f84478a, uVar.f84467h);
        bVarB.C(serialDescriptor, 8, b0.f84404a, uVar.f84468i);
        bVarB.C(serialDescriptor, 9, h0.f84426a, uVar.f84469j);
        bVarB.C(serialDescriptor, 10, k0.f84434a, uVar.f84470k);
        bVarB.C(serialDescriptor, 11, q0.f84451a, uVar.f84471l);
        bVarB.c(serialDescriptor);
    }
}
