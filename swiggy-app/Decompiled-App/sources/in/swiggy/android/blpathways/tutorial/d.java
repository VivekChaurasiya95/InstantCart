package in.swiggy.android.blpathways.tutorial;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.componentkit.tabs.TabsComponentV2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30622a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30624d;

    public d(g gVar, int i2, in.swiggy.android.accounts.components.ui.header.c cVar) {
        this.f30622a = 0;
        this.f30623c = gVar;
        this.b = i2;
        this.f30624d = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.f30622a;
        int i3 = this.b;
        Object obj = this.f30624d;
        Object obj2 = this.f30623c;
        switch (i2) {
            case 1:
                animator.getClass();
                ((androidx.browser.customtabs.d) obj2).b = false;
                break;
            case 2:
                animator.getClass();
                super.onAnimationCancel(animator);
                TabsComponent.l((TabsComponent) obj2, (View) obj, i3);
                break;
            case 3:
                animator.getClass();
                super.onAnimationCancel(animator);
                TabsComponentV2 tabsComponentV2 = (TabsComponentV2) obj2;
                View view = (View) obj;
                tabsComponentV2.b = view;
                View viewFindViewById = view.findViewById(in.swiggy.dls.componentkit.g.sliding_strip);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                tabsComponentV2.f82123c = i3;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws JSONException {
        int i2 = this.f30622a;
        int i3 = this.b;
        Object obj = this.f30624d;
        Object obj2 = this.f30623c;
        animator.getClass();
        switch (i2) {
            case 0:
                g gVar = (g) obj2;
                if (gVar.f30634g) {
                    in.swiggy.android.blpathways.viewmodel.f fVar = gVar.f30630c;
                    int i4 = this.b;
                    if (fVar != null) {
                        int i5 = gVar.f30636i[i4];
                        ObservableArrayList observableArrayList = fVar.v;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : observableArrayList) {
                            if (obj3 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                                arrayList.add(obj3);
                            }
                        }
                        in.swiggy.android.blpathways.viewmodel.c cVar = (in.swiggy.android.blpathways.viewmodel.c) CollectionsKt.W(i5, arrayList);
                        if (cVar != null) {
                            fVar.e4(cVar);
                        }
                    }
                    DLSLottieAnimationView dLSLottieAnimationView = gVar.getBinding().f30560h;
                    dLSLottieAnimationView.k();
                    dLSLottieAnimationView.c(new c(dLSLottieAnimationView, gVar, i4, (in.swiggy.android.accounts.components.ui.header.c) obj, 0));
                    dLSLottieAnimationView.j();
                    break;
                }
                break;
            case 1:
                ((androidx.browser.customtabs.d) obj2).b = false;
                ((in.swiggy.android.dodigitalmenu.navigator.b) obj).invoke(Integer.valueOf(i3));
                break;
            case 2:
                super.onAnimationEnd(animator);
                TabsComponent.l((TabsComponent) obj2, (View) obj, i3);
                break;
            default:
                super.onAnimationEnd(animator);
                TabsComponentV2 tabsComponentV2 = (TabsComponentV2) obj2;
                View view = (View) obj;
                tabsComponentV2.b = view;
                View viewFindViewById = view.findViewById(in.swiggy.dls.componentkit.g.sliding_strip);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                tabsComponentV2.f82123c = i3;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f30622a) {
            case 1:
                animator.getClass();
                ((androidx.browser.customtabs.d) this.f30623c).b = true;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ d(Object obj, Object obj2, int i2, int i3) {
        this.f30622a = i3;
        this.f30623c = obj;
        this.f30624d = obj2;
        this.b = i2;
    }
}
