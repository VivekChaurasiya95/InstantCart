package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.f2;
import com.swiggy.android.dw.schema.properties.g2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f26070a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m mVar = new m();
        f26070a = mVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("icon", mVar, 4);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("i", true);
        l1Var.k("ti", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = o.f26075f;
        return new KSerializer[]{z1.f88597a, i1.f26047a, com.facebook.appevents.j.x((KSerializer) lazyArr[2].getF87262a()), lazyArr[3].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = o.f26075f;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        k1 k1Var = null;
        Icon icon = null;
        g2 g2Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                k1Var = (k1) aVarB.x(serialDescriptor, 1, i1.f26047a, k1Var);
                i2 |= 2;
            } else if (iO == 2) {
                icon = (Icon) aVarB.n(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), icon);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                g2Var = (g2) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), g2Var);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new o(i2, strM, k1Var, icon, g2Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = o.f26075f;
        String str = oVar.b;
        g2 g2Var = oVar.f26078e;
        Icon icon = oVar.f26077d;
        k1 k1Var = oVar.f26076c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || icon != null) {
            bVarB.i(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), icon);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(g2Var, new f2("#000000"))) {
            bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), g2Var);
        }
        bVarB.c(serialDescriptor);
    }
}
