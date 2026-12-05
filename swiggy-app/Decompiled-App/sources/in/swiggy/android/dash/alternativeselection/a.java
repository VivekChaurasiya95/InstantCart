package in.swiggy.android.dash.alternativeselection;

import android.content.Intent;
import android.net.Uri;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.dash.g;
import in.swiggy.android.dash.i;
import in.swiggy.android.dash.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40735a;
    public final /* synthetic */ f b;

    public /* synthetic */ a(f fVar, int i2) {
        this.f40735a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FragmentManager supportFragmentManager;
        int i2 = this.f40735a;
        int i3 = 2;
        int i4 = 1;
        f fVar = this.b;
        switch (i2) {
            case 0:
                a aVar = new a(fVar, 3);
                fVar.u.f(true);
                fVar.f40751j = true;
                fVar.f40752k = new d(fVar, aVar, 0);
                fVar.v.f(true);
                return Unit.f87273a;
            case 1:
                fVar.t.f(false);
                return Unit.f87273a;
            case 2:
                fVar.f40752k.invoke();
                return Unit.f87273a;
            case 3:
                fVar.u.f(false);
                com.google.android.exoplayer2.text.pgs.c cVar = fVar.f40748g;
                AlternativeSelectionFragment alternativeSelectionFragment = (AlternativeSelectionFragment) cVar.b;
                Transition transitionInflateTransition = TransitionInflater.from(alternativeSelectionFragment.getF30397e()).inflateTransition(n.delayed_fade_out);
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.setOrdering(0);
                transitionSet.addTransition(new ChangeBounds()).addTransition(new Fade(1)).addTransition(new Fade(2)).addTransition(transitionInflateTransition);
                transitionSet.setDuration(300L);
                q qVar = new q();
                qVar.f(alternativeSelectionFragment.getF30397e(), i.fragment_alternative_selection);
                in.swiggy.android.dash.databinding.f fVar2 = (in.swiggy.android.dash.databinding.f) alternativeSelectionFragment.t1();
                ConstraintLayout constraintLayout = fVar2.J;
                TransitionManager.beginDelayedTransition(constraintLayout, transitionSet);
                qVar.b(constraintLayout);
                ImageView imageView = fVar2.B;
                imageView.getLayoutParams().height = cVar.r();
                imageView.getLayoutParams().width = cVar.s();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.getClass();
                ((androidx.constraintlayout.widget.e) layoutParams).setMarginStart(cVar.t());
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                layoutParams2.getClass();
                ((androidx.constraintlayout.widget.e) layoutParams2).setMarginEnd(cVar.t());
                ((in.swiggy.android.dash.databinding.f) alternativeSelectionFragment.t1()).J.setBackground(alternativeSelectionFragment.getResources().getDrawable(g.brown_gradient, null));
                return Unit.f87273a;
            case 4:
                fVar.a();
                return Unit.f87273a;
            case 5:
                fVar.a();
                return Unit.f87273a;
            case 6:
                AlternativeSelectionFragment alternativeSelectionFragment2 = (AlternativeSelectionFragment) fVar.f40748g.b;
                Fragment targetFragment = alternativeSelectionFragment2.getTargetFragment();
                if (targetFragment != null) {
                    targetFragment.onActivityResult(alternativeSelectionFragment2.getTargetRequestCode(), 0, new Intent());
                }
                FragmentActivity activity = alternativeSelectionFragment2.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                    supportFragmentManager.popBackStack();
                }
                return Unit.f87273a;
            case 7:
                a aVar2 = new a(fVar, i4);
                fVar.t.f(true);
                fVar.f40751j = true;
                fVar.f40752k = new d(fVar, aVar2, 0);
                fVar.v.f(true);
                fVar.F.f(new a(fVar, i3));
                in.swiggy.android.analytics.interfaces.a aVar3 = fVar.f40750i;
                aVar3.d(aVar3.t("store-item-confirmation", "dislike-item", "-", 9999));
                return Unit.f87273a;
            case 8:
                String str = fVar.f40745d;
                if (str == null) {
                    return null;
                }
                ((AlternativeSelectionFragment) fVar.f40748g.b).startActivity(new Intent("android.intent.action.DIAL", Uri.fromParts("tel", str, null)));
                return Unit.f87273a;
            case 9:
                fVar.f40752k.invoke();
                return Unit.f87273a;
            default:
                fVar.a();
                return Unit.f87273a;
        }
    }
}
