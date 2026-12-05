package in.swiggy.android.overlays.databinding;

import androidx.lifecycle.MutableLiveData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61347a;
    public in.swiggy.android.overlays.imRatingCrouton.ui.a b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f61347a) {
            case 0:
                in.swiggy.android.overlays.imRatingCrouton.ui.a aVar = this.b;
                MutableLiveData mutableLiveData = aVar.f61386d;
                List list = (List) (mutableLiveData != null ? mutableLiveData.getValue() : null);
                boolean z = false;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((in.swiggy.android.overlays.imRatingCrouton.ui.b) it.next()).f61398d.b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            z = true;
                        }
                    }
                }
                aVar.f61384a.invoke(aVar.f61389g, Boolean.valueOf(z));
                break;
            default:
                Function0 function0 = this.b.n;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
        return null;
    }
}
