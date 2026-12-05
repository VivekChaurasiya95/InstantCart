package com.google.android.play.core.splitinstall;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.impl.f1;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.splitinstall.internal.q;
import com.google.android.play.core.splitinstall.internal.t;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f22770a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f22771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f22772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f22773e = new Handler(Looper.getMainLooper());

    public c(f fVar, p pVar, n nVar, h hVar) {
        this.f22770a = fVar;
        this.b = pVar;
        this.f22771c = nVar;
        this.f22772d = hVar;
    }

    public static ArrayList e(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Locale) it.next()).toLanguageTag());
        }
        return arrayList2;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final synchronized void a(in.swiggy.android.feature.kycDownloader.k kVar) {
        p pVar = this.b;
        synchronized (pVar) {
            pVar.f22810a.d("registerListener", new Object[0]);
            com.google.android.play.core.splitinstall.internal.o.b(kVar, "Registered Play Core listener should not be null.");
            pVar.f22812d.add(kVar);
            pVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    @Override // com.google.android.play.core.splitinstall.a
    public final Task b(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        com.google.android.gms.dynamic.d dVarA;
        f1 f1Var = new f1();
        f1Var.f1450a = new ArrayList();
        f1Var.f1450a.add(new q(1, System.currentTimeMillis()));
        ((ArrayList) jVar.f69783c).isEmpty();
        ArrayList arrayList = (ArrayList) jVar.f69783c;
        if (!arrayList.isEmpty()) {
            n nVar = this.f22771c;
            nVar.getClass();
            HashSet hashSet = null;
            try {
                packageInfo = nVar.f22827a.getPackageManager().getPackageInfo(nVar.b, 128);
            } catch (PackageManager.NameNotFoundException unused) {
                n.f22826c.b("App is not found in PackageManager", new Object[0]);
                packageInfo = null;
            }
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null && (dVarA = nVar.a(applicationInfo.metaData)) != null) {
                hashSet = new HashSet();
                HashSet hashSetF = n.f(packageInfo);
                hashSetF.add("");
                HashSet hashSetE = n.e(packageInfo);
                hashSetE.add("");
                for (Map.Entry entry : dVarA.A(hashSetE).entrySet()) {
                    if (hashSetF.containsAll((Collection) entry.getValue())) {
                        hashSet.add((String) entry.getKey());
                    }
                }
            }
            if (hashSet != null) {
                HashSet hashSet2 = new HashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    hashSet2.add(((Locale) it.next()).getLanguage());
                }
                if (hashSet.containsAll(hashSet2)) {
                    if (this.f22771c.c().containsAll((ArrayList) jVar.b)) {
                        this.f22773e.post(new androidx.camera.core.impl.utils.futures.j(this, jVar, false, 22));
                        return com.bumptech.glide.d.J(0);
                    }
                }
            } else if (this.f22771c.c().containsAll((ArrayList) jVar.b)) {
                this.f22773e.post(new androidx.camera.core.impl.utils.futures.j(this, jVar, false, 22));
                return com.bumptech.glide.d.J(0);
            }
        } else if (this.f22771c.c().containsAll((ArrayList) jVar.b) && Collections.disjoint((ArrayList) jVar.b, this.f22772d.a())) {
            this.f22773e.post(new androidx.camera.core.impl.utils.futures.j(this, jVar, false, 22));
            return com.bumptech.glide.d.J(0);
        }
        h hVar = this.f22772d;
        ArrayList arrayList2 = (ArrayList) jVar.b;
        hVar.getClass();
        synchronized (h.class) {
            Set<String> setA = hVar.a();
            HashSet hashSet3 = new HashSet();
            boolean z = false;
            for (String str : setA) {
                if (arrayList2.contains(str)) {
                    z = true;
                } else {
                    hashSet3.add(str);
                }
            }
            if (z) {
                try {
                    hVar.f22783a.getSharedPreferences("playcore_split_install_internal", 0).edit().putStringSet("modules_to_uninstall_if_emulated", hashSet3).apply();
                } catch (Exception unused2) {
                }
            }
        }
        f fVar = this.f22770a;
        ArrayList arrayList3 = (ArrayList) jVar.b;
        ArrayList arrayListE = e((ArrayList) jVar.f69783c);
        com.google.android.play.core.appupdate.internal.l lVar = f.f22779c;
        com.google.android.play.core.splitinstall.internal.c cVar = fVar.b;
        if (cVar == null) {
            lVar.b("onError(%d)", -14);
            return com.bumptech.glide.d.I(new SplitInstallException(-14));
        }
        lVar.d("startInstall(%s,%s)", arrayList3, arrayListE);
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        cVar.a().post(new t(cVar, iVar, iVar, new d(fVar, iVar, arrayList3, arrayListE, f1Var, iVar)));
        return iVar.f21802a;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final Set c() {
        return this.f22771c.c();
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final synchronized void d(in.swiggy.android.feature.kycDownloader.k kVar) {
        p pVar = this.b;
        synchronized (pVar) {
            pVar.f22810a.d("unregisterListener", new Object[0]);
            com.google.android.play.core.splitinstall.internal.o.b(kVar, "Unregistered Play Core listener should not be null.");
            pVar.f22812d.remove(kVar);
            pVar.a();
        }
    }
}
