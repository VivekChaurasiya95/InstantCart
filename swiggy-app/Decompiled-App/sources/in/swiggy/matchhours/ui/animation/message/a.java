package in.swiggy.matchhours.ui.animation.message;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.TextView;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.dls.componentkit.searchbar.hint.c;
import java.util.Arrays;
import kotlin.Result;
import kotlin.k;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.matchhours.ui.animation.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f85213a;
    public u1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AnimatorSet f85214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AnimatorSet f85215d;

    public a(b bVar) {
        bVar.getClass();
        this.f85213a = bVar;
    }

    @Override // in.swiggy.matchhours.ui.animation.a
    public final void a() {
        try {
            k kVar = Result.b;
            AnimatorSet animatorSet = this.f85214c;
            if (animatorSet != null) {
                b0.v(animatorSet);
            }
            this.f85214c = null;
            u1 u1Var = this.b;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.b = null;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    @Override // in.swiggy.matchhours.ui.animation.a
    public final void b() {
        b bVar = this.f85213a;
        float width = bVar.f85216a.getWidth() * 0.1f;
        TextView textView = bVar.b;
        textView.setText("");
        textView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        textView.setTranslationX(width);
        TextView textView2 = bVar.f85216a;
        textView2.setTranslationX(width);
        textView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        in.swiggy.matchhours.ui.animation.b.f85178a.remove(this);
    }

    public final void c(String str) {
        str.getClass();
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.e(null);
        }
        b bVar = this.f85213a;
        TextView textView = bVar.f85216a;
        TextView textView2 = bVar.f85216a;
        float width = textView.getWidth() * 0.1f;
        TextView textView3 = bVar.b;
        textView3.setText(str);
        textView3.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        textView3.setTranslationX(width);
        float width2 = textView2.getWidth() * 0.1f;
        c cVar = new c(14, this, str);
        AnimatorSet animatorSet = this.f85214c;
        if (animatorSet != null) {
            animatorSet.end();
        }
        TextView textView4 = bVar.b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView2, "translationX", Arrays.copyOf(new float[]{-width2}, 1));
        objectAnimatorOfFloat.getClass();
        objectAnimatorOfFloat.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, "alpha", Arrays.copyOf(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, 1));
        objectAnimatorOfFloat2.getClass();
        objectAnimatorOfFloat2.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView4, "translationX", Arrays.copyOf(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, 1));
        objectAnimatorOfFloat3.getClass();
        objectAnimatorOfFloat3.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView4, "alpha", Arrays.copyOf(new float[]{1.0f}, 1));
        objectAnimatorOfFloat4.getClass();
        objectAnimatorOfFloat4.setDuration(300L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        this.f85214c = animatorSet2;
        animatorSet2.start();
        this.b = n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(textView2), null, null, new OfferMessageAnimation$animateTextSwitch$2(cVar, null), 3);
    }
}
