package in.swiggy.android.dodigitalmenu.view;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.a1;
import androidx.recyclerview.widget.RecyclerView;
import com.appsflyer.internal.k;
import in.swiggy.android.imPdp.i;
import in.swiggy.android.mxn.feature.stackedwidget.tabs.n;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonsHalfCard;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46277a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f46279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f46280e;

    public /* synthetic */ a(ValueAnimator valueAnimator, Ref$BooleanRef ref$BooleanRef, in.swiggy.android.mxn.feature.stackedwidget.a aVar, n nVar) {
        this.f46277a = 2;
        this.b = valueAnimator;
        this.f46278c = ref$BooleanRef;
        this.f46279d = aVar;
        this.f46280e = nVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f46277a;
        Object obj = this.f46280e;
        Object obj2 = this.f46279d;
        Object obj3 = this.b;
        Object obj4 = this.f46278c;
        switch (i2) {
            case 0:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj4;
                View view = (View) obj3;
                ParentCategoryView parentCategoryView = (ParentCategoryView) obj2;
                String str = (String) obj;
                int i3 = ParentCategoryView.f46268j;
                valueAnimator.getClass();
                if (!ref$BooleanRef.f87424a && valueAnimator.getAnimatedFraction() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    ref$BooleanRef.f87424a = true;
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    float width = (view.getWidth() / 2.0f) + iArr[0];
                    float height = (view.getHeight() / 2.0f) + iArr[1];
                    kotlin.jvm.functions.c cVar = parentCategoryView.onTransitionTrigger;
                    if (cVar != null) {
                        cVar.invoke(Float.valueOf(width), Float.valueOf(height), str);
                    }
                    break;
                }
                break;
            case 1:
                in.swiggy.dls.im.componentkit.items.switchstyle.b bVar = (in.swiggy.dls.im.componentkit.items.switchstyle.b) obj4;
                Integer num = (Integer) obj2;
                TextView textView = (TextView) obj;
                View view2 = (View) obj3;
                float fFloatValue = ((Float) k.f(valueAnimator)).floatValue();
                float fC = r.c(fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                if (bVar.f84038f != fC) {
                    bVar.f84038f = fC;
                    bVar.invalidateSelf();
                }
                i.g(num, textView, view2, fFloatValue);
                break;
            case 2:
                ValueAnimator valueAnimator2 = (ValueAnimator) obj3;
                Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) obj4;
                in.swiggy.android.mxn.feature.stackedwidget.a aVar = (in.swiggy.android.mxn.feature.stackedwidget.a) obj2;
                n nVar = (n) obj;
                float fFloatValue2 = ((Float) k.f(valueAnimator)).floatValue();
                float fA = a1.a(valueAnimator2.getDuration(), 1.0f, valueAnimator2.getAnimatedFraction(), 1.0f);
                if (!ref$BooleanRef2.f87424a && fA > aVar.f59136c) {
                    com.moengage.richnotification.internal.b bVar2 = nVar.f59290k;
                    if (bVar2 != null) {
                        bVar2.invoke();
                    }
                    ref$BooleanRef2.f87424a = true;
                }
                nVar.f59289j.f(Float.valueOf((float) (((double) fFloatValue2) * 0.3d)));
                break;
            default:
                CroutonsHalfCard.l((ArrayList) obj4, (CroutonsHalfCard) obj3, (RecyclerView) obj2, (ArrayList) obj, valueAnimator);
                break;
        }
    }

    public /* synthetic */ a(in.swiggy.dls.im.componentkit.items.switchstyle.b bVar, Integer num, TextView textView, View view) {
        this.f46277a = 1;
        this.f46278c = bVar;
        this.f46279d = num;
        this.f46280e = textView;
        this.b = view;
    }

    public /* synthetic */ a(Serializable serializable, View view, ViewGroup viewGroup, Serializable serializable2, int i2) {
        this.f46277a = i2;
        this.f46278c = serializable;
        this.b = view;
        this.f46279d = viewGroup;
        this.f46280e = serializable2;
    }
}
