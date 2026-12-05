package in.swiggy.android.feature.search;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$initViewModels$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RequestContextMetadata contextMetadata;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorG;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ObservableArrayList observableArrayList;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        e0 e0Var = (e0) this.receiver;
        Object obj2 = e0Var.m().get();
        obj2.getClass();
        if (com.google.android.play.core.splitinstall.l.z((IFeatureFlags) obj2) && zBooleanValue && ((observableArrayList = e0Var.v) == null || !observableArrayList.isEmpty())) {
            Iterator<T> it = observableArrayList.iterator();
            while (it.hasNext()) {
                if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.mxn.coloredChips.g) {
                    ((Function0) e0Var.M2.f29599d).invoke();
                    break;
                }
            }
        }
        in.swiggy.android.feature.search.nextquery.a aVar = e0Var.U2;
        if (aVar != null && (!aVar.n.isEmpty())) {
            in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) e0Var.f50234a;
            z2 z2Var = lVar.f51575f;
            if (z2Var != null) {
                ViewGroup viewGroup = (ViewGroup) z2Var.b;
                FrameLayout frameLayout = (FrameLayout) z2Var.f40675c;
                View view = (View) z2Var.f40676d;
                View view2 = (View) z2Var.f40677e;
                if (frameLayout != null && view2 != null && !lVar.x && !lVar.z) {
                    int height = view2.getHeight();
                    float y = viewGroup.getY() + viewGroup.getHeight() + lVar.I().n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    frameLayout.setY(y);
                    frameLayout.setVisibility(0);
                    view2.setY(-height);
                    view2.setVisibility(0);
                    view2.setAlpha(1.0f);
                    if (view != null) {
                        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    if (view != null) {
                        view.setY(y);
                    }
                    lVar.x = true;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                    if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate2.translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) != null && (duration2 = viewPropertyAnimatorTranslationY.setDuration(300L)) != null && (viewPropertyAnimatorG = com.swiggy.gandalf.widgets.v2.h.g(duration2)) != null && (viewPropertyAnimatorWithEndAction = viewPropertyAnimatorG.withEndAction(new in.swiggy.android.fragmentservices.impl.g(lVar, 2))) != null) {
                        viewPropertyAnimatorWithEndAction.start();
                    }
                    if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (duration = viewPropertyAnimatorAnimate.setDuration(300L)) != null && (viewPropertyAnimatorAlpha = duration.alpha(1.0f)) != null) {
                        viewPropertyAnimatorAlpha.start();
                    }
                    if (view != null) {
                        view.setOnClickListener(new in.swiggy.android.fragmentservices.impl.h(lVar, 1));
                    }
                }
            }
            in.swiggy.android.feature.search.nextquery.a aVar2 = e0Var.U2;
            if (aVar2 != null) {
                ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList2 = aVar2.n;
                Object objFirstOrNull = CollectionsKt.firstOrNull(observableArrayList2);
                in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar = objFirstOrNull instanceof in.swiggy.android.widgetviewmodels.search.presearchquery.b ? (in.swiggy.android.widgetviewmodels.search.presearchquery.b) objFirstOrNull : null;
                AnalyticsData analyticsData = bVar != null ? bVar.f79579f : null;
                ArrayList arrayList = new ArrayList();
                for (in.swiggy.android.mvvm.base.a aVar3 : observableArrayList2) {
                    in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar2 = aVar3 instanceof in.swiggy.android.widgetviewmodels.search.presearchquery.b ? (in.swiggy.android.widgetviewmodels.search.presearchquery.b) aVar3 : null;
                    if (bVar2 != null) {
                        arrayList.add(bVar2);
                    }
                }
                String strB0 = CollectionsKt.b0(arrayList, "~", null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(10), 30);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar3 = aVar2.f50469m;
                String requestId = (bVar3 == null || (contextMetadata = bVar3.getContextMetadata()) == null) ? null : contextMetadata.getRequestId();
                in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar4 = aVar2.f50469m;
                String widgetId = bVar4 != null ? bVar4.getWidgetId() : null;
                aVar4.getClass();
                HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
                if (analyticsData != null && impressionObjectName != null) {
                    aVar2.k().a(aVar2.k().s(analyticsData.getScreenName(), impressionObjectName, strB0, 9999, analyticsData.getContext(), mapC));
                }
            }
        }
        return Unit.f87273a;
    }
}
