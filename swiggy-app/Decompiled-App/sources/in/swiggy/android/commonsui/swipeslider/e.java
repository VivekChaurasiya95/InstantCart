package in.swiggy.android.commonsui.swipeslider;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.airbnb.lottie.LottieAnimationView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.apputils.scenes.ScenesState;
import in.swiggy.android.commonapp.databinding.j4;
import in.swiggy.android.commons.utils.u;
import in.swiggy.android.commonsui.ui.view.FakeBottomSheet;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.customisationsheets.sheets.ui.f;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.utils.s;
import in.swiggy.android.discovery.views.EventsDropDownFilter;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.filterchip.dropdown.m;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.android.dogallery.ui.DineoutMenuFragment;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.dovoucher.viewmodels.p;
import in.swiggy.android.dovoucher.views.VoucherCartCrouton;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.home.stackedwidget.StackedItemViewPager;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.p004dynamicwidget.DynamicWidgetDismissType;
import in.swiggy.android.imCart.crouton.h;
import in.swiggy.android.mvvm.services.i;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.view.SwiggyToolbar;
import in.swiggy.dls.do_component_kit.databinding.o;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.k;
import kotlinx.coroutines.flow.e0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32388a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f32388a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01a2 A[PHI: r9
  0x01a2: PHI (r9v14 java.lang.Integer) = (r9v3 java.lang.Integer), (r9v5 java.lang.Integer), (r9v7 java.lang.Integer) binds: [B:83:0x01a0, B:89:0x01b3, B:95:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int iIntValue;
        ObservableField observableField;
        int i2 = this.f32388a;
        aVar = null;
        in.swiggy.android.dls.cardcontainer.a aVar = null;
        Object[] objArr = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = SwipeSliderView.F;
                ((SwipeSliderView) obj).setVisibility(8);
                return;
            case 1:
                int i4 = FakeBottomSheet.f32454i;
                ((in.swiggy.android.dodigitalmenu.ui.bottomsheet.b) obj).invoke();
                return;
            case 2:
                FakeBottomSheet fakeBottomSheet = (FakeBottomSheet) obj;
                View view = fakeBottomSheet.b;
                if (view == null) {
                    Intrinsics.l("sheet");
                    throw null;
                }
                view.setVisibility(0);
                View view2 = fakeBottomSheet.b;
                if (view2 == null) {
                    Intrinsics.l("sheet");
                    throw null;
                }
                view2.setTranslationY(view2.getHeight() * fakeBottomSheet.f32458e);
                View view3 = fakeBottomSheet.b;
                if (view3 == null) {
                    Intrinsics.l("sheet");
                    throw null;
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view3.animate();
                viewPropertyAnimatorAnimate.translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                viewPropertyAnimatorAnimate.alpha(1.0f);
                viewPropertyAnimatorAnimate.setInterpolator(fakeBottomSheet.f32459f);
                viewPropertyAnimatorAnimate.setDuration(fakeBottomSheet.f32456c);
                return;
            case 3:
                IndividualItemsBottomSheet individualItemsBottomSheet = (IndividualItemsBottomSheet) obj;
                in.swiggy.android.commonsFeature.interfaces.a aVar2 = individualItemsBottomSheet.a2;
                if (aVar2 != null) {
                    in.swiggy.android.commonapp.navigator.e eVar = individualItemsBottomSheet.A1;
                    k[] kVarArr = IndividualItemsBottomSheet.g2;
                    aVar2.q((MenuItem) eVar.getValue(individualItemsBottomSheet, kVarArr[1]), (Restaurant) individualItemsBottomSheet.C1.getValue(individualItemsBottomSheet, kVarArr[2]), new f(individualItemsBottomSheet, objArr == true ? 1 : 0), false, individualItemsBottomSheet.W1);
                }
                individualItemsBottomSheet.dismissAllowingStateLoss();
                return;
            case 4:
                ((in.swiggy.android.customisationsheets.sheets.viewmodels.k) obj).L = false;
                return;
            case 5:
                int i5 = DineoutScenesFragment.C1;
                ((i) obj).a(ScenesState.COLLAPSED, true, true, 0);
                return;
            case 6:
                SwiggyToolbar swiggyToolbar = ((j4) obj).w;
                swiggyToolbar.getClass();
                swiggyToolbar.setVisibility(8);
                return;
            case 7:
                ((s) obj).a();
                return;
            case 8:
                EventsDropDownFilter.setAnimationForTitle$lambda$0((EventsDropDownFilter) obj);
                return;
            case 9:
                in.swiggy.android.dish.crosssell.d dVar = (in.swiggy.android.dish.crosssell.d) obj;
                ObservableArrayList observableArrayList = dVar.Y;
                observableArrayList.clear();
                observableArrayList.addAll(dVar.C1);
                dVar.U1.f(1.0f);
                return;
            case 10:
                ((in.swiggy.android.discovery.utils.cache.c) obj).invoke();
                return;
            case 11:
                ((m) obj).invoke();
                return;
            case 12:
                ((in.swiggy.android.dataencryption.c) obj).invoke();
                return;
            case 13:
                int i6 = ParentCategoryView.f46268j;
                ((ParentCategoryView) obj).requestLayout();
                return;
            case 14:
                ((in.swiggy.android.dodineoutwidgets.bindingadapters.b) obj).a();
                return;
            case 15:
                in.swiggy.android.dodineoutwidgets.views.b bVar = (in.swiggy.android.dodineoutwidgets.views.b) obj;
                AccelerateInterpolator accelerateInterpolator = bVar.f47035d;
                bVar.f47037f = null;
                if (!bVar.isAttachedToWindow() || bVar.f47033a.size() <= 1 || bVar.f47039h) {
                    return;
                }
                if (bVar.isShown()) {
                    Rect rect = new Rect();
                    if (bVar.getGlobalVisibleRect(rect) && rect.width() >= bVar.getWidth() && rect.height() >= bVar.getHeight()) {
                        View view4 = (View) CollectionsKt.W(bVar.b, bVar.f47033a);
                        if (view4 == null) {
                            return;
                        }
                        int size = (bVar.b + 1) % bVar.f47033a.size();
                        View view5 = (View) bVar.f47033a.get(size);
                        int height = bVar.getHeight();
                        Integer numValueOf = Integer.valueOf(height);
                        if (height <= 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            int height2 = view4.getHeight();
                            numValueOf = Integer.valueOf(height2);
                            if (height2 <= 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                int measuredHeight = view4.getMeasuredHeight();
                                numValueOf = Integer.valueOf(measuredHeight);
                                if (measuredHeight <= 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    iIntValue = 24;
                                }
                            }
                        }
                        float dimensionPixelSize = iIntValue + bVar.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
                        int i7 = bVar.f47038g;
                        bVar.f47039h = true;
                        if (!Intrinsics.e(view4.getParent(), bVar)) {
                            bVar.a(view4);
                        }
                        ViewParent parent = view5.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(view5);
                        }
                        bVar.addView(view5, new FrameLayout.LayoutParams(-2, -2));
                        view4.animate().cancel();
                        view5.animate().cancel();
                        view4.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        view4.setAlpha(1.0f);
                        view5.setTranslationY(dimensionPixelSize);
                        view5.setAlpha(1.0f);
                        view4.animate().translationY(-dimensionPixelSize).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setStartDelay(0L).setDuration(bVar.f47036e).setInterpolator(accelerateInterpolator).withEndAction(new in.swiggy.android.dodineoutwidgets.views.a(i7, bVar, view4, size)).start();
                        view5.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(1.0f).setStartDelay(0L).setDuration(bVar.f47036e).setInterpolator(accelerateInterpolator).start();
                        return;
                    }
                }
                bVar.c();
                return;
            case 16:
                DineoutMenuFragment dineoutMenuFragment = (DineoutMenuFragment) obj;
                int i8 = DineoutMenuFragment.A1;
                ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).C.requestFocus();
                Context contextRequireContext = dineoutMenuFragment.requireContext();
                AppCompatEditText appCompatEditText = ((in.swiggy.android.dogallery.databinding.i) dineoutMenuFragment.t1()).C;
                if (contextRequireContext == null || appCompatEditText == null) {
                    return;
                }
                new Handler().postDelayed(new u(appCompatEditText, 0), 200L);
                return;
            case 17:
                VoucherDetailCardFragment voucherDetailCardFragment = (VoucherDetailCardFragment) obj;
                int i9 = VoucherDetailCardFragment.c2;
                if (voucherDetailCardFragment.isResumed()) {
                    DetailHalfCardView detailHalfCardView = ((in.swiggy.android.dovoucher.databinding.b) voucherDetailCardFragment.D1()).A;
                    int i10 = ((p) voucherDetailCardFragment.E1()).M.b;
                    o oVar = detailHalfCardView.f83324a;
                    in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar2 = detailHalfCardView.model;
                    if (eVar2 != null ? eVar2.f83312a.equals(Boolean.TRUE) : false) {
                        return;
                    }
                    if (oVar.w.getQuantity() != i10) {
                        oVar.w.B(i10);
                    }
                    detailHalfCardView.u(i10);
                    return;
                }
                return;
            case 18:
                VoucherCartCrouton voucherCartCrouton = (VoucherCartCrouton) obj;
                int i11 = VoucherCartCrouton.f47566c;
                CardContainer cardContainer = voucherCartCrouton.getMViewDataBinding().w;
                cardContainer.getClass();
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k kVar = voucherCartCrouton.b;
                if (kVar != null && (observableField = kVar.f45814k) != null) {
                    aVar = (in.swiggy.android.dls.cardcontainer.a) observableField.b;
                }
                if (aVar != null) {
                    cardContainer.setDataModel(aVar);
                }
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k kVar2 = voucherCartCrouton.b;
                if (kVar2 != null) {
                    in.swiggy.android.tejas.feature.restaurant.model.a aVar3 = (in.swiggy.android.tejas.feature.restaurant.model.a) in.swiggy.android.docombinedinventory.usecase.a.f45726c.f87960a.getValue();
                    e0 e0Var = in.swiggy.android.docombinedinventory.usecase.a.b;
                    kVar2.S3(aVar3, ((Number) ((Pair) e0Var.f87960a.getValue()).f87263a).intValue(), ((Number) ((Pair) e0Var.f87960a.getValue()).b).doubleValue());
                    return;
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.feature.explicitSignals.viewmodels.d dVar2 = (in.swiggy.android.feature.explicitSignals.viewmodels.d) obj;
                dVar2.f48696k = false;
                dVar2.a();
                return;
            case 20:
                StackedItemViewPager.setBinding$lambda$0$0$0$0((in.swiggy.android.mvvm.base.a) obj);
                return;
            case 21:
                ((in.swiggy.android.feature.instamart.usecase.b) obj).f49213e = true;
                return;
            case 22:
                in.swiggy.android.feature.collection.k kVar3 = ((CollectionFragment) obj).l2;
                if (kVar3 != null) {
                    kVar3.e();
                    return;
                }
                return;
            case 23:
                ((in.swiggy.android.feature.search.instamart.f) obj).f50402l.invoke(Boolean.FALSE);
                return;
            case 24:
                in.swiggy.android.foodcart.partialcart.a aVar4 = (in.swiggy.android.foodcart.partialcart.a) obj;
                ObservableBoolean observableBoolean = aVar4.f51158e;
                ImageView imageView = aVar4.b;
                if (observableBoolean.b) {
                    return;
                }
                imageView.setImageDrawable(null);
                imageView.setVisibility(8);
                imageView.setAlpha(1.0f);
                return;
            case 25:
                ((in.swiggy.android.foodcart.partialcart.c) obj).f();
                return;
            case 26:
                ((in.swiggy.android.foodcartcommons.services.b) obj).f51321m = false;
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) obj;
                in.swiggy.android.commonapp.navigator.d dVar3 = DynamicWidgetFragment.L2;
                DynamicWidgetDismissType dynamicWidgetDismissType = DynamicWidgetDismissType.OTHER;
                if (dynamicWidgetFragment.i2) {
                    return;
                }
                dynamicWidgetFragment.S1(dynamicWidgetDismissType);
                dynamicWidgetFragment.i2 = true;
                dynamicWidgetFragment.dismissAllowingStateLoss();
                return;
            case 28:
                ((LottieAnimationView) obj).j();
                return;
            default:
                ((h) obj).c();
                return;
        }
    }
}
