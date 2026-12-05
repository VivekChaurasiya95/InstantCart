package com.swiggy.lynx.plugin.core.showheader;

import com.facebook.appevents.j;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26984a;
    public static final /* synthetic */ l1 b;

    static {
        d dVar = new d();
        f26984a = dVar;
        l1 l1Var = new l1("com.swiggy.lynx.plugin.core.showheader.ShowHeaderRequestPayload", dVar, 6);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("show", false);
        l1Var.k("backURL", true);
        l1Var.k("titleAlignment", true);
        l1Var.k("backAlert", true);
        l1Var.k("trailingAlert", true);
        b = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, kotlinx.serialization.internal.h.f88527a, j.x(z1Var), j.x(z1Var), j.x(a.f26981a), j.x(g.f26990a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        l1 l1Var = b;
        kotlinx.serialization.encoding.a aVarB = decoder.b(l1Var);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        Object objN = null;
        String strM = null;
        Object objN2 = null;
        Object objN3 = null;
        Object objN4 = null;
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
                    z2 = aVarB.z(l1Var, 1);
                    i2 |= 2;
                    break;
                case 2:
                    objN = aVarB.n(l1Var, 2, z1.f88597a, objN);
                    i2 |= 4;
                    break;
                case 3:
                    objN2 = aVarB.n(l1Var, 3, z1.f88597a, objN2);
                    i2 |= 8;
                    break;
                case 4:
                    objN3 = aVarB.n(l1Var, 4, a.f26981a, objN3);
                    i2 |= 16;
                    break;
                case 5:
                    objN4 = aVarB.n(l1Var, 5, g.f26990a, objN4);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(l1Var);
        return new f(i2, strM, z2, (String) objN, (String) objN2, (c) objN3, (i) objN4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        l1 l1Var = b;
        kotlinx.serialization.encoding.b bVarB = encoder.b(l1Var);
        com.swiggy.lynx.model.request.f.write$Self(fVar, bVarB, l1Var);
        String str = fVar.f26985a;
        i iVar = fVar.f26989f;
        c cVar = fVar.f26988e;
        String str2 = fVar.f26987d;
        String str3 = fVar.f26986c;
        bVarB.z(l1Var, 0, str);
        bVarB.y(l1Var, 1, fVar.b);
        if (bVarB.o(l1Var) || str3 != null) {
            bVarB.i(l1Var, 2, z1.f88597a, str3);
        }
        if (bVarB.o(l1Var) || !Intrinsics.e(str2, "")) {
            bVarB.i(l1Var, 3, z1.f88597a, str2);
        }
        if (bVarB.o(l1Var) || cVar != null) {
            bVarB.i(l1Var, 4, a.f26981a, cVar);
        }
        if (bVarB.o(l1Var) || iVar != null) {
            bVarB.i(l1Var, 5, g.f26990a, iVar);
        }
        bVarB.c(l1Var);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
