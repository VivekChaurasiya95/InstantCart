package in.swiggy.android.dls.addbutton;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import androidx.compose.runtime.h1;
import androidx.compose.ui.graphics.m0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.z;
import in.swiggy.android.compose.screen.host.l8;
import in.swiggy.android.dls.DLSLottieAnimationView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43966a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43967c;

    public /* synthetic */ i(int i2, h1 h1Var) {
        this.f43966a = 2;
        this.f43967c = i2;
        this.b = h1Var;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        a aVar;
        Integer num;
        int i2 = this.f43966a;
        int i3 = this.f43967c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) obj2;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                int i4 = AddItemButtonV2.G;
                jVar.getClass();
                in.swiggy.android.clusterwidget.databinding.g gVar = addItemButtonV2.f43919h;
                if (gVar != null) {
                    ((DLSLottieAnimationView) gVar.f31142d).setComposition(jVar);
                    g gVar2 = addItemButtonV2.f43915d;
                    if ((gVar2 != null ? gVar2.f43959h : null) == ItemEmphasis.LOW) {
                        addItemButtonV2.getButtonContainer$lib_release().setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(1, addItemButtonV2.getResources().getDimension(in.swiggy.android.dls.h.spacing_x_small), false));
                    }
                    addItemButtonV2.getButtonContainer$lib_release().setClipToOutline(true);
                    g gVar3 = addItemButtonV2.f43915d;
                    if (gVar3 != null && (aVar = gVar3.f43960i) != null && (num = aVar.b) != null) {
                        gVar.f31141c.setBackgroundColor(num.intValue());
                    }
                    in.swiggy.android.clusterwidget.databinding.g gVar4 = addItemButtonV2.f43919h;
                    if (gVar4 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) gVar4.b;
                        constraintLayout.getClass();
                        long integer = addItemButtonV2.getResources().getInteger(in.swiggy.android.dls.l.add_button_lottie_animation_duration);
                        float height = addItemButtonV2.getButtonContainer$lib_release().getHeight();
                        AnimatorSet animatorSet = new AnimatorSet();
                        addItemButtonV2.f43923l = false;
                        int i5 = this.f43967c;
                        animatorSet.addListener(new m(addItemButtonV2, i5, gVar4, constraintLayout, height));
                        Property property = View.TRANSLATION_Y;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) property, height, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        objectAnimatorOfFloat.setDuration(integer);
                        objectAnimatorOfFloat.addListener(new in.swiggy.android.clusterwidget.b(3, addItemButtonV2, gVar4));
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -height);
                        objectAnimatorOfFloat2.setStartDelay(((DLSLottieAnimationView) gVar4.f31142d).getDuration());
                        objectAnimatorOfFloat2.setDuration(integer);
                        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.addListener(new l(addItemButtonV2, constraintLayout, gVar4, i5));
                        animatorSet.start();
                        addItemButtonV2.f43922k = animatorSet;
                    }
                }
                break;
            case 1:
                Throwable th = (Throwable) obj;
                int i6 = AddItemButtonV2.G;
                th.getClass();
                ((AddItemButtonV2) obj2).B(i3);
                th.printStackTrace();
                break;
            default:
                m0 m0Var = l8.f35205a;
                ((Function2) ((h1) obj2).getValue()).invoke(Integer.valueOf(i3), Long.valueOf((long) ((com.airbnb.lottie.j) obj).b()));
                break;
        }
    }

    public /* synthetic */ i(AddItemButtonV2 addItemButtonV2, int i2, int i3) {
        this.f43966a = i3;
        this.b = addItemButtonV2;
        this.f43967c = i2;
    }
}
