package in.swiggy.android.food.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.pmm.AiSearchPmmNeonBorderView;
import in.swiggy.android.food.pmm.AiSearchPmmSearchBarGlowView;
import in.swiggy.android.food.pmm.AiSearchPmmSearchBarView;
import in.swiggy.dls.do_component_kit.dineout.edp.ui.TicketPurchaseTncWidget;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50785a = 0;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f50786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f50787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f50788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f50789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f50790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f50791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f50792i;

    public t(ConstraintLayout constraintLayout, AddItemButtonV2 addItemButtonV2, DlsTextView dlsTextView, View view, DlsTextView dlsTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, DlsTextView dlsTextView3, TicketPurchaseTncWidget ticketPurchaseTncWidget) {
        this.f50787d = constraintLayout;
        this.f50788e = addItemButtonV2;
        this.b = dlsTextView;
        this.f50789f = view;
        this.f50786c = dlsTextView2;
        this.f50790g = dlsStrikethroughTextView;
        this.f50791h = dlsTextView3;
        this.f50792i = ticketPurchaseTncWidget;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        switch (this.f50785a) {
            case 0:
                return (FrameLayout) this.f50787d;
            case 1:
                return (LinearLayout) this.f50787d;
            default:
                return (ConstraintLayout) this.f50787d;
        }
    }

    public t(LinearLayout linearLayout, in.swiggy.android.dls.databinding.h hVar, in.swiggy.android.dls.databinding.h hVar2, in.swiggy.android.dls.databinding.h hVar3, in.swiggy.android.dls.databinding.h hVar4, DlsTextView dlsTextView, LinearLayout linearLayout2, DlsTextView dlsTextView2) {
        this.f50787d = linearLayout;
        this.f50788e = hVar;
        this.f50789f = hVar2;
        this.f50790g = hVar3;
        this.f50791h = hVar4;
        this.b = dlsTextView;
        this.f50792i = linearLayout2;
        this.f50786c = dlsTextView2;
    }

    public t(FrameLayout frameLayout, AppCompatImageButton appCompatImageButton, FrameLayout frameLayout2, DLSLottieAnimationView dLSLottieAnimationView, AiSearchPmmSearchBarView aiSearchPmmSearchBarView, AiSearchPmmSearchBarGlowView aiSearchPmmSearchBarGlowView, AiSearchPmmNeonBorderView aiSearchPmmNeonBorderView, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        this.f50787d = frameLayout;
        this.f50788e = frameLayout2;
        this.f50789f = dLSLottieAnimationView;
        this.f50790g = aiSearchPmmSearchBarView;
        this.f50791h = aiSearchPmmSearchBarGlowView;
        this.f50792i = aiSearchPmmNeonBorderView;
        this.b = dlsTextView;
        this.f50786c = dlsTextView2;
    }
}
