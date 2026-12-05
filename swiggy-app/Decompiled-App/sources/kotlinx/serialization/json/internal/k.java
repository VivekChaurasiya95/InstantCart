package kotlinx.serialization.json.internal;

import com.google.android.gms.common.api.internal.e0;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.JsonEncodingException;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f88659a = new m();

    public static final void a(kotlinx.serialization.json.b bVar, kotlinx.serialization.h hVar, kotlinx.serialization.h hVar2, String str) {
        SerialDescriptor descriptor = hVar2.getDescriptor();
        descriptor.getClass();
        bVar.getClass();
        i(descriptor, bVar);
        if (j1.a(descriptor).contains(str)) {
            String strI = hVar.getDescriptor().i();
            String strI2 = hVar2.getDescriptor().i();
            throw new JsonEncodingException(androidx.camera.camera2.internal.l.v(defpackage.w.w("Class '", strI2, "' cannot be serialized ", (bVar.f88605a.f88629h == ClassDiscriminatorMode.ALL_JSON_OBJECTS && Intrinsics.e(strI, strI2)) ? "in ALL_JSON_OBJECTS class discriminator mode" : defpackage.w.e('\'', "as base class '", strI), " because it has property name that conflicts with JSON class discriminator '"), str, "'."), "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
        }
    }

    public static final SerialDescriptor b(e0 e0Var, SerialDescriptor serialDescriptor) {
        SerialDescriptor serialDescriptorB;
        serialDescriptor.getClass();
        e0Var.getClass();
        if (Intrinsics.e(serialDescriptor.d(), kotlinx.serialization.descriptors.h.b)) {
            SerialDescriptor serialDescriptorN = com.google.android.play.core.splitinstall.l.n(e0Var, serialDescriptor);
            if (serialDescriptorN != null && (serialDescriptorB = b(e0Var, serialDescriptorN)) != null) {
                return serialDescriptorB;
            }
        } else if (serialDescriptor.isInline()) {
            return b(e0Var, serialDescriptor.h(0));
        }
        return serialDescriptor;
    }

    public static final byte c(char c2) {
        if (c2 < '~') {
            return e.b[c2];
        }
        return (byte) 0;
    }

    public static final void d(com.facebook.appevents.internal.e eVar) {
        eVar.getClass();
        if (eVar instanceof kotlinx.serialization.descriptors.i) {
            defpackage.e.f("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (eVar instanceof kotlinx.serialization.descriptors.f) {
            defpackage.e.f("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (eVar instanceof kotlinx.serialization.descriptors.e) {
            defpackage.e.f("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String e(SerialDescriptor serialDescriptor, kotlinx.serialization.json.b bVar) {
        serialDescriptor.getClass();
        bVar.getClass();
        for (Annotation annotation : serialDescriptor.getAnnotations()) {
            if (annotation instanceof kotlinx.serialization.json.h) {
                return ((kotlinx.serialization.json.h) annotation).discriminator();
            }
        }
        return bVar.f88605a.f88627f;
    }

    public static final int f(SerialDescriptor serialDescriptor, kotlinx.serialization.json.b bVar, String str) {
        serialDescriptor.getClass();
        bVar.getClass();
        str.getClass();
        i(serialDescriptor, bVar);
        int iC = serialDescriptor.c(str);
        if (iC != -3 || !bVar.f88605a.f88628g) {
            return iC;
        }
        com.facebook.internal.gatekeeper.b bVar2 = bVar.f88606c;
        androidx.compose.animation.core.d dVar = new androidx.compose.animation.core.d(22, serialDescriptor, bVar);
        bVar2.getClass();
        ConcurrentHashMap concurrentHashMap = bVar2.f16279a;
        Map map = (Map) concurrentHashMap.get(serialDescriptor);
        m mVar = f88659a;
        Object obj = map != null ? map.get(mVar) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = dVar.invoke();
            Object concurrentHashMap2 = concurrentHashMap.get(serialDescriptor);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(serialDescriptor, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(mVar, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int g(SerialDescriptor serialDescriptor, kotlinx.serialization.json.b bVar, String str, String str2) {
        serialDescriptor.getClass();
        bVar.getClass();
        str.getClass();
        int iF = f(serialDescriptor, bVar, str);
        if (iF != -3) {
            return iF;
        }
        throw new SerializationException(serialDescriptor.i() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static final boolean h(SerialDescriptor serialDescriptor, kotlinx.serialization.json.b bVar) {
        serialDescriptor.getClass();
        bVar.getClass();
        if (bVar.f88605a.b) {
            return true;
        }
        List annotations = serialDescriptor.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof kotlinx.serialization.json.q) {
                return true;
            }
        }
        return false;
    }

    public static final void i(SerialDescriptor serialDescriptor, kotlinx.serialization.json.b bVar) {
        serialDescriptor.getClass();
        bVar.getClass();
        Intrinsics.e(serialDescriptor.d(), kotlinx.serialization.descriptors.j.b);
    }

    public static final Object j(kotlinx.serialization.json.b bVar, String str, kotlinx.serialization.json.z zVar, kotlinx.serialization.b bVar2) {
        bVar.getClass();
        str.getClass();
        return new p(bVar, zVar, str, bVar2.getDescriptor()).D(bVar2);
    }

    public static final WriteMode k(SerialDescriptor serialDescriptor, kotlinx.serialization.json.b bVar) {
        serialDescriptor.getClass();
        com.facebook.appevents.internal.e eVarD = serialDescriptor.d();
        if (eVarD instanceof kotlinx.serialization.descriptors.e) {
            return WriteMode.POLY_OBJ;
        }
        if (Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.f88493c)) {
            return WriteMode.LIST;
        }
        if (!Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.f88494d)) {
            return WriteMode.OBJ;
        }
        SerialDescriptor serialDescriptorB = b(bVar.b, serialDescriptor.h(0));
        com.facebook.appevents.internal.e eVarD2 = serialDescriptorB.d();
        if ((eVarD2 instanceof kotlinx.serialization.descriptors.f) || Intrinsics.e(eVarD2, kotlinx.serialization.descriptors.i.b)) {
            return WriteMode.MAP;
        }
        throw kotlin.jvm.internal.m.c(serialDescriptorB);
    }

    public static final void l(String str, kotlinx.serialization.json.l lVar) {
        lVar.getClass();
        throw new JsonEncodingException("Class with serial name " + str + " cannot be serialized polymorphically because it is represented as " + kotlin.jvm.internal.q.a(lVar.getClass()).f() + FilenameUtils.EXTENSION_SEPARATOR, "Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
    }

    public static final String m(byte b) {
        if (b == 1) {
            return "quotation mark '\"'";
        }
        if (b == 2) {
            return "string escape sequence '\\'";
        }
        if (b == 4) {
            return "comma ','";
        }
        if (b == 5) {
            return "colon ':'";
        }
        if (b == 6) {
            return "start of the object '{'";
        }
        if (b == 7) {
            return "end of the object '}'";
        }
        if (b == 8) {
            return "start of the array '['";
        }
        if (b == 9) {
            return "end of the array ']'";
        }
        if (b == 10) {
            return "end of the input";
        }
        return b == 127 ? "invalid token" : "valid token";
    }
}
