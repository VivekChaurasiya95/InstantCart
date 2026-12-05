package in.swiggy.android.commonsui.bindingadapters;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.core.g1;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.v0;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.view.HorizontalTextLayout;
import in.swiggy.android.commonsui.view.otp.LinePinField;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.android.doeventdetail.ui.EventsDetailFragment;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.home.stackedwidget.StackedItemViewPager;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pmm.AiSearchPmmAction;
import in.swiggy.android.foodcart.partialcart.PartialCartWebBridgeFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.mxn.databinding.n2;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32142a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32143c;

    public /* synthetic */ b(in.swiggy.android.feature.landing.service.g gVar, in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar, AppCompatActivity appCompatActivity) {
        this.f32142a = 22;
        this.b = fVar;
        this.f32143c = appCompatActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException {
        in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart;
        int height;
        Lifecycle lifecycle;
        int i2 = this.f32142a;
        int i3 = 2;
        state = null;
        Lifecycle.State state = null;
        Object obj = this.f32143c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) obj2;
                e eVar = (e) obj;
                if (recyclerView.getAdapter() == null) {
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                int iN0 = g.n0(recyclerView);
                if (linearLayoutManager == null || iN0 <= 0) {
                    return;
                }
                int iC1 = linearLayoutManager.c1() % iN0;
                for (int iY0 = linearLayoutManager.Y0() % iN0; iY0 <= iC1; iY0++) {
                    eVar.f(iY0);
                }
                in.swiggy.android.commons.utils.w.e("g", "First visible item : " + linearLayoutManager.b1() + ", last visible item : " + linearLayoutManager.d1() + ", id : " + Integer.toHexString(recyclerView.getId()));
                return;
            case 1:
                FrameLayout frameLayout = (FrameLayout) obj2;
                com.google.android.exoplayer2.text.pgs.c.n(frameLayout, frameLayout.getWidth() / 2, frameLayout.getHeight() - ((Number) ((Function0) obj).invoke()).intValue()).y();
                return;
            case 2:
                ((View) obj2).announceForAccessibility((String) obj);
                return;
            case 3:
                ((in.swiggy.android.commonsui.ui.view.d) obj2).d((androidx.compose.foundation.pager.h0) obj);
                return;
            case 4:
                in.swiggy.android.commonsui.ui.view.l lVar = (in.swiggy.android.commonsui.ui.view.l) obj;
                if (((HorizontalTextLayout) obj2).f32467f) {
                    return;
                }
                lVar.invoke();
                return;
            case 5:
                com.bumptech.glide.c.d(((in.swiggy.android.commonsui.utils.coil.b) obj2).f32560c).n((in.swiggy.android.commonsui.utils.coil.a) obj);
                return;
            case 6:
                LinePinField linePinField = (LinePinField) obj2;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj;
                int i4 = LinePinField.K;
                linePinField.F = (linePinField.getDistanceInBetween() == -1.0f ? linePinField.getDefaultDistanceInBetween() : linePinField.getDistanceInBetween()) / 2.0f;
                linePinField.G = (((linePinField.getHeight() - linePinField.getYPadding()) - linePinField.getLineThickness()) - (linePinField.getTextPaint().getTextSize() / 4.0f)) - linePinField.E;
                linePinField.H = true;
                linePinField.I = ref$IntRef.f87427a;
                linePinField.invalidate();
                return;
            case 7:
                ((AppCompatActivity) obj2).startActivity((Intent) obj);
                return;
            case 8:
                ComposeView composeView = (ComposeView) obj2;
                composeView.e();
                ((ViewGroup) obj).removeView(composeView);
                return;
            case 9:
                ComposeView composeView2 = (ComposeView) obj2;
                composeView2.e();
                ((ConstraintLayout) obj).removeView(composeView2);
                in.swiggy.android.widget.grid.rxcards.view.di.b.f73033a = null;
                return;
            case 10:
                in.swiggy.android.dash.timeline.list.viewModel.l lVar2 = (in.swiggy.android.dash.timeline.list.viewModel.l) obj;
                d1 layoutManager = ((RecyclerView) obj2).getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager2 == null) {
                    return;
                }
                int iY1 = linearLayoutManager2.Y0();
                int iC2 = linearLayoutManager2.c1();
                if (iY1 == -1 || iC2 == -1 || iY1 > iC2) {
                    return;
                }
                while (true) {
                    lVar2.b(iY1);
                    if (iY1 == iC2) {
                        return;
                    } else {
                        iY1++;
                    }
                }
                break;
            case 11:
                ((View) obj2).setVisibility(4);
                ((in.swiggy.android.composer.feature.referral.ui.t) obj).invoke();
                return;
            case 12:
                CameraFragment cameraFragment = (CameraFragment) obj2;
                int i5 = CameraFragment.g1;
                LinearLayout linearLayout = ((in.swiggy.android.docamerapaybill.databinding.c) cameraFragment.t1()).G.b.w;
                linearLayout.getClass();
                androidx.work.impl.utils.a.f(linearLayout, false);
                ((in.swiggy.android.docamerapaybill.databinding.c) cameraFragment.t1()).F.setBackgroundTransparent(true);
                Object obj3 = ((com.google.common.util.concurrent.j) obj).get();
                obj3.getClass();
                androidx.camera.lifecycle.h hVar = (androidx.camera.lifecycle.h) obj3;
                g1 g1VarC = new androidx.camera.core.f0(1).c();
                androidx.camera.view.h hVar2 = cameraFragment.A0;
                if (hVar2 == null) {
                    Intrinsics.l("previewView");
                    throw null;
                }
                g1VarC.E(hVar2.getSurfaceProvider());
                androidx.camera.core.f0 f0Var = new androidx.camera.core.f0(0);
                androidx.camera.core.impl.c cVar = m0.b;
                v0 v0Var = f0Var.b;
                v0Var.r(cVar, 0);
                m0 m0Var = new m0(a1.b(v0Var));
                p0.n(m0Var);
                androidx.camera.core.i0 i0Var = new androidx.camera.core.i0(m0Var);
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                i0Var.F(executorServiceNewSingleThreadExecutor, new androidx.camera.core.imagecapture.k(new in.swiggy.android.docamerapaybill.fragments.d(), i0Var, cameraFragment, new Handler(Looper.getMainLooper()), executorServiceNewSingleThreadExecutor, 20));
                hVar.g();
                androidx.camera.core.q qVar = androidx.camera.core.q.f1851c;
                qVar.getClass();
                hVar.c(cameraFragment, qVar, g1VarC, i0Var);
                return;
            case 13:
                in.swiggy.android.docart.cart.d dVar = (in.swiggy.android.docart.cart.d) obj2;
                DineoutMenuCartData dineoutMenuCartData = (DineoutMenuCartData) obj;
                try {
                    dVar.f45508l = true;
                    ICartService iCartService = dVar.f45502f;
                    if (iCartService != null && (dineoutCart = iCartService.getDineoutCart()) != null) {
                        if (dineoutMenuCartData == null) {
                            dVar.d();
                            return;
                        }
                        in.swiggy.android.docart.cart.a aVar = dineoutCart instanceof in.swiggy.android.docart.cart.a ? (in.swiggy.android.docart.cart.a) dineoutCart : null;
                        if (aVar != null) {
                            dineoutMenuCartData.getRestaurantId();
                            if (dineoutMenuCartData.getTableId() != null) {
                                dineoutMenuCartData.getParentOrderId();
                            }
                            dVar.e(dineoutMenuCartData.getCartItems());
                            List<DigitalMenuCartItem> cartItems = dineoutMenuCartData.getCartItems();
                            HashMap map = aVar.f45493a;
                            map.clear();
                            if (cartItems != null) {
                                for (DigitalMenuCartItem digitalMenuCartItem : cartItems) {
                                    map.put(digitalMenuCartItem.getMenuItemUuid(), digitalMenuCartItem);
                                }
                            }
                            aVar.j();
                        }
                        List<DigitalMenuCartItem> cartItems2 = dineoutMenuCartData.getCartItems();
                        if (cartItems2 != null) {
                            for (DigitalMenuCartItem digitalMenuCartItem2 : cartItems2) {
                                in.swiggy.android.docart.cart.a aVarF = dVar.f();
                                if (aVarF != null) {
                                    if (digitalMenuCartItem2.getQuantity() <= 0) {
                                        aVarF.h(digitalMenuCartItem2.getMenuItemUuid());
                                    } else {
                                        aVarF.i(digitalMenuCartItem2, null);
                                    }
                                }
                            }
                        }
                        dVar.f45508l = false;
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("DineoutCartOpsWrapper", e2);
                    dVar.f45508l = false;
                    return;
                }
            case 14:
                TextView textView = (TextView) obj2;
                TextPaint paint = textView.getPaint();
                if (paint.measureText((String) obj) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    LinearGradient linearGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, textView.getPaint().measureText(textView.getText().toString()), textView.getTextSize(), new int[]{Color.parseColor("#F3A3BD"), -1}, (float[]) null, Shader.TileMode.CLAMP);
                    textView.getPaint().setShader(linearGradient);
                    paint.setShader(linearGradient);
                    textView.invalidate();
                    return;
                }
                return;
            case 15:
                RecyclerView recyclerView2 = (RecyclerView) obj2;
                ParentCategoryView parentCategoryView = (ParentCategoryView) obj;
                int i6 = ParentCategoryView.f46268j;
                d1 layoutManager2 = recyclerView2.getLayoutManager();
                LinearLayoutManager linearLayoutManager3 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                androidx.recyclerview.widget.v0 adapter = recyclerView2.getAdapter();
                int iE = (adapter != null ? adapter.e() : 0) - 1;
                if (iE >= 0) {
                    View viewC = linearLayoutManager3 != null ? linearLayoutManager3.C(iE) : null;
                    if (viewC != null) {
                        int[] iArr = new int[2];
                        viewC.getLocationOnScreen(iArr);
                        float width = (viewC.getWidth() / 2.0f) + iArr[0];
                        float height2 = (viewC.getHeight() / 2.0f) + iArr[1];
                        in.swiggy.android.dodigitalmenu.model.n nVar = parentCategoryView.f46269a;
                        if (nVar != null) {
                            nVar.f46003j.invoke(Float.valueOf(width), Float.valueOf(height2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ParentCategoryView parentCategoryView2 = (ParentCategoryView) obj2;
                AnalyticsData analyticsData = (AnalyticsData) obj;
                int i7 = ParentCategoryView.f46268j;
                if (parentCategoryView2.isAttachedToWindow() && parentCategoryView2.getVisibility() == 0 && !parentCategoryView2.f46276i) {
                    in.swiggy.android.dodigitalmenu.model.n nVar2 = parentCategoryView2.f46269a;
                    if (nVar2 != null) {
                        in.swiggy.android.dodigitalmenu.viewmodel.m0 m0Var2 = nVar2.f46000g.f46444a;
                        try {
                            String context = analyticsData.getContext();
                            if (context == null) {
                                context = "{}";
                            }
                            String strA = in.swiggy.android.dodigitalmenu.viewmodel.m0.a(m0Var2, context);
                            in.swiggy.android.analytics.interfaces.a aVar2 = m0Var2.f46455f;
                            String screenName = analyticsData.getScreenName();
                            String impressionObjectName = analyticsData.getImpressionObjectName();
                            String str = impressionObjectName == null ? "" : impressionObjectName;
                            String value = analyticsData.getValue();
                            m0Var2.f46455f.a(aVar2.f(0, screenName, str, value == null ? "" : value, strA));
                            break;
                        } catch (Exception unused) {
                        }
                    }
                    parentCategoryView2.f46276i = true;
                    return;
                }
                return;
            case 17:
                AppCompatImageView appCompatImageView = (AppCompatImageView) obj2;
                Function0 function0 = (Function0) obj;
                Drawable drawable = appCompatImageView.getDrawable();
                if (drawable != null) {
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    Integer numValueOf = Integer.valueOf(intrinsicWidth);
                    if (intrinsicWidth <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        int intrinsicHeight = drawable.getIntrinsicHeight();
                        Integer numValueOf2 = intrinsicHeight > 0 ? Integer.valueOf(intrinsicHeight) : null;
                        if (numValueOf2 != null) {
                            int iIntValue2 = numValueOf2.intValue();
                            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                            if (layoutParams != null && (layoutParams.width != iIntValue || layoutParams.height != iIntValue2)) {
                                layoutParams.width = iIntValue;
                                layoutParams.height = iIntValue2;
                                appCompatImageView.setLayoutParams(layoutParams);
                            }
                        }
                    }
                }
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 18:
                androidx.compose.foundation.lazy.staggeredgrid.j jVar = (androidx.compose.foundation.lazy.staggeredgrid.j) obj2;
                View view = (View) obj;
                if (view.getHeight() <= jVar.f4173a) {
                    return;
                }
                jVar.f4173a = view.getHeight();
                Iterator it = ((ArrayList) jVar.b).iterator();
                while (it.hasNext()) {
                    View view2 = (View) ((WeakReference) it.next()).get();
                    if (view2 != null) {
                        int minimumHeight = view2.getMinimumHeight();
                        int i8 = jVar.f4173a;
                        if (minimumHeight != i8) {
                            view2.setMinimumHeight(i8);
                            view2.requestLayout();
                        }
                    }
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                EventsDetailFragment eventsDetailFragment = (EventsDetailFragment) obj2;
                int i9 = EventsDetailFragment.A1;
                eventsDetailFragment.C1((View) obj);
                eventsDetailFragment.H1();
                return;
            case 20:
                int i10 = StackedItemViewPager.f49067j;
                ((n2) obj2).f10142e.post(new in.swiggy.android.commonsui.swipeslider.e((in.swiggy.android.mvvm.base.a) obj, 20));
                return;
            case 21:
                LandingCollectionFragment landingCollectionFragment = (LandingCollectionFragment) obj2;
                View view3 = (View) obj;
                int i11 = LandingCollectionFragment.X1;
                if (landingCollectionFragment.getView() == null || (height = view3.getHeight()) <= 0 || height == landingCollectionFragment.e1) {
                    return;
                }
                landingCollectionFragment.e1 = height;
                ((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment.u1()).F5(height);
                return;
            case 22:
                in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) obj2;
                in.swiggy.android.commonapp.navigator.d dVar2 = DynamicWidgetFragment.L2;
                CardType cardType = fVar.getCardType();
                BannerType bannerType = fVar.getBannerType();
                String url = fVar.getUrl();
                boolean dismissible = fVar.getDismissible();
                PopUpWidgetCrossButtonPosition position = fVar.getPosition();
                float aspectRatio = fVar.getAspectRatio();
                float horizontalMargin = fVar.getHorizontalMargin();
                String strC = kotlin.jvm.internal.m.t().c(fVar);
                strC.getClass();
                CTA cta = fVar.getCta();
                Integer numValueOf3 = Integer.valueOf(fVar.getAutoCloseTime());
                boolean autoDismiss = fVar.getAutoDismiss();
                boolean backgroundTransparency = fVar.getBackgroundTransparency();
                String entityId = fVar.getEntityId();
                String entityType = fVar.getEntityType();
                String page = fVar.getPage();
                FrequencyCapping frequencyCapping = fVar.getFrequencyCapping();
                Long serverTimeStamp = fVar.getServerTimeStamp();
                boolean cardTransparency = fVar.getCardTransparency();
                LottieStyle lottieStyle = fVar.getLottieStyle();
                PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap = fVar.getPopUpPeriodicFrequencyCap();
                BusinessLine businessLine = BusinessLine.Food;
                cardType.getClass();
                bannerType.getClass();
                url.getClass();
                position.getClass();
                entityId.getClass();
                entityType.getClass();
                page.getClass();
                businessLine.getClass();
                dVar2.getClass();
                DynamicWidgetFragment dynamicWidgetFragmentB = in.swiggy.android.commonapp.navigator.d.B(dVar2, cardType, bannerType, url, dismissible, position, aspectRatio, horizontalMargin, autoDismiss, backgroundTransparency, page, numValueOf3, cta, strC, entityId, entityType, frequencyCapping, serverTimeStamp, businessLine, cardTransparency, lottieStyle, null, null, popUpPeriodicFrequencyCap, false, false, true, null, null, null, null, null, null, null, false, null, 8388608, 2);
                FragmentManager supportFragmentManager = ((AppCompatActivity) obj).getSupportFragmentManager();
                supportFragmentManager.getClass();
                in.swiggy.android.dodineoutwidgets.di.a.O(dynamicWidgetFragmentB, supportFragmentManager, "DynamicWidgetFragment");
                return;
            case 23:
                in.swiggy.android.feature.landing.service.g gVar = (in.swiggy.android.feature.landing.service.g) obj;
                in.swiggy.android.feature.collection.k kVar = ((CollectionFragment) obj2).l2;
                if (kVar != null) {
                    kVar.e();
                }
                gVar.x = null;
                return;
            case 24:
                FrameLayout frameLayout2 = (FrameLayout) obj;
                int i12 = FoodDiscoveryFragment.m2;
                ((FrameLayout) obj2).setVisibility(8);
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                    return;
                }
                return;
            case 25:
                in.swiggy.android.food.pmm.i iVar = (in.swiggy.android.food.pmm.i) obj2;
                AiSearchPmmAction aiSearchPmmAction = (AiSearchPmmAction) obj;
                Function1 function1 = iVar.f51037d;
                if (function1 == null) {
                    return;
                }
                iVar.f51037d = null;
                function1.invoke(aiSearchPmmAction);
                return;
            case 26:
                in.swiggy.android.foodcart.partialcart.e eVar2 = (in.swiggy.android.foodcart.partialcart.e) obj2;
                PartialCartWebBridgeFragment partialCartWebBridgeFragment = (PartialCartWebBridgeFragment) obj;
                if (!eVar2.n && eVar2.f51199l == partialCartWebBridgeFragment && partialCartWebBridgeFragment.isAdded() && partialCartWebBridgeFragment.getView() != null && eVar2.f51200m == null) {
                    View view4 = partialCartWebBridgeFragment.P;
                    if (view4 == null) {
                        Intrinsics.l("overlayView");
                        throw null;
                    }
                    FragmentManager childFragmentManager = partialCartWebBridgeFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    in.swiggy.android.foodcart.partialcart.j jVar2 = new in.swiggy.android.foodcart.partialcart.j(view4, null, childFragmentManager, eVar2.f51194g, new in.swiggy.android.feature.landing.service.a(eVar2, 21), new in.swiggy.android.food.pmm.g(eVar2, 4), false, eVar2.f51195h, eVar2.f51196i, new in.swiggy.android.dogallery.ui.gallery.tab.a(eVar2, i3), 64);
                    eVar2.f51200m = jVar2;
                    in.swiggy.android.partialcart.b0 b0Var = eVar2.p;
                    if (b0Var != null) {
                        eVar2.p = null;
                        jVar2.j(b0Var);
                    }
                    Pair pair = eVar2.o;
                    if (pair != null) {
                        in.swiggy.android.partialcart.a0 a0Var = (in.swiggy.android.partialcart.a0) pair.f87263a;
                        eVar2.o = null;
                        in.swiggy.android.foodcart.partialcart.j jVar3 = eVar2.f51200m;
                        if (jVar3 != null) {
                            jVar3.q(a0Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.foodcart.partialcart.j jVar4 = (in.swiggy.android.foodcart.partialcart.j) obj2;
                in.swiggy.android.foodcart.overlay.a aVar3 = (in.swiggy.android.foodcart.overlay.a) obj;
                View view5 = jVar4.f51204a;
                kotlin.jvm.functions.c cVar2 = jVar4.f51212j;
                String str2 = jVar4.t;
                ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
                int height3 = (layoutParams2 != null ? layoutParams2.height : 0) > 0 ? view5.getLayoutParams().height : view5.getHeight() > 0 ? view5.getHeight() : 0;
                if (height3 < 0) {
                    height3 = 0;
                }
                if (!(view5.getVisibility() == 0) == true || height3 <= 0) {
                    aVar3.a(str2);
                    if (cVar2 != null) {
                        Boolean bool = Boolean.FALSE;
                        cVar2.invoke(0, bool, bool);
                        return;
                    }
                    return;
                }
                int iIntValue3 = view5.getResources().getDisplayMetrics().heightPixels;
                ViewParent parent = view5.getParent();
                View view6 = parent instanceof View ? (View) parent : null;
                if (view6 != null) {
                    int height4 = view6.getHeight();
                    Integer numValueOf4 = Integer.valueOf(height4);
                    if ((height4 > 0) == false) {
                        numValueOf4 = null;
                    }
                    if (numValueOf4 != null) {
                        iIntValue3 = numValueOf4.intValue();
                    }
                }
                Object[] objArr = height3 >= iIntValue3;
                aVar3.getClass();
                str2.getClass();
                q0 q0Var = aVar3.f51154a;
                int i13 = height3 < 0 ? 0 : height3;
                in.swiggy.android.foodcart_kit.overlay.a aVar4 = new in.swiggy.android.foodcart_kit.overlay.a(str2, i13, i13 > 0, i13 > 0 && objArr == true);
                q0Var.getClass();
                q0Var.l(null, aVar4);
                if (cVar2 != null) {
                    cVar2.invoke(Integer.valueOf(height3), Boolean.valueOf(height3 >= iIntValue3), Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                ComposeView composeView3 = (ComposeView) obj2;
                in.swiggy.android.header_widget.d dVar3 = (in.swiggy.android.header_widget.d) obj;
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(composeView3);
                if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    state = lifecycle.getState();
                }
                if (!composeView3.isAttachedToWindow() || state == null || state == Lifecycle.State.DESTROYED) {
                    return;
                }
                composeView3.setViewCompositionStrategy(androidx.compose.ui.platform.n2.f8101a);
                dVar3.invoke();
                return;
            default:
                ((com.google.android.material.snackbar.e) obj2).k((NestedScrollView) obj, 0, 0, 0, 0);
                return;
        }
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f32142a = i2;
        this.b = obj;
        this.f32143c = obj2;
    }
}
