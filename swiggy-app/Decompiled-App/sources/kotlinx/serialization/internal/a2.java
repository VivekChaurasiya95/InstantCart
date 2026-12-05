package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f88506a = new Object();

    public static final void a(int[] iArr, int[] iArr2, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        ArrayList arrayList = new ArrayList();
        int length = iArr2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr2[i2] & (~iArr[i2]);
            if (i3 != 0) {
                for (int i4 = 0; i4 < 32; i4++) {
                    if ((i3 & 1) != 0) {
                        arrayList.add(serialDescriptor.f((i2 * 32) + i4));
                    }
                    i3 >>>= 1;
                }
            }
        }
        throw new MissingFieldException(serialDescriptor.i(), arrayList);
    }

    public static final void b(int i2, int i3, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        ArrayList arrayList = new ArrayList();
        int i4 = (~i2) & i3;
        for (int i5 = 0; i5 < 32; i5++) {
            if ((i4 & 1) != 0) {
                arrayList.add(serialDescriptor.f(i5));
            }
            i4 >>>= 1;
        }
        throw new MissingFieldException(serialDescriptor.i(), arrayList);
    }

    public static final void c(String str, kotlin.reflect.c cVar) {
        String string;
        cVar.getClass();
        StringBuilder sb = new StringBuilder("in the polymorphic scope of '");
        kotlin.jvm.internal.f fVar = (kotlin.jvm.internal.f) cVar;
        sb.append(fVar.f());
        sb.append('\'');
        String string2 = sb.toString();
        if (str == null) {
            string = defpackage.w.e(FilenameUtils.EXTENSION_SEPARATOR, "Class discriminator was missing and no default serializers were registered ", string2);
        } else {
            StringBuilder sbW = defpackage.w.w("Serializer for subclass '", str, "' is not found ", string2, ".\nCheck if class with serial name '");
            androidx.compose.ui.unit.a.z(sbW, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbW.append(fVar.f());
            sbW.append("' has to be sealed and '@Serializable'.");
            string = sbW.toString();
        }
        throw new SerializationException(string);
    }

    public static final void d(kotlin.jvm.internal.f fVar, kotlin.reflect.c cVar) {
        cVar.getClass();
        String strF = fVar.f();
        if (strF == null) {
            strF = String.valueOf(fVar);
        }
        c(strF, cVar);
        throw null;
    }
}
