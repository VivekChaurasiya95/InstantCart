package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import androidx.camera.camera2.internal.g1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f998a;

    public t(ArrayList arrayList, androidx.camera.core.impl.utils.executor.k kVar, g1 g1Var) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f998a = new r(arrayList, kVar, g1Var);
        } else {
            this.f998a = new q(arrayList, kVar, g1Var);
        }
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) ((i) it.next()).f986a.c());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        return this.f998a.equals(((t) obj).f998a);
    }

    public final int hashCode() {
        return this.f998a.hashCode();
    }
}
