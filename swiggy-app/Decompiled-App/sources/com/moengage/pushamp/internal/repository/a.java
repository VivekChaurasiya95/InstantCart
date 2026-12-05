package com.moengage.pushamp.internal.repository;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.work.impl.l;
import androidx.work.impl.model.o;
import androidx.work.impl.model.p;
import com.bumptech.glide.e;
import com.facebook.applinks.c;
import com.google.android.gms.common.api.internal.e0;
import com.google.android.play.core.appupdate.b;
import com.moengage.core.exceptions.InvalidEncryptionKeyException;
import com.moengage.core.internal.exception.NetworkRequestDisabledException;
import com.moengage.core.internal.exception.NetworkRequestFailedException;
import com.moengage.core.internal.model.q;
import com.moengage.core.internal.model.s;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.rest.RequestType;
import com.moengage.core.internal.rest.g;
import com.moengage.core.internal.rest.i;
import com.moengage.pushamp.internal.model.d;
import com.moengage.pushamp.internal.model.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.z;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f24651a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f24652c;

    public a(c cVar, o oVar, t tVar) {
        tVar.getClass();
        this.f24651a = cVar;
        this.b = oVar;
        this.f24652c = tVar;
    }

    public final com.moengage.pushamp.internal.model.a a(boolean z) throws JSONException, NetworkRequestFailedException, NetworkRequestDisabledException, InvalidEncryptionKeyException {
        g lVar;
        q rVar;
        com.moengage.pushamp.internal.model.a aVar;
        t tVar = this.f24652c;
        if (!e.G(tVar) || !tVar.b().b.f24446c) {
            throw new NetworkRequestDisabledException("Account/SDK/Feature disabled.");
        }
        c cVar = this.f24651a;
        e0 e0VarY = b.Y((Context) cVar.b, (t) cVar.f16242d);
        l lVarJ0 = b.j0((Context) cVar.b, (t) cVar.f16242d);
        lVarJ0.a("on_app_open", com.facebook.appevents.c.F0(Boolean.valueOf(z)));
        lVarJ0.d("last_updated", String.valueOf(cVar.f()));
        String str = Build.MODEL;
        str.getClass();
        lVarJ0.d("model", str);
        com.moengage.core.internal.model.network.config.a aVar2 = new com.moengage.core.internal.model.network.config.a(e0VarY, new com.moengage.pushamp.internal.model.g(lVarJ0.b()), !b.b);
        o oVar = this.b;
        com.moengage.core.internal.logger.g.a(((t) oVar.b).a(), 0, null, null, new com.moengage.core.internal.data.reports.l(oVar, 13), 7);
        com.moengage.core.internal.b bVar = (com.moengage.core.internal.b) oVar.f12638d;
        androidx.work.impl.model.e eVar = (androidx.work.impl.model.e) oVar.f12637c;
        t tVar2 = (t) eVar.b;
        try {
            Uri uriBuild = b.a0(tVar2).appendEncodedPath("v1/getAndroidInboxMessages").build();
            uriBuild.getClass();
            i iVarZ = b.Z(uriBuild, RequestType.POST, (t) eVar.b, (com.bumptech.glide.manager.q) aVar2.f20623f, (Map) eVar.f12623c, false);
            com.moengage.pushamp.internal.model.g gVar = (com.moengage.pushamp.internal.model.g) aVar2.f24363g;
            r rVar2 = com.moengage.core.internal.utils.g.f24609a;
            rVar2.getClass();
            iVarZ.f24540d = (z) rVar2.c(com.moengage.pushamp.internal.model.g.Companion.serializer(), gVar);
            iVarZ.f24546j = aVar2.f20619a;
            lVar = new androidx.work.impl.model.z(iVarZ.a(), tVar2).g();
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.pushamp.internal.e(eVar, 4), 4);
            lVar = new com.moengage.core.internal.rest.l(-100, "", p0.c(), null);
        }
        bVar.getClass();
        if (lVar instanceof com.moengage.core.internal.rest.o) {
            String str2 = ((com.moengage.core.internal.rest.o) lVar).b;
            t tVar3 = bVar.f23994a;
            str2.getClass();
            try {
                if (StringsKt.T(str2)) {
                    aVar = new com.moengage.pushamp.internal.model.a(EmptyList.f87280a);
                } else {
                    r rVar3 = com.moengage.core.internal.utils.g.b;
                    rVar3.getClass();
                    j jVar = (j) rVar3.b(str2, j.Companion.serializer());
                    ArrayList arrayList = new ArrayList(jVar.a().size());
                    for (d dVar : jVar.a()) {
                        try {
                            if (dVar.a().isEmpty()) {
                                arrayList.add(p0.c());
                            } else {
                                dVar.a().put("moe_push_source", m.c("remote_inbox"));
                                dVar.a().put("from_appOpen", m.c(String.valueOf(jVar.b())));
                                Map mapA = dVar.a();
                                LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(mapA.size()));
                                for (Object obj : mapA.entrySet()) {
                                    Object key = ((Map.Entry) obj).getKey();
                                    kotlinx.serialization.json.l lVar2 = (kotlinx.serialization.json.l) ((Map.Entry) obj).getValue();
                                    linkedHashMap.put(key, lVar2 instanceof d0 ? m.k(lVar2).a() : lVar2.toString());
                                }
                                arrayList.add(linkedHashMap);
                            }
                        } catch (Throwable th2) {
                            com.moengage.core.internal.logger.g.a(tVar3.a(), 1, th2, null, new androidx.activity.compose.g(25, bVar, dVar), 4);
                        }
                    }
                    aVar = new com.moengage.pushamp.internal.model.a(arrayList);
                }
            } catch (Throwable th3) {
                com.moengage.core.internal.logger.g.a(tVar3.a(), 1, th3, null, new com.google.accompanist.drawablepainter.a(bVar, 17), 4);
                aVar = new com.moengage.pushamp.internal.model.a(EmptyList.f87280a);
            }
            rVar = new s(aVar);
        } else if (lVar instanceof com.moengage.core.internal.rest.l) {
            rVar = new com.moengage.core.internal.model.r();
        } else {
            p.j();
            rVar = null;
        }
        if (rVar instanceof s) {
            ((com.moengage.core.internal.model.database.a) cVar.f16241c).f24296a.p(System.currentTimeMillis(), "last_message_sync");
            return (com.moengage.pushamp.internal.model.a) ((s) rVar).f24460a;
        }
        if (rVar instanceof com.moengage.core.internal.model.r) {
            throw new NetworkRequestFailedException("API Sync Failed");
        }
        p.j();
        return null;
    }
}
