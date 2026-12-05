package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.k2;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.x2;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f26080a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        p pVar = new p();
        f26080a = pVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, pVar, 6);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("src", true);
        l1Var.k("st", true);
        l1Var.k("ph", true);
        l1Var.k("ti", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = r.f26092h;
        return new KSerializer[]{z1.f88597a, i1.f26047a, com.facebook.appevents.j.x((KSerializer) lazyArr[2].getF87262a()), k2.f26207a, com.facebook.appevents.j.x((KSerializer) lazyArr[4].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[5].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = r.f26092h;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        k1 k1Var = null;
        x2 x2Var = null;
        m2 m2Var = null;
        s4 s4Var = null;
        c3 c3Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    k1Var = (k1) aVarB.x(serialDescriptor, 1, i1.f26047a, k1Var);
                    i2 |= 2;
                    break;
                case 2:
                    x2Var = (x2) aVarB.n(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), x2Var);
                    i2 |= 4;
                    break;
                case 3:
                    m2Var = (m2) aVarB.x(serialDescriptor, 3, k2.f26207a, m2Var);
                    i2 |= 8;
                    break;
                case 4:
                    s4Var = (s4) aVarB.n(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), s4Var);
                    i2 |= 16;
                    break;
                case 5:
                    c3Var = (c3) aVarB.n(serialDescriptor, 5, (kotlinx.serialization.b) lazyArr[5].getF87262a(), c3Var);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new r(i2, strM, k1Var, x2Var, m2Var, s4Var, c3Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0080  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        r rVar = (r) obj;
        rVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = r.f26092h;
        String str = rVar.b;
        c3 c3Var = rVar.f26097g;
        s4 s4Var = rVar.f26096f;
        int i2 = rVar.f26095e;
        x2 x2Var = rVar.f26094d;
        k1 k1Var = rVar.f26093c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || x2Var != null) {
            bVarB.i(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), x2Var);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 3, k2.f26207a, new m2(i2));
        } else {
            m2.Companion.getClass();
            if (i2 != 2) {
                bVarB.C(serialDescriptor, 3, k2.f26207a, new m2(i2));
            }
        }
        if (bVarB.o(serialDescriptor) || s4Var != null) {
            bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), s4Var);
        }
        if (bVarB.o(serialDescriptor) || c3Var != null) {
            bVarB.i(serialDescriptor, 5, (kotlinx.serialization.h) lazyArr[5].getF87262a(), c3Var);
        }
        bVarB.c(serialDescriptor);
    }
}
