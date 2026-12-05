package com.mixpanel.android.sessionreplay.models;

import com.newrelic.agent.android.util.Constants;
import java.util.LinkedHashMap;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f23660a = new d0();
    public static final kotlinx.serialization.descriptors.g b;

    static {
        SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
        if (StringsKt.T("SessionEventData")) {
            com.google.gson.internal.c.t("Blank serial names are prohibited");
            return;
        }
        kotlinx.serialization.descriptors.a aVar = new kotlinx.serialization.descriptors.a("SessionEventData");
        EmptyList emptyList = EmptyList.f87280a;
        z1 z1Var = z1.f88597a;
        aVar.a("discriminator", z1.b, emptyList);
        b = new kotlinx.serialization.descriptors.g("SessionEventData", kotlinx.serialization.descriptors.j.b, aVar.f88467c.size(), kotlin.collections.x.S(serialDescriptorArr), aVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        String strA;
        kotlinx.serialization.json.j jVar = decoder instanceof kotlinx.serialization.json.j ? (kotlinx.serialization.json.j) decoder : null;
        if (jVar == null) {
            throw new SerializationException("This class can be loaded only by JSON");
        }
        kotlinx.serialization.json.z zVarJ = kotlinx.serialization.json.m.j(jVar.i());
        kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) zVarJ.get("discriminator");
        if (lVar == null || (strA = kotlinx.serialization.json.m.k(lVar).a()) == null) {
            throw new SerializationException("Missing discriminator");
        }
        switch (strA.hashCode()) {
            case -1095013018:
                if (strA.equals("dimension")) {
                    return (c0) jVar.d().a(v.Companion.serializer(), zVarJ);
                }
                break;
            case 3386882:
                if (strA.equals("node")) {
                    return (c0) jVar.d().a(y.Companion.serializer(), zVarJ);
                }
                break;
            case 405645655:
                if (strA.equals(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)) {
                    return (c0) jVar.d().a(o.Companion.serializer(), zVarJ);
                }
                break;
            case 747804969:
                if (strA.equals("position")) {
                    return (c0) jVar.d().a(b0.Companion.serializer(), zVarJ);
                }
                break;
            case 1044731056:
                if (strA.equals("detailed")) {
                    return (c0) jVar.d().a(s.Companion.serializer(), zVarJ);
                }
                break;
        }
        throw new SerializationException("Unknown discriminator: ".concat(strA));
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.serialization.json.l lVarC;
        c0 c0Var = (c0) obj;
        c0Var.getClass();
        kotlinx.serialization.json.p pVar = encoder instanceof kotlinx.serialization.json.p ? (kotlinx.serialization.json.p) encoder : null;
        if (pVar == null) {
            throw new SerializationException("This class can be saved only by JSON");
        }
        if (c0Var instanceof v) {
            lVarC = pVar.d().c(v.Companion.serializer(), c0Var);
        } else if (c0Var instanceof y) {
            lVarC = pVar.d().c(y.Companion.serializer(), c0Var);
        } else if (c0Var instanceof b0) {
            lVarC = pVar.d().c(b0.Companion.serializer(), c0Var);
        } else if (c0Var instanceof s) {
            lVarC = pVar.d().c(s.Companion.serializer(), c0Var);
        } else {
            if (!(c0Var instanceof o)) {
                androidx.work.impl.model.p.j();
                return;
            }
            lVarC = pVar.d().c(o.Companion.serializer(), c0Var);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlinx.serialization.json.m.j(lVarC));
        linkedHashMap.put("discriminator", kotlinx.serialization.json.m.c(c0Var.a()));
        pVar.A(new kotlinx.serialization.json.z(linkedHashMap));
    }
}
