package kotlinx.serialization.json;

import androidx.compose.ui.node.w1;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements kotlinx.serialization.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f88604d = new a(new i(false, false, false, true, "    ", "type", true, ClassDiscriminatorMode.POLYMORPHIC, true), kotlinx.serialization.modules.f.f88713a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f88605a;
    public final com.google.android.gms.common.api.internal.e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.facebook.internal.gatekeeper.b f88606c = new com.facebook.internal.gatekeeper.b(1);

    public b(i iVar, com.google.android.gms.common.api.internal.e0 e0Var) {
        this.f88605a = iVar;
        this.b = e0Var;
    }

    public final Object a(kotlinx.serialization.b bVar, l lVar) {
        Decoder nVar;
        bVar.getClass();
        lVar.getClass();
        String str = null;
        if (lVar instanceof z) {
            nVar = new kotlinx.serialization.json.internal.p(this, (z) lVar, str, 12);
        } else if (lVar instanceof d) {
            nVar = new kotlinx.serialization.json.internal.q(this, (d) lVar);
        } else {
            if (!(lVar instanceof t) && !lVar.equals(w.INSTANCE)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            nVar = new kotlinx.serialization.json.internal.n(this, (d0) lVar);
        }
        return nVar.D(bVar);
    }

    public final Object b(String str, kotlinx.serialization.b bVar) {
        bVar.getClass();
        str.getClass();
        w1 w1VarE = com.bumptech.glide.e.e(this, str);
        Object objD = new kotlinx.serialization.json.internal.w(this, WriteMode.OBJ, w1VarE, bVar.getDescriptor(), null).D(bVar);
        if (w1VarE.f() == 10) {
            return objD;
        }
        w1.q(w1VarE, "Expected EOF after parsing, but had " + ((String) w1VarE.f7908g).charAt(w1VarE.b - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final l c(kotlinx.serialization.h hVar, Object obj) {
        hVar.getClass();
        return com.facebook.appevents.f.P(this, obj, hVar);
    }

    public final String d(kotlinx.serialization.h hVar, Object obj) {
        char[] cArr;
        hVar.getClass();
        kotlinx.serialization.json.internal.t tVar = new kotlinx.serialization.json.internal.t();
        kotlinx.serialization.json.internal.d dVar = kotlinx.serialization.json.internal.d.f88649c;
        synchronized (dVar) {
            kotlin.collections.r rVar = dVar.f88650a;
            cArr = null;
            char[] cArr2 = (char[]) (rVar.isEmpty() ? null : rVar.removeLast());
            if (cArr2 != null) {
                dVar.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        tVar.f88683c = cArr;
        try {
            kotlin.jvm.internal.u.w(this, tVar, hVar, obj);
            return tVar.toString();
        } finally {
            tVar.f();
        }
    }

    public final l e(String str) {
        str.getClass();
        return (l) b(str, n.f88699a);
    }
}
