package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 implements KSerializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n0 f26226c = new n0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.f f26227a;
    public final kotlinx.serialization.descriptors.g b;

    public n0() {
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(m0.class);
        this.f26227a = fVarA;
        this.b = com.facebook.internal.x.w("JsonContentPolymorphicSerializer<" + fVarA.f() + '>', kotlinx.serialization.descriptors.d.b, new SerialDescriptor[0]);
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        KSerializer kSerializerSerializer;
        kotlinx.serialization.json.j jVarD = in.swiggy.android.network.interceptors.v.d(decoder);
        kotlinx.serialization.json.l lVarI = jVarD.i();
        lVarI.getClass();
        kotlinx.serialization.json.z zVarJ = kotlinx.serialization.json.m.j(lVarI);
        kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) zVarJ.get("type");
        String strF = lVar != null ? kotlinx.serialization.json.m.f(kotlinx.serialization.json.m.k(lVar)) : null;
        if (Intrinsics.e(strF, "lingra")) {
            kSerializerSerializer = i0.Companion.serializer();
        } else if (Intrinsics.e(strF, "solid")) {
            kSerializerSerializer = l0.Companion.serializer();
        } else {
            kSerializerSerializer = zVarJ.containsKey("cl") ? i0.Companion.serializer() : l0.Companion.serializer();
        }
        kSerializerSerializer.getClass();
        return jVarD.d().a(kSerializerSerializer, lVarI);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return this.b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        obj.getClass();
        com.google.android.gms.common.api.internal.e0 e0VarA = encoder.a();
        kotlin.jvm.internal.f fVar = this.f26227a;
        KSerializer kSerializerD = e0VarA.d(fVar, obj);
        if (kSerializerD == null) {
            KSerializer kSerializerH = okio.b0.h(kotlin.jvm.internal.q.a(obj.getClass()));
            if (kSerializerH == null) {
                kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(obj.getClass());
                String strF = fVarA.f();
                if (strF == null) {
                    strF = String.valueOf(fVarA);
                }
                throw new SerializationException(androidx.camera.camera2.internal.l.q("Class '", strF, "' is not registered for polymorphic serialization ", "in the scope of '" + fVar.f() + '\'', ".\nMark the base class as 'sealed' or register the serializer explicitly."));
            }
            kSerializerD = kSerializerH;
        }
        ((KSerializer) kSerializerD).serialize(encoder, obj);
    }
}
