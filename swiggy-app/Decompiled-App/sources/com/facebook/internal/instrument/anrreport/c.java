package com.facebook.internal.instrument.anrreport;

import androidx.camera.camera2.internal.d2;
import coil3.network.g;
import com.facebook.internal.instrument.d;
import com.facebook.internal.x;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.collections.k0;
import kotlin.ranges.j;
import kotlin.ranges.r;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f16286a = new AtomicBoolean(false);

    public static final void a() {
        File[] fileArrListFiles;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
            return;
        }
        try {
            if (x.l0()) {
                return;
            }
            File fileB = coil3.svg.internal.a.B();
            int i2 = 0;
            if (fileB == null) {
                fileArrListFiles = new File[0];
            } else {
                fileArrListFiles = fileB.listFiles(new d(1));
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                arrayList.add(g.G(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((com.facebook.internal.instrument.c) obj).a()) {
                    arrayList2.add(obj);
                }
            }
            List listS0 = CollectionsKt.s0(new d2(4), arrayList2);
            JSONArray jSONArray = new JSONArray();
            Iterator it = r.k(0, Math.min(listS0.size(), 5)).iterator();
            while (((j) it).f87490c) {
                jSONArray.put(listS0.get(((k0) it).nextInt()));
            }
            coil3.svg.internal.a.N("anr_reports", jSONArray, new b(listS0, i2));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, c.class);
        }
    }
}
