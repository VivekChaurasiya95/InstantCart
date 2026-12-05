package io.ktor.client;

import coil3.compose.internal.g;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.l0;
import com.google.android.exoplayer2.util.l;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.t;
import io.ktor.client.plugins.m;
import io.ktor.util.f;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f85801a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f85802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f85803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f85804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f85805f;

    public c() {
        this.f85802c = new LinkedHashMap();
        this.f85803d = new LinkedHashMap();
        this.f85804e = new LinkedHashMap();
        this.f85805f = new b(0);
        this.f85801a = true;
        this.b = true;
        int i2 = f.f86271a;
    }

    @Override // com.google.android.exoplayer2.util.l
    public j1 a() {
        l lVar = (l) this.f85805f;
        return lVar != null ? lVar.a() : (j1) ((s) this.f85802c).f19752e;
    }

    public void b(m mVar, Function1 function1) {
        mVar.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f85803d;
        linkedHashMap.put(mVar.getKey(), new g((Function1) linkedHashMap.get(mVar.getKey()), function1, 2));
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f85802c;
        if (linkedHashMap2.containsKey(mVar.getKey())) {
            return;
        }
        linkedHashMap2.put(mVar.getKey(), new in.swiggy.dls.componentkit.orderitemcard.ui.c(mVar, 11));
    }

    @Override // com.google.android.exoplayer2.util.l
    public void c(j1 j1Var) {
        l lVar = (l) this.f85805f;
        if (lVar != null) {
            lVar.c(j1Var);
            j1Var = ((l) this.f85805f).a();
        }
        ((s) this.f85802c).c(j1Var);
    }

    @Override // com.google.android.exoplayer2.util.l
    public long d() {
        if (this.f85801a) {
            return ((s) this.f85802c).d();
        }
        l lVar = (l) this.f85805f;
        lVar.getClass();
        return lVar.d();
    }

    public c(l0 l0Var, t tVar) {
        this.f85803d = l0Var;
        this.f85802c = new s(tVar);
        this.f85801a = true;
    }
}
