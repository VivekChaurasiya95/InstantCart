package com.swiggy.lynx.plugin.core.webnavigate;

import com.swiggy.lynx.model.request.f;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27000a;
    public static final /* synthetic */ l1 b;

    static {
        a aVar = new a();
        f27000a = aVar;
        l1 l1Var = new l1("com.swiggy.lynx.plugin.core.webnavigate.WebNavigateRequestPayload", aVar, 7);
        l1Var.k(PaymentConstants.URL, false);
        l1Var.k("headers", true);
        l1Var.k("openAsExternal", false);
        l1Var.k("showLoader", false);
        l1Var.k("showBack", false);
        l1Var.k("callbackUrl", false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        r0 r0Var = new r0(z1Var, z1Var);
        h hVar = h.f88527a;
        return new KSerializer[]{z1Var, r0Var, hVar, hVar, hVar, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        Object objX = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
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
                    z1 z1Var = z1.f88597a;
                    objX = aVarB.x(l1Var, 1, new r0(z1Var, z1Var), objX);
                    i2 |= 2;
                    break;
                case 2:
                    z2 = aVarB.z(l1Var, 2);
                    i2 |= 4;
                    break;
                case 3:
                    z3 = aVarB.z(l1Var, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z4 = aVarB.z(l1Var, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM2 = aVarB.m(l1Var, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM3 = aVarB.m(l1Var, 6);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(l1Var);
        return new c(i2, strM, (Map) objX, z2, z3, z4, strM2, strM3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        l1 l1Var = b;
        kotlinx.serialization.encoding.b bVarB = encoder.b(l1Var);
        f.write$Self(cVar, bVarB, l1Var);
        String str = cVar.f27001a;
        Map map = cVar.b;
        bVarB.z(l1Var, 0, str);
        if (bVarB.o(l1Var) || !Intrinsics.e(map, new HashMap())) {
            z1 z1Var = z1.f88597a;
            bVarB.C(l1Var, 1, new r0(z1Var, z1Var), map);
        }
        bVarB.y(l1Var, 2, cVar.f27002c);
        bVarB.y(l1Var, 3, cVar.f27003d);
        bVarB.y(l1Var, 4, cVar.f27004e);
        bVarB.z(l1Var, 5, cVar.f27005f);
        bVarB.z(l1Var, 6, cVar.f27006g);
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
