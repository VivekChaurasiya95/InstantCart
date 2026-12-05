package in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui;

import android.view.View;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79330a;
    public final /* synthetic */ CTA b;

    public /* synthetic */ a(CTA cta, int i2) {
        this.f79330a = i2;
        this.b = cta;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function0<Unit> onClick;
        int i2 = this.f79330a;
        CTA cta = this.b;
        switch (i2) {
            case 0:
                int i3 = NearbyRxCardParentItem.b;
                if (cta != null && (onClick = cta.getOnClick()) != null) {
                    break;
                }
                break;
            case 1:
                int i4 = NearbyRxCardSingleItem.f79326d;
                Function0<Unit> onClick2 = cta.getOnClick();
                if (onClick2 != null) {
                }
                break;
            default:
                int i5 = NearbyRxCardViewAllItem.f79328c;
                Function0<Unit> onClick3 = cta.getOnClick();
                if (onClick3 != null) {
                }
                break;
        }
    }
}
