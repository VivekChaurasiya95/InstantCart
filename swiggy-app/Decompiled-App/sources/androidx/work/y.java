package androidx.work;

import androidx.lifecycle.MutableLiveData;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public static final x b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f12909c = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12910a;

    public y() {
        this.f12910a = new LinkedHashMap();
    }

    public g a() {
        g gVar = new g((LinkedHashMap) this.f12910a);
        com.bumptech.glide.e.V(gVar);
        return gVar;
    }

    public void b(String str, Object obj) {
        str.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f12910a;
        if (obj == null) {
            obj = null;
        } else {
            kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(obj.getClass());
            if (!(fVarA.equals(kotlin.jvm.internal.q.a(Boolean.TYPE)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Byte.TYPE)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Integer.TYPE)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Long.TYPE)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Float.TYPE)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Double.TYPE)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(String.class)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Boolean[].class)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Byte[].class)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Integer[].class)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Long[].class)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Float[].class)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(Double[].class)) ? true : fVarA.equals(kotlin.jvm.internal.q.a(String[].class)))) {
                if (fVarA.equals(kotlin.jvm.internal.q.a(boolean[].class))) {
                    obj = h.a((boolean[]) obj);
                } else if (fVarA.equals(kotlin.jvm.internal.q.a(byte[].class))) {
                    obj = h.b((byte[]) obj);
                } else if (fVarA.equals(kotlin.jvm.internal.q.a(int[].class))) {
                    obj = h.e((int[]) obj);
                } else if (fVarA.equals(kotlin.jvm.internal.q.a(long[].class))) {
                    obj = h.f((long[]) obj);
                } else if (fVarA.equals(kotlin.jvm.internal.q.a(float[].class))) {
                    obj = h.d((float[]) obj);
                } else {
                    if (!fVarA.equals(kotlin.jvm.internal.q.a(double[].class))) {
                        retrofit2.b.b("Key ", str, " has invalid type ", fVarA);
                        return;
                    }
                    obj = h.c((double[]) obj);
                }
            }
        }
        linkedHashMap.put(str, obj);
    }

    public void c(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            b((String) entry.getKey(), entry.getValue());
        }
    }

    public y(MutableLiveData mutableLiveData, androidx.concurrent.futures.m mVar) {
        this.f12910a = mVar;
    }
}
