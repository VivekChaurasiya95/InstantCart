package in.swiggy.android.widget.clustercard;

import android.animation.ArgbEvaluator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArgbEvaluator f69270a = new ArgbEvaluator();

    public static void a(RecyclerView recyclerView) {
        recyclerView.setOnFlingListener(null);
        Object tag = recyclerView.getTag(x.cluster_card_snap_helper_tag);
        s sVar = tag instanceof s ? (s) tag : null;
        if (sVar != null) {
            sVar.b(null);
            sVar.b(recyclerView);
        } else {
            s sVar2 = new s();
            sVar2.b(recyclerView);
            recyclerView.setTag(x.cluster_card_snap_helper_tag, sVar2);
        }
    }
}
