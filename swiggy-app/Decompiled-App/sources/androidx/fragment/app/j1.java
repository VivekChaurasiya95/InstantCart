package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends ViewModel {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i1 f10733h = new i1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10736d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f10734a = new HashMap();
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10735c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10737e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10738f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10739g = false;

    public j1(boolean z) {
        this.f10736d = z;
    }

    public final void J3(Fragment fragment) {
        if (this.f10739g) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        String str = fragment.mWho;
        HashMap map = this.f10734a;
        if (map.containsKey(str)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Updating retained Fragments: Added " + fragment);
        }
    }

    public final void K3(Fragment fragment, boolean z) {
        if (FragmentManager.isLoggingEnabled(3)) {
            Log.d(FragmentManager.TAG, "Clearing non-config state for " + fragment);
        }
        M3(fragment.mWho, z);
    }

    public final void L3(String str, boolean z) {
        if (FragmentManager.isLoggingEnabled(3)) {
            Log.d(FragmentManager.TAG, "Clearing non-config state for saved state of Fragment " + str);
        }
        M3(str, z);
    }

    public final void M3(String str, boolean z) {
        HashMap map = this.b;
        j1 j1Var = (j1) map.get(str);
        if (j1Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(j1Var.b.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    j1Var.L3((String) it.next(), true);
                }
            }
            j1Var.onCleared();
            map.remove(str);
        }
        HashMap map2 = this.f10735c;
        ViewModelStore viewModelStore = (ViewModelStore) map2.get(str);
        if (viewModelStore != null) {
            viewModelStore.clear();
            map2.remove(str);
        }
    }

    public final h1 N3() {
        HashMap map = this.f10734a;
        boolean zIsEmpty = map.isEmpty();
        HashMap map2 = this.b;
        HashMap map3 = this.f10735c;
        if (zIsEmpty && map2.isEmpty() && map3.isEmpty()) {
            return null;
        }
        HashMap map4 = new HashMap();
        for (Map.Entry entry : map2.entrySet()) {
            h1 h1VarN3 = ((j1) entry.getValue()).N3();
            if (h1VarN3 != null) {
                map4.put((String) entry.getKey(), h1VarN3);
            }
        }
        this.f10738f = true;
        if (map.isEmpty() && map4.isEmpty() && map3.isEmpty()) {
            return null;
        }
        return new h1(new ArrayList(map.values()), map4, new HashMap(map3));
    }

    public final void O3(Fragment fragment) {
        if (this.f10739g) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f10734a.remove(fragment.mWho) == null || !FragmentManager.isLoggingEnabled(2)) {
                return;
            }
            Log.v(FragmentManager.TAG, "Updating retained Fragments: Removed " + fragment);
        }
    }

    public final void P3(h1 h1Var) {
        HashMap map = this.f10734a;
        map.clear();
        HashMap map2 = this.b;
        map2.clear();
        HashMap map3 = this.f10735c;
        map3.clear();
        if (h1Var != null) {
            for (Fragment fragment : (ArrayList) h1Var.b()) {
                if (fragment != null) {
                    map.put(fragment.mWho, fragment);
                }
            }
            for (Map.Entry entry : ((HashMap) h1Var.a()).entrySet()) {
                j1 j1Var = new j1(this.f10736d);
                j1Var.P3((h1) entry.getValue());
                map2.put((String) entry.getKey(), j1Var);
            }
            map3.putAll(h1Var.c());
        }
        this.f10738f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j1.class == obj.getClass()) {
            j1 j1Var = (j1) obj;
            if (this.f10734a.equals(j1Var.f10734a) && this.b.equals(j1Var.b) && this.f10735c.equals(j1Var.f10735c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10735c.hashCode() + ((this.b.hashCode() + (this.f10734a.hashCode() * 31)) * 31);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        if (FragmentManager.isLoggingEnabled(3)) {
            Log.d(FragmentManager.TAG, "onCleared called for " + this);
        }
        this.f10737e = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f10734a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f10735c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
