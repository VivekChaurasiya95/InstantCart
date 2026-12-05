package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget;

import android.animation.Animator;
import in.swiggy.dls.do_component_kit.databinding.g;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BuyDealSlotsWidget f82618a;
    public final /* synthetic */ BuyDealSlotTabLayoutView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f82619c;

    public c(BuyDealSlotsWidget buyDealSlotsWidget, BuyDealSlotTabLayoutView buyDealSlotTabLayoutView, int i2) {
        this.f82618a = buyDealSlotsWidget;
        this.b = buyDealSlotTabLayoutView;
        this.f82619c = i2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        this.f82618a.getLayoutParams().height = -2;
        int i2 = BuyDealSlotTabLayoutView.f82609g;
        BuyDealSlotTabLayoutView buyDealSlotTabLayoutView = this.b;
        buyDealSlotTabLayoutView.getClass();
        a aVar = new a(buyDealSlotTabLayoutView, this.f82619c, 1);
        g gVar = buyDealSlotTabLayoutView.f82614f;
        gVar.y.setOnClickListener(aVar);
        gVar.w.setOnClickListener(aVar);
        gVar.x.setOnClickListener(aVar);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        this.f82618a.getLayoutParams().height = -2;
        int i2 = BuyDealSlotTabLayoutView.f82609g;
        BuyDealSlotTabLayoutView buyDealSlotTabLayoutView = this.b;
        buyDealSlotTabLayoutView.getClass();
        a aVar = new a(buyDealSlotTabLayoutView, this.f82619c, 1);
        g gVar = buyDealSlotTabLayoutView.f82614f;
        gVar.y.setOnClickListener(aVar);
        gVar.w.setOnClickListener(aVar);
        gVar.x.setOnClickListener(aVar);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
    }
}
