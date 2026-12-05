package in.swiggy.android.commonapp_kit.bindingAdapters;

import android.animation.Animator;
import android.view.View;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonapp.h;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.i;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31829a;
    public final /* synthetic */ View b;

    public /* synthetic */ a(View view, int i2) {
        this.f31829a = i2;
        this.b = view;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.f31829a;
        View view = this.b;
        switch (i2) {
            case 0:
                animator.removeAllListeners();
                break;
            case 1:
                animator.removeAllListeners();
                break;
            case 5:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 6:
                animator.getClass();
                view.setVisibility(8);
                animator.removeAllListeners();
                break;
            case 7:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 8:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 9:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 11:
                animator.getClass();
                view.setVisibility(8);
                animator.removeAllListeners();
                break;
            case 13:
                animator.removeAllListeners();
                break;
            case 17:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 21:
                animator.getClass();
                view.setVisibility(8);
                animator.removeAllListeners();
                break;
            case 26:
                view.setVisibility(0);
                animator.removeAllListeners();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                view.setVisibility(8);
                animator.removeAllListeners();
                break;
            case 28:
                animator.removeAllListeners();
                break;
            case 29:
                animator.removeAllListeners();
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i2 = this.f31829a;
        View view = this.b;
        switch (i2) {
            case 0:
                view.setAlpha(1.0f);
                break;
            case 1:
                view.setVisibility(8);
                break;
            case 3:
                animator.getClass();
                view.setVisibility(4);
                view.setTranslationX(view.getWidth() * (-1));
                break;
            case 5:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 6:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 7:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 8:
                animator.getClass();
                view.setAlpha(1.0f);
                break;
            case 9:
                animator.getClass();
                view.setVisibility(8);
                view.setTranslationY(view.getContext().getResources().getDimensionPixelSize(g.dimen_0dp));
                break;
            case 11:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 13:
                view.setVisibility(8);
                break;
            case 14:
                animator.getClass();
                view.setVisibility(4);
                break;
            case 15:
                animator.getClass();
                view.setVisibility(4);
                break;
            case 17:
                animator.getClass();
                view.setVisibility(4);
                break;
            case 20:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 21:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 23:
                view.setVisibility(8);
                break;
            case 25:
                animator.getClass();
                view.setTranslationX(-view.getWidth());
                view.setTag(h.filters_progress_bar_animator_tag, null);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                view.setVisibility(8);
                break;
            case 28:
                view.setAlpha(1.0f);
                break;
            case 29:
                view.setVisibility(8);
                view.setTranslationY(view.getContext().getResources().getDimensionPixelSize(g.dimen_0dp));
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.f31829a;
        View view = this.b;
        switch (i2) {
            case 0:
                view.setVisibility(0);
                break;
            case 2:
                animator.getClass();
                view.setVisibility(0);
                view.setTranslationX(b.DEFAULT_ASPECT_RATIO);
                break;
            case 4:
                animator.getClass();
                view.setVisibility(0);
                view.setTranslationX(b.DEFAULT_ASPECT_RATIO);
                break;
            case 8:
                animator.getClass();
                view.setVisibility(0);
                break;
            case 10:
                animator.getClass();
                view.setVisibility(0);
                break;
            case 12:
                view.setVisibility(0);
                break;
            case 16:
                animator.getClass();
                view.setVisibility(0);
                break;
            case 18:
                animator.getClass();
                view.setVisibility(0);
                view.performHapticFeedback(1);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 22:
                view.setVisibility(0);
                break;
            case 24:
                animator.getClass();
                view.setVisibility(0);
                view.setTranslationX(b.DEFAULT_ASPECT_RATIO);
                break;
            case 26:
                view.setVisibility(0);
                break;
            case 28:
                view.setVisibility(0);
                break;
        }
    }
}
