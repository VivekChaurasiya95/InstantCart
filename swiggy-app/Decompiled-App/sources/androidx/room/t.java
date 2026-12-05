package androidx.room;

import android.content.Context;
import androidx.core.view.d2;
import androidx.recyclerview.widget.n0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.NotImplementedError;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.f f11845a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f11847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f11848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f11849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f11850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.work.impl.o f11851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RoomDatabase$JournalMode f11853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f11854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f11855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashSet f11856m;
    public final LinkedHashSet n;
    public final ArrayList o;
    public boolean p;
    public boolean q;
    public final boolean r;

    public t(Context context, Class cls, String str) {
        context.getClass();
        this.f11847d = new ArrayList();
        this.f11848e = new ArrayList();
        this.f11853j = RoomDatabase$JournalMode.AUTOMATIC;
        this.f11854k = -1L;
        this.f11855l = new l();
        this.f11856m = new LinkedHashSet();
        this.n = new LinkedHashSet();
        this.o = new ArrayList();
        this.p = true;
        this.r = true;
        this.f11845a = kotlin.jvm.internal.q.a(cls);
        this.b = context;
        this.f11846c = str;
    }

    public final void a(androidx.room.migration.a... aVarArr) {
        for (androidx.room.migration.a aVar : aVarArr) {
            Integer numValueOf = Integer.valueOf(aVar.f11830a);
            LinkedHashSet linkedHashSet = this.n;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(aVar.b));
        }
        androidx.room.migration.a[] aVarArr2 = (androidx.room.migration.a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        l lVar = this.f11855l;
        lVar.getClass();
        for (androidx.room.migration.a aVar2 : aVarArr2) {
            lVar.a(aVar2);
        }
    }

    public final u b() {
        String name;
        n0 n0VarF;
        LinkedHashMap linkedHashMap;
        List list;
        int size;
        boolean[] zArr;
        Iterator it;
        androidx.sqlite.db.d dVarA;
        androidx.sqlite.db.d dVarA2;
        boolean zContainsKey;
        Executor executor = this.f11849f;
        if (executor == null && this.f11850g == null) {
            androidx.arch.core.executor.a aVar = androidx.arch.core.executor.b.f867f;
            this.f11850g = aVar;
            this.f11849f = aVar;
        } else if (executor != null && this.f11850g == null) {
            this.f11850g = executor;
        } else if (executor == null) {
            this.f11849f = this.f11850g;
        }
        LinkedHashSet linkedHashSet = this.n;
        linkedHashSet.getClass();
        LinkedHashSet linkedHashSet2 = this.f11856m;
        linkedHashSet2.getClass();
        if (!linkedHashSet.isEmpty()) {
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (linkedHashSet2.contains(Integer.valueOf(iIntValue))) {
                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                    return null;
                }
            }
        }
        androidx.sqlite.db.c aVar2 = this.f11851h;
        if (aVar2 == null) {
            aVar2 = new com.moengage.pushbase.a(8);
        }
        androidx.sqlite.db.c cVar = aVar2;
        if (this.f11854k > 0) {
            if (this.f11846c != null) {
                com.google.gson.internal.c.t("Required value was null.");
                return null;
            }
            com.google.gson.internal.c.t("Cannot create auto-closing database for an in-memory database.");
            return null;
        }
        boolean z = this.f11852i;
        RoomDatabase$JournalMode roomDatabase$JournalMode = this.f11853j;
        Context context = this.b;
        RoomDatabase$JournalMode roomDatabase$JournalModeResolve$room_runtime_release = roomDatabase$JournalMode.resolve$room_runtime_release(context);
        Executor executor2 = this.f11849f;
        if (executor2 == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        Executor executor3 = this.f11850g;
        if (executor3 == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        c cVar2 = new c(context, this.f11846c, cVar, this.f11855l, this.f11847d, z, roomDatabase$JournalModeResolve$room_runtime_release, executor2, executor3, null, this.p, this.q, linkedHashSet2, null, null, null, this.f11848e, this.o, false, null, null);
        cVar2.v = this.r;
        Class clsU = com.facebook.appevents.internal.e.u(this.f11845a);
        Package r0 = clsU.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = clsU.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace(FilenameUtils.EXTENSION_SEPARATOR, '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + FilenameUtils.EXTENSION_SEPARATOR + strConcat, true, clsU.getClassLoader());
            cls.getClass();
            u uVar = (u) cls.getDeclaredConstructor(null).newInstance(null);
            uVar.getClass();
            uVar.f11866k = cVar2.v;
            try {
                n0VarF = uVar.f();
                n0VarF.getClass();
                while (true) {
                    int i2 = -1;
                    if (!it.hasNext()) {
                        int size2 = list.size() - 1;
                        if (size2 >= 0) {
                            while (true) {
                                int i3 = size2 - 1;
                                if (size2 >= size || !zArr[size2]) {
                                    com.google.gson.internal.c.t("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                    return null;
                                }
                                if (i3 < 0) {
                                    break;
                                }
                                size2 = i3;
                            }
                        }
                        for (androidx.room.migration.a aVar3 : uVar.d(linkedHashMap)) {
                            int i4 = aVar3.f11830a;
                            int i5 = aVar3.b;
                            l lVar = cVar2.f11682d;
                            LinkedHashMap linkedHashMap2 = (LinkedHashMap) lVar.f11826a;
                            if (linkedHashMap2.containsKey(Integer.valueOf(i4))) {
                                Map mapC = (Map) linkedHashMap2.get(Integer.valueOf(i4));
                                if (mapC == null) {
                                    mapC = p0.c();
                                }
                                zContainsKey = mapC.containsKey(Integer.valueOf(i5));
                            } else {
                                zContainsKey = false;
                            }
                            if (!zContainsKey) {
                                lVar.a(aVar3);
                            }
                        }
                        LinkedHashMap linkedHashMapN = uVar.n();
                        List list2 = cVar2.q;
                        boolean[] zArr2 = new boolean[list2.size()];
                        for (Map.Entry entry : linkedHashMapN.entrySet()) {
                            kotlin.reflect.c cVar3 = (kotlin.reflect.c) entry.getKey();
                            for (kotlin.reflect.c cVar4 : (List) entry.getValue()) {
                                int size3 = list2.size() - 1;
                                if (size3 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                while (true) {
                                    int i6 = size3 - 1;
                                    if (((kotlin.jvm.internal.f) cVar4).g(list2.get(size3))) {
                                        zArr2[size3] = true;
                                        break;
                                    }
                                    if (i6 < 0) {
                                        size3 = -1;
                                        break;
                                    }
                                    size3 = i6;
                                }
                                if (size3 < 0) {
                                    throw new IllegalArgumentException(("A required type converter (" + ((kotlin.jvm.internal.f) cVar4).e() + ") for " + ((kotlin.jvm.internal.f) cVar3).e() + " is missing in the database configuration.").toString());
                                }
                                Object obj = list2.get(size3);
                                cVar4.getClass();
                                obj.getClass();
                                uVar.f11865j.put(cVar4, obj);
                            }
                        }
                        int size4 = list2.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i7 = size4 - 1;
                                if (!zArr2[size4]) {
                                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.m(list2.get(size4), "Unexpected type converter ", ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."));
                                    return null;
                                }
                                if (i7 < 0) {
                                    break;
                                }
                                size4 = i7;
                            }
                        }
                        uVar.f11858c = cVar2.f11686h;
                        uVar.f11859d = new b0(cVar2.f11687i);
                        Executor executor4 = uVar.f11858c;
                        if (executor4 == null) {
                            Intrinsics.l("internalQueryExecutor");
                            throw null;
                        }
                        androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlinx.coroutines.n.p(executor4).plus(kotlinx.coroutines.n.d()));
                        uVar.f11857a = qVarA;
                        CoroutineContext coroutineContext = qVarA.b;
                        b0 b0Var = uVar.f11859d;
                        if (b0Var == null) {
                            Intrinsics.l("internalTransactionExecutor");
                            throw null;
                        }
                        uVar.b = coroutineContext.plus(kotlinx.coroutines.n.p(b0Var));
                        uVar.f11863h = cVar2.f11684f;
                        s sVar = uVar.f11860e;
                        if (sVar == null) {
                            Intrinsics.l("connectionManager");
                            throw null;
                        }
                        androidx.sqlite.db.d dVarC = sVar.c();
                        if (dVarC == null) {
                            dVarA = null;
                            break;
                        }
                        dVarA = dVarC;
                        while (!(dVarA instanceof androidx.room.support.b)) {
                            if (!(dVarA instanceof d)) {
                                dVarA = null;
                                break;
                            }
                            dVarA = ((d) dVarA).a();
                        }
                        s sVar2 = uVar.f11860e;
                        if (sVar2 == null) {
                            Intrinsics.l("connectionManager");
                            throw null;
                        }
                        androidx.sqlite.db.d dVarC2 = sVar2.c();
                        if (dVarC2 == null) {
                            dVarA2 = null;
                            break;
                        }
                        dVarA2 = dVarC2;
                        while (!(dVarA2 instanceof androidx.room.support.a)) {
                            if (!(dVarA2 instanceof d)) {
                                dVarA2 = null;
                                break;
                            }
                            dVarA2 = ((d) dVarA2).a();
                        }
                        return uVar;
                    }
                    kotlin.reflect.c cVar5 = (kotlin.reflect.c) it.next();
                    int size5 = list.size() - 1;
                    if (size5 >= 0) {
                        while (true) {
                            int i8 = size5 - 1;
                            if (((kotlin.jvm.internal.f) cVar5).g(list.get(size5))) {
                                zArr[size5] = true;
                                i2 = size5;
                                break;
                            }
                            if (i8 < 0) {
                                break;
                            }
                            size5 = i8;
                        }
                    }
                    if (i2 < 0) {
                        d2.h(((kotlin.jvm.internal.f) cVar5).e(), "A required auto migration spec (", ") is missing in the database configuration.");
                        return null;
                    }
                    linkedHashMap.put(cVar5, list.get(i2));
                }
            } catch (NotImplementedError unused) {
                n0VarF = null;
            }
            uVar.f11860e = n0VarF == null ? new s(cVar2, new androidx.compose.foundation.w(uVar, 15)) : new s(cVar2, n0VarF);
            uVar.f11861f = uVar.e();
            linkedHashMap = new LinkedHashMap();
            Set setL = uVar.l();
            list = cVar2.r;
            size = list.size();
            zArr = new boolean[size];
            it = setL.iterator();
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("Cannot find implementation for " + clsU.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot access the constructor " + clsU.getCanonicalName(), e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Failed to create an instance of " + clsU.getCanonicalName(), e4);
        }
    }
}
