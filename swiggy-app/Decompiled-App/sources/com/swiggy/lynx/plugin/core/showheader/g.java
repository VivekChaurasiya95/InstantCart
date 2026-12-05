package com.swiggy.lynx.plugin.core.showheader;

import com.facebook.appevents.j;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f26990a;
    public static final /* synthetic */ l1 b;

    static {
        g gVar = new g();
        f26990a = gVar;
        l1 l1Var = new l1("com.swiggy.lynx.plugin.core.showheader.TrailingData", gVar, 6);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k(PaymentConstants.URL, true);
        l1Var.k("message", true);
        l1Var.k("iconToken", true);
        l1Var.k("iconImgId", true);
        l1Var.k("buttonLabels", false);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), new kotlinx.serialization.internal.e(com.swiggy.lynx.plugin.core.common.a.f26955a, 0)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        boolean z = true;
        int i2 = 0;
        Object objN = null;
        String strM = null;
        Object objN2 = null;
        Object objN3 = null;
        Object objN4 = null;
        Object objX = null;
        while (z) {
            int iO = aVarB.o(l1Var);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(l1Var, 0);
                    i2 |= 1;
                    break;
                case 1:
                    objN = aVarB.n(l1Var, 1, z1.f88597a, objN);
                    i2 |= 2;
                    break;
                case 2:
                    objN2 = aVarB.n(l1Var, 2, z1.f88597a, objN2);
                    i2 |= 4;
                    break;
                case 3:
                    objN3 = aVarB.n(l1Var, 3, z1.f88597a, objN3);
                    i2 |= 8;
                    break;
                case 4:
                    objN4 = aVarB.n(l1Var, 4, z1.f88597a, objN4);
                    i2 |= 16;
                    break;
                case 5:
                    objX = aVarB.x(l1Var, 5, new kotlinx.serialization.internal.e(com.swiggy.lynx.plugin.core.common.a.f26955a, 0), objX);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(l1Var);
        return new i(strM, (String) objN, (String) objN2, (String) objN3, (String) objN4, i2, (List) objX);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        l1 l1Var = b;
        kotlinx.serialization.encoding.b bVarB = encoder.b(l1Var);
        String str = iVar.f26991a;
        String str2 = iVar.f26994e;
        String str3 = iVar.f26993d;
        String str4 = iVar.f26992c;
        String str5 = iVar.b;
        bVarB.z(l1Var, 0, str);
        if (bVarB.o(l1Var) || str5 != null) {
            bVarB.i(l1Var, 1, z1.f88597a, str5);
        }
        if (bVarB.o(l1Var) || str4 != null) {
            bVarB.i(l1Var, 2, z1.f88597a, str4);
        }
        if (bVarB.o(l1Var) || str3 != null) {
            bVarB.i(l1Var, 3, z1.f88597a, str3);
        }
        if (bVarB.o(l1Var) || str2 != null) {
            bVarB.i(l1Var, 4, z1.f88597a, str2);
        }
        bVarB.C(l1Var, 5, new kotlinx.serialization.internal.e(com.swiggy.lynx.plugin.core.common.a.f26955a, 0), iVar.f26995f);
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
