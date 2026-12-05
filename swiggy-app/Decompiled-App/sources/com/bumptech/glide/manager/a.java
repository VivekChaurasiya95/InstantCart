package com.bumptech.glide.manager;

import android.content.Context;
import com.google.android.gms.common.zzp;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import org.bouncycastle.math.ec.v;
import org.bouncycastle.math.ec.w;
import org.bouncycastle.math.ec.z;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements g, v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15496a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15497c;

    public a() {
        this.f15497c = Collections.newSetFromMap(new WeakHashMap());
    }

    public HashMap a() {
        HashMap map = new HashMap();
        in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.Companion.getClass();
        String str = in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i.u0;
        if (!StringsKt.T(str)) {
            map.put("conversation_id", str);
        }
        List list = (List) this.f15497c;
        if (list.isEmpty()) {
            list = null;
        }
        if (list != null) {
            map.put("available_sources", CollectionsKt.b0(list, ",", null, null, null, 62));
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public void b() {
        this.b = true;
        Iterator it = com.bumptech.glide.util.n.e((Set) this.f15497c).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onDestroy();
        }
    }

    public void c(boolean z) {
        this.f15496a = z;
    }

    public void d(boolean z) {
        this.b = z;
    }

    public boolean e() {
        return this.f15496a;
    }

    public boolean f() {
        return this.b;
    }

    public void g(List list) {
        if (list == null) {
            list = EmptyList.f87280a;
        }
        this.f15497c = list;
    }

    @Override // com.bumptech.glide.manager.g
    public void h(i iVar) {
        ((Set) this.f15497c).remove(iVar);
    }

    @Override // org.bouncycastle.math.ec.v
    public w i(w wVar) {
        org.bouncycastle.math.ec.q qVar = (org.bouncycastle.math.ec.q) this.f15497c;
        z zVar = wVar instanceof z ? (z) wVar : null;
        if (zVar == null) {
            zVar = new z();
            zVar.f89785a = false;
            zVar.b = false;
            zVar.f89786c = false;
        }
        if (!zVar.f89785a) {
            if (!zVar.b) {
                if (!this.f15496a && !qVar.p()) {
                    zVar.f89785a = true;
                    return zVar;
                }
                zVar.b = true;
            }
            if (this.b && !zVar.f89786c) {
                if (!qVar.q()) {
                    zVar.f89785a = true;
                    return zVar;
                }
                zVar.f89786c = true;
            }
        }
        return zVar;
    }

    public boolean j() {
        return this.b;
    }

    public zzp k(Context context) {
        return new zzp((String) this.f15497c, this.f15496a, false, new com.google.android.gms.dynamic.b(context), false, true, false);
    }

    @Override // com.bumptech.glide.manager.g
    public void s(i iVar) {
        ((Set) this.f15497c).add(iVar);
        if (this.b) {
            iVar.onDestroy();
        } else if (this.f15496a) {
            iVar.onStart();
        } else {
            iVar.b();
        }
    }

    public /* synthetic */ a(Object obj, boolean z, boolean z2) {
        this.f15497c = obj;
        this.f15496a = z;
        this.b = z2;
    }
}
