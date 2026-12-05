package com.moengage.core.internal.utils;

import android.app.Application;
import com.google.android.gms.internal.location.zzbp;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f implements in.swiggy.koordinates.compass.core.a, io.reactivex.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24608a;

    public f(int i2) {
        switch (i2) {
            case 8:
                this.f24608a = new LinkedHashMap();
                break;
            default:
                this.f24608a = new JSONObject();
                break;
        }
    }

    public static boolean c(String str) {
        Object failure;
        str.getClass();
        try {
            k kVar = Result.b;
            failure = Boolean.valueOf(new File(str).delete());
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    @Override // in.swiggy.koordinates.compass.core.a
    public Object a(in.swiggy.koordinates.compass.core.dataModels.b bVar, ContinuationImpl continuationImpl) {
        return new in.swiggy.koordinates.compass.impl.b((zzbp) this.f24608a).d(bVar, continuationImpl);
    }

    public z b() {
        return new z((LinkedHashMap) this.f24608a);
    }

    public int d(Set set) {
        Object failure;
        set.getClass();
        try {
            k kVar = Result.b;
            File file = new File(((Application) this.f24608a).getFilesDir(), "screenshots");
            file.mkdirs();
            failure = file.listFiles();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        File[] fileArr = (File[]) failure;
        if (fileArr == null) {
            return 0;
        }
        int i2 = 0;
        for (File file2 : fileArr) {
            if (!set.contains(file2.getAbsolutePath()) && file2.delete()) {
                i2++;
            }
        }
        return i2;
    }

    public String e(String str) {
        return (String) ((Pair) p0.d((Map) this.f24608a, str)).f87263a;
    }

    public l f(String str, l lVar) {
        str.getClass();
        lVar.getClass();
        return (l) ((LinkedHashMap) this.f24608a).put(str, lVar);
    }

    public LinkedHashMap g() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) this.f24608a).entrySet()) {
            linkedHashMap.put((String) entry.getKey(), ((Pair) entry.getValue()).f87263a);
        }
        return linkedHashMap;
    }

    public LinkedHashMap h() {
        Map map = (Map) this.f24608a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((Boolean) ((Pair) entry.getValue()).b).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), (String) ((Pair) entry2.getValue()).f87263a);
        }
        return linkedHashMap2;
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        return ((Class) this.f24608a).isInstance(obj);
    }

    public f(in.swiggy.android.repositories.interfaces.b bVar) {
        bVar.getClass();
        this.f24608a = bVar;
    }

    public f(in.swiggy.android.tejas.apiServices.a aVar) {
        aVar.getClass();
        this.f24608a = aVar;
    }

    public f(Application application) {
        application.getClass();
        this.f24608a = application;
    }

    public /* synthetic */ f(Object obj) {
        this.f24608a = obj;
    }
}
