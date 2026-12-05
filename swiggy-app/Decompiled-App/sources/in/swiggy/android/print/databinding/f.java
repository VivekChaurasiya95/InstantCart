package in.swiggy.android.print.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.core.impl.utils.p;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.ads.y;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.TrackableObservableBoolean;
import in.swiggy.android.commonsui.utils.TrackableObservableField;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.feature.search.u;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.referral.xml.views.ReferralCompactTrackerView;
import in.swiggy.android.referral.xml.views.ReferralMediaRiveView;
import in.swiggy.android.referral.xml.views.ReferralTextInfoView;
import in.swiggy.android.referral.xml.views.ReferralTopBarView;
import in.swiggy.android.searchcommons.q;
import in.swiggy.android.splashcommon.view.SwiggySplashImageView;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionItem;
import in.swiggy.android.tejas.commons.listing.grid.model.TextWithStyling;
import in.swiggy.android.track.views.CriticalCommsWidgetView;
import in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetListItemComponent;
import in.swiggy.android.widget.instamart.item.component.BxGyFreebieComponent;
import in.swiggy.android.widget.instamart.item.component.CategoryItemComponent;
import in.swiggy.android.widget.instamart.item.component.FestiveYGTIComponent;
import in.swiggy.android.widget.instamart.item.component.FestiveYGTIComponentV2;
import in.swiggy.android.widget.instamart.item.component.FestiveYGTIComponentV2PriceFirst;
import in.swiggy.android.widget.instamart.item.component.YGTIViewTypes;
import in.swiggy.android.widget.instamart.item.grid.viewModel.j0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.k;
import in.swiggy.android.widget.instamart.item.grid.viewModel.v;
import in.swiggy.android.widget.instamart.item.grid.viewModel.x;
import in.swiggy.android.widget.instamart.item.kit.helpers.m;
import in.swiggy.android.widget.rxcards.viewmodels.j;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItem;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToing;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItemValueOffer;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.nba.NBAItem;
import in.swiggy.dls.componentkit.restaurantcollection.RestaurantCollectionItem;
import in.swiggy.dls.componentkit.srp.CompactMenuItem;
import in.swiggy.dls.componentkit.srp.CompactMenuItemV2;
import in.swiggy.dls.im.componentkit.items.n0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view, int i2) {
        super(1, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ReferralCompactTrackerView referralCompactTrackerView = (ReferralCompactTrackerView) objArrX[0];
                this.z = referralCompactTrackerView;
                referralCompactTrackerView.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ReferralMediaRiveView referralMediaRiveView = (ReferralMediaRiveView) objArrX2[0];
                this.z = referralMediaRiveView;
                referralMediaRiveView.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ReferralTextInfoView referralTextInfoView = (ReferralTextInfoView) objArrX3[0];
                this.z = referralTextInfoView;
                referralTextInfoView.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ReferralTopBarView referralTopBarView = (ReferralTopBarView) objArrX4[0];
                this.z = referralTopBarView;
                referralTopBarView.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX5 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                View view2 = (View) objArrX5[0];
                this.z = view2;
                view2.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX6 = z.x(gVar, view, 2, null, null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX6[1];
                super(0, view, gVar);
                this.y = dLSLottieAnimationView;
                this.x = -1L;
                dLSLottieAnimationView.setTag(null);
                ((FrameLayout) objArrX6[0]).setTag(null);
                K(view);
                t();
                break;
            case 7:
                SwiggySplashImageView swiggySplashImageView = (SwiggySplashImageView) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = swiggySplashImageView;
                this.x = -1L;
                swiggySplashImageView.setTag(null);
                K(view);
                t();
                break;
            case 8:
                FrameLayout frameLayout = (FrameLayout) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = frameLayout;
                this.x = -1L;
                frameLayout.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX7 = z.x(gVar, view, 2, null, null);
                CriticalCommsWidgetView criticalCommsWidgetView = (CriticalCommsWidgetView) objArrX7[1];
                super(2, view, gVar);
                this.y = criticalCommsWidgetView;
                this.x = -1L;
                criticalCommsWidgetView.setTag(null);
                ((LinearLayout) objArrX7[0]).setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX8 = z.x(gVar, view, 2, null, null);
                super(1, view, gVar);
                this.x = -1L;
                ((LinearLayout) objArrX8[0]).setTag(null);
                NBAItem nBAItem = (NBAItem) objArrX8[1];
                this.z = nBAItem;
                nBAItem.setTag(null);
                K(view);
                t();
                break;
            case 11:
                ItemWidgetListItemComponent itemWidgetListItemComponent = (ItemWidgetListItemComponent) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = itemWidgetListItemComponent;
                this.x = -1L;
                itemWidgetListItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX9 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                LinearLayout linearLayout = (LinearLayout) objArrX9[0];
                this.z = linearLayout;
                linearLayout.setTag(null);
                K(view);
                t();
                break;
            case 13:
                Object[] objArrX10 = z.x(gVar, view, 1, null, null);
                super(3, view, gVar);
                this.x = -1L;
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX10[0];
                this.z = appCompatImageView;
                appCompatImageView.setTag(null);
                K(view);
                t();
                break;
            case 14:
                ImageView imageView = (ImageView) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = imageView;
                this.x = -1L;
                imageView.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX11 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                CompactMenuItem compactMenuItem = (CompactMenuItem) objArrX11[0];
                this.z = compactMenuItem;
                compactMenuItem.setTag(null);
                K(view);
                t();
                break;
            case 16:
                Object[] objArrX12 = z.x(gVar, view, 1, null, null);
                super(2, view, gVar);
                this.x = -1L;
                CompactMenuItemV2 compactMenuItemV2 = (CompactMenuItemV2) objArrX12[0];
                this.z = compactMenuItemV2;
                compactMenuItemV2.setTag(null);
                K(view);
                t();
                break;
            case 17:
                RecommendedDishFirstRevampedItemToing recommendedDishFirstRevampedItemToing = (RecommendedDishFirstRevampedItemToing) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = recommendedDishFirstRevampedItemToing;
                this.x = -1L;
                recommendedDishFirstRevampedItemToing.setTag((Object) null);
                K(view);
                t();
                break;
            case 18:
                RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = recommendedDishFirstRevampedItemToingV2;
                this.x = -1L;
                recommendedDishFirstRevampedItemToingV2.setTag((Object) null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX13 = z.x(gVar, view, 2, null, null);
                HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) objArrX13[1];
                LinearLayout linearLayout2 = (LinearLayout) objArrX13[0];
                super(1, view, gVar);
                this.y = horizontalMenuItem;
                this.x = -1L;
                horizontalMenuItem.setTag(null);
                linearLayout2.setTag(null);
                K(view);
                t();
                break;
            case 20:
                Object[] objArrX14 = z.x(gVar, view, 2, null, null);
                HorizontalMenuItemV2 horizontalMenuItemV2 = (HorizontalMenuItemV2) objArrX14[1];
                LinearLayout linearLayout3 = (LinearLayout) objArrX14[0];
                super(2, view, gVar);
                this.y = horizontalMenuItemV2;
                this.x = -1L;
                horizontalMenuItemV2.setTag(null);
                linearLayout3.setTag(null);
                K(view);
                t();
                break;
            case 21:
                RecommendedMenuItemValueOffer recommendedMenuItemValueOffer = (RecommendedMenuItemValueOffer) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = recommendedMenuItemValueOffer;
                this.x = -1L;
                recommendedMenuItemValueOffer.setTag((Object) null);
                K(view);
                t();
                break;
            case 22:
                RecommendedDishFirstRevampedItemToing recommendedDishFirstRevampedItemToing2 = (RecommendedDishFirstRevampedItemToing) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = recommendedDishFirstRevampedItemToing2;
                this.x = -1L;
                recommendedDishFirstRevampedItemToing2.setTag((Object) null);
                K(view);
                t();
                break;
            case 23:
                RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV3 = (RecommendedDishFirstRevampedItemToingV2) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = recommendedDishFirstRevampedItemToingV3;
                this.x = -1L;
                recommendedDishFirstRevampedItemToingV3.setTag((Object) null);
                K(view);
                t();
                break;
            case 24:
                RestaurantCollectionItem restaurantCollectionItem = (RestaurantCollectionItem) z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = restaurantCollectionItem;
                this.x = -1L;
                restaurantCollectionItem.setTag(null);
                K(view);
                t();
                break;
            case 25:
                BxGyFreebieComponent bxGyFreebieComponent = (BxGyFreebieComponent) z.x(gVar, view, 1, null, null)[0];
                super(5, view, gVar);
                this.y = bxGyFreebieComponent;
                this.x = -1L;
                bxGyFreebieComponent.setTag(null);
                K(view);
                t();
                break;
            case 26:
                CategoryItemComponent categoryItemComponent = (CategoryItemComponent) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = categoryItemComponent;
                this.x = -1L;
                categoryItemComponent.setTag(null);
                K(view);
                t();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                FestiveYGTIComponent festiveYGTIComponent = (FestiveYGTIComponent) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = festiveYGTIComponent;
                this.x = -1L;
                festiveYGTIComponent.setTag(null);
                K(view);
                t();
                break;
            case 28:
                FestiveYGTIComponentV2 festiveYGTIComponentV2 = (FestiveYGTIComponentV2) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = festiveYGTIComponentV2;
                this.x = -1L;
                festiveYGTIComponentV2.setTag(null);
                K(view);
                t();
                break;
            case 29:
                FestiveYGTIComponentV2PriceFirst festiveYGTIComponentV2PriceFirst = (FestiveYGTIComponentV2PriceFirst) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = festiveYGTIComponentV2PriceFirst;
                this.x = -1L;
                festiveYGTIComponentV2PriceFirst.setTag(null);
                K(view);
                t();
                break;
            default:
                ComposeView composeView = (ComposeView) z.x(gVar, view, 1, null, null)[0];
                this.y = composeView;
                this.x = -1L;
                composeView.setTag(null);
                K(view);
                t();
                break;
        }
    }

    private final void Z() {
        long j2;
        long j3;
        boolean z;
        int iF;
        int iB;
        c0 c0Var;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rdg.i iVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.i) this.z;
        int i2 = 0;
        z = false;
        boolean z2 = false;
        c0 c0Var2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || iVar == null) {
                iB = 0;
                c0Var = null;
            } else {
                iB = iVar.b();
                c0Var = iVar.I;
                if (c0Var == null) {
                    Intrinsics.l("model");
                    throw null;
                }
            }
            if ((j2 & 13) != 0) {
                ObservableField observableField = iVar != null ? iVar.K : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 14) != j3) {
                ObservableBoolean observableBoolean = iVar != null ? iVar.P : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                }
            }
            z = z2;
            c0Var2 = c0Var;
            i2 = iB;
        } else {
            j3 = 0;
            z = false;
            iF = 0;
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.k0((RecommendedMenuItemValueOffer) this.y, i2);
            ((RecommendedMenuItemValueOffer) this.y).setDataModel(c0Var2);
        }
        if ((j2 & 13) != j3) {
            ((RecommendedMenuItemValueOffer) this.y).setQuantity(iF);
        }
        if ((j2 & 14) != j3) {
            ((RecommendedMenuItemValueOffer) this.y).setOfferUnLockedState(z);
        }
    }

    private final void a0() {
        long j2;
        int iF;
        l lVar;
        c0 c0VarQ;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rdg.b bVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.b) this.z;
        long j3 = 7 & j2;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || bVar == null) {
                lVar = null;
                c0VarQ = null;
            } else {
                lVar = (l) bVar.p1.getF87262a();
                c0VarQ = bVar.q();
            }
            ObservableField observableField = bVar != null ? bVar.K : null;
            R(0, observableField);
            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
        } else {
            iF = 0;
            lVar = null;
            c0VarQ = null;
        }
        if ((j2 & 6) != 0) {
            ((RecommendedDishFirstRevampedItemToing) this.y).setDataModel(c0VarQ);
            RecommendedDishFirstRevampedItemToing recommendedDishFirstRevampedItemToing = (RecommendedDishFirstRevampedItemToing) this.y;
            recommendedDishFirstRevampedItemToing.getClass();
            Float fValueOf = lVar != null ? Float.valueOf(lVar.f79671a) : null;
            Float fValueOf2 = lVar != null ? Float.valueOf(lVar.f79672c) : null;
            if (fValueOf != null && fValueOf2 != null) {
                float fFloatValue = fValueOf.floatValue();
                float fFloatValue2 = fValueOf2.floatValue();
                View view = recommendedDishFirstRevampedItemToing.f80966a.f80637a;
                view.getClass();
                view.setPadding((int) fFloatValue, 0, (int) fFloatValue2, 0);
            }
        }
        if (j3 != 0) {
            ((RecommendedDishFirstRevampedItemToing) this.y).setQuantity(iF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    private final void c0() {
        long j2;
        long j3;
        int iF;
        boolean z;
        c0 c0Var;
        l lVar;
        c0 c0VarQ;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rdg.e eVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.e) this.z;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = eVar != null ? eVar.e1 : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 12) == 0 || eVar == null) {
                lVar = null;
                c0VarQ = null;
            } else {
                lVar = (l) eVar.x1.getF87262a();
                c0VarQ = eVar.q();
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField = eVar != null ? eVar.K : null;
                R(1, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            c0Var = c0VarQ;
        } else {
            j3 = 0;
            iF = 0;
            z = false;
            c0Var = null;
            lVar = null;
        }
        if ((12 & j2) != j3) {
            ((RecommendedDishFirstRevampedItemToingV2) this.y).setDataModel(c0Var);
            RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) this.y;
            recommendedDishFirstRevampedItemToingV2.getClass();
            Float fValueOf = lVar != null ? Float.valueOf(lVar.f79671a) : null;
            Float fValueOf2 = lVar != null ? Float.valueOf(lVar.f79672c) : null;
            if (fValueOf != null && fValueOf2 != null) {
                float fFloatValue = fValueOf.floatValue();
                float fFloatValue2 = fValueOf2.floatValue();
                View view = recommendedDishFirstRevampedItemToingV2.f80983a.f80683a;
                view.getClass();
                view.setPadding((int) fFloatValue, 0, (int) fFloatValue2, 0);
            }
        }
        if ((j2 & 13) != j3) {
            RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV3 = (RecommendedDishFirstRevampedItemToingV2) this.y;
            recommendedDishFirstRevampedItemToingV3.getClass();
            recommendedDishFirstRevampedItemToingV3.setPlayPriceComparisonStrip(z);
        }
        if ((j2 & 14) != j3) {
            ((RecommendedDishFirstRevampedItemToingV2) this.y).setQuantity(iF);
        }
    }

    private final void d0() {
        long j2;
        boolean z;
        u uVar;
        in.swiggy.android.widget.rxcards.viewmodels.g gVar;
        boolean z2;
        in.swiggy.dls.componentkit.restaurantcollection.e eVarM0;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        j jVar = (j) this.z;
        long j3 = 7 & j2;
        boolean z3 = false;
        in.swiggy.dls.componentkit.restaurantcollection.e eVar = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || jVar == null) {
                z2 = false;
                uVar = null;
                eVarM0 = null;
                gVar = null;
            } else {
                uVar = jVar.U1;
                z2 = jVar.T1;
                eVarM0 = jVar.M0();
                gVar = jVar.c0;
            }
            ObservableBoolean observableBoolean = jVar != null ? jVar.C1 : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            z3 = z2;
            eVar = eVarM0;
        } else {
            z = false;
            uVar = null;
            gVar = null;
        }
        if ((j2 & 6) != 0) {
            ((RestaurantCollectionItem) this.y).setDataModel(eVar);
            p.n((RestaurantCollectionItem) this.y, z3, uVar);
            androidx.transition.h.S((RestaurantCollectionItem) this.y, Haptic.Weak, gVar);
        }
        if (j3 != 0) {
            ((RestaurantCollectionItem) this.y).setFavorite(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5  */
    private final void e0() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        v vVar;
        n0 n0Var;
        n0 n0Var2;
        int i2;
        in.swiggy.android.commons.utils.l lVar;
        int i3;
        m mVar;
        boolean z2;
        int i4;
        n0 n0Var3;
        v vVar2;
        n0 n0VarY2;
        in.swiggy.android.widget.instamart.item.kit.model.a aVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget.instamart.item.grid.viewModel.h hVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.h) this.z;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt = hVar != null ? hVar.C : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 98) == 0) {
                n0Var3 = null;
            } else {
                ObservableField observableField = hVar != null ? hVar.U : null;
                R(1, observableField);
                if (observableField != null) {
                    n0Var3 = (n0) observableField.e();
                } else {
                    n0Var3 = null;
                }
            }
            long j6 = j2 & 96;
            int i5 = 3;
            if (j6 != 0) {
                if (hVar != null) {
                    n0VarY2 = hVar.y2();
                    j4 = 104;
                    aVar = hVar.M;
                    vVar2 = new v(hVar, i5);
                } else {
                    j4 = 104;
                    aVar = null;
                    vVar2 = null;
                    n0VarY2 = null;
                }
                i3 = aVar != null ? aVar.f74440e : 0;
                z2 = i3 > 0;
                if (j6 != 0) {
                    j2 |= z2 ? 256L : 128L;
                }
            } else {
                j4 = 104;
                i3 = 0;
                vVar2 = null;
                z2 = false;
                n0VarY2 = null;
            }
            j5 = 100;
            if ((j2 & 112) == 0) {
                lVar = null;
            } else {
                ObservableField observableField2 = hVar != null ? hVar.g1 : null;
                R(4, observableField2);
                if (observableField2 != null) {
                    lVar = (in.swiggy.android.commons.utils.l) observableField2.e();
                } else {
                    lVar = null;
                }
            }
            if ((j2 & 108) != 0) {
                in.swiggy.android.widget.instamart.item.grid.viewModel.c cVar = hVar != null ? hVar.u : null;
                in.swiggy.android.widget.instamart.item.kit.helpers.d dVar = cVar != null ? (in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get() : null;
                j3 = 112;
                if ((j2 & 100) == 0) {
                    mVar = null;
                } else {
                    TrackableObservableField trackableObservableField = dVar != null ? dVar.f74389c : null;
                    R(2, trackableObservableField);
                    if (trackableObservableField != null) {
                        mVar = (m) trackableObservableField.b;
                    } else {
                        mVar = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    TrackableObservableBoolean trackableObservableBoolean = dVar != null ? dVar.b : null;
                    R(3, trackableObservableBoolean);
                    if (trackableObservableBoolean != null) {
                        z = trackableObservableBoolean.b;
                    } else {
                        z = false;
                    }
                }
            } else {
                j3 = 112;
                z = false;
                mVar = null;
            }
            n0Var2 = n0Var3;
            vVar = vVar2;
            i2 = i4;
            n0Var = n0VarY2;
        } else {
            j3 = 112;
            j4 = 104;
            j5 = 100;
            z = false;
            vVar = null;
            n0Var = null;
            n0Var2 = null;
            i2 = 0;
            lVar = null;
            i3 = 0;
            mVar = null;
            z2 = false;
        }
        long j7 = j2 & 96;
        if (j7 == 0) {
            i3 = 0;
        } else if (!z2) {
            i3 = -1;
        }
        if (j7 != 0) {
            ((BxGyFreebieComponent) this.y).setOnClickListener(vVar);
            ((BxGyFreebieComponent) this.y).setDataModel(n0Var);
            com.facebook.appevents.c.k0((BxGyFreebieComponent) this.y, i3);
        }
        if ((j2 & j4) != 0) {
            ((BxGyFreebieComponent) this.y).setFavorite(z);
        }
        if ((j2 & j5) != 0) {
            y.T((BxGyFreebieComponent) this.y, mVar);
        }
        if ((j2 & j3) != 0) {
            ((BxGyFreebieComponent) this.y).setSwitchItemAnimationEvent(lVar);
        }
        if ((j2 & 98) != 0) {
            ((BxGyFreebieComponent) this.y).setUpdatedDataModel(n0Var2);
        }
        if ((j2 & 97) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.U((BxGyFreebieComponent) this.y, hVar, i2);
        }
    }

    private final void f0() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        k kVar = (k) this.z;
        long j3 = j2 & 3;
        in.swiggy.android.widget.instamart.item.component.g gVar = null;
        gVar = null;
        if (j3 != 0 && kVar != null) {
            GridCategoryCollectionItem gridCategoryCollectionItem = kVar.f74227a;
            List listW0 = CollectionsKt.w0(gridCategoryCollectionItem.getImageId(), 4);
            ArrayList arrayList = new ArrayList(b0.q(listW0, 10));
            int i2 = 0;
            for (Object obj : listW0) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                arrayList.add(new in.swiggy.android.dls.imageloading.e((String) obj, (in.swiggy.android.dls.imageloading.h) kVar.n.getF87262a(), (in.swiggy.android.dls.imageloading.g) kVar.f74238m.getF87262a()));
                i2 = i3;
            }
            TextWithStyling title = gridCategoryCollectionItem.getTitle();
            String title2 = title != null ? title.getTitle() : null;
            TextWithStyling count = gridCategoryCollectionItem.getCount();
            String title3 = count != null ? count.getTitle() : null;
            in.swiggy.android.widget.instamart.item.grid.viewModel.i iVar = new in.swiggy.android.widget.instamart.item.grid.viewModel.i(kVar, 0);
            j0 j0Var = kVar.f74236k;
            ItemCollectionCard.ViewType viewType = kVar.f74234i;
            j0Var.getClass();
            viewType.getClass();
            gVar = new in.swiggy.android.widget.instamart.item.component.g(arrayList, title2, title3, iVar, viewType.equals(ItemCollectionCard.ViewType.VIEW_TYPE_YGTI_V5.INSTANCE) ? YGTIViewTypes.VIEW_TYPE_YGTI_V5 : YGTIViewTypes.VIEW_TYPE_YGTI_V3);
        }
        if (j3 != 0) {
            ((CategoryItemComponent) this.y).setDataModel(gVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    private final void i0() {
        long j2;
        in.swiggy.dls.im.componentkit.items.m mVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget.instamart.item.grid.viewModel.u uVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.u) this.z;
        int i2 = 0;
        in.swiggy.dls.im.componentkit.items.m mVar2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                mVar = null;
            } else {
                ObservableField observableField = uVar != null ? uVar.K : null;
                R(0, observableField);
                if (observableField != null) {
                    mVar = (in.swiggy.dls.im.componentkit.items.m) observableField.e();
                } else {
                    mVar = null;
                }
            }
            in.swiggy.dls.im.componentkit.items.m mVarK1 = ((j2 & 12) == 0 || uVar == null) ? null : uVar.K1();
            if ((j2 & 14) != 0) {
                ObservableInt observableInt = uVar != null ? uVar.q : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            }
            mVar2 = mVarK1;
        } else {
            mVar = null;
        }
        if ((12 & j2) != 0) {
            ((FestiveYGTIComponent) this.y).setDataModel(mVar2);
        }
        if ((14 & j2) != 0) {
            ((FestiveYGTIComponent) this.y).setQuantity(i2);
        }
        if ((j2 & 13) != 0) {
            ((FestiveYGTIComponent) this.y).setUpdatedDataModel(mVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    private final void j0() {
        long j2;
        in.swiggy.dls.im.componentkit.items.m mVar;
        in.swiggy.dls.im.componentkit.items.m mVar2;
        v vVar;
        in.swiggy.dls.im.componentkit.items.m mVarK1;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        x xVar = (x) this.z;
        int i2 = 0;
        v vVar2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                mVar2 = null;
            } else {
                ObservableField observableField = xVar != null ? xVar.K : null;
                R(0, observableField);
                if (observableField != null) {
                    mVar2 = (in.swiggy.dls.im.componentkit.items.m) observableField.e();
                } else {
                    mVar2 = null;
                }
            }
            if ((j2 & 12) == 0 || xVar == null) {
                vVar = null;
                mVarK1 = null;
            } else {
                vVar = new v(xVar, i2);
                mVarK1 = xVar.K1();
            }
            if ((j2 & 14) != 0) {
                ObservableInt observableInt = xVar != null ? xVar.q : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            }
            vVar2 = vVar;
            mVar = mVarK1;
        } else {
            mVar = null;
            mVar2 = null;
        }
        if ((12 & j2) != 0) {
            ((FestiveYGTIComponentV2) this.y).setOnClickListener(vVar2);
            ((FestiveYGTIComponentV2) this.y).setDataModel(mVar);
        }
        if ((14 & j2) != 0) {
            ((FestiveYGTIComponentV2) this.y).setQuantity(i2);
        }
        if ((j2 & 13) != 0) {
            ((FestiveYGTIComponentV2) this.y).setUpdatedDataModel(mVar2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                return false;
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 6:
                return false;
            case 7:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 8:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 9:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 10:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 11:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 12:
                return false;
            case 13:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 14:
                return false;
            case 15:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 16:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 17:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 18:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 20:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 21:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 22:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 23:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 24:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 25:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 26:
                return false;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 28:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.feature.print.viewmodels.d) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (40 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.referral.xml.models.a) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(40);
                C();
                return true;
            case 2:
                if (40 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.referral.xml.models.c) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(40);
                C();
                return true;
            case 3:
                if (40 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.referral.xml.models.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(40);
                C();
                return true;
            case 4:
                if (40 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.referral.xml.models.f) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(40);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.y = (q) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.searchresults.aisearchloader.i) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.splashcommon.viewmodels.location.base.c) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.track.viewmodels.a) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.track.v4.viewmodels.widgetvm.q) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.track.v4.viewmodels.widgetvm.v) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.clustercard.itemwidget.v) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.clustercard.itemwidget.tab.a) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.clustercard.itemwidget.z) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.rxcards.viewmodels.item.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.rxcards.viewmodels.rig.c) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.rxcards.viewmodels.rig.d) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.rxcards.viewmodels.rig.m) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.rxcards.viewmodels.rig.p) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.rxcards.viewmodels.rig.i) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.rxcards.viewmodels.rig.j) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.rxcards.viewmodels.rdg.i) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.rxcards.viewmodels.rdg.b) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.rxcards.viewmodels.rdg.e) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 24:
                if (225 != i2) {
                    return false;
                }
                this.z = (j) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.instamart.item.grid.viewModel.h) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 26:
                if (225 != i2) {
                    return false;
                }
                this.z = (k) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.instamart.item.grid.viewModel.u) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 28:
                if (225 != i2) {
                    return false;
                }
                this.z = (x) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.instamart.item.grid.viewModel.z) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0141  */
    /* JADX WARN: Code duplicated, block: B:104:0x014e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0195 A[PHI: r3
  0x0195: PHI (r3v52 int) = (r3v85 int), (r3v56 int), (r3v56 int) binds: [B:113:0x0167, B:122:0x0186, B:123:0x0188] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:249:0x037a  */
    /* JADX WARN: Code duplicated, block: B:291:0x0408 A[PHI: r3
  0x0408: PHI (r3v34 int) = (r3v83 int), (r3v39 int), (r3v39 int) binds: [B:279:0x03db, B:288:0x03fa, B:289:0x03fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:387:0x0540  */
    /* JADX WARN: Code duplicated, block: B:396:0x055c  */
    /* JADX WARN: Code duplicated, block: B:405:0x0577  */
    /* JADX WARN: Code duplicated, block: B:431:0x05da  */
    /* JADX WARN: Code duplicated, block: B:451:0x0612  */
    /* JADX WARN: Code duplicated, block: B:460:0x062d  */
    /* JADX WARN: Code duplicated, block: B:485:0x0678  */
    /* JADX WARN: Code duplicated, block: B:494:0x068e  */
    /* JADX WARN: Code duplicated, block: B:704:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:98:0x0134  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        kotlinx.coroutines.flow.c0 c0Var;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int iIntValue;
        int iIntValue2;
        long j8;
        Map map;
        in.swiggy.android.commonsui.utils.dls.j jVar;
        BusinessLine businessLine;
        long j9;
        boolean z;
        float f2;
        in.swiggy.android.splashcommon.models.a aVar;
        Function0 function0;
        long j10;
        int i2;
        int i3;
        long j11;
        String str;
        in.swiggy.android.track.v4.data.criticalcomms.model.f fVar;
        long j12;
        in.swiggy.dls.componentkit.nba.datamodels.a aVar2;
        long j13;
        int i4;
        in.swiggy.android.widget.clustercard.itemwidget.f fVar2;
        in.swiggy.android.widget.clustercard.itemwidget.j jVar2;
        long j14;
        long j15;
        int i5;
        String str2;
        ObservableField observableField;
        ObservableInt observableInt;
        long j16;
        int i6;
        String str3;
        in.swiggy.android.widget.rxcards.viewmodels.item.i iVar;
        long j17;
        int i7;
        in.swiggy.dls.componentkit.srp.b bVarA;
        long j18;
        int i8;
        boolean z2;
        in.swiggy.dls.componentkit.srp.b bVar;
        in.swiggy.dls.componentkit.srp.b bVarA2;
        long j19;
        int iF;
        l lVar;
        c0 c0VarB;
        long j20;
        int iF2;
        boolean z3;
        l lVar2;
        c0 c0VarF;
        long j21;
        in.swiggy.dls.componentkit.menuitem.j jVar3;
        long j22;
        boolean z4;
        in.swiggy.dls.componentkit.menuitem.j jVar4;
        long j23;
        int i9;
        v vVar;
        in.swiggy.dls.im.componentkit.items.m mVar;
        in.swiggy.dls.im.componentkit.items.m mVarK1;
        v vVar2;
        int i10 = 2;
        int i11 = 0;
        i = 0;
        int i12 = 0;
        iF = 0;
        int iF3 = 0;
        int iF4 = 0;
        int iF5 = 0;
        int iF6 = 0;
        int i13 = 0;
        i = 0;
        i = 0;
        int i14 = 0;
        i = 0;
        int i15 = 0;
        i = 0;
        i = 0;
        int i16 = 0;
        z = false;
        boolean z5 = false;
        i11 = 0;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.print.viewmodels.d dVar = (in.swiggy.android.feature.print.viewmodels.d) this.z;
                long j24 = j2 & 7;
                if (j24 != 0) {
                    kotlinx.coroutines.flow.c0 c0Var2 = dVar != null ? (kotlinx.coroutines.flow.c0) dVar.z.getF87262a() : null;
                    androidx.databinding.b0.a(this, 0, c0Var2);
                    if (c0Var2 != null) {
                    }
                    c0Var = c0Var2;
                } else {
                    c0Var = null;
                }
                if (j24 != 0) {
                    ComposeView composeView = (ComposeView) this.y;
                    composeView.getClass();
                    c0Var.getClass();
                    composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.utils.x(c0Var, i10), true, 377371406));
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.referral.xml.models.a aVar3 = (in.swiggy.android.referral.xml.models.a) this.y;
                if ((j3 & 3) != 0) {
                    ((ReferralCompactTrackerView) this.z).setDataModel(aVar3);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.referral.xml.models.c cVar = (in.swiggy.android.referral.xml.models.c) this.y;
                if ((j4 & 3) != 0) {
                    ((ReferralMediaRiveView) this.z).setDataModel(cVar);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j5 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.referral.xml.models.e eVar = (in.swiggy.android.referral.xml.models.e) this.y;
                if ((j5 & 3) != 0) {
                    ((ReferralTextInfoView) this.z).setDataModel(eVar);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j6 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.referral.xml.models.f fVar3 = (in.swiggy.android.referral.xml.models.f) this.y;
                if ((j6 & 3) != 0) {
                    ((ReferralTopBarView) this.z).setDataModel(fVar3);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                q qVar = (q) this.y;
                long j25 = j7 & 7;
                if (j25 != 0) {
                    if ((j7 & 6) == 0 || qVar == null) {
                        iIntValue = 0;
                        iIntValue2 = 0;
                    } else {
                        iIntValue = ((Number) qVar.f63509c.getF87262a()).intValue();
                        iIntValue2 = ((Number) qVar.b.getF87262a()).intValue();
                    }
                    ObservableInt observableInt2 = qVar != null ? qVar.f63510d : null;
                    R(0, observableInt2);
                    if (observableInt2 != null) {
                        i11 = observableInt2.b;
                    }
                } else {
                    iIntValue = 0;
                    iIntValue2 = 0;
                }
                if (j25 != 0) {
                    kotlin.jvm.internal.m.X((View) this.z, i11);
                }
                if ((j7 & 6) != 0) {
                    com.facebook.appevents.c.k0((View) this.z, iIntValue2);
                    float f3 = iIntValue;
                    kotlin.jvm.internal.m.i0((View) this.z, f3);
                    kotlin.jvm.internal.m.f0((View) this.z, f3);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j8 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.searchresults.aisearchloader.i iVar2 = (in.swiggy.android.searchresults.aisearchloader.i) this.z;
                long j26 = j8 & 3;
                if (j26 == 0 || iVar2 == null) {
                    map = null;
                    jVar = null;
                    businessLine = null;
                } else {
                    Map map2 = iVar2.f63944a;
                    BusinessLine businessLine2 = iVar2.f63945c;
                    jVar = iVar2.b;
                    map = map2;
                    businessLine = businessLine2;
                }
                if (j26 != 0) {
                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) this.y;
                    dLSLottieAnimationView.getClass();
                    if (map == null || map.isEmpty() || businessLine == null || jVar == null) {
                        return;
                    }
                    in.swiggy.android.payment.utility.placeorder.e eVar2 = new in.swiggy.android.payment.utility.placeorder.e(9, dLSLottieAnimationView, new g1(dLSLottieAnimationView, map, jVar, businessLine, 6));
                    if (!dLSLottieAnimationView.isAttachedToWindow()) {
                        if (dLSLottieAnimationView.isAttachedToWindow()) {
                            eVar2.invoke();
                        } else {
                            dLSLottieAnimationView.addOnAttachStateChangeListener(new in.swiggy.android.commonsui.bindingadapters.p(3, dLSLottieAnimationView, eVar2));
                        }
                    }
                    if (dLSLottieAnimationView.getComposition() == null) {
                        dLSLottieAnimationView.d(new in.swiggy.android.mxn.bindingadapters.z(eVar2, 1));
                    }
                    eVar2.invoke();
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j9 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.splashcommon.viewmodels.location.base.c cVar2 = (in.swiggy.android.splashcommon.viewmodels.location.base.c) this.z;
                long j27 = j9 & 7;
                if (j27 != 0) {
                    if ((j9 & 6) == 0 || cVar2 == null) {
                        z = false;
                        f2 = 0.0f;
                        aVar = null;
                        function0 = null;
                    } else {
                        aVar = cVar2.f64604c;
                        z = cVar2.f64603a;
                        function0 = cVar2.f64606e;
                        f2 = cVar2.b;
                    }
                    ObservableBoolean observableBoolean = cVar2 != null ? cVar2.f64608g : null;
                    R(0, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    }
                } else {
                    z = false;
                    f2 = 0.0f;
                    aVar = null;
                    function0 = null;
                }
                if (j27 != 0) {
                    com.facebook.appevents.c.z0((SwiggySplashImageView) this.y, z5);
                }
                if ((j9 & 6) != 0) {
                    in.swiggy.android.listingkit.e.M((SwiggySplashImageView) this.y, z, f2, aVar, function0);
                    return;
                }
                return;
            case 8:
                synchronized (this) {
                    j10 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.track.viewmodels.a aVar4 = (in.swiggy.android.track.viewmodels.a) this.z;
                if ((31 & j10) != 0) {
                    if ((j10 & 25) == 0) {
                        i3 = 0;
                    } else {
                        ObservableInt observableInt3 = aVar4 != null ? aVar4.f67837g : null;
                        R(0, observableInt3);
                        if (observableInt3 != null) {
                            i3 = observableInt3.b;
                        } else {
                            i3 = 0;
                        }
                    }
                    if ((j10 & 26) == 0) {
                        i2 = 0;
                    } else {
                        ObservableInt observableInt4 = aVar4 != null ? aVar4.f67836f : null;
                        R(1, observableInt4);
                        if (observableInt4 != null) {
                            i2 = observableInt4.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    if ((j10 & 28) != 0) {
                        ObservableInt observableInt5 = aVar4 != null ? aVar4.f67835e : null;
                        R(2, observableInt5);
                        if (observableInt5 != null) {
                            i16 = observableInt5.b;
                        }
                    }
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                if ((j10 & 28) != 0) {
                    kotlin.jvm.internal.m.Y((FrameLayout) this.y, i16);
                }
                if ((j10 & 26) != 0) {
                    kotlin.jvm.internal.m.c0(i2, (FrameLayout) this.y);
                }
                if ((j10 & 25) != 0) {
                    kotlin.jvm.internal.m.X((FrameLayout) this.y, i3);
                    return;
                }
                return;
            case 9:
                synchronized (this) {
                    j11 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.track.v4.viewmodels.widgetvm.q qVar2 = (in.swiggy.android.track.v4.viewmodels.widgetvm.q) this.z;
                if ((j11 & 15) != 0) {
                    if ((j11 & 13) == 0) {
                        fVar = null;
                    } else {
                        MutableLiveData mutableLiveData = qVar2 != null ? qVar2.t : null;
                        O(0, mutableLiveData);
                        if (mutableLiveData != null) {
                            fVar = (in.swiggy.android.track.v4.data.criticalcomms.model.f) mutableLiveData.getValue();
                        } else {
                            fVar = null;
                        }
                    }
                    if ((j11 & 14) == 0) {
                        str = null;
                    } else {
                        MutableLiveData mutableLiveData2 = qVar2 != null ? qVar2.u : null;
                        O(1, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            str = (String) mutableLiveData2.getValue();
                        } else {
                            str = null;
                        }
                    }
                } else {
                    str = null;
                    fVar = null;
                }
                if ((j11 & 13) != 0) {
                    ((CriticalCommsWidgetView) this.y).setDataModel(fVar);
                }
                if ((j11 & 14) != 0) {
                    CriticalCommsWidgetView criticalCommsWidgetView = (CriticalCommsWidgetView) this.y;
                    criticalCommsWidgetView.getClass();
                    criticalCommsWidgetView.setTimerText(str);
                    return;
                }
                return;
            case 10:
                synchronized (this) {
                    j12 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.track.v4.viewmodels.widgetvm.v vVar3 = (in.swiggy.android.track.v4.viewmodels.widgetvm.v) this.y;
                long j28 = j12 & 7;
                if (j28 == 0) {
                    aVar2 = null;
                } else {
                    MutableLiveData mutableLiveData3 = vVar3 != null ? vVar3.p : null;
                    O(0, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                        aVar2 = (in.swiggy.dls.componentkit.nba.datamodels.a) mutableLiveData3.getValue();
                    } else {
                        aVar2 = null;
                    }
                }
                if (j28 != 0) {
                    ((NBAItem) this.z).setDataModel(aVar2);
                    return;
                }
                return;
            case 11:
                synchronized (this) {
                    j13 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.clustercard.itemwidget.v vVar4 = (in.swiggy.android.widget.clustercard.itemwidget.v) this.z;
                if ((31 & j13) != 0) {
                    if ((j13 & 25) == 0) {
                        i4 = 0;
                    } else {
                        ObservableInt observableIntS0 = vVar4 != null ? vVar4.s0() : null;
                        R(0, observableIntS0);
                        if (observableIntS0 != null) {
                            i4 = observableIntS0.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j13 & 26) == 0) {
                        fVar2 = null;
                    } else {
                        ObservableField observableFieldF0 = vVar4 != null ? vVar4.F0() : null;
                        R(1, observableFieldF0);
                        if (observableFieldF0 != null) {
                            fVar2 = (in.swiggy.android.widget.clustercard.itemwidget.f) observableFieldF0.e();
                        } else {
                            fVar2 = null;
                        }
                    }
                    if ((j13 & 28) == 0) {
                        jVar2 = null;
                    } else {
                        ObservableField observableField2 = vVar4 != null ? vVar4.s : null;
                        R(2, observableField2);
                        if (observableField2 != null) {
                            jVar2 = (in.swiggy.android.widget.clustercard.itemwidget.j) observableField2.e();
                        } else {
                            jVar2 = null;
                        }
                    }
                } else {
                    i4 = 0;
                    fVar2 = null;
                    jVar2 = null;
                }
                if ((j13 & 26) != 0) {
                    ItemWidgetListItemComponent itemWidgetListItemComponent = (ItemWidgetListItemComponent) this.y;
                    itemWidgetListItemComponent.getClass();
                    itemWidgetListItemComponent.setActionButton(fVar2);
                }
                if ((28 & j13) != 0) {
                    ((ItemWidgetListItemComponent) this.y).setDataModel(jVar2);
                }
                if ((j13 & 25) != 0) {
                    ItemWidgetListItemComponent itemWidgetListItemComponent2 = (ItemWidgetListItemComponent) this.y;
                    itemWidgetListItemComponent2.getClass();
                    vVar4.getClass();
                    itemWidgetListItemComponent2.post(new in.swiggy.android.mxn.instamart.bindingadapter.a(itemWidgetListItemComponent2, vVar4, i4, 0));
                    return;
                }
                return;
            case 12:
                synchronized (this) {
                    j14 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.clustercard.itemwidget.tab.a aVar5 = (in.swiggy.android.widget.clustercard.itemwidget.tab.a) this.y;
                long j29 = j14 & 3;
                if (j29 != 0 && aVar5 != null) {
                    i15 = aVar5.f69390a;
                }
                if (j29 != 0) {
                    kotlin.jvm.internal.m.c0(i15, (LinearLayout) this.z);
                    return;
                }
                return;
            case 13:
                synchronized (this) {
                    j15 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.clustercard.itemwidget.z zVar = (in.swiggy.android.widget.clustercard.itemwidget.z) this.y;
                if ((31 & j15) != 0) {
                    if ((j15 & 27) != 0) {
                        if (zVar != null) {
                            observableField = zVar.i2;
                            observableInt = zVar.G;
                        } else {
                            observableField = null;
                            observableInt = null;
                        }
                        R(0, observableField);
                        R(1, observableInt);
                        str2 = observableField != null ? (String) observableField.e() : null;
                        i5 = observableInt != null ? observableInt.b : 0;
                    } else {
                        i5 = 0;
                        str2 = null;
                    }
                    long j30 = j15 & 28;
                    if (j30 != 0) {
                        ObservableBoolean observableBoolean2 = zVar != null ? zVar.j2 : null;
                        R(2, observableBoolean2);
                        boolean z6 = observableBoolean2 != null ? observableBoolean2.b : false;
                        if (j30 != 0) {
                            j15 |= z6 ? 64L : 32L;
                        }
                        if (!z6) {
                            i14 = 8;
                        }
                    }
                } else {
                    i5 = 0;
                    str2 = null;
                }
                if ((j15 & 28) != 0) {
                    kotlin.jvm.internal.m.d((AppCompatImageView) this.z, i14);
                }
                if ((j15 & 27) != 0) {
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.M((AppCompatImageView) this.z, str2, Integer.valueOf(i5));
                    return;
                }
                return;
            case 14:
                synchronized (this) {
                    j16 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.item.e eVar3 = (in.swiggy.android.widget.rxcards.viewmodels.item.e) this.z;
                long j31 = j16 & 3;
                if (j31 == 0 || eVar3 == null) {
                    i6 = 0;
                    str3 = null;
                    iVar = null;
                } else {
                    String strR0 = eVar3.R0();
                    in.swiggy.android.widget.rxcards.viewmodels.item.i iVar3 = eVar3.Z;
                    int i17 = eVar3.A0;
                    i6 = eVar3.C0;
                    str3 = strR0;
                    i13 = i17;
                    iVar = iVar3;
                }
                if (j31 != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.U((ImageView) this.y, i13);
                    androidx.compose.foundation.text.contextmenu.internal.z.R((ImageView) this.y, i6);
                    com.google.android.play.core.splitinstall.l.K((ImageView) this.y, str3, BucketKey$BucketKeyValue.MODERATE_HIGH);
                    androidx.transition.h.S((ImageView) this.y, Haptic.Weak, iVar);
                    return;
                }
                return;
            case 15:
                synchronized (this) {
                    j17 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.rig.c cVar3 = (in.swiggy.android.widget.rxcards.viewmodels.rig.c) this.y;
                long j32 = j17 & 7;
                if (j32 == 0) {
                    i7 = iF6;
                    bVarA = null;
                } else {
                    ObservableField observableField3 = cVar3 != null ? cVar3.z : null;
                    R(0, observableField3);
                    iF6 = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
                    if ((j17 & 6) == 0 || cVar3 == null) {
                        i7 = iF6;
                        bVarA = null;
                    } else {
                        bVarA = cVar3.a();
                        i7 = iF6;
                    }
                }
                if ((j17 & 6) != 0) {
                    ((CompactMenuItem) this.z).setDataModel(bVarA);
                }
                if (j32 != 0) {
                    ((CompactMenuItem) this.z).setQuantity(i7);
                    return;
                }
                return;
            case 16:
                synchronized (this) {
                    j18 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.rig.d dVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.d) this.y;
                if ((j18 & 15) != 0) {
                    if ((j18 & 12) == 0 || dVar2 == null) {
                        bVarA2 = null;
                    } else {
                        boolean zU = h0.u(dVar2.b, dVar2.s, dVar2.x);
                        dVar2.N.f(zU);
                        bVarA2 = dVar2.a();
                        bVarA2.t = true;
                        bVarA2.u = Integer.valueOf(in.swiggy.dls.componentkit.e.dls_ck_dimen_148dp);
                        if (dVar2.P) {
                            String str4 = dVar2.S;
                            str4.getClass();
                            bVarA2.v = h0.A(str4, dVar2.Q, dVar2.R, zU, dVar2.M, false);
                        }
                    }
                    if ((j18 & 13) == 0) {
                        z2 = false;
                    } else {
                        ObservableBoolean observableBoolean3 = dVar2 != null ? dVar2.N : null;
                        R(0, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z2 = observableBoolean3.b;
                        } else {
                            z2 = false;
                        }
                    }
                    if ((j18 & 14) != 0) {
                        ObservableField observableField4 = dVar2 != null ? dVar2.z : null;
                        R(1, observableField4);
                        iF5 = z.F(observableField4 != null ? (Integer) observableField4.e() : null);
                    }
                    i8 = iF5;
                    bVar = bVarA2;
                } else {
                    i8 = 0;
                    z2 = false;
                    bVar = null;
                }
                if ((j18 & 12) != 0) {
                    ((CompactMenuItemV2) this.z).setDataModel(bVar);
                }
                if ((j18 & 14) != 0) {
                    ((CompactMenuItemV2) this.z).setQuantity(i8);
                }
                if ((j18 & 13) != 0) {
                    ((CompactMenuItemV2) this.z).setOfferUnLockedState(z2);
                    return;
                }
                return;
            case 17:
                synchronized (this) {
                    j19 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.rig.m mVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.m) this.z;
                long j33 = j19 & 7;
                if (j33 != 0) {
                    if ((j19 & 6) == 0 || mVar2 == null) {
                        lVar = null;
                        c0VarB = null;
                    } else {
                        lVar = (l) mVar2.F.getF87262a();
                        c0VarB = mVar2.b();
                    }
                    ObservableField observableField5 = mVar2 != null ? mVar2.B : null;
                    R(0, observableField5);
                    iF = z.F(observableField5 != null ? (Integer) observableField5.e() : null);
                } else {
                    iF = 0;
                    lVar = null;
                    c0VarB = null;
                }
                if ((j19 & 6) != 0) {
                    ((RecommendedDishFirstRevampedItemToing) this.y).setDataModel(c0VarB);
                    RecommendedDishFirstRevampedItemToing recommendedDishFirstRevampedItemToing = (RecommendedDishFirstRevampedItemToing) this.y;
                    recommendedDishFirstRevampedItemToing.getClass();
                    Float fValueOf = lVar != null ? Float.valueOf(lVar.f79671a) : null;
                    Float fValueOf2 = lVar != null ? Float.valueOf(lVar.f79672c) : null;
                    if (fValueOf != null && fValueOf2 != null) {
                        float fFloatValue = fValueOf.floatValue();
                        float fFloatValue2 = fValueOf2.floatValue();
                        View view = recommendedDishFirstRevampedItemToing.f80966a.f80637a;
                        view.getClass();
                        view.setPadding((int) fFloatValue, 0, (int) fFloatValue2, 0);
                    }
                }
                if (j33 != 0) {
                    ((RecommendedDishFirstRevampedItemToing) this.y).setQuantity(iF);
                    return;
                }
                return;
            case 18:
                synchronized (this) {
                    j20 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.rig.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.p) this.z;
                if ((j20 & 15) != 0) {
                    if ((j20 & 13) == 0) {
                        z3 = false;
                    } else {
                        ObservableBoolean observableBoolean4 = pVar != null ? pVar.p : null;
                        R(0, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z3 = observableBoolean4.b;
                        } else {
                            z3 = false;
                        }
                    }
                    if ((j20 & 12) == 0 || pVar == null) {
                        lVar2 = null;
                        c0VarF = null;
                    } else {
                        lVar2 = (l) pVar.G.getF87262a();
                        c0VarF = pVar.f();
                    }
                    if ((j20 & 14) != 0) {
                        ObservableField observableField6 = pVar != null ? pVar.C : null;
                        R(1, observableField6);
                        iF2 = z.F(observableField6 != null ? (Integer) observableField6.e() : null);
                    } else {
                        iF2 = 0;
                    }
                } else {
                    iF2 = 0;
                    z3 = false;
                    lVar2 = null;
                    c0VarF = null;
                }
                if ((12 & j20) != 0) {
                    ((RecommendedDishFirstRevampedItemToingV2) this.y).setDataModel(c0VarF);
                    RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) this.y;
                    recommendedDishFirstRevampedItemToingV2.getClass();
                    Float fValueOf3 = lVar2 != null ? Float.valueOf(lVar2.f79671a) : null;
                    Float fValueOf4 = lVar2 != null ? Float.valueOf(lVar2.f79672c) : null;
                    if (fValueOf3 != null && fValueOf4 != null) {
                        float fFloatValue3 = fValueOf3.floatValue();
                        float fFloatValue4 = fValueOf4.floatValue();
                        View view2 = recommendedDishFirstRevampedItemToingV2.f80983a.f80683a;
                        view2.getClass();
                        view2.setPadding((int) fFloatValue3, 0, (int) fFloatValue4, 0);
                    }
                }
                if ((j20 & 13) != 0) {
                    RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV3 = (RecommendedDishFirstRevampedItemToingV2) this.y;
                    recommendedDishFirstRevampedItemToingV3.getClass();
                    recommendedDishFirstRevampedItemToingV3.setPlayPriceComparisonStrip(z3);
                }
                if ((j20 & 14) != 0) {
                    ((RecommendedDishFirstRevampedItemToingV2) this.y).setQuantity(iF2);
                    return;
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    j21 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.rig.i iVar4 = (in.swiggy.android.widget.rxcards.viewmodels.rig.i) this.z;
                long j34 = j21 & 7;
                if (j34 == 0) {
                    jVar3 = null;
                } else {
                    ObservableField observableField7 = iVar4 != null ? iVar4.G : null;
                    R(0, observableField7);
                    iF4 = z.F(observableField7 != null ? (Integer) observableField7.e() : null);
                    if ((j21 & 6) == 0 || iVar4 == null) {
                        jVar3 = null;
                    } else {
                        jVar3 = iVar4.F;
                        if (jVar3 == null) {
                            Intrinsics.l("model");
                            throw null;
                        }
                    }
                }
                if (j34 != 0) {
                    ((HorizontalMenuItem) this.y).setQuantity(iF4);
                }
                if ((j21 & 6) != 0) {
                    ((HorizontalMenuItem) this.y).setDataModel(jVar3);
                    return;
                }
                return;
            case 20:
                synchronized (this) {
                    j22 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.rig.j jVar5 = (in.swiggy.android.widget.rxcards.viewmodels.rig.j) this.z;
                if ((j22 & 15) != 0) {
                    if ((j22 & 13) == 0) {
                        z4 = false;
                    } else {
                        ObservableBoolean observableBoolean5 = jVar5 != null ? jVar5.U : null;
                        R(0, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z4 = observableBoolean5.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j22 & 14) != 0) {
                        ObservableField observableField8 = jVar5 != null ? jVar5.G : null;
                        R(1, observableField8);
                        iF3 = z.F(observableField8 != null ? (Integer) observableField8.e() : null);
                    }
                    if ((j22 & 12) != 0 && jVar5 != null) {
                        jVar4 = jVar5.F;
                        if (jVar4 == null) {
                            Intrinsics.l("model");
                            throw null;
                        }
                    }
                    if ((j22 & 14) != 0) {
                        ((HorizontalMenuItemV2) this.y).setQuantity(iF3);
                    }
                    if ((j22 & 13) != 0) {
                        ((HorizontalMenuItemV2) this.y).setOfferUnLockedState(z4);
                    }
                    if ((j22 & 12) != 0) {
                        ((HorizontalMenuItemV2) this.y).setDataModel(jVar4);
                        return;
                    }
                    return;
                }
                z4 = false;
                jVar4 = null;
                if ((j22 & 14) != 0) {
                    ((HorizontalMenuItemV2) this.y).setQuantity(iF3);
                }
                if ((j22 & 13) != 0) {
                    ((HorizontalMenuItemV2) this.y).setOfferUnLockedState(z4);
                }
                if ((j22 & 12) != 0) {
                    ((HorizontalMenuItemV2) this.y).setDataModel(jVar4);
                    return;
                }
                return;
            case 21:
                Z();
                return;
            case 22:
                a0();
                return;
            case 23:
                c0();
                return;
            case 24:
                d0();
                return;
            case 25:
                e0();
                return;
            case 26:
                f0();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                i0();
                return;
            case 28:
                j0();
                return;
            default:
                synchronized (this) {
                    j23 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.instamart.item.grid.viewModel.z zVar2 = (in.swiggy.android.widget.instamart.item.grid.viewModel.z) this.z;
                if ((j23 & 15) != 0) {
                    if ((j23 & 13) == 0) {
                        mVar = null;
                    } else {
                        ObservableField observableField9 = zVar2 != null ? zVar2.K : null;
                        R(0, observableField9);
                        if (observableField9 != null) {
                            mVar = (in.swiggy.dls.im.componentkit.items.m) observableField9.e();
                        } else {
                            mVar = null;
                        }
                    }
                    if ((j23 & 12) == 0 || zVar2 == null) {
                        vVar2 = null;
                        mVarK1 = null;
                    } else {
                        vVar2 = new v(zVar2, i11);
                        mVarK1 = zVar2.K1();
                    }
                    if ((j23 & 14) != 0) {
                        ObservableInt observableInt6 = zVar2 != null ? zVar2.q : null;
                        R(1, observableInt6);
                        if (observableInt6 != null) {
                            i12 = observableInt6.b;
                        }
                    }
                    i9 = i12;
                    vVar = vVar2;
                } else {
                    i9 = 0;
                    vVar = null;
                    mVar = null;
                    mVarK1 = null;
                }
                if ((12 & j23) != 0) {
                    ((FestiveYGTIComponentV2PriceFirst) this.y).setOnClickListener(vVar);
                    ((FestiveYGTIComponentV2PriceFirst) this.y).setDataModel(mVarK1);
                }
                if ((j23 & 14) != 0) {
                    ((FestiveYGTIComponentV2PriceFirst) this.y).setQuantity(i9);
                }
                if ((j23 & 13) != 0) {
                    ((FestiveYGTIComponentV2PriceFirst) this.y).setUpdatedDataModel(mVar);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            case 26:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th28) {
                        throw th28;
                    }
                }
            case 28:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th29) {
                        throw th29;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th30) {
                        throw th30;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 26:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 28:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
        }
    }
}
