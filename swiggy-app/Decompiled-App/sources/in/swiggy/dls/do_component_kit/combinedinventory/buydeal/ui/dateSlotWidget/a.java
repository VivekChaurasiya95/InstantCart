package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82615a;
    public final /* synthetic */ BuyDealSlotTabLayoutView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f82616c;

    public /* synthetic */ a(BuyDealSlotTabLayoutView buyDealSlotTabLayoutView, int i2, int i3) {
        this.f82615a = i3;
        this.b = buyDealSlotTabLayoutView;
        this.f82616c = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f82615a;
        int i3 = this.f82616c;
        BuyDealSlotTabLayoutView buyDealSlotTabLayoutView = this.b;
        switch (i2) {
            case 0:
                int i4 = BuyDealSlotTabLayoutView.f82609g;
                buyDealSlotTabLayoutView.m(i3);
                break;
            default:
                int i5 = BuyDealSlotTabLayoutView.f82609g;
                buyDealSlotTabLayoutView.m(i3);
                break;
        }
    }
}
