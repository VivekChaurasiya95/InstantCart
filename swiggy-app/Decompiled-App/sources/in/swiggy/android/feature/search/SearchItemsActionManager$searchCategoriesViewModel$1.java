package in.swiggy.android.feature.search;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.PopupWindow;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.view.SwiggyImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchCategoriesViewModel$1 extends FunctionReferenceImpl implements Function1<List<? extends in.swiggy.android.tejas.feature.listing.navigation.model.b>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        List list = (List) obj;
        list.getClass();
        e0 e0Var = (e0) this.receiver;
        e0Var.getClass();
        if (list.size() > 1 && (e0Var.q2.p() instanceof o0)) {
            in.swiggy.android.searchpagecommons.interfaces.a aVar = e0Var.f50234a;
            SearchEntryPoint searchEntryPoint = e0Var.f50236d;
            SearchItemsActionManager$onNavigationCategoryClick$1 searchItemsActionManager$onNavigationCategoryClick$1 = new SearchItemsActionManager$onNavigationCategoryClick$1(2, e0Var, e0.class, "onNavigationCategorySelected", "onNavigationCategorySelected(Lin/swiggy/android/tejas/feature/listing/navigation/model/Category;Lin/swiggy/android/tejas/feature/listing/navigation/model/Category;)V", 0);
            in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) aVar;
            in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
            z2 z2Var = lVar.f51575f;
            if (z2Var != null) {
                View view = (View) z2Var.f40679g;
                View view2 = (View) z2Var.f40677e;
                if (view2 == null || view2.getVisibility() != 0) {
                    PopupWindow popupWindow = new PopupWindow(mVar.getActivity());
                    in.swiggy.android.feature.home.b bVar = new in.swiggy.android.feature.home.b(22, popupWindow, lVar);
                    lVar.D = bVar;
                    in.swiggy.android.searchresults.categories.a aVar2 = new in.swiggy.android.searchresults.categories.a(list, searchEntryPoint, bVar, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(25, searchItemsActionManager$onNavigationCategoryClick$1, lVar));
                    dagger.b bVar2 = lVar.n;
                    if (bVar2 == null) {
                        Intrinsics.l("searchCategoriesPopupViewModelMembersInjector");
                        throw null;
                    }
                    bVar2.injectMembers(aVar2);
                    androidx.databinding.z zVarD = androidx.databinding.h.d(LayoutInflater.from(mVar.getF30397e()), in.swiggy.android.searchresults.k.search_categories_popup, null, false, null);
                    zVarD.getClass();
                    in.swiggy.android.searchresults.databinding.d dVar = (in.swiggy.android.searchresults.databinding.d) zVarD;
                    dVar.Z(aVar2);
                    aVar2.init();
                    int i2 = (int) (mVar.getF30397e().getResources().getDisplayMetrics().widthPixels * 0.86f);
                    int i3 = (int) (mVar.getF30397e().getResources().getDisplayMetrics().widthPixels * 0.07f);
                    popupWindow.setContentView(dVar.f10142e);
                    popupWindow.setOutsideTouchable(false);
                    popupWindow.setWidth(i2);
                    popupWindow.setHeight(-2);
                    popupWindow.setAnimationStyle(R.style.Animation.Dialog);
                    popupWindow.setBackgroundDrawable(com.bumptech.glide.e.q(mVar.getActivity().getApplicationContext(), in.swiggy.android.searchresults.i.category_popup_bg));
                    View decorView = mVar.getActivity().getWindow().getDecorView();
                    decorView.getClass();
                    in.swiggy.android.nux.fragments.b.f0(popupWindow, decorView, i3, lVar.I().n(in.swiggy.android.commonsui.ui.g.dimen_64dp));
                    popupWindow.setOnDismissListener(new in.swiggy.android.commonsui.ui.view.quickfilter.b(lVar, 3));
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    if (view != null) {
                        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    if (view != null) {
                        view.setZ(100.0f);
                    }
                    if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (duration = viewPropertyAnimatorAnimate.setDuration(300L)) != null && (viewPropertyAnimatorAlpha = duration.alpha(1.0f)) != null) {
                        viewPropertyAnimatorAlpha.start();
                    }
                    if (view != null) {
                        view.setOnClickListener(new in.swiggy.android.fragmentservices.impl.h(lVar, 0));
                    }
                    mVar.getActivity().getWindow().setStatusBarColor(mVar.getActivity().getColor(in.swiggy.android.dls.g.slateAlpha60));
                    SwiggyImageView swiggyImageView = dVar.w;
                    swiggyImageView.getClass();
                    swiggyImageView.postDelayed(new in.swiggy.android.utils.a(swiggyImageView), 300L);
                } else {
                    lVar.M();
                }
            }
        }
        return Unit.f87273a;
    }
}
