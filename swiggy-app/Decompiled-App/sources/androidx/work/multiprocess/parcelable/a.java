package androidx.work.multiprocess.parcelable;

import androidx.work.ExistingWorkPolicy;
import androidx.work.impl.n;
import androidx.work.impl.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12891a;
    public final ExistingWorkPolicy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f12892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f12893d;

    public a(n nVar) {
        this.f12891a = nVar.b;
        this.b = nVar.f12689c;
        this.f12892c = nVar.f12690d;
        List list = nVar.f12693g;
        this.f12893d = null;
        if (list != null) {
            this.f12893d = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f12893d.add(new a((n) it.next()));
            }
        }
    }

    public static ArrayList a(q qVar, List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            arrayList.add(new n(qVar, aVar.f12891a, aVar.b, aVar.f12892c, a(qVar, aVar.f12893d)));
        }
        return arrayList;
    }

    public a(String str, ExistingWorkPolicy existingWorkPolicy, ArrayList arrayList, ArrayList arrayList2) {
        this.f12891a = str;
        this.b = existingWorkPolicy;
        this.f12892c = arrayList;
        this.f12893d = arrayList2;
    }
}
