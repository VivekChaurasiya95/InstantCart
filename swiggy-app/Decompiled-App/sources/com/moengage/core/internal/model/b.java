package com.moengage.core.internal.model;

import com.moengage.core.model.data.UserAttributeLevel;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f24212a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f24212a = bVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.Attribute", bVar, 4);
        l1Var.k("name", false);
        l1Var.k("value", false);
        l1Var.k("attributeType", false);
        l1Var.k("attributeLevel", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = d.f24216e;
        return new KSerializer[]{z1.f88597a, kSerializerArr[1], kSerializerArr[2], kSerializerArr[3]};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = d.f24216e;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        Object objX = null;
        AttributeType attributeType = null;
        UserAttributeLevel userAttributeLevel = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                objX = aVarB.x(serialDescriptor, 1, kSerializerArr[1], objX);
                i2 |= 2;
            } else if (iO == 2) {
                attributeType = (AttributeType) aVarB.x(serialDescriptor, 2, kSerializerArr[2], attributeType);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                userAttributeLevel = (UserAttributeLevel) aVarB.x(serialDescriptor, 3, kSerializerArr[3], userAttributeLevel);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new d(i2, strM, objX, attributeType, userAttributeLevel);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = d.f24216e;
        String str = dVar.f24217a;
        UserAttributeLevel userAttributeLevel = dVar.f24219d;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], dVar.b);
        bVarB.C(serialDescriptor, 2, kSerializerArr[2], dVar.f24218c);
        if (bVarB.o(serialDescriptor) || userAttributeLevel != UserAttributeLevel.PROJECT) {
            bVarB.C(serialDescriptor, 3, kSerializerArr[3], userAttributeLevel);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
