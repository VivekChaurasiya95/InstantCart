package in.swiggy.android.services;

import android.view.MenuItem;
import androidx.appcompat.widget.a3;
import in.swiggy.android.tejas.oldapi.network.responses.g0;
import java.io.Serializable;
import java.util.WeakHashMap;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g implements in.swiggy.android.tejas.oldapi.d, a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f64393a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ g(Object obj, Serializable serializable) {
        this.f64393a = obj;
        this.b = serializable;
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        SyncSettingsWorker syncSettingsWorker = (SyncSettingsWorker) this.f64393a;
        String str = (String) this.b;
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
        if ((aVar != null ? (g0) aVar.getData() : null) != null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            n.w(n.a(m.f88127a), null, null, new SyncSettingsWorker$doWork$3$1(syncSettingsWorker, aVar, str, null), 3);
        }
    }

    @Override // androidx.appcompat.widget.a3
    public boolean onMenuItemClick(MenuItem menuItem) {
        io.reactivex.functions.a aVar;
        h hVar = (h) this.f64393a;
        boolean[] zArr = (boolean[]) this.b;
        WeakHashMap weakHashMap = hVar.b;
        if (weakHashMap.containsKey(Integer.valueOf(menuItem.getItemId())) && (aVar = (io.reactivex.functions.a) weakHashMap.get(Integer.valueOf(menuItem.getItemId()))) != null) {
            com.bumptech.glide.f.g(aVar);
            zArr[0] = true;
        }
        return zArr[0];
    }
}
