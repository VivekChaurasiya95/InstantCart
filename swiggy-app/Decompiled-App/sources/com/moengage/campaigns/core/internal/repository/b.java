package com.moengage.campaigns.core.internal.repository;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import androidx.appcompat.app.v;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import androidx.work.impl.model.c;
import androidx.work.impl.model.z;
import com.bumptech.glide.e;
import com.google.android.gms.cloudmessaging.l;
import com.google.android.gms.common.api.internal.e0;
import com.google.android.gms.measurement.internal.x;
import com.google.android.play.core.integrity.d;
import com.moengage.campaigns.core.internal.model.ulink.j;
import com.moengage.campaigns.core.internal.model.ulink.q;
import com.moengage.core.exceptions.InvalidEncryptionKeyException;
import com.moengage.core.internal.exception.NetworkRequestDisabledException;
import com.moengage.core.internal.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.rest.RequestType;
import com.moengage.core.internal.rest.i;
import com.moengage.core.internal.storage.database.f;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f23898d = new d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f23899a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f23900c;

    public b(c cVar, z zVar, t tVar) {
        this.f23899a = cVar;
        this.b = zVar;
        this.f23900c = tVar;
    }

    public final void a() {
        z zVar = this.b;
        t tVar = (t) zVar.f12686d;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(zVar, 0), 7);
            try {
                g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(zVar, 1), 7);
                ((com.moengage.core.internal.model.database.a) zVar.f12685c).b.f24592a.i("ULINK_DATA_POINTS");
            } catch (Throwable th) {
                g.a(tVar.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(zVar, 1), 4);
            }
        } catch (Throwable th2) {
            g.a(tVar.a(), 1, th2, null, new com.moengage.campaigns.core.internal.repository.local.a(zVar, 0), 4);
        }
    }

    public final int b(int i2) {
        z zVar = this.b;
        t tVar = (t) zVar.f12686d;
        int i3 = 28;
        try {
            g.a(tVar.a(), 0, null, null, new androidx.navigationevent.compose.c(zVar, i3), 7);
            com.moengage.core.internal.storage.database.g gVar = ((com.moengage.core.internal.model.database.a) zVar.f12685c).b;
            String[] strArr = {String.valueOf(i2)};
            v vVar = gVar.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((f) vVar.b).getWritableDatabase();
                return writableDatabase == null ? writableDatabase.delete("ULINK_DATA_POINTS", "_id = ?", strArr) : SQLiteInstrumentation.delete(writableDatabase, "ULINK_DATA_POINTS", "_id = ?", strArr);
            } catch (Throwable th) {
                Lazy lazy = g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
                return -1;
            }
        } catch (Throwable th2) {
            g.a(tVar.a(), 1, th2, null, new androidx.navigationevent.compose.c(zVar, i3), 4);
            return -1;
        }
    }

    public final ArrayList c() {
        Throwable th;
        Cursor cursor;
        Iterable iterableA;
        com.moengage.campaigns.core.internal.model.ulink.f fVar;
        g.a(this.f23900c.a(), 0, null, null, new com.moengage.analytics.internal.d(this, 17), 7);
        z zVar = this.b;
        t tVar = (t) zVar.f12686d;
        try {
            g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(zVar, 18), 7);
            Cursor cursorB = ((com.moengage.core.internal.model.database.a) zVar.f12685c).b.b("ULINK_DATA_POINTS", new l(com.moengage.core.internal.storage.database.contract.a.f24583d, null, "event_timestamp ASC", 100, 12));
            if (cursorB != null) {
                try {
                    if (cursorB.getCount() == 0) {
                        g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(zVar, 19), 7);
                        iterableA = EmptyList.f87280a;
                        if (cursorB != null) {
                        }
                    } else {
                        ListBuilder listBuilderB = kotlin.collections.z.b();
                        while (cursorB.moveToNext()) {
                            listBuilderB.add(x.p(cursorB));
                        }
                        iterableA = kotlin.collections.z.a(listBuilderB);
                    }
                    cursorB.close();
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorB;
                    try {
                        g.a(tVar.a(), 1, th, null, new com.moengage.analytics.internal.d(zVar, 18), 4);
                        iterableA = EmptyList.f87280a;
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th3) {
                        if (cursor == null) {
                            throw th3;
                        }
                        cursor.close();
                        throw th3;
                    }
                }
            } else {
                g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(zVar, 19), 7);
                iterableA = EmptyList.f87280a;
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
        Iterable<com.moengage.campaigns.core.internal.repository.entity.ulink.a> iterable = iterableA;
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        for (com.moengage.campaigns.core.internal.repository.entity.ulink.a aVar : iterable) {
            aVar.getClass();
            int iD = aVar.d();
            String strA = aVar.a();
            long jB = aVar.b();
            if (StringsKt.T(aVar.c())) {
                fVar = null;
            } else {
                String strC = aVar.c();
                r rVar = com.moengage.core.internal.utils.g.f24609a;
                rVar.getClass();
                fVar = (com.moengage.campaigns.core.internal.model.ulink.f) rVar.b(strC, com.moengage.campaigns.core.internal.model.ulink.f.Companion.serializer());
            }
            String strE = aVar.e();
            r rVar2 = com.moengage.core.internal.utils.g.f24609a;
            rVar2.getClass();
            arrayList.add(new com.moengage.campaigns.core.internal.model.ulink.g(iD, strA, jB, fVar, (j) rVar2.b(strE, j.Companion.serializer())));
        }
        return arrayList;
    }

    public final com.moengage.core.internal.rest.g d(com.moengage.campaigns.core.internal.model.ulink.g gVar, p pVar) throws JSONException, NetworkRequestDisabledException, InvalidEncryptionKeyException {
        gVar.getClass();
        t tVar = this.f23900c;
        g.a(tVar.a(), 0, null, null, new a(this, gVar, 1), 7);
        if (!e.w(tVar).b) {
            throw new NetworkRequestDisabledException("Account/SDK disabled.");
        }
        com.moengage.campaigns.core.internal.repository.util.a aVar = new com.moengage.campaigns.core.internal.repository.util.a(tVar, 0);
        z zVar = this.b;
        e0 e0VarY = com.google.android.play.core.appupdate.b.Y((Context) zVar.b, (t) zVar.f12686d);
        Context context = (Context) zVar.b;
        t tVar2 = (t) zVar.f12686d;
        context.getClass();
        tVar2.getClass();
        String strI = h.f(context, tVar2).b.I();
        Context context2 = (Context) zVar.b;
        t tVar3 = (t) zVar.f12686d;
        context2.getClass();
        tVar3.getClass();
        q qVarA = aVar.a(e0VarY, gVar, pVar, strI, h.f(context2, tVar3).b.O());
        c cVar = this.f23899a;
        g.a(((t) cVar.b).a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(cVar, 3), 7);
        com.moengage.campaigns.core.internal.repository.remote.a aVar2 = (com.moengage.campaigns.core.internal.repository.remote.a) cVar.f12620a;
        t tVar4 = aVar2.f23906a;
        try {
            g.a(tVar4.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(aVar2, 2), 7);
            Uri uriBuild = com.google.android.play.core.appupdate.b.a0(tVar4).appendEncodedPath("v1/sdk/track/click").build();
            uriBuild.getClass();
            i iVarZ = com.google.android.play.core.appupdate.b.Z(uriBuild, RequestType.POST, aVar2.f23906a, (com.bumptech.glide.manager.q) qVarA.f20623f, aVar2.b, false);
            com.moengage.campaigns.core.internal.model.ulink.c cVarG = qVarA.g();
            r rVar = com.moengage.core.internal.utils.g.f24609a;
            rVar.getClass();
            iVarZ.f24540d = (kotlinx.serialization.json.z) rVar.c(com.moengage.campaigns.core.internal.model.ulink.c.Companion.serializer(), cVarG);
            Map mapF = qVarA.f();
            mapF.getClass();
            iVarZ.f24539c.putAll(mapF);
            return new z(iVarZ.a(), tVar4).g();
        } catch (Throwable th) {
            g.a(tVar4.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(aVar2, 2), 4);
            return new com.moengage.core.internal.rest.l(-100, "", p0.c(), null);
        }
    }
}
