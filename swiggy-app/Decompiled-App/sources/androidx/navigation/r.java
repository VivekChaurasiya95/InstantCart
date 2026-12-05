package androidx.navigation;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f11087a = new LinkedHashMap();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        LinkedHashMap linkedHashMap = this.f11087a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((ViewModelStore) it.next()).clear();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        int iX = in.swiggy.android.widget.rxcards.viewmodels.rig.h.x(this);
        kotlin.r rVar = kotlin.s.b;
        sb.append(kotlin.text.c0.a(iX));
        sb.append("} ViewModelStores (");
        Iterator it = this.f11087a.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
