package androidx.work.impl;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.g0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f12687j = androidx.work.r.g("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f12688a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExistingWorkPolicy f12689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f12690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f12691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f12692f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f12693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.work.y f12695i;

    public n(q qVar, String str, ExistingWorkPolicy existingWorkPolicy, List list, List list2) {
        this.f12688a = qVar;
        this.b = str;
        this.f12689c = existingWorkPolicy;
        this.f12690d = list;
        this.f12693g = list2;
        this.f12691e = new ArrayList(list.size());
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f12692f.addAll(((n) it.next()).f12692f);
            }
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (existingWorkPolicy == ExistingWorkPolicy.REPLACE && ((g0) list.get(i2)).b.u != Long.MAX_VALUE) {
                com.google.gson.internal.c.t("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
                throw null;
            }
            String string = ((g0) list.get(i2)).f12391a.toString();
            string.getClass();
            this.f12691e.add(string);
            this.f12692f.add(string);
        }
    }

    public static boolean b(n nVar, HashSet hashSet) {
        hashSet.addAll(nVar.f12691e);
        HashSet hashSetC = c(nVar);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (hashSetC.contains((String) it.next())) {
                return true;
            }
        }
        List list = nVar.f12693g;
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (b((n) it2.next(), hashSet)) {
                    return true;
                }
            }
        }
        hashSet.removeAll(nVar.f12691e);
        return false;
    }

    public static HashSet c(n nVar) {
        HashSet hashSet = new HashSet();
        List list = nVar.f12693g;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((n) it.next()).f12691e);
            }
        }
        return hashSet;
    }

    public final androidx.work.y a() {
        if (this.f12694h) {
            androidx.work.r.e().h(f12687j, "Already enqueued work ids (" + TextUtils.join(", ", this.f12691e) + ")");
        } else {
            q qVar = this.f12688a;
            this.f12695i = com.facebook.appevents.internal.e.N(qVar.b.p, "EnqueueRunnable_" + this.f12689c.name(), ((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a, new androidx.compose.foundation.relocation.b(this, 21));
        }
        return this.f12695i;
    }
}
