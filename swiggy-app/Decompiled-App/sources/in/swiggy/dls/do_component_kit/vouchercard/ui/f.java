package in.swiggy.dls.do_component_kit.vouchercard.ui;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.m;
import androidx.databinding.n;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.do_component_kit.databinding.q1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83353a;
    public final /* synthetic */ VoucherCardView b;

    public /* synthetic */ f(VoucherCardView voucherCardView, int i2) {
        this.f83353a = i2;
        this.b = voucherCardView;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        ObservableInt observableInt;
        ObservableInt observableInt2;
        int i3 = this.f83353a;
        VoucherCardView voucherCardView = this.b;
        switch (i3) {
            case 0:
                ObservableField observableField = voucherCardView.f83340c;
                String str = observableField != null ? (String) observableField.e() : null;
                if (str != null && !StringsKt.T(str) && voucherCardView.isAttachedToWindow()) {
                    new j(voucherCardView, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str);
                    ObservableField observableField2 = voucherCardView.f83340c;
                    if (observableField2 != null) {
                        observableField2.f(null);
                    }
                    break;
                }
                break;
            case 1:
                ObservableField observableField3 = voucherCardView.f83342e;
                String str2 = observableField3 != null ? (String) observableField3.e() : null;
                if (str2 != null && !StringsKt.T(str2) && voucherCardView.isAttachedToWindow()) {
                    new j(voucherCardView, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str2);
                    ObservableField observableField4 = voucherCardView.f83342e;
                    if (observableField4 != null) {
                        observableField4.f(null);
                    }
                    break;
                }
                break;
            case 2:
                q1 q1Var = voucherCardView.f83339a;
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar = voucherCardView.b;
                if (dVar == null || (observableInt2 = dVar.p) == null || q1Var.x.getQuantity() != observableInt2.b) {
                    AddItemButtonV2 addItemButtonV2 = q1Var.x;
                    in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar2 = voucherCardView.b;
                    addItemButtonV2.B((dVar2 == null || (observableInt = dVar2.p) == null) ? 0 : observableInt.b);
                }
                break;
            default:
                ObservableField observableField5 = voucherCardView.f83343f;
                String str3 = observableField5 != null ? (String) observableField5.e() : null;
                if (str3 != null && !StringsKt.T(str3) && voucherCardView.isAttachedToWindow()) {
                    new j(voucherCardView, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str3);
                    ObservableField observableField6 = voucherCardView.f83343f;
                    if (observableField6 != null) {
                        observableField6.f(null);
                    }
                    break;
                }
                break;
        }
    }
}
