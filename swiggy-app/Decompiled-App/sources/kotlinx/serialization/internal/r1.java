package kotlinx.serialization.internal;

import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.time.Instant;
import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MapBuilder f88569a;

    static {
        MapBuilder mapBuilder = new MapBuilder();
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(String.class);
        com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
        mapBuilder.put(fVarA, z1.f88597a);
        kotlin.jvm.internal.f fVarA2 = kotlin.jvm.internal.q.a(Character.TYPE);
        kotlin.jvm.internal.c.f87436a.getClass();
        mapBuilder.put(fVarA2, q.f88565a);
        mapBuilder.put(kotlin.jvm.internal.q.a(char[].class), p.f88563c);
        kotlin.jvm.internal.f fVarA3 = kotlin.jvm.internal.q.a(Double.TYPE);
        kotlin.jvm.internal.h.f87440a.getClass();
        mapBuilder.put(fVarA3, x.f88583a);
        mapBuilder.put(kotlin.jvm.internal.q.a(double[].class), w.f88579c);
        kotlin.jvm.internal.f fVarA4 = kotlin.jvm.internal.q.a(Float.TYPE);
        kotlin.jvm.internal.i.f87441a.getClass();
        mapBuilder.put(fVarA4, e0.f88518a);
        mapBuilder.put(kotlin.jvm.internal.q.a(float[].class), d0.f88514c);
        kotlin.jvm.internal.f fVarA5 = kotlin.jvm.internal.q.a(Long.TYPE);
        kotlin.jvm.internal.o.f87455a.getClass();
        mapBuilder.put(fVarA5, v0.f88578a);
        mapBuilder.put(kotlin.jvm.internal.q.a(long[].class), u0.f88576c);
        kotlin.jvm.internal.f fVarA6 = kotlin.jvm.internal.q.a(kotlin.v.class);
        kotlin.v.b.getClass();
        mapBuilder.put(fVarA6, j2.f88536a);
        kotlin.jvm.internal.f fVarA7 = kotlin.jvm.internal.q.a(Integer.TYPE);
        kotlin.jvm.internal.l.f87442a.getClass();
        mapBuilder.put(fVarA7, o0.f88561a);
        mapBuilder.put(kotlin.jvm.internal.q.a(int[].class), n0.f88558c);
        kotlin.jvm.internal.f fVarA8 = kotlin.jvm.internal.q.a(kotlin.s.class);
        kotlin.s.b.getClass();
        mapBuilder.put(fVarA8, g2.f88526a);
        kotlin.jvm.internal.f fVarA9 = kotlin.jvm.internal.q.a(Short.TYPE);
        kotlin.jvm.internal.s.f87458a.getClass();
        mapBuilder.put(fVarA9, y1.f88590a);
        mapBuilder.put(kotlin.jvm.internal.q.a(short[].class), x1.f88585c);
        kotlin.jvm.internal.f fVarA10 = kotlin.jvm.internal.q.a(kotlin.z.class);
        kotlin.z.b.getClass();
        mapBuilder.put(fVarA10, m2.f88556a);
        kotlin.jvm.internal.f fVarA11 = kotlin.jvm.internal.q.a(Byte.TYPE);
        kotlin.jvm.internal.b.f87435a.getClass();
        mapBuilder.put(fVarA11, k.f88537a);
        mapBuilder.put(kotlin.jvm.internal.q.a(byte[].class), j.f88533c);
        kotlin.jvm.internal.f fVarA12 = kotlin.jvm.internal.q.a(kotlin.o.class);
        kotlin.o.b.getClass();
        mapBuilder.put(fVarA12, d2.f88516a);
        kotlin.jvm.internal.f fVarA13 = kotlin.jvm.internal.q.a(Boolean.TYPE);
        kotlin.jvm.internal.a.f87430a.getClass();
        mapBuilder.put(fVarA13, h.f88527a);
        mapBuilder.put(kotlin.jvm.internal.q.a(boolean[].class), g.f88524c);
        kotlin.jvm.internal.f fVarA14 = kotlin.jvm.internal.q.a(Unit.class);
        Unit.f87273a.getClass();
        mapBuilder.put(fVarA14, n2.b);
        mapBuilder.put(kotlin.jvm.internal.q.a(Void.class), e1.f88519a);
        try {
            kotlin.jvm.internal.f fVarA15 = kotlin.jvm.internal.q.a(kotlin.time.f.class);
            kotlin.time.f.b.getClass();
            mapBuilder.put(fVarA15, y.f88586a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapBuilder.put(kotlin.jvm.internal.q.a(kotlin.w.class), i2.f88532c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapBuilder.put(kotlin.jvm.internal.q.a(kotlin.t.class), f2.f88523c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapBuilder.put(kotlin.jvm.internal.q.a(kotlin.a0.class), l2.f88553c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapBuilder.put(kotlin.jvm.internal.q.a(kotlin.q.class), c2.f88513c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            mapBuilder.put(kotlin.jvm.internal.q.a(Uuid.class), o2.f88562a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            kotlin.jvm.internal.f fVarA16 = kotlin.jvm.internal.q.a(Instant.class);
            Instant instant = Instant.f87569c;
            mapBuilder.put(fVarA16, l0.f88542a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        f88569a = mapBuilder.b();
    }

    public static final void a(String str) {
        for (KSerializer kSerializer : (kotlin.collections.builders.j) f88569a.values()) {
            if (str.equals(kSerializer.getDescriptor().i())) {
                StringBuilder sbV = defpackage.w.v("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbV.append(kotlin.jvm.internal.q.a(kSerializer.getClass()).f());
                sbV.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                com.google.gson.internal.c.t(kotlin.text.r.c(sbV.toString()));
                return;
            }
        }
    }
}
