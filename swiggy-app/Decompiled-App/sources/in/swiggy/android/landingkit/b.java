package in.swiggy.android.landingkit;

import androidx.compose.animation.core.v1;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends v1 {
    public b() {
        super(6);
    }

    public final void w() {
        HashSet hashSet = (HashSet) this.b;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((b) it.next()).w();
        }
        hashSet.clear();
    }
}
