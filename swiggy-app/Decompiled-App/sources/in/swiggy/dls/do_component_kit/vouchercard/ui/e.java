package in.swiggy.dls.do_component_kit.vouchercard.ui;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.m;
import androidx.databinding.n;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.do_component_kit.databinding.o;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83352a;
    public final /* synthetic */ DetailHalfCardView b;

    public /* synthetic */ e(DetailHalfCardView detailHalfCardView, int i2) {
        this.f83352a = i2;
        this.b = detailHalfCardView;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f83352a;
        DetailHalfCardView detailHalfCardView = this.b;
        switch (i3) {
            case 0:
                o oVar = detailHalfCardView.f83324a;
                ObservableInt observableInt = detailHalfCardView.f83334l;
                if (observableInt != null) {
                    int i4 = observableInt.b;
                    if (oVar.w.getQuantity() != i4) {
                        oVar.w.B(i4);
                    }
                    detailHalfCardView.u(i4);
                }
                break;
            case 1:
                if (detailHalfCardView.isAttachedToWindow()) {
                    SwipeSliderView swipeSliderView = detailHalfCardView.f83324a.R;
                    ObservableBoolean observableBoolean = detailHalfCardView.q;
                    boolean z = false;
                    if (observableBoolean != null && observableBoolean.b) {
                        z = true;
                    }
                    swipeSliderView.setLoading(z);
                    break;
                }
                break;
            case 2:
                ObservableField observableField = detailHalfCardView.f83335m;
                String str = observableField != null ? (String) observableField.e() : null;
                if (str != null && !StringsKt.T(str) && detailHalfCardView.isAttachedToWindow()) {
                    new j(detailHalfCardView, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str);
                    ObservableField observableField2 = detailHalfCardView.f83335m;
                    if (observableField2 != null) {
                        observableField2.f(null);
                    }
                    break;
                }
                break;
            case 3:
                ObservableField observableField3 = detailHalfCardView.n;
                String str2 = observableField3 != null ? (String) observableField3.e() : null;
                if (str2 != null && !StringsKt.T(str2) && detailHalfCardView.isAttachedToWindow()) {
                    new j(detailHalfCardView, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str2);
                    ObservableField observableField4 = detailHalfCardView.n;
                    if (observableField4 != null) {
                        observableField4.f(null);
                    }
                    break;
                }
                break;
            case 4:
                ObservableField observableField5 = detailHalfCardView.o;
                String str3 = observableField5 != null ? (String) observableField5.e() : null;
                if (str3 != null && !StringsKt.T(str3) && detailHalfCardView.isAttachedToWindow()) {
                    new j(detailHalfCardView, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str3);
                    ObservableField observableField6 = detailHalfCardView.o;
                    if (observableField6 != null) {
                        observableField6.f(null);
                    }
                    break;
                }
                break;
            default:
                ObservableField observableField7 = detailHalfCardView.p;
                String str4 = observableField7 != null ? (String) observableField7.e() : null;
                if (str4 != null && !StringsKt.T(str4) && detailHalfCardView.isAttachedToWindow()) {
                    float f2 = detailHalfCardView.getResources().getDisplayMetrics().density;
                    int height = detailHalfCardView.f83324a.Q.getHeight();
                    Integer numValueOf = Integer.valueOf(height);
                    if (height <= 0) {
                        numValueOf = null;
                    }
                    new j(detailHalfCardView, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, (8.0f * f2) + (numValueOf != null ? numValueOf.intValue() : (int) (120.0f * f2))), 4000).P(str4);
                    ObservableField observableField8 = detailHalfCardView.p;
                    if (observableField8 != null) {
                        observableField8.f(null);
                    }
                    break;
                }
                break;
        }
    }
}
