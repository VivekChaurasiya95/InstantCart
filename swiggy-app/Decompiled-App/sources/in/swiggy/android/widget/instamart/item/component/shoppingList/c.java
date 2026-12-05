package in.swiggy.android.widget.instamart.item.component.shoppingList;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.res.ColorStateList;
import android.graphics.Color;
import androidx.camera.camera2.internal.f2;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.instamart.item.component.s0;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74069a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f74070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f74071d;

    public /* synthetic */ c(int i2, Object obj, Object obj2, Object obj3) {
        this.f74069a = i2;
        this.b = obj;
        this.f74070c = obj2;
        this.f74071d = obj3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        String str;
        int i2 = this.f74069a;
        Object obj = this.f74071d;
        Object obj2 = this.f74070c;
        Object obj3 = this.b;
        animator.getClass();
        switch (i2) {
            case 0:
                f2 f2Var = (f2) obj3;
                String str2 = (String) f2Var.f1069d;
                if (str2 != null && (str = (String) f2Var.f1070e) != null) {
                    s0.o((DlsTextView) f2Var.f1067a, str2, str);
                    ((DlsIcon) f2Var.b).setImageTintList(ColorStateList.valueOf(Color.parseColor(str)));
                    break;
                }
                break;
            case 1:
                ((r1) obj3).invoke();
                ((InstamartCartCroutonV2) obj2).p.remove((AnimatorSet) obj);
                break;
            default:
                ((in.swiggy.android.widget_item_textbanner.c) obj3).invoke();
                ((InstamartCartCroutonV2) obj2).q.remove((AnimatorSet) obj);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f74069a) {
            case 0:
                animator.getClass();
                f2.h0((f2) this.b, (String) this.f74070c, (String) this.f74071d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
