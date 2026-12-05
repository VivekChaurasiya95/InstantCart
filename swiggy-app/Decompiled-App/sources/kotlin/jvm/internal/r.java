package kotlin.jvm.internal;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    public static String a(k kVar) {
        String string = kVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public static a0 b(kotlin.reflect.d dVar, List list, boolean z) {
        list.getClass();
        return new a0(dVar, list, null, z ? 1 : 0);
    }
}
