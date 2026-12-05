package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.RatingHalfCardInfo;
import in.swiggy.android.track.v4.fragment.RatingHalfCardFragment;
import in.swiggy.android.widget.clustercard.itemwidget.ItemPassClusterCardComponent;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55096a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55097c;

    public /* synthetic */ c(Object obj, float f2, int i2) {
        this.f55096a = i2;
        this.f55097c = obj;
        this.b = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Analytics analytics;
        String context;
        int i2 = this.f55096a;
        float f2 = this.b;
        Object obj = this.f55097c;
        switch (i2) {
            case 0:
                in.swiggy.android.commonapp.navigator.e eVar = SplitPageOverlayFragment.W1;
                ((RecyclerView) obj).N(0, (int) f2);
                return;
            case 1:
                int i3 = RatingHalfCardFragment.c2;
                in.swiggy.android.track.v4.viewmodels.b bVar = (in.swiggy.android.track.v4.viewmodels.b) ((RatingHalfCardFragment) obj).E1();
                int i4 = (int) f2;
                MutableLiveData mutableLiveData = bVar.f67467m;
                T value = mutableLiveData.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(value, bool)) {
                    return;
                }
                mutableLiveData.setValue(bool);
                in.swiggy.android.analytics.interfaces.a aVar = bVar.f67459e;
                if (aVar == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                String str = bVar.f67460f;
                if (str == null) {
                    Intrinsics.l("screenName");
                    throw null;
                }
                String str2 = bVar.f67458d.f66964a;
                in.swiggy.android.commonapp.navigator.e eVar2 = bVar.f67461g;
                k[] kVarArr = in.swiggy.android.track.v4.viewmodels.b.o;
                RatingHalfCardInfo ratingHalfCardInfo = (RatingHalfCardInfo) eVar2.getValue(bVar, kVarArr[0]);
                String str3 = (ratingHalfCardInfo == null || (analytics = ratingHalfCardInfo.getAnalytics()) == null || (context = analytics.getContext()) == null) ? "-" : context;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str4 = (String) bVar.f67462h.getValue(bVar, kVarArr[1]);
                aVar.d(aVar.s(str, "click-rating-halfcard", str2, 9999, str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.h(aVar2, str4 != null ? str4 : "-", o0.b(new Pair("Rating", String.valueOf(i4))))));
                bVar.n.setValue(Integer.valueOf(i4));
                return;
            default:
                ItemPassClusterCardComponent itemPassClusterCardComponent = (ItemPassClusterCardComponent) obj;
                itemPassClusterCardComponent.l(f2, ((ConstraintLayout) itemPassClusterCardComponent.f69317a.f69293k).getWidth());
                return;
        }
    }
}
