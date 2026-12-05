package kotlinx.serialization.json.internal;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptySet;
import kotlin.collections.p0;
import kotlin.collections.z0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: loaded from: classes8.dex */
public class p extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.serialization.json.z f88669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SerialDescriptor f88670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f88671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f88672i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(kotlinx.serialization.json.b bVar, kotlinx.serialization.json.z zVar, String str, SerialDescriptor serialDescriptor) {
        super(bVar, str);
        bVar.getClass();
        zVar.getClass();
        this.f88669f = zVar;
        this.f88670g = serialDescriptor;
    }

    @Override // kotlinx.serialization.json.internal.a, kotlinx.serialization.encoding.Decoder
    public final boolean A() {
        return !this.f88672i && super.A();
    }

    @Override // kotlinx.serialization.json.internal.a
    public kotlinx.serialization.json.l F(String str) {
        str.getClass();
        return (kotlinx.serialization.json.l) p0.d(T(), str);
    }

    @Override // kotlinx.serialization.json.internal.a
    public String R(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        kotlinx.serialization.json.b bVar = this.f88641c;
        k.i(serialDescriptor, bVar);
        String strF = serialDescriptor.f(i2);
        if (this.f88643e.f88628g && !T().f88705a.keySet().contains(strF)) {
            com.facebook.internal.gatekeeper.b bVar2 = bVar.f88606c;
            androidx.compose.animation.core.d dVar = new androidx.compose.animation.core.d(22, serialDescriptor, bVar);
            bVar2.getClass();
            ConcurrentHashMap concurrentHashMap = bVar2.f16279a;
            Map map = (Map) concurrentHashMap.get(serialDescriptor);
            Object obj = null;
            m mVar = k.f88659a;
            Object objInvoke = map != null ? map.get(mVar) : null;
            if (objInvoke == null) {
                objInvoke = null;
            }
            if (objInvoke == null) {
                objInvoke = dVar.invoke();
                Object concurrentHashMap2 = concurrentHashMap.get(serialDescriptor);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(serialDescriptor, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(mVar, objInvoke);
            }
            Map map2 = (Map) objInvoke;
            for (Object obj2 : T().f88705a.keySet()) {
                Integer num = (Integer) map2.get((String) obj2);
                if (num != null && num.intValue() == i2) {
                    obj = obj2;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return strF;
    }

    @Override // kotlinx.serialization.json.internal.a
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public kotlinx.serialization.json.z T() {
        return this.f88669f;
    }

    @Override // kotlinx.serialization.json.internal.a, kotlinx.serialization.encoding.Decoder
    public final kotlinx.serialization.encoding.a b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        SerialDescriptor serialDescriptor2 = this.f88670g;
        if (serialDescriptor != serialDescriptor2) {
            return super.b(serialDescriptor);
        }
        kotlinx.serialization.json.l lVarG = G();
        String strI = serialDescriptor2.i();
        boolean z = lVarG instanceof kotlinx.serialization.json.z;
        kotlinx.serialization.json.b bVar = this.f88641c;
        if (z) {
            return new p(bVar, (kotlinx.serialization.json.z) lVarG, this.f88642d, serialDescriptor2);
        }
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(kotlinx.serialization.json.z.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarG.getClass()).f() + " as the serialized body of " + strI, V(), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarG.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.json.internal.a, kotlinx.serialization.encoding.a
    public void c(SerialDescriptor serialDescriptor) {
        Set setI;
        serialDescriptor.getClass();
        kotlinx.serialization.json.b bVar = this.f88641c;
        if (k.h(serialDescriptor, bVar) || (serialDescriptor.d() instanceof kotlinx.serialization.descriptors.e)) {
            return;
        }
        k.i(serialDescriptor, bVar);
        if (this.f88643e.f88628g) {
            Set setA = j1.a(serialDescriptor);
            com.facebook.internal.gatekeeper.b bVar2 = bVar.f88606c;
            bVar2.getClass();
            Map map = (Map) bVar2.f16279a.get(serialDescriptor);
            Object obj = map != null ? map.get(k.f88659a) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = EmptySet.f87282a;
            }
            setI = z0.i(setA, setKeySet);
        } else {
            setI = j1.a(serialDescriptor);
        }
        for (String str : T().f88705a.keySet()) {
            if (!setI.contains(str) && !Intrinsics.e(str, this.f88642d)) {
                throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, defpackage.w.e('\'', "Encountered an unknown key '", str), V(), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.", bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, T().toString()).toString() : null));
            }
        }
    }

    @Override // kotlinx.serialization.encoding.a
    public int o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        while (this.f88671h < serialDescriptor.e()) {
            int i2 = this.f88671h;
            this.f88671h = i2 + 1;
            String strS = S(serialDescriptor, i2);
            int i3 = this.f88671h - 1;
            this.f88672i = false;
            if (!T().containsKey(strS)) {
                boolean z = (this.f88641c.f88605a.f88625d || serialDescriptor.j(i3) || !serialDescriptor.h(i3).b()) ? false : true;
                this.f88672i = z;
                if (z) {
                }
            }
            this.f88643e.getClass();
            return i3;
        }
        return -1;
    }

    public /* synthetic */ p(kotlinx.serialization.json.b bVar, kotlinx.serialization.json.z zVar, String str, int i2) {
        this(bVar, zVar, (i2 & 4) != 0 ? null : str, (SerialDescriptor) null);
    }
}
