package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends kotlinx.serialization.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.f f88498a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f88499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f88500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f88501e;

    public f(String str, kotlin.jvm.internal.f fVar, kotlin.reflect.c[] cVarArr, KSerializer[] kSerializerArr) {
        this.f88498a = fVar;
        this.b = EmptyList.f87280a;
        this.f88499c = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new androidx.compose.animation.core.d(19, str, this));
        if (cVarArr.length != kSerializerArr.length) {
            com.facebook.appevents.h.h(fVar.f(), "All subclasses of sealed class ", " should be marked @Serializable");
            throw null;
        }
        int iMin = Math.min(cVarArr.length, kSerializerArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(new Pair(cVarArr[i2], kSerializerArr[i2]));
        }
        Map mapN = p0.n(arrayList);
        this.f88500d = mapN;
        Set<Map.Entry> setEntrySet = mapN.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strI = ((KSerializer) entry.getValue()).getDescriptor().i();
            Object obj = linkedHashMap.get(strI);
            if (obj == null) {
                linkedHashMap.containsKey(strI);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.f88498a);
                sb.append("' have the same serial name '");
                sb.append(strI);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append('\'');
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(strI, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (KSerializer) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f88501e = linkedHashMap2;
    }

    @Override // kotlinx.serialization.internal.b
    public final b a(kotlinx.serialization.encoding.a aVar, String str) {
        KSerializer kSerializer = (KSerializer) this.f88501e.get(str);
        return kSerializer != null ? kSerializer : super.a(aVar, str);
    }

    @Override // kotlinx.serialization.internal.b
    public final h b(Encoder encoder, Object obj) {
        obj.getClass();
        KSerializer kSerializer = (KSerializer) this.f88500d.get(q.a(obj.getClass()));
        KSerializer kSerializerB = kSerializer != null ? kSerializer : super.b(encoder, obj);
        if (kSerializerB != null) {
            return kSerializerB;
        }
        return null;
    }

    @Override // kotlinx.serialization.internal.b
    public final kotlin.reflect.c c() {
        return this.f88498a;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f88499c.getF87262a();
    }

    public f(String str, kotlin.jvm.internal.f fVar, kotlin.reflect.c[] cVarArr, KSerializer[] kSerializerArr, Annotation[] annotationArr) {
        this(str, fVar, cVarArr, kSerializerArr);
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }
}
