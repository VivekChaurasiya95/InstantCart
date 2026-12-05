package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes.dex */
public class e0 implements com.google.android.gms.common.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20619a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f20620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f20621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f20623f;

    public e0(String str, com.moengage.core.internal.utils.f fVar, String str2, com.moengage.core.model.f fVar2, com.bumptech.glide.manager.q qVar, boolean z) {
        str.getClass();
        fVar.getClass();
        str2.getClass();
        fVar2.getClass();
        qVar.getClass();
        this.b = str;
        this.f20620c = fVar;
        this.f20621d = str2;
        this.f20622e = fVar2;
        this.f20623f = qVar;
        this.f20619a = z;
        com.moengage.core.internal.utils.d.l();
    }

    public void a(kotlinx.serialization.modules.e eVar) {
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            kotlin.reflect.c cVar = (kotlin.reflect.c) entry.getKey();
            kotlinx.serialization.modules.c cVar2 = (kotlinx.serialization.modules.c) entry.getValue();
            if (cVar2 instanceof kotlinx.serialization.modules.a) {
                cVar.getClass();
                eVar.e(cVar, ((kotlinx.serialization.modules.a) cVar2).b());
            } else {
                if (!(cVar2 instanceof kotlinx.serialization.modules.b)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                eVar.g(cVar, ((kotlinx.serialization.modules.b) cVar2).b());
            }
        }
        for (Map.Entry entry2 : ((Map) this.f20620c).entrySet()) {
            kotlin.reflect.c cVar3 = (kotlin.reflect.c) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                kotlin.reflect.c cVar4 = (kotlin.reflect.c) entry3.getKey();
                KSerializer kSerializer = (KSerializer) entry3.getValue();
                cVar3.getClass();
                cVar4.getClass();
                kSerializer.getClass();
                eVar.b(cVar3, cVar4, kSerializer);
            }
        }
        for (Map.Entry entry4 : ((Map) this.f20621d).entrySet()) {
            kotlin.reflect.c cVar5 = (kotlin.reflect.c) entry4.getKey();
            Function1 function1 = (Function1) entry4.getValue();
            cVar5.getClass();
            function1.getClass();
            kotlin.jvm.internal.u.m(1, function1);
            eVar.f(cVar5, function1);
        }
        for (Map.Entry entry5 : ((Map) this.f20623f).entrySet()) {
            kotlin.reflect.c cVar6 = (kotlin.reflect.c) entry5.getKey();
            Function1 function2 = (Function1) entry5.getValue();
            cVar6.getClass();
            function2.getClass();
            kotlin.jvm.internal.u.m(1, function2);
            eVar.d(cVar6, function2);
        }
    }

    public KSerializer b(kotlin.reflect.c cVar, List list) {
        list.getClass();
        kotlinx.serialization.modules.c cVar2 = (kotlinx.serialization.modules.c) ((Map) this.b).get(cVar);
        KSerializer kSerializerA = cVar2 != null ? cVar2.a(list) : null;
        if (kSerializerA instanceof KSerializer) {
            return kSerializerA;
        }
        return null;
    }

    @Override // com.google.android.gms.common.internal.d
    public void c(ConnectionResult connectionResult) {
        ((h) this.f20623f).n.post(new androidx.emoji.text.h(6, this, connectionResult));
    }

    public kotlinx.serialization.h d(kotlin.reflect.c cVar, Object obj) {
        cVar.getClass();
        obj.getClass();
        kotlin.jvm.internal.f fVar = (kotlin.jvm.internal.f) cVar;
        if (fVar.g(obj)) {
            Map map = (Map) ((Map) this.f20620c).get(fVar);
            KSerializer kSerializer = map != null ? (KSerializer) map.get(kotlin.jvm.internal.q.a(obj.getClass())) : null;
            KSerializer kSerializer2 = kSerializer instanceof kotlinx.serialization.h ? kSerializer : null;
            if (kSerializer2 != null) {
                return kSerializer2;
            }
            Object obj2 = ((Map) this.f20621d).get(fVar);
            Function1 function1 = kotlin.jvm.internal.u.H(1, obj2) ? (Function1) obj2 : null;
            if (function1 != null) {
                return (kotlinx.serialization.h) function1.invoke(obj);
            }
        }
        return null;
    }

    public void e(ConnectionResult connectionResult) {
        c0 c0Var = (c0) ((h) this.f20623f).f20632j.get((a) this.f20620c);
        if (c0Var != null) {
            c0Var.k(connectionResult);
        }
    }

    public e0(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        map5.getClass();
        this.b = map;
        this.f20620c = map2;
        this.f20621d = map3;
        this.f20622e = map4;
        this.f20623f = map5;
        this.f20619a = z;
    }

    public e0(h hVar, com.google.android.gms.common.api.g gVar, a aVar) {
        this.f20623f = hVar;
        this.f20621d = null;
        this.f20622e = null;
        this.f20619a = false;
        this.b = gVar;
        this.f20620c = aVar;
    }

    public e0(String str, com.moengage.core.internal.utils.f fVar, String str2, com.moengage.core.model.f fVar2, com.bumptech.glide.manager.q qVar, int i2) {
        this(str, fVar, str2, fVar2, (i2 & 16) != 0 ? new com.bumptech.glide.manager.q(false, "", "") : qVar, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e0(e0 e0Var, boolean z) {
        this((String) e0Var.b, (com.moengage.core.internal.utils.f) e0Var.f20620c, (String) e0Var.f20621d, (com.moengage.core.model.f) e0Var.f20622e, (com.bumptech.glide.manager.q) e0Var.f20623f, z);
        e0Var.getClass();
    }
}
