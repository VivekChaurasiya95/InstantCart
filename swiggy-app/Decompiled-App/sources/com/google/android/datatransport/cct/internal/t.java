package com.google.android.datatransport.cct.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.compose.ui.node.c1;
import androidx.work.j0;
import com.appsflyer.AdRevenueScheme;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.cct.internal.t;
import com.google.android.datatransport.runtime.backends.BackendResponse$Status;
import com.google.android.datatransport.runtime.j;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f16681a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f16683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f16684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f16685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f16686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f16687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f16688i;

    public void a(com.google.android.datatransport.runtime.j jVar, int i2) {
        byte[] bArr;
        long j2;
        com.google.android.datatransport.runtime.backends.g gVar;
        com.google.android.datatransport.runtime.backends.a aVar;
        String str;
        com.google.android.datatransport.cct.b bVarC;
        String str2;
        Integer numValueOf;
        String str3;
        t tVar;
        final t tVar2 = this;
        final com.google.android.datatransport.runtime.j jVar2 = jVar;
        byte[] bArr2 = jVar2.b;
        com.google.android.datatransport.runtime.scheduling.persistence.j jVar3 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar2.f16685f;
        com.google.android.datatransport.runtime.backends.g gVarA = ((com.google.android.datatransport.runtime.backends.e) tVar2.b).a(jVar2.f16750a);
        if (BackendResponse$Status.OK == null) {
            com.google.gson.internal.c.s("Null status");
            return;
        }
        com.google.android.datatransport.runtime.backends.g gVar2 = gVarA;
        long jMax = 0;
        while (true) {
            final int i3 = 0;
            if (!((Boolean) jVar3.r(new com.google.android.datatransport.runtime.synchronization.a(tVar2) { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.c
                public final /* synthetic */ t b;

                {
                    this.b = tVar2;
                }

                @Override // com.google.android.datatransport.runtime.synchronization.a
                public final Object execute() {
                    int i4 = i3;
                    final j jVar4 = jVar2;
                    t tVar3 = this.b;
                    switch (i4) {
                        case 0:
                            final com.google.android.datatransport.runtime.scheduling.persistence.j jVar5 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar3.f16682c;
                            jVar5.getClass();
                            final int i5 = 1;
                            Boolean bool = (Boolean) jVar5.e(new com.google.android.datatransport.runtime.scheduling.persistence.h() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.d
                                /* JADX WARN: Code duplicated, block: B:30:0x008a  */
                                /* JADX WARN: Code duplicated, block: B:32:0x009c  */
                                /* JADX WARN: Code duplicated, block: B:37:0x00c9 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00c3, B:37:0x00c9, B:39:0x00d9, B:40:0x00e5), top: B:59:0x00c3 }] */
                                /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00c3, B:37:0x00c9, B:39:0x00d9, B:40:0x00e5), top: B:59:0x00c3 }] */
                                /* JADX WARN: Code duplicated, block: B:45:0x0104  */
                                /* JADX WARN: Code duplicated, block: B:51:0x0131 A[LOOP:4: B:49:0x012b->B:51:0x0131, LOOP_END] */
                                /* JADX WARN: Code duplicated, block: B:67:0x00a1 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:70:0x00e5 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:72:0x0117 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:74:0x00fe A[SYNTHETIC] */
                                @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
                                /* JADX INFO: renamed from: apply */
                                public final Object mo1apply(Object obj) {
                                    HashMap map;
                                    StringBuilder sb;
                                    int i6;
                                    Cursor cursorQuery;
                                    ListIterator listIterator;
                                    b bVar;
                                    long j3;
                                    c1 c1VarC;
                                    long j4;
                                    Set hashSet;
                                    int i7 = i5;
                                    com.google.android.datatransport.runtime.j jVar6 = jVar4;
                                    j jVar7 = jVar5;
                                    switch (i7) {
                                        case 0:
                                            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                                            a aVar2 = jVar7.f16827d;
                                            ArrayList arrayListK = jVar7.k(sQLiteDatabase, jVar6, aVar2.b);
                                            for (Priority priority : Priority.values()) {
                                                if (priority != jVar6.f16751c) {
                                                    int size = aVar2.b - arrayListK.size();
                                                    if (size <= 0) {
                                                        map = new HashMap();
                                                        sb = new StringBuilder("event_id IN (");
                                                        for (i6 = 0; i6 < arrayListK.size(); i6++) {
                                                            sb.append(((b) arrayListK.get(i6)).f16812a);
                                                            if (i6 < arrayListK.size() - 1) {
                                                                sb.append(',');
                                                            }
                                                        }
                                                        sb.append(')');
                                                        cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                                        while (cursorQuery.moveToNext()) {
                                                            try {
                                                                j4 = cursorQuery.getLong(0);
                                                                hashSet = (Set) map.get(Long.valueOf(j4));
                                                                if (hashSet == null) {
                                                                    hashSet = new HashSet();
                                                                    map.put(Long.valueOf(j4), hashSet);
                                                                }
                                                                hashSet.add(new i(cursorQuery.getString(1), cursorQuery.getString(2)));
                                                            } catch (Throwable th) {
                                                                cursorQuery.close();
                                                                throw th;
                                                            }
                                                        }
                                                        cursorQuery.close();
                                                        listIterator = arrayListK.listIterator();
                                                        while (listIterator.hasNext()) {
                                                            bVar = (b) listIterator.next();
                                                            j3 = bVar.f16812a;
                                                            if (!map.containsKey(Long.valueOf(j3))) {
                                                                c1VarC = bVar.f16813c.c();
                                                                for (i iVar : (Set) map.get(Long.valueOf(j3))) {
                                                                    c1VarC.r(iVar.f16823a, iVar.b);
                                                                }
                                                                listIterator.set(new b(j3, bVar.b, c1VarC.x()));
                                                            }
                                                        }
                                                        return arrayListK;
                                                    }
                                                    arrayListK.addAll(jVar7.k(sQLiteDatabase, jVar6.b(priority), size));
                                                }
                                            }
                                            map = new HashMap();
                                            sb = new StringBuilder("event_id IN (");
                                            while (i6 < arrayListK.size()) {
                                                sb.append(((b) arrayListK.get(i6)).f16812a);
                                                if (i6 < arrayListK.size() - 1) {
                                                    sb.append(',');
                                                }
                                            }
                                            sb.append(')');
                                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                            while (cursorQuery.moveToNext()) {
                                                j4 = cursorQuery.getLong(0);
                                                hashSet = (Set) map.get(Long.valueOf(j4));
                                                if (hashSet == null) {
                                                    hashSet = new HashSet();
                                                    map.put(Long.valueOf(j4), hashSet);
                                                }
                                                hashSet.add(new i(cursorQuery.getString(1), cursorQuery.getString(2)));
                                            }
                                            cursorQuery.close();
                                            listIterator = arrayListK.listIterator();
                                            while (listIterator.hasNext()) {
                                                bVar = (b) listIterator.next();
                                                j3 = bVar.f16812a;
                                                if (!map.containsKey(Long.valueOf(j3))) {
                                                    c1VarC = bVar.f16813c.c();
                                                    while (r4.hasNext()) {
                                                        c1VarC.r(iVar.f16823a, iVar.b);
                                                    }
                                                    listIterator.set(new b(j3, bVar.b, c1VarC.x()));
                                                }
                                            }
                                            return arrayListK;
                                        default:
                                            jVar7.getClass();
                                            Long lD = j.d((SQLiteDatabase) obj, jVar6);
                                            if (lD == null) {
                                                return Boolean.FALSE;
                                            }
                                            SQLiteDatabase sQLiteDatabaseA = jVar7.a();
                                            String[] strArr = {lD.toString()};
                                            Cursor cursorRawQuery = sQLiteDatabaseA == null ? sQLiteDatabaseA.rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseA, "SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr);
                                            try {
                                                return Boolean.valueOf(cursorRawQuery.moveToNext());
                                            } finally {
                                                cursorRawQuery.close();
                                            }
                                    }
                                }
                            });
                            bool.getClass();
                            return bool;
                        default:
                            final com.google.android.datatransport.runtime.scheduling.persistence.j jVar6 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar3.f16682c;
                            jVar6.getClass();
                            final int i6 = 0;
                            return (Iterable) jVar6.e(new com.google.android.datatransport.runtime.scheduling.persistence.h() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.d
                                /* JADX WARN: Code duplicated, block: B:30:0x008a  */
                                /* JADX WARN: Code duplicated, block: B:32:0x009c  */
                                /* JADX WARN: Code duplicated, block: B:37:0x00c9 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00c3, B:37:0x00c9, B:39:0x00d9, B:40:0x00e5), top: B:59:0x00c3 }] */
                                /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00c3, B:37:0x00c9, B:39:0x00d9, B:40:0x00e5), top: B:59:0x00c3 }] */
                                /* JADX WARN: Code duplicated, block: B:45:0x0104  */
                                /* JADX WARN: Code duplicated, block: B:51:0x0131 A[LOOP:4: B:49:0x012b->B:51:0x0131, LOOP_END] */
                                /* JADX WARN: Code duplicated, block: B:67:0x00a1 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:70:0x00e5 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:72:0x0117 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:74:0x00fe A[SYNTHETIC] */
                                @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
                                /* JADX INFO: renamed from: apply */
                                public final Object mo1apply(Object obj) {
                                    HashMap map;
                                    StringBuilder sb;
                                    int i7;
                                    Cursor cursorQuery;
                                    ListIterator listIterator;
                                    b bVar;
                                    long j3;
                                    c1 c1VarC;
                                    long j4;
                                    Set hashSet;
                                    int i8 = i6;
                                    com.google.android.datatransport.runtime.j jVar7 = jVar4;
                                    j jVar8 = jVar6;
                                    switch (i8) {
                                        case 0:
                                            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                                            a aVar2 = jVar8.f16827d;
                                            ArrayList arrayListK = jVar8.k(sQLiteDatabase, jVar7, aVar2.b);
                                            for (Priority priority : Priority.values()) {
                                                if (priority != jVar7.f16751c) {
                                                    int size = aVar2.b - arrayListK.size();
                                                    if (size <= 0) {
                                                        map = new HashMap();
                                                        sb = new StringBuilder("event_id IN (");
                                                        for (i7 = 0; i7 < arrayListK.size(); i7++) {
                                                            sb.append(((b) arrayListK.get(i7)).f16812a);
                                                            if (i7 < arrayListK.size() - 1) {
                                                                sb.append(',');
                                                            }
                                                        }
                                                        sb.append(')');
                                                        cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                                        while (cursorQuery.moveToNext()) {
                                                            try {
                                                                j4 = cursorQuery.getLong(0);
                                                                hashSet = (Set) map.get(Long.valueOf(j4));
                                                                if (hashSet == null) {
                                                                    hashSet = new HashSet();
                                                                    map.put(Long.valueOf(j4), hashSet);
                                                                }
                                                                hashSet.add(new i(cursorQuery.getString(1), cursorQuery.getString(2)));
                                                            } catch (Throwable th) {
                                                                cursorQuery.close();
                                                                throw th;
                                                            }
                                                        }
                                                        cursorQuery.close();
                                                        listIterator = arrayListK.listIterator();
                                                        while (listIterator.hasNext()) {
                                                            bVar = (b) listIterator.next();
                                                            j3 = bVar.f16812a;
                                                            if (!map.containsKey(Long.valueOf(j3))) {
                                                                c1VarC = bVar.f16813c.c();
                                                                for (i iVar : (Set) map.get(Long.valueOf(j3))) {
                                                                    c1VarC.r(iVar.f16823a, iVar.b);
                                                                }
                                                                listIterator.set(new b(j3, bVar.b, c1VarC.x()));
                                                            }
                                                        }
                                                        return arrayListK;
                                                    }
                                                    arrayListK.addAll(jVar8.k(sQLiteDatabase, jVar7.b(priority), size));
                                                }
                                            }
                                            map = new HashMap();
                                            sb = new StringBuilder("event_id IN (");
                                            while (i7 < arrayListK.size()) {
                                                sb.append(((b) arrayListK.get(i7)).f16812a);
                                                if (i7 < arrayListK.size() - 1) {
                                                    sb.append(',');
                                                }
                                            }
                                            sb.append(')');
                                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                            while (cursorQuery.moveToNext()) {
                                                j4 = cursorQuery.getLong(0);
                                                hashSet = (Set) map.get(Long.valueOf(j4));
                                                if (hashSet == null) {
                                                    hashSet = new HashSet();
                                                    map.put(Long.valueOf(j4), hashSet);
                                                }
                                                hashSet.add(new i(cursorQuery.getString(1), cursorQuery.getString(2)));
                                            }
                                            cursorQuery.close();
                                            listIterator = arrayListK.listIterator();
                                            while (listIterator.hasNext()) {
                                                bVar = (b) listIterator.next();
                                                j3 = bVar.f16812a;
                                                if (!map.containsKey(Long.valueOf(j3))) {
                                                    c1VarC = bVar.f16813c.c();
                                                    while (r4.hasNext()) {
                                                        c1VarC.r(iVar.f16823a, iVar.b);
                                                    }
                                                    listIterator.set(new b(j3, bVar.b, c1VarC.x()));
                                                }
                                            }
                                            return arrayListK;
                                        default:
                                            jVar8.getClass();
                                            Long lD = j.d((SQLiteDatabase) obj, jVar7);
                                            if (lD == null) {
                                                return Boolean.FALSE;
                                            }
                                            SQLiteDatabase sQLiteDatabaseA = jVar8.a();
                                            String[] strArr = {lD.toString()};
                                            Cursor cursorRawQuery = sQLiteDatabaseA == null ? sQLiteDatabaseA.rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseA, "SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr);
                                            try {
                                                return Boolean.valueOf(cursorRawQuery.moveToNext());
                                            } finally {
                                                cursorRawQuery.close();
                                            }
                                    }
                                }
                            });
                    }
                }
            })).booleanValue()) {
                jVar3.r(new com.google.android.datatransport.runtime.scheduling.jobscheduling.e(tVar2, jVar2, jMax));
                return;
            }
            final int i4 = 1;
            Iterable iterable = (Iterable) jVar3.r(new com.google.android.datatransport.runtime.synchronization.a(tVar2) { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.c
                public final /* synthetic */ t b;

                {
                    this.b = tVar2;
                }

                @Override // com.google.android.datatransport.runtime.synchronization.a
                public final Object execute() {
                    int i5 = i4;
                    final j jVar4 = jVar2;
                    t tVar3 = this.b;
                    switch (i5) {
                        case 0:
                            final com.google.android.datatransport.runtime.scheduling.persistence.j jVar5 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar3.f16682c;
                            jVar5.getClass();
                            final int i6 = 1;
                            Boolean bool = (Boolean) jVar5.e(new com.google.android.datatransport.runtime.scheduling.persistence.h() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.d
                                /* JADX WARN: Code duplicated, block: B:30:0x008a  */
                                /* JADX WARN: Code duplicated, block: B:32:0x009c  */
                                /* JADX WARN: Code duplicated, block: B:37:0x00c9 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00c3, B:37:0x00c9, B:39:0x00d9, B:40:0x00e5), top: B:59:0x00c3 }] */
                                /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00c3, B:37:0x00c9, B:39:0x00d9, B:40:0x00e5), top: B:59:0x00c3 }] */
                                /* JADX WARN: Code duplicated, block: B:45:0x0104  */
                                /* JADX WARN: Code duplicated, block: B:51:0x0131 A[LOOP:4: B:49:0x012b->B:51:0x0131, LOOP_END] */
                                /* JADX WARN: Code duplicated, block: B:67:0x00a1 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:70:0x00e5 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:72:0x0117 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:74:0x00fe A[SYNTHETIC] */
                                @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
                                /* JADX INFO: renamed from: apply */
                                public final Object mo1apply(Object obj) {
                                    HashMap map;
                                    StringBuilder sb;
                                    int i7;
                                    Cursor cursorQuery;
                                    ListIterator listIterator;
                                    b bVar;
                                    long j3;
                                    c1 c1VarC;
                                    long j4;
                                    Set hashSet;
                                    int i8 = i6;
                                    com.google.android.datatransport.runtime.j jVar7 = jVar4;
                                    j jVar8 = jVar5;
                                    switch (i8) {
                                        case 0:
                                            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                                            a aVar2 = jVar8.f16827d;
                                            ArrayList arrayListK = jVar8.k(sQLiteDatabase, jVar7, aVar2.b);
                                            for (Priority priority : Priority.values()) {
                                                if (priority != jVar7.f16751c) {
                                                    int size = aVar2.b - arrayListK.size();
                                                    if (size <= 0) {
                                                        map = new HashMap();
                                                        sb = new StringBuilder("event_id IN (");
                                                        for (i7 = 0; i7 < arrayListK.size(); i7++) {
                                                            sb.append(((b) arrayListK.get(i7)).f16812a);
                                                            if (i7 < arrayListK.size() - 1) {
                                                                sb.append(',');
                                                            }
                                                        }
                                                        sb.append(')');
                                                        cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                                        while (cursorQuery.moveToNext()) {
                                                            try {
                                                                j4 = cursorQuery.getLong(0);
                                                                hashSet = (Set) map.get(Long.valueOf(j4));
                                                                if (hashSet == null) {
                                                                    hashSet = new HashSet();
                                                                    map.put(Long.valueOf(j4), hashSet);
                                                                }
                                                                hashSet.add(new i(cursorQuery.getString(1), cursorQuery.getString(2)));
                                                            } catch (Throwable th) {
                                                                cursorQuery.close();
                                                                throw th;
                                                            }
                                                        }
                                                        cursorQuery.close();
                                                        listIterator = arrayListK.listIterator();
                                                        while (listIterator.hasNext()) {
                                                            bVar = (b) listIterator.next();
                                                            j3 = bVar.f16812a;
                                                            if (!map.containsKey(Long.valueOf(j3))) {
                                                                c1VarC = bVar.f16813c.c();
                                                                for (i iVar : (Set) map.get(Long.valueOf(j3))) {
                                                                    c1VarC.r(iVar.f16823a, iVar.b);
                                                                }
                                                                listIterator.set(new b(j3, bVar.b, c1VarC.x()));
                                                            }
                                                        }
                                                        return arrayListK;
                                                    }
                                                    arrayListK.addAll(jVar8.k(sQLiteDatabase, jVar7.b(priority), size));
                                                }
                                            }
                                            map = new HashMap();
                                            sb = new StringBuilder("event_id IN (");
                                            while (i7 < arrayListK.size()) {
                                                sb.append(((b) arrayListK.get(i7)).f16812a);
                                                if (i7 < arrayListK.size() - 1) {
                                                    sb.append(',');
                                                }
                                            }
                                            sb.append(')');
                                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                            while (cursorQuery.moveToNext()) {
                                                j4 = cursorQuery.getLong(0);
                                                hashSet = (Set) map.get(Long.valueOf(j4));
                                                if (hashSet == null) {
                                                    hashSet = new HashSet();
                                                    map.put(Long.valueOf(j4), hashSet);
                                                }
                                                hashSet.add(new i(cursorQuery.getString(1), cursorQuery.getString(2)));
                                            }
                                            cursorQuery.close();
                                            listIterator = arrayListK.listIterator();
                                            while (listIterator.hasNext()) {
                                                bVar = (b) listIterator.next();
                                                j3 = bVar.f16812a;
                                                if (!map.containsKey(Long.valueOf(j3))) {
                                                    c1VarC = bVar.f16813c.c();
                                                    while (r4.hasNext()) {
                                                        c1VarC.r(iVar.f16823a, iVar.b);
                                                    }
                                                    listIterator.set(new b(j3, bVar.b, c1VarC.x()));
                                                }
                                            }
                                            return arrayListK;
                                        default:
                                            jVar8.getClass();
                                            Long lD = j.d((SQLiteDatabase) obj, jVar7);
                                            if (lD == null) {
                                                return Boolean.FALSE;
                                            }
                                            SQLiteDatabase sQLiteDatabaseA = jVar8.a();
                                            String[] strArr = {lD.toString()};
                                            Cursor cursorRawQuery = sQLiteDatabaseA == null ? sQLiteDatabaseA.rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseA, "SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr);
                                            try {
                                                return Boolean.valueOf(cursorRawQuery.moveToNext());
                                            } finally {
                                                cursorRawQuery.close();
                                            }
                                    }
                                }
                            });
                            bool.getClass();
                            return bool;
                        default:
                            final com.google.android.datatransport.runtime.scheduling.persistence.j jVar6 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar3.f16682c;
                            jVar6.getClass();
                            final int i7 = 0;
                            return (Iterable) jVar6.e(new com.google.android.datatransport.runtime.scheduling.persistence.h() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.d
                                /* JADX WARN: Code duplicated, block: B:30:0x008a  */
                                /* JADX WARN: Code duplicated, block: B:32:0x009c  */
                                /* JADX WARN: Code duplicated, block: B:37:0x00c9 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00c3, B:37:0x00c9, B:39:0x00d9, B:40:0x00e5), top: B:59:0x00c3 }] */
                                /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00c3, B:37:0x00c9, B:39:0x00d9, B:40:0x00e5), top: B:59:0x00c3 }] */
                                /* JADX WARN: Code duplicated, block: B:45:0x0104  */
                                /* JADX WARN: Code duplicated, block: B:51:0x0131 A[LOOP:4: B:49:0x012b->B:51:0x0131, LOOP_END] */
                                /* JADX WARN: Code duplicated, block: B:67:0x00a1 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:70:0x00e5 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:72:0x0117 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:74:0x00fe A[SYNTHETIC] */
                                @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
                                /* JADX INFO: renamed from: apply */
                                public final Object mo1apply(Object obj) {
                                    HashMap map;
                                    StringBuilder sb;
                                    int i8;
                                    Cursor cursorQuery;
                                    ListIterator listIterator;
                                    b bVar;
                                    long j3;
                                    c1 c1VarC;
                                    long j4;
                                    Set hashSet;
                                    int i9 = i7;
                                    com.google.android.datatransport.runtime.j jVar7 = jVar4;
                                    j jVar8 = jVar6;
                                    switch (i9) {
                                        case 0:
                                            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                                            a aVar2 = jVar8.f16827d;
                                            ArrayList arrayListK = jVar8.k(sQLiteDatabase, jVar7, aVar2.b);
                                            for (Priority priority : Priority.values()) {
                                                if (priority != jVar7.f16751c) {
                                                    int size = aVar2.b - arrayListK.size();
                                                    if (size <= 0) {
                                                        map = new HashMap();
                                                        sb = new StringBuilder("event_id IN (");
                                                        for (i8 = 0; i8 < arrayListK.size(); i8++) {
                                                            sb.append(((b) arrayListK.get(i8)).f16812a);
                                                            if (i8 < arrayListK.size() - 1) {
                                                                sb.append(',');
                                                            }
                                                        }
                                                        sb.append(')');
                                                        cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                                        while (cursorQuery.moveToNext()) {
                                                            try {
                                                                j4 = cursorQuery.getLong(0);
                                                                hashSet = (Set) map.get(Long.valueOf(j4));
                                                                if (hashSet == null) {
                                                                    hashSet = new HashSet();
                                                                    map.put(Long.valueOf(j4), hashSet);
                                                                }
                                                                hashSet.add(new i(cursorQuery.getString(1), cursorQuery.getString(2)));
                                                            } catch (Throwable th) {
                                                                cursorQuery.close();
                                                                throw th;
                                                            }
                                                        }
                                                        cursorQuery.close();
                                                        listIterator = arrayListK.listIterator();
                                                        while (listIterator.hasNext()) {
                                                            bVar = (b) listIterator.next();
                                                            j3 = bVar.f16812a;
                                                            if (!map.containsKey(Long.valueOf(j3))) {
                                                                c1VarC = bVar.f16813c.c();
                                                                for (i iVar : (Set) map.get(Long.valueOf(j3))) {
                                                                    c1VarC.r(iVar.f16823a, iVar.b);
                                                                }
                                                                listIterator.set(new b(j3, bVar.b, c1VarC.x()));
                                                            }
                                                        }
                                                        return arrayListK;
                                                    }
                                                    arrayListK.addAll(jVar8.k(sQLiteDatabase, jVar7.b(priority), size));
                                                }
                                            }
                                            map = new HashMap();
                                            sb = new StringBuilder("event_id IN (");
                                            while (i8 < arrayListK.size()) {
                                                sb.append(((b) arrayListK.get(i8)).f16812a);
                                                if (i8 < arrayListK.size() - 1) {
                                                    sb.append(',');
                                                }
                                            }
                                            sb.append(')');
                                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                            while (cursorQuery.moveToNext()) {
                                                j4 = cursorQuery.getLong(0);
                                                hashSet = (Set) map.get(Long.valueOf(j4));
                                                if (hashSet == null) {
                                                    hashSet = new HashSet();
                                                    map.put(Long.valueOf(j4), hashSet);
                                                }
                                                hashSet.add(new i(cursorQuery.getString(1), cursorQuery.getString(2)));
                                            }
                                            cursorQuery.close();
                                            listIterator = arrayListK.listIterator();
                                            while (listIterator.hasNext()) {
                                                bVar = (b) listIterator.next();
                                                j3 = bVar.f16812a;
                                                if (!map.containsKey(Long.valueOf(j3))) {
                                                    c1VarC = bVar.f16813c.c();
                                                    while (r4.hasNext()) {
                                                        c1VarC.r(iVar.f16823a, iVar.b);
                                                    }
                                                    listIterator.set(new b(j3, bVar.b, c1VarC.x()));
                                                }
                                            }
                                            return arrayListK;
                                        default:
                                            jVar8.getClass();
                                            Long lD = j.d((SQLiteDatabase) obj, jVar7);
                                            if (lD == null) {
                                                return Boolean.FALSE;
                                            }
                                            SQLiteDatabase sQLiteDatabaseA = jVar8.a();
                                            String[] strArr = {lD.toString()};
                                            Cursor cursorRawQuery = sQLiteDatabaseA == null ? sQLiteDatabaseA.rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseA, "SELECT 1 FROM events WHERE context_id = ? LIMIT 1", strArr);
                                            try {
                                                return Boolean.valueOf(cursorRawQuery.moveToNext());
                                            } finally {
                                                cursorRawQuery.close();
                                            }
                                    }
                                }
                            });
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (gVar2 == null) {
                com.facebook.appevents.internal.e.m(jVar2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                aVar = new com.google.android.datatransport.runtime.backends.a(BackendResponse$Status.FATAL_ERROR, -1L);
                bArr = bArr2;
                j2 = jMax;
                gVar = gVar2;
            } else {
                ArrayList<com.google.android.datatransport.runtime.i> arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((com.google.android.datatransport.runtime.scheduling.persistence.b) it.next()).f16813c);
                }
                int i5 = 5;
                String str4 = "proto";
                if (bArr2 != null) {
                    com.google.android.datatransport.runtime.scheduling.persistence.j jVar4 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar2.f16688i;
                    Objects.requireNonNull(jVar4);
                    com.google.android.datatransport.runtime.firebase.transport.a aVar2 = (com.google.android.datatransport.runtime.firebase.transport.a) jVar3.r(new androidx.activity.f0(jVar4, i5));
                    c1 c1Var = new c1();
                    c1Var.f7783g = new HashMap();
                    c1Var.f7781e = Long.valueOf(((com.google.android.datatransport.runtime.time.a) tVar2.f16686g).e());
                    c1Var.f7782f = Long.valueOf(((com.google.android.datatransport.runtime.time.a) tVar2.f16687h).e());
                    c1Var.b = "GDT_CLIENT_METRICS";
                    com.google.android.datatransport.c cVar = new com.google.android.datatransport.c("proto");
                    aVar2.getClass();
                    c1Var.f7780d = new com.google.android.datatransport.runtime.l(cVar, com.google.android.datatransport.runtime.o.f16760a.encode(aVar2));
                    arrayList.add(((com.google.android.datatransport.cct.c) gVar2).a(c1Var.x()));
                }
                com.google.android.datatransport.cct.c cVar2 = (com.google.android.datatransport.cct.c) gVar2;
                HashMap map = new HashMap();
                for (com.google.android.datatransport.runtime.i iVar : arrayList) {
                    String str5 = iVar.f16741a;
                    if (map.containsKey(str5)) {
                        ((List) map.get(str5)).add(iVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(iVar);
                        map.put(str5, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    com.google.android.datatransport.runtime.i iVar2 = (com.google.android.datatransport.runtime.i) ((List) entry.getValue()).get(i3);
                    QosTier qosTier = QosTier.DEFAULT;
                    long jE = cVar2.f16622f.e();
                    long jE2 = cVar2.f16621e.e();
                    o oVar = new o(ClientInfo$ClientType.ANDROID_FIREBASE, new m(Integer.valueOf(iVar2.b("sdk-version")), iVar2.a("model"), iVar2.a("hardware"), iVar2.a(LogSubCategory.Context.DEVICE), iVar2.a("product"), iVar2.a("os-uild"), iVar2.a("manufacturer"), iVar2.a(AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE), iVar2.a("locale"), iVar2.a(AdRevenueScheme.COUNTRY), iVar2.a("mcc_mnc"), iVar2.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = ((List) entry.getValue()).iterator();
                    while (it2.hasNext()) {
                        com.google.android.datatransport.runtime.i iVar3 = (com.google.android.datatransport.runtime.i) it2.next();
                        byte[] bArr3 = bArr2;
                        com.google.android.datatransport.runtime.l lVar = iVar3.f16742c;
                        com.google.android.datatransport.c cVar3 = lVar.f16758a;
                        byte[] bArr4 = lVar.b;
                        long j3 = jMax;
                        if (cVar3.equals(new com.google.android.datatransport.c(str4))) {
                            tVar = new t();
                            tVar.f16685f = bArr4;
                        } else {
                            if (cVar3.equals(new com.google.android.datatransport.c("json"))) {
                                String str6 = new String(bArr4, Charset.forName("UTF-8"));
                                t tVar3 = new t();
                                tVar3.f16686g = str6;
                                tVar = tVar3;
                            } else {
                                str3 = str4;
                                gVar2 = gVar2;
                                it2 = it2;
                                String strC = com.facebook.appevents.internal.e.C("CctTransportBackend");
                                if (Log.isLoggable(strC, 5)) {
                                    LogInstrumentation.w(strC, "Received event of unsupported encoding " + cVar3 + ". Skipping...");
                                }
                            }
                            it2 = it2;
                            bArr2 = bArr3;
                            jMax = j3;
                            str4 = str3;
                            gVar2 = gVar2;
                        }
                        byte[] bArr5 = iVar3.f16749j;
                        tVar.f16681a = Long.valueOf(iVar3.f16743d);
                        tVar.b = Long.valueOf(iVar3.f16744e);
                        String str7 = (String) iVar3.f16745f.get("tz-offset");
                        tVar.f16682c = Long.valueOf(str7 == null ? 0L : Long.valueOf(str7).longValue());
                        str3 = str4;
                        tVar.f16687h = new x(NetworkConnectionInfo$NetworkType.forNumber(iVar3.b("net-type")), NetworkConnectionInfo$MobileSubtype.forNumber(iVar3.b("mobile-subtype")));
                        Integer num = iVar3.b;
                        if (num != null) {
                            tVar.f16683d = num;
                        }
                        Integer num2 = iVar3.f16746g;
                        if (num2 != null) {
                            in.swiggy.android.mndutils.n nVar = new in.swiggy.android.mndutils.n(6);
                            i.c cVar4 = new i.c(25, false);
                            f.b bVar = new f.b(23);
                            bVar.J(num2);
                            cVar4.L(bVar.r());
                            nVar.P(cVar4.x());
                            nVar.Q(ComplianceData$ProductIdOrigin.EVENT_OVERRIDE);
                            tVar.f16684e = nVar.b();
                        }
                        byte[] bArr6 = iVar3.f16748i;
                        if (bArr6 != null || bArr5 != null) {
                            in.swiggy.android.web.intentChooser.a aVar3 = new in.swiggy.android.web.intentChooser.a(6);
                            if (bArr6 != null) {
                                aVar3.x(bArr6);
                            }
                            if (bArr5 != null) {
                                aVar3.y(bArr5);
                            }
                            tVar.f16688i = aVar3.p();
                        }
                        String strConcat = ((Long) tVar.f16681a) == null ? " eventTimeMs" : "";
                        if (((Long) tVar.b) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) tVar.f16682c) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            defpackage.e.f("Missing required properties:".concat(strConcat));
                            return;
                        }
                        arrayList4.add(new u(((Long) tVar.f16681a).longValue(), (Integer) tVar.f16683d, (p) tVar.f16684e, ((Long) tVar.b).longValue(), (byte[]) tVar.f16685f, (String) tVar.f16686g, ((Long) tVar.f16682c).longValue(), (x) tVar.f16687h, (q) tVar.f16688i));
                        it2 = it2;
                        bArr2 = bArr3;
                        jMax = j3;
                        str4 = str3;
                        gVar2 = gVar2;
                    }
                    arrayList3.add(new v(jE, jE2, oVar, numValueOf, str2, arrayList4, qosTier));
                    jMax = jMax;
                    i3 = 0;
                }
                bArr = bArr2;
                j2 = jMax;
                gVar = gVar2;
                n nVar2 = new n(arrayList3);
                URL urlB = cVar2.f16620d;
                if (bArr != null) {
                    try {
                        com.google.android.datatransport.cct.a aVarA = com.google.android.datatransport.cct.a.a(bArr);
                        str = aVarA.b;
                        if (str == null) {
                            str = null;
                        }
                        String str8 = aVarA.f16615a;
                        if (str8 != null) {
                            urlB = com.google.android.datatransport.cct.c.b(str8);
                        }
                    } catch (IllegalArgumentException unused2) {
                        aVar = new com.google.android.datatransport.runtime.backends.a(BackendResponse$Status.FATAL_ERROR, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    int i6 = 12;
                    com.facebook.applinks.c cVar5 = new com.facebook.applinks.c(i6, urlB, nVar2, str);
                    androidx.activity.f0 f0Var = new androidx.activity.f0(cVar2, 3);
                    int i7 = 5;
                    do {
                        bVarC = f0Var.c(cVar5);
                        URL url = bVarC.b;
                        if (url != null) {
                            com.facebook.appevents.internal.e.m(url, "CctTransportBackend", "Following redirect to: %s");
                            cVar5 = new com.facebook.applinks.c(i6, url, (n) cVar5.f16241c, (String) cVar5.f16242d);
                        } else {
                            cVar5 = null;
                        }
                        if (cVar5 == null) {
                            break;
                        } else {
                            i7--;
                        }
                    } while (i7 >= 1);
                    int i8 = bVarC.f16616a;
                    if (i8 == 200) {
                        aVar = new com.google.android.datatransport.runtime.backends.a(BackendResponse$Status.OK, bVarC.f16617c);
                    } else if (i8 >= 500 || i8 == 404) {
                        aVar = new com.google.android.datatransport.runtime.backends.a(BackendResponse$Status.TRANSIENT_ERROR, -1L);
                    } else {
                        aVar = i8 == 400 ? new com.google.android.datatransport.runtime.backends.a(BackendResponse$Status.INVALID_PAYLOAD, -1L) : new com.google.android.datatransport.runtime.backends.a(BackendResponse$Status.FATAL_ERROR, -1L);
                    }
                } catch (IOException e2) {
                    com.facebook.appevents.internal.e.p("CctTransportBackend", "Could not make request to the backend", e2);
                    aVar = new com.google.android.datatransport.runtime.backends.a(BackendResponse$Status.TRANSIENT_ERROR, -1L);
                }
            }
            BackendResponse$Status backendResponse$Status = BackendResponse$Status.TRANSIENT_ERROR;
            BackendResponse$Status backendResponse$Status2 = aVar.f16710a;
            if (backendResponse$Status2 == backendResponse$Status) {
                jVar3.r(new com.google.android.datatransport.runtime.scheduling.jobscheduling.d(this, iterable, jVar, j2));
                ((androidx.work.impl.model.z) this.f16683d).L(jVar, i2 + 1, true);
                return;
            }
            tVar2 = this;
            jVar2 = jVar;
            jMax = j2;
            jVar3.r(new j0(2, tVar2, iterable));
            if (backendResponse$Status2 == BackendResponse$Status.OK) {
                jMax = Math.max(jMax, aVar.b);
                if (bArr != null) {
                    jVar3.r(new androidx.activity.f0(tVar2, 4));
                }
            } else if (backendResponse$Status2 == BackendResponse$Status.INVALID_PAYLOAD) {
                HashMap map2 = new HashMap();
                Iterator it3 = iterable.iterator();
                while (it3.hasNext()) {
                    String str9 = ((com.google.android.datatransport.runtime.scheduling.persistence.b) it3.next()).f16813c.f16741a;
                    if (map2.containsKey(str9)) {
                        map2.put(str9, Integer.valueOf(((Integer) map2.get(str9)).intValue() + 1));
                    } else {
                        map2.put(str9, 1);
                    }
                }
                jVar3.r(new j0(3, tVar2, map2));
            }
            bArr2 = bArr;
            gVar2 = gVar;
        }
    }
}
