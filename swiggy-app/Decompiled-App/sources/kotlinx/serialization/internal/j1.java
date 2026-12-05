package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SerialDescriptor[] f88535a = new SerialDescriptor[0];

    public static final Set a(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor instanceof m) {
            return ((m) serialDescriptor).a();
        }
        HashSet hashSet = new HashSet(serialDescriptor.e());
        int iE = serialDescriptor.e();
        for (int i2 = 0; i2 < iE; i2++) {
            hashSet.add(serialDescriptor.f(i2));
        }
        return hashSet;
    }

    public static final SerialDescriptor[] b(List list) {
        SerialDescriptor[] serialDescriptorArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? f88535a : serialDescriptorArr;
    }

    public static final b0 c(String str, Enum[] enumArr, String[] strArr, Annotation[][] annotationArr) {
        enumArr.getClass();
        a0 a0Var = new a0(str, enumArr.length);
        int length = enumArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Enum r5 = enumArr[i2];
            int i4 = i3 + 1;
            String strName = (String) kotlin.collections.x.C(i3, strArr);
            if (strName == null) {
                strName = r5.name();
            }
            a0Var.k(strName, false);
            Annotation[] annotationArr2 = (Annotation[]) kotlin.collections.x.C(i3, annotationArr);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    a0Var.l(annotation);
                }
            }
            i2++;
            i3 = i4;
        }
        b0 b0Var = new b0(str, enumArr);
        b0Var.f88509d = a0Var;
        return b0Var;
    }

    public static final int d(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        serialDescriptorArr.getClass();
        int iHashCode = (serialDescriptor.i().hashCode() * 31) + Arrays.hashCode(serialDescriptorArr);
        int iE = serialDescriptor.e();
        int i2 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iE > 0)) {
                break;
            }
            int i3 = iE - 1;
            int i4 = i2 * 31;
            String strI = serialDescriptor.h(serialDescriptor.e() - iE).i();
            if (strI != null) {
                iHashCode2 = strI.hashCode();
            }
            i2 = i4 + iHashCode2;
            iE = i3;
        }
        int iE2 = serialDescriptor.e();
        int iHashCode3 = 1;
        while (true) {
            if (!(iE2 > 0)) {
                return (((iHashCode * 31) + i2) * 31) + iHashCode3;
            }
            int i5 = iE2 - 1;
            int i6 = iHashCode3 * 31;
            com.facebook.appevents.internal.e eVarD = serialDescriptor.h(serialDescriptor.e() - iE2).d();
            iHashCode3 = i6 + (eVarD != null ? eVarD.hashCode() : 0);
            iE2 = i5;
        }
    }

    public static final kotlin.reflect.c e(kotlin.reflect.l lVar) {
        kotlin.reflect.d dVarC = lVar.c();
        if (dVarC instanceof kotlin.reflect.c) {
            return (kotlin.reflect.c) dVarC;
        }
        if (!(dVarC instanceof kotlin.jvm.internal.x)) {
            com.facebook.appevents.h.g(dVarC, "Only KClass supported as classifier, got ");
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + dVarC + " from generic non-reified function. Such functionality cannot be supported because " + dVarC + " is erased, either specify serializer explicitly or make calling function inline with reified " + dVarC + FilenameUtils.EXTENSION_SEPARATOR);
    }

    public static final String f(kotlin.reflect.c cVar) {
        cVar.getClass();
        String strF = ((kotlin.jvm.internal.f) cVar).f();
        if (strF == null) {
            strF = "<local class name not available>";
        }
        return defpackage.w.D("Serializer for class '", strF, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n");
    }

    public static final String g(SerialDescriptor serialDescriptor) {
        return CollectionsKt.b0(kotlin.ranges.r.k(0, serialDescriptor.e()), ", ", serialDescriptor.i() + '(', ")", new in.swiggy.dls.componentkit.orderitemcard.ui.c(serialDescriptor, 25), 24);
    }
}
