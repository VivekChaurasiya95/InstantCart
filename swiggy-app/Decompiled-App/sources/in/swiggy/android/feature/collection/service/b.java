package in.swiggy.android.feature.collection.service;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.feature.collection.v;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import in.swiggy.android.track.v4.service.l;
import in.swiggy.android.track.v4.viewmodels.immersiveads.h;
import in.swiggy.android.track.v4.viewmodels.p;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48164a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f48167e;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f48164a = i2;
        this.f48167e = obj;
        this.b = obj2;
        this.f48165c = obj3;
        this.f48166d = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String context;
        int i2 = this.f48164a;
        Object obj = this.f48166d;
        Object obj2 = this.f48165c;
        Object obj3 = this.b;
        Object obj4 = this.f48167e;
        switch (i2) {
            case 0:
                ((v) obj4).invoke();
                ((Function0) obj3).invoke();
                ((ViewGroup) obj2).removeView((FrameLayout) obj);
                break;
            case 1:
                ((v) obj4).invoke();
                ((Function0) obj3).invoke();
                ((ViewGroup) obj2).removeView((FrameLayout) obj);
                break;
            default:
                p pVar = (p) obj3;
                h hVar = (h) obj2;
                l lVar = (l) obj;
                if (((in.swiggy.android.track.databinding.h) obj4).B.f10142e.isEnabled()) {
                    u1 u1Var = pVar.C2;
                    if (u1Var != null) {
                        in.swiggy.android.commons.utils.p.c(u1Var);
                    }
                    if (hVar != null) {
                        n nVar = hVar.S;
                        ObservableArrayList observableArrayList = hVar.z;
                        ObservableField observableField = hVar.H;
                        Integer num = (Integer) observableField.b;
                        in.swiggy.android.track.v4.viewmodels.immersiveads.e eVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.e) CollectionsKt.W(num != null ? num.intValue() : -1, observableArrayList);
                        Integer num2 = (Integer) observableField.b;
                        int iIntValue = num2 != null ? num2.intValue() : -1;
                        int i3 = hVar.f67553f;
                        String str = hVar.f67554g;
                        MutableLiveData mutableLiveData = hVar.N;
                        nVar.getClass();
                        AnalyticsData analyticsDataI = n.i(eVar);
                        String strN = (analyticsDataI == null || (context = analyticsDataI.getContext()) == null) ? null : n.n(context, Intrinsics.e(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null, Boolean.TRUE));
                        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) nVar.b;
                        aVar.d(aVar.s(analyticsDataI != null ? analyticsDataI.getScreenName() : null, "click-explore-button", analyticsDataI != null ? analyticsDataI.getValue() : null, iIntValue, strN, nVar.q(str, i3, n.h(eVar), analyticsDataI != null ? analyticsDataI.getExtraData() : null)));
                    }
                    TrackDisplayState trackDisplayState = pVar.D4() ? TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS : TrackDisplayState.TRACK_DISPLAY_STATE_MAPS;
                    trackDisplayState.getClass();
                    lVar.v(trackDisplayState, true, true);
                }
                break;
        }
    }
}
