package in.swiggy.android.dash.alternativeselection;

import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.dash.g;
import in.swiggy.android.dash.i;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40738a;
    public final /* synthetic */ f b;

    public /* synthetic */ c(f fVar, int i2) {
        this.f40738a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List alternatives;
        int i2 = this.f40738a;
        DashItem dashItem = null;
        int i3 = 0;
        f fVar = this.b;
        switch (i2) {
            case 0:
                Integer statusCode = ((in.swiggy.android.tejas.commons.api.models.a) obj).getStatusCode();
                if (statusCode != null && statusCode.intValue() == 0) {
                    fVar.f40748g.m();
                } else {
                    fVar.c(new a(fVar, 4));
                }
                break;
            case 1:
                fVar.c(new a(fVar, 5));
                break;
            case 2:
                com.google.android.exoplayer2.text.pgs.c cVar = fVar.f40748g;
                cVar.u(i.fragment_alternative_selection_positive);
                AlternativeSelectionFragment alternativeSelectionFragment = (AlternativeSelectionFragment) cVar.b;
                ((in.swiggy.android.dash.databinding.f) alternativeSelectionFragment.t1()).J.setBackground(alternativeSelectionFragment.getResources().getDrawable(g.green_gradient, null));
                com.bumptech.glide.f.n(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, new b(fVar, (DashItem) obj, i3));
                in.swiggy.android.analytics.interfaces.a aVar = fVar.f40750i;
                aVar.d(aVar.t("store-item-confirmation", "confirm-item", "-", 9999));
                break;
            default:
                ((in.swiggy.android.dash.alternativeselection.list.a) obj).getClass();
                c cVar2 = fVar.I;
                DashItem dashItem2 = fVar.b;
                if (dashItem2 != null && (alternatives = dashItem2.getAlternatives()) != null) {
                    dashItem = (DashItem) alternatives.get(0);
                }
                cVar2.invoke(dashItem);
                break;
        }
        return Unit.f87273a;
    }
}
