package androidx.work.impl.model;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.o1;
import androidx.compose.ui.text.a1;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.moengage.core.internal.exception.NetworkRequestDisabledException;
import com.moengage.core.internal.rest.RequestType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.sqlite.db.f, com.bumptech.glide.load.resource.bitmap.m, com.google.android.play.core.appupdate.internal.c, kotlin.properties.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12620a;
    public Object b;

    public c(int i2) {
        switch (i2) {
            case 8:
                this.f12620a = new ArrayList();
                this.b = new HashMap();
                break;
            case 9:
                this.f12620a = Collections.synchronizedMap(new WeakHashMap());
                this.b = Collections.synchronizedMap(new WeakHashMap());
                break;
            default:
                this.f12620a = new HashMap();
                this.b = new com.bumptech.glide.load.engine.cache.d(0);
                break;
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.m
    public void a(Bitmap bitmap, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) throws IOException {
        IOException iOException = ((com.bumptech.glide.util.e) this.b).b;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            bVar.g(bitmap);
            throw iOException;
        }
    }

    public void b(String str) {
        com.bumptech.glide.load.engine.cache.c cVar;
        synchronized (this) {
            cVar = (com.bumptech.glide.load.engine.cache.c) ((HashMap) this.f12620a).get(str);
            if (cVar == null) {
                com.bumptech.glide.load.engine.cache.d dVar = (com.bumptech.glide.load.engine.cache.d) this.b;
                synchronized (dVar.f15184a) {
                    cVar = (com.bumptech.glide.load.engine.cache.c) dVar.f15184a.poll();
                }
                if (cVar == null) {
                    cVar = new com.bumptech.glide.load.engine.cache.c();
                }
                ((HashMap) this.f12620a).put(str, cVar);
            }
            cVar.b++;
        }
        cVar.f15183a.lock();
    }

    public androidx.compose.ui.text.input.y c(List list) {
        androidx.compose.ui.text.input.f fVar;
        Exception e2;
        try {
            int size = list.size();
            int i2 = 0;
            fVar = null;
            while (i2 < size) {
                try {
                    androidx.compose.ui.text.input.f fVar2 = (androidx.compose.ui.text.input.f) list.get(i2);
                    try {
                        fVar2.a((androidx.compose.ui.text.input.g) this.b);
                        i2++;
                        fVar = fVar2;
                    } catch (Exception e3) {
                        e2 = e3;
                        fVar = fVar2;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(((androidx.compose.ui.text.input.g) this.b).f8507a.a());
                        sb2.append(", composition=");
                        sb2.append(((androidx.compose.ui.text.input.g) this.b).c());
                        sb2.append(", selection=");
                        androidx.compose.ui.text.input.g gVar = (androidx.compose.ui.text.input.g) this.b;
                        sb2.append((Object) a1.h(com.facebook.appevents.j.e(gVar.b, gVar.f8508c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        CollectionsKt.Z(list, sb, "\n", new o1(22, fVar, this), 60);
                        throw new RuntimeException(sb.toString(), e2);
                    }
                } catch (Exception e4) {
                    e2 = e4;
                }
            }
            androidx.compose.ui.text.input.g gVar2 = (androidx.compose.ui.text.input.g) this.b;
            gVar2.getClass();
            androidx.compose.ui.text.h hVar = new androidx.compose.ui.text.h(gVar2.f8507a.toString());
            androidx.compose.ui.text.input.g gVar3 = (androidx.compose.ui.text.input.g) this.b;
            long jE = com.facebook.appevents.j.e(gVar3.b, gVar3.f8508c);
            a1 a1Var = a1.g(((androidx.compose.ui.text.input.y) this.f12620a).b) ? null : new a1(jE);
            androidx.compose.ui.text.input.y yVar = new androidx.compose.ui.text.input.y(hVar, a1Var != null ? a1Var.f8309a : com.facebook.appevents.j.e(a1.e(jE), a1.f(jE)), ((androidx.compose.ui.text.input.g) this.b).c());
            this.f12620a = yVar;
            return yVar;
        } catch (Exception e5) {
            fVar = null;
            e2 = e5;
        }
    }

    @Override // androidx.sqlite.db.f
    public String d() {
        return (String) this.f12620a;
    }

    @Override // androidx.sqlite.db.f
    public void e(androidx.sqlite.db.e eVar) {
        in.swiggy.android.feature.logout.a.e(eVar, (Object[]) this.b);
    }

    public void f(Context context, boolean z) {
        long jT;
        context.getClass();
        synchronized (this.b) {
            try {
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f12620a).a(), 0, null, null, new com.moengage.pushamp.internal.c(this, 1), 7);
                com.google.android.play.core.integrity.d dVar = com.moengage.pushamp.internal.g.f24635a;
                com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12620a;
                tVar.getClass();
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                com.moengage.pushamp.internal.repository.a aVar = (com.moengage.pushamp.internal.repository.a) com.moengage.pushamp.internal.g.b.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(applicationContext, tVar, 7));
                if (z) {
                    jT = 900000;
                } else {
                    Map map = com.moengage.core.internal.q.b;
                    map.getClass();
                    jT = com.facebook.appevents.codeless.i.t(map);
                }
                if (com.moengage.pushamp.internal.g.a((com.moengage.core.internal.model.t) this.f12620a).b && aVar.f24651a.f() + jT > System.currentTimeMillis()) {
                    com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f12620a).a(), 0, null, null, new com.moengage.pushamp.internal.c(this, 2), 7);
                } else {
                    n(context, aVar.a(z).a());
                    com.moengage.pushamp.internal.g.a((com.moengage.core.internal.model.t) this.f12620a).b = true;
                }
            } catch (Exception e2) {
                boolean z2 = e2 instanceof NetworkRequestDisabledException;
                com.moengage.core.internal.model.t tVar2 = (com.moengage.core.internal.model.t) this.f12620a;
                if (z2) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, null, null, new com.moengage.pushamp.internal.c(this, 3), 6);
                } else {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, e2, null, new com.moengage.pushamp.internal.c(this, 4), 4);
                }
            }
        }
    }

    public ArrayList g(String str) {
        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        xVarA.n0(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f12620a;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(cursorG.getString(0));
            }
            cursorG.close();
            xVarA.k();
            return arrayList;
        } catch (Throwable th) {
            cursorG.close();
            xVarA.k();
            throw th;
        }
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        kVar.getClass();
        in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) this.b;
        String str = (String) this.f12620a;
        ((in.swiggy.android.differentialapps.c) bVar).getClass();
        return str.concat("/terms-and-conditions");
    }

    public HashMap h() {
        HashMap map = new HashMap();
        String string = ((SharedPreferences) this.b).getString("external_apps_list", "[\"com.application.zomato\"]");
        if (string != null) {
            Iterator it = com.facebook.internal.x.Y(string).iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                String str = (String) next;
                map.put(str, kotlin.jvm.internal.m.I(((Application) this.f12620a).getApplicationContext().getPackageManager(), str).equals(Boolean.TRUE) ? "true" : in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            }
        }
        return map;
    }

    public synchronized List i(String str) {
        List arrayList;
        try {
            if (!((ArrayList) this.f12620a).contains(str)) {
                ((ArrayList) this.f12620a).add(str);
            }
            arrayList = (List) ((HashMap) this.b).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.b).put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized ArrayList j(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f12620a).iterator();
        while (it.hasNext()) {
            List<com.bumptech.glide.provider.c> list = (List) ((HashMap) this.b).get((String) it.next());
            if (list != null) {
                for (com.bumptech.glide.provider.c cVar : list) {
                    if ((cVar.f15536a.isAssignableFrom(cls) && cls2.isAssignableFrom(cVar.b)) && !arrayList.contains(cVar.b)) {
                        arrayList.add(cVar.b);
                    }
                }
            }
        }
        return arrayList;
    }

    public void k(String str) {
        com.bumptech.glide.load.engine.cache.c cVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f12620a).get(str);
                com.bumptech.glide.e.h(obj, "Argument must not be null");
                cVar = (com.bumptech.glide.load.engine.cache.c) obj;
                int i2 = cVar.b;
                if (i2 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + cVar.b);
                }
                int i3 = i2 - 1;
                cVar.b = i3;
                if (i3 == 0) {
                    com.bumptech.glide.load.engine.cache.c cVar2 = (com.bumptech.glide.load.engine.cache.c) ((HashMap) this.f12620a).remove(str);
                    if (!cVar2.equals(cVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + cVar + ", but actually removed: " + cVar2 + ", safeKey: " + str);
                    }
                    com.bumptech.glide.load.engine.cache.d dVar = (com.bumptech.glide.load.engine.cache.d) this.b;
                    synchronized (dVar.f15184a) {
                        try {
                            if (dVar.f15184a.size() < 10) {
                                dVar.f15184a.offer(cVar2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        cVar.f15183a.unlock();
    }

    @Override // com.bumptech.glide.load.resource.bitmap.m
    public void l() {
        com.bumptech.glide.load.resource.bitmap.v vVar = (com.bumptech.glide.load.resource.bitmap.v) this.f12620a;
        synchronized (vVar) {
            vVar.f15442c = vVar.f15441a.length;
        }
    }

    public boolean m(com.moengage.core.internal.model.network.logger.a aVar) {
        com.moengage.core.internal.rest.g lVar;
        com.moengage.campaigns.core.internal.repository.remote.a aVar2 = (com.moengage.campaigns.core.internal.repository.remote.a) this.f12620a;
        com.moengage.core.internal.model.t tVar = aVar2.f23906a;
        try {
            Uri uriBuild = com.google.android.play.core.appupdate.b.a0(tVar).appendEncodedPath("v1/sdk_logging/android").appendEncodedPath((String) aVar.b).build();
            uriBuild.getClass();
            com.moengage.core.internal.rest.i iVarZ = com.google.android.play.core.appupdate.b.Z(uriBuild, RequestType.POST, aVar2.f23906a, (com.bumptech.glide.manager.q) aVar.f20623f, aVar2.b, false);
            iVarZ.f24543g = false;
            com.moengage.core.internal.model.network.logger.j jVarF = aVar.f();
            kotlinx.serialization.json.r rVar = com.moengage.core.internal.utils.g.f24609a;
            rVar.getClass();
            iVarZ.f24540d = (kotlinx.serialization.json.z) rVar.c(com.moengage.core.internal.model.network.logger.j.Companion.serializer(), jVarF);
            lVar = new z(iVarZ.a(), tVar).g();
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.d(aVar2, 9), 4);
            lVar = new com.moengage.core.internal.rest.l(-100, "", p0.c(), null);
        }
        return lVar instanceof com.moengage.core.internal.rest.o;
    }

    public void n(Context context, List list) {
        com.moengage.pushbase.internal.o oVar;
        com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f12620a).a(), 0, null, null, new com.moengage.core.internal.storage.preference.a(this, 29), 7);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.f12620a).a(), 0, null, null, new com.moengage.core.internal.data.userattributes.j(this, map, 3), 7);
            com.moengage.pushbase.internal.o oVar2 = com.moengage.pushbase.internal.o.f24705a;
            if (oVar2 == null) {
                synchronized (com.moengage.pushbase.internal.o.class) {
                    try {
                        oVar = com.moengage.pushbase.internal.o.f24705a;
                        if (oVar == null) {
                            oVar = new com.moengage.pushbase.internal.o();
                        }
                        com.moengage.pushbase.internal.o.f24705a = oVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                oVar2 = oVar;
            }
            oVar2.d(context, map);
        }
    }

    public void o(Status status, boolean z) {
        HashMap map;
        HashMap map2;
        Map map3 = (Map) this.f12620a;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = (Map) this.b;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).forceFailureUnlessReady(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((com.google.android.gms.tasks.i) entry2.getKey()).c(new ApiException(status));
            }
        }
    }

    @Override // com.google.android.play.core.appupdate.internal.c
    public Object zza() {
        return new com.google.android.play.core.appupdate.j(((androidx.compose.ui.text.font.a) ((androidx.appcompat.app.v) this.f12620a).b).f8412a, (com.google.android.play.core.appupdate.k) ((com.google.android.play.core.appupdate.internal.c) this.b).zza());
    }

    public /* synthetic */ c(Object obj, Object obj2) {
        this.f12620a = obj;
        this.b = obj2;
    }

    public c(String str) {
        this.f12620a = str;
        this.b = null;
    }
}
