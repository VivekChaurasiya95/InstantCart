package kotlinx.serialization.internal;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements KSerializer {
    public kotlinx.serialization.b a(kotlinx.serialization.encoding.a aVar, String str) {
        com.google.android.gms.common.api.internal.e0 e0VarA = aVar.a();
        kotlin.reflect.c cVarC = c();
        e0VarA.getClass();
        cVarC.getClass();
        Map map = (Map) ((Map) e0VarA.f20622e).get(cVarC);
        KSerializer kSerializer = map != null ? (KSerializer) map.get(str) : null;
        if (!(kSerializer instanceof KSerializer)) {
            kSerializer = null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        Object obj = ((Map) e0VarA.f20623f).get(cVarC);
        Function1 function1 = kotlin.jvm.internal.u.H(1, obj) ? (Function1) obj : null;
        if (function1 != null) {
            return (kotlinx.serialization.b) function1.invoke(str);
        }
        return null;
    }

    public kotlinx.serialization.h b(Encoder encoder, Object obj) {
        obj.getClass();
        return encoder.a().d(c(), obj);
    }

    public abstract kotlin.reflect.c c();

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.a aVarB = decoder.b(descriptor);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object objX = null;
        while (true) {
            int iO = aVarB.o(getDescriptor());
            if (iO == -1) {
                if (objX != null) {
                    aVarB.c(descriptor);
                    return objX;
                }
                kotlinx.io.a.x((String) ref$ObjectRef.f87429a, "Polymorphic value has not been read for class ");
                return null;
            }
            if (iO != 0) {
                Object obj = ref$ObjectRef.f87429a;
                if (iO != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) obj;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb.append(str);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iO);
                    throw new SerializationException(sb.toString());
                }
                if (obj == null) {
                    com.google.gson.internal.c.t("Cannot read polymorphic value before its type token");
                    return null;
                }
                ref$ObjectRef.f87429a = obj;
                objX = aVarB.x(getDescriptor(), iO, com.facebook.appevents.f.o(this, aVarB, (String) obj), null);
            } else {
                ref$ObjectRef.f87429a = aVarB.m(getDescriptor(), iO);
            }
        }
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        obj.getClass();
        kotlinx.serialization.h hVarP = com.facebook.appevents.f.p(this, encoder, obj);
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.b bVarB = encoder.b(descriptor);
        bVarB.z(getDescriptor(), 0, hVarP.getDescriptor().i());
        bVarB.C(getDescriptor(), 1, hVarP, obj);
        bVarB.c(descriptor);
    }
}
