package in.swiggy.android.track.databinding;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.discovery.usecases.z0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurant;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.widget.clustercard.itemwidget.ItemPassClusterCardComponent;
import in.swiggy.android.widget.instamart.item.component.OpenItemV3CrossSellComponent;
import in.swiggy.android.widget.instamart.item.grid.viewModel.b2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.d1;
import in.swiggy.android.widget.primaryfilters.vegmode.DiscoveryVegToggle;
import in.swiggy.android.widget.primaryfilters.vegmode.VegModeState;
import in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui.NearbyRxCardListingItem;
import in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui.NearbyRxCardViewAllItem;
import in.swiggy.android.widget_item_dinersone_restaurant.view.DineoutRestaurantListingItemV2;
import in.swiggy.android.widget_item_dinersone_restaurant.view.featured.ui.FeaturedDineoutRXListingItem;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItem;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItemValueOffer;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import in.swiggy.dls.componentkit.restaurantcollection.RestaurantCollectionItem;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestoNetworkState;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class l0 extends androidx.databinding.z {
    public Object A;
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(androidx.databinding.g gVar, View view, int i2) {
        super(3, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
                ImageView imageView = (ImageView) objArrX[1];
                DlsTextView dlsTextView = (DlsTextView) objArrX[2];
                super(0, view, gVar);
                this.y = imageView;
                this.z = dlsTextView;
                this.x = -1L;
                imageView.setTag(null);
                dlsTextView.setTag(null);
                ((LinearLayout) objArrX[0]).setTag(null);
                K(view);
                t();
                return;
            case 2:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 2, null, null);
                RecyclerView recyclerView = (RecyclerView) objArrX2[1];
                super(3, view, gVar);
                this.y = recyclerView;
                this.x = -1L;
                recyclerView.setTag(null);
                LinearLayout linearLayout = (LinearLayout) objArrX2[0];
                this.A = linearLayout;
                linearLayout.setTag(null);
                K(view);
                t();
                return;
            case 3:
                Object[] objArrX3 = androidx.databinding.z.x(gVar, view, 7, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX3[0];
                this.z = shimmerFrameLayout;
                shimmerFrameLayout.setTag(null);
                ((LinearLayout) objArrX3[1]).setTag(null);
                Object obj = objArrX3[3];
                if (obj != null) {
                    in.swiggy.android.clusterwidget.databinding.a.c((View) obj);
                }
                Object obj2 = objArrX3[4];
                if (obj2 != null) {
                    in.swiggy.android.clusterwidget.databinding.a.c((View) obj2);
                }
                Object obj3 = objArrX3[5];
                if (obj3 != null) {
                    in.swiggy.android.clusterwidget.databinding.a.c((View) obj3);
                }
                FrameLayout frameLayout = (FrameLayout) objArrX3[2];
                this.A = frameLayout;
                frameLayout.setTag(null);
                Object obj4 = objArrX3[6];
                if (obj4 != null) {
                    View view2 = (View) obj4;
                    int i3 = in.swiggy.android.widget.clustercard.x.subtitle_line;
                    if (com.facebook.appevents.c.u(view2, i3) != null) {
                        i3 = in.swiggy.android.widget.clustercard.x.title_line_one;
                        if (com.facebook.appevents.c.u(view2, i3) != null) {
                            i3 = in.swiggy.android.widget.clustercard.x.title_line_two;
                            if (com.facebook.appevents.c.u(view2, i3) != null) {
                            }
                        }
                    }
                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i3)));
                    throw null;
                }
                K(view);
                t();
                return;
            case 4:
                Object[] objArrX4 = androidx.databinding.z.x(gVar, view, 2, null, null);
                ItemPassClusterCardComponent itemPassClusterCardComponent = (ItemPassClusterCardComponent) objArrX4[1];
                super(1, view, gVar);
                this.y = itemPassClusterCardComponent;
                this.x = -1L;
                itemPassClusterCardComponent.setTag(null);
                MaterialCardView materialCardView = (MaterialCardView) objArrX4[0];
                this.A = materialCardView;
                materialCardView.setTag(null);
                K(view);
                t();
                return;
            case 5:
                Object[] objArrX5 = androidx.databinding.z.x(gVar, view, 2, null, null);
                RestaurantCollectionItem restaurantCollectionItem = (RestaurantCollectionItem) objArrX5[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX5[0];
                super(1, view, gVar);
                this.y = restaurantCollectionItem;
                this.z = constraintLayout;
                this.x = -1L;
                restaurantCollectionItem.setTag(null);
                constraintLayout.setTag(null);
                K(view);
                t();
                return;
            case 6:
                Object[] objArrX6 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(6, view, gVar);
                this.x = -1L;
                RestaurantCardItem restaurantCardItem = (RestaurantCardItem) objArrX6[0];
                this.z = restaurantCardItem;
                restaurantCardItem.setTag(null);
                K(view);
                t();
                return;
            case 7:
                Object[] objArrX7 = androidx.databinding.z.x(gVar, view, 2, null, null);
                super(0, view, gVar);
                this.x = -1L;
                FrameLayout frameLayout2 = (FrameLayout) objArrX7[0];
                this.z = frameLayout2;
                frameLayout2.setTag(null);
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX7[1];
                this.A = appCompatImageView;
                appCompatImageView.setTag(null);
                K(view);
                t();
                return;
            case 8:
                OpenItemV3CrossSellComponent openItemV3CrossSellComponent = (OpenItemV3CrossSellComponent) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(4, view, gVar);
                this.y = openItemV3CrossSellComponent;
                this.x = -1L;
                openItemV3CrossSellComponent.setTag(null);
                K(view);
                t();
                return;
            case 9:
                Object[] objArrX8 = androidx.databinding.z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView2 = (DlsTextView) objArrX8[1];
                DlsTextView dlsTextView3 = (DlsTextView) objArrX8[2];
                super(0, view, gVar);
                this.y = dlsTextView2;
                this.z = dlsTextView3;
                this.x = -1L;
                dlsTextView2.setTag(null);
                ((ConstraintLayout) objArrX8[0]).setTag(null);
                dlsTextView3.setTag(null);
                K(view);
                t();
                return;
            case 10:
                FeaturedDineoutRXListingItem featuredDineoutRXListingItem = (FeaturedDineoutRXListingItem) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = featuredDineoutRXListingItem;
                this.x = -1L;
                featuredDineoutRXListingItem.setTag(null);
                K(view);
                this.A = new in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a(this);
                t();
                return;
            case 11:
                DineoutRestaurantListingItemV2 dineoutRestaurantListingItemV2 = (DineoutRestaurantListingItemV2) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(5, view, gVar);
                this.y = dineoutRestaurantListingItemV2;
                this.x = -1L;
                dineoutRestaurantListingItemV2.setTag(null);
                K(view);
                this.A = new in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a(this);
                t();
                return;
            case 12:
                Object[] objArrX9 = androidx.databinding.z.x(gVar, view, 3, null, null);
                NearbyRxCardListingItem nearbyRxCardListingItem = (NearbyRxCardListingItem) objArrX9[1];
                NearbyRxCardViewAllItem nearbyRxCardViewAllItem = (NearbyRxCardViewAllItem) objArrX9[2];
                super(2, view, gVar);
                this.y = nearbyRxCardListingItem;
                this.z = nearbyRxCardViewAllItem;
                this.x = -1L;
                ((ConstraintLayout) objArrX9[0]).setTag(null);
                nearbyRxCardListingItem.setTag(null);
                nearbyRxCardViewAllItem.setTag(null);
                K(view);
                t();
                return;
            case 13:
                RecommendedMenuItem recommendedMenuItem = (RecommendedMenuItem) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = recommendedMenuItem;
                this.x = -1L;
                recommendedMenuItem.setTag((Object) null);
                K(view);
                t();
                return;
            case 14:
                RecommendedMenuItemValueOffer recommendedMenuItemValueOffer = (RecommendedMenuItemValueOffer) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = recommendedMenuItemValueOffer;
                this.x = -1L;
                recommendedMenuItemValueOffer.setTag((Object) null);
                K(view);
                t();
                return;
            case 15:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(1, view, gVar);
                this.y = dLSLottieAnimationView;
                this.x = -1L;
                dLSLottieAnimationView.setTag(null);
                K(view);
                t();
                return;
            case 16:
                Object[] objArrX10 = androidx.databinding.z.x(gVar, view, 3, null, null);
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX10[1];
                FrameLayout frameLayout3 = (FrameLayout) objArrX10[0];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX10[2];
                super(6, view, gVar);
                this.y = dLSLottieAnimationView2;
                this.z = appCompatImageView2;
                this.x = -1L;
                dLSLottieAnimationView2.setTag(null);
                frameLayout3.setTag(null);
                appCompatImageView2.setTag(null);
                K(view);
                t();
                return;
            case 17:
                DiscoveryVegToggle discoveryVegToggle = (DiscoveryVegToggle) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = discoveryVegToggle;
                this.x = -1L;
                discoveryVegToggle.setTag(null);
                K(view);
                t();
                return;
            default:
                ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                this.y = exoPlayerCustomVideoView;
                this.x = -1L;
                exoPlayerCustomVideoView.setTag(null);
                K(view);
                t();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        int iIntValue;
        int i2;
        boolean z;
        int i3;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVarV0;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants;
        boolean z2;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget_item_dinersone_restaurant.n nVar = (in.swiggy.android.widget_item_dinersone_restaurant.n) this.z;
        if ((127 & j2) != 0) {
            if ((j2 & 96) == 0 || nVar == null) {
                iIntValue = 0;
                aVarV0 = null;
            } else {
                iIntValue = ((Number) nVar.T.getF87262a()).intValue();
                aVarV0 = nVar.V0();
            }
            if ((j2 & 97) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = nVar != null ? nVar.E : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 98) != 0) {
                ObservableField observableField2 = nVar != null ? nVar.z : null;
                j4 = 112;
                R(1, observableField2);
                lifeCycleVideoViewConstants = observableField2 != null ? (LifeCycleVideoViewConstants) observableField2.e() : null;
                if ((j2 & 100) == 0) {
                    i3 = 0;
                } else {
                    if (nVar != null) {
                        observableInt2 = nVar.y1;
                    } else {
                        observableInt2 = null;
                    }
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                        i3 = observableInt2.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & 104) != 0) {
                    if (nVar != null) {
                        observableInt = nVar.x1;
                    } else {
                        observableInt = null;
                    }
                    j3 = 104;
                    R(3, observableInt);
                    int i4 = observableInt != null ? observableInt.b : 0;
                    if ((j2 & j4) == 0) {
                        exoPlayerCustomVideoModel = null;
                    } else {
                        if (nVar != null) {
                            observableField = nVar.y;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                        } else {
                            exoPlayerCustomVideoModel = null;
                        }
                    }
                    z = z2;
                    i2 = i4;
                } else {
                    j3 = 104;
                }
                if ((j2 & j4) == 0) {
                    exoPlayerCustomVideoModel = null;
                } else {
                    if (nVar != null) {
                        observableField = nVar.y;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                    } else {
                        exoPlayerCustomVideoModel = null;
                    }
                }
                z = z2;
                i2 = i4;
            } else {
                j4 = 112;
            }
            if ((j2 & 100) == 0) {
                i3 = 0;
            } else {
                if (nVar != null) {
                    observableInt2 = nVar.y1;
                } else {
                    observableInt2 = null;
                }
                R(2, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 104) != 0) {
                if (nVar != null) {
                    observableInt = nVar.x1;
                } else {
                    observableInt = null;
                }
                j3 = 104;
                R(3, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & j4) == 0) {
                    exoPlayerCustomVideoModel = null;
                } else {
                    if (nVar != null) {
                        observableField = nVar.y;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                    } else {
                        exoPlayerCustomVideoModel = null;
                    }
                }
                z = z2;
                i2 = i4;
            } else {
                j3 = 104;
            }
            if ((j2 & j4) == 0) {
                exoPlayerCustomVideoModel = null;
            } else {
                if (nVar != null) {
                    observableField = nVar.y;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    exoPlayerCustomVideoModel = (ExoPlayerCustomVideoModel) observableField.e();
                } else {
                    exoPlayerCustomVideoModel = null;
                }
            }
            z = z2;
            i2 = i4;
        } else {
            j3 = 104;
            j4 = 112;
            iIntValue = 0;
            i2 = 0;
            z = false;
            i3 = 0;
            aVarV0 = null;
            exoPlayerCustomVideoModel = null;
            lifeCycleVideoViewConstants = null;
        }
        if ((j2 & 64) != 0) {
            com.facebook.appevents.c.o0((DineoutRestaurantListingItemV2) this.y, (in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a) this.A);
        }
        if ((j2 & 96) != 0) {
            ((DineoutRestaurantListingItemV2) this.y).setDataModel(aVarV0);
            ((DineoutRestaurantListingItemV2) this.y).setCardContainerMarginHorizontal(iIntValue);
            ((DineoutRestaurantListingItemV2) this.y).setTooltipViewModel(nVar);
        }
        if ((j2 & 100) != 0) {
            com.facebook.appevents.c.l0((DineoutRestaurantListingItemV2) this.y, i3);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.k0((DineoutRestaurantListingItemV2) this.y, i2);
        }
        if ((j2 & 97) != 0) {
            ((DineoutRestaurantListingItemV2) this.y).setFavorite(z);
        }
        if ((j2 & j4) != 0) {
            ((DineoutRestaurantListingItemV2) this.y).setExoPlayerCustomVideoModel(exoPlayerCustomVideoModel);
        }
        if ((j2 & 98) != 0) {
            ((DineoutRestaurantListingItemV2) this.y).setOnExoPlayerCustomVideoViewStateChanged(lifeCycleVideoViewConstants);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    private final void a0() {
        long j2;
        long j3;
        boolean z;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget_item_dinersone_restaurant.t tVar = (in.swiggy.android.widget_item_dinersone_restaurant.t) this.A;
        boolean z2 = false;
        in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVar = null;
        if ((15 & j2) != 0) {
            in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model.a aVarV0 = ((j2 & 12) == 0 || tVar == null) ? null : tVar.V0();
            if ((j2 & 13) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = tVar != null ? tVar.Y : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableBoolean observableBoolean2 = tVar != null ? tVar.E : null;
                j3 = 0;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
            } else {
                j3 = 0;
            }
            aVar = aVarV0;
        } else {
            j3 = 0;
            z = false;
        }
        if ((j2 & 12) != j3) {
            ((NearbyRxCardListingItem) this.y).setDataModel(aVar);
            ((NearbyRxCardListingItem) this.y).setViewModel(tVar);
            ((NearbyRxCardViewAllItem) this.z).setDataModel(aVar);
            ((NearbyRxCardViewAllItem) this.z).setViewModel(tVar);
        }
        if ((j2 & 14) != j3) {
            ((NearbyRxCardListingItem) this.y).setFavorite(z2);
        }
        if ((j2 & 13) != j3) {
            com.facebook.appevents.c.z0((NearbyRxCardViewAllItem) this.z, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    private final void c0() {
        long j2;
        long j3;
        long j4;
        int i2;
        in.swiggy.dls.componentkit.menuitem.c0 c0Var;
        in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar;
        String str;
        int iB;
        ObservableField observableFieldY0;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widgetitem.dishfirst.o oVar = (in.swiggy.android.widgetitem.dishfirst.o) this.z;
        int i3 = 0;
        in.swiggy.dls.componentkit.menuitem.c0 c0Var2 = null;
        if ((31 & j2) != 0) {
            j3 = 0;
            int i4 = 1;
            if ((j2 & 24) == 0 || oVar == null) {
                iB = 0;
                aVar = null;
            } else {
                aVar = (in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a) this.A;
                if (aVar == null) {
                    aVar = new in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a(i4);
                    this.A = aVar;
                }
                aVar.b = oVar;
                if (!oVar.z1() || (iB = oVar.Q.b) <= 0) {
                    iB = oVar.b();
                }
            }
            if ((j2 & 25) != 0) {
                j4 = 28;
                ObservableField observableField = oVar != null ? oVar.p0 : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                }
                if ((j2 & 26) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.W1;
                    } else {
                        observableInt = null;
                    }
                    R(1, observableInt);
                    if (observableInt != null) {
                        i3 = observableInt.b;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        observableFieldY0 = oVar.Y0();
                    } else {
                        observableFieldY0 = null;
                    }
                    R(2, observableFieldY0);
                    if (observableFieldY0 != null) {
                        c0Var2 = (in.swiggy.dls.componentkit.menuitem.c0) observableFieldY0.e();
                    }
                }
                i2 = i3;
                c0Var = c0Var2;
                i3 = iB;
            } else {
                j4 = 28;
            }
            str = null;
            if ((j2 & 26) != 0) {
                if (oVar != null) {
                    observableInt = oVar.W1;
                } else {
                    observableInt = null;
                }
                R(1, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            }
            if ((j2 & j4) != 0) {
                if (oVar != null) {
                    observableFieldY0 = oVar.Y0();
                } else {
                    observableFieldY0 = null;
                }
                R(2, observableFieldY0);
                if (observableFieldY0 != null) {
                    c0Var2 = (in.swiggy.dls.componentkit.menuitem.c0) observableFieldY0.e();
                }
            }
            i2 = i3;
            c0Var = c0Var2;
            i3 = iB;
        } else {
            j3 = 0;
            j4 = 28;
            i2 = 0;
            c0Var = null;
            aVar = null;
            str = null;
        }
        if ((24 & j2) != j3) {
            com.facebook.appevents.c.k0((RecommendedMenuItem) this.y, i3);
            com.facebook.appevents.c.o0((RecommendedMenuItem) this.y, aVar);
        }
        if ((j2 & j4) != j3) {
            ((RecommendedMenuItem) this.y).setDataModel(c0Var);
        }
        if ((j2 & 25) != j3) {
            ((RecommendedMenuItem) this.y).l(str);
        }
        if ((j2 & 26) != j3) {
            ((RecommendedMenuItem) this.y).setQuantity(i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    private final void d0() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int i2;
        in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar;
        in.swiggy.dls.componentkit.menuitem.c0 c0Var;
        int iB;
        ObservableBoolean observableBoolean;
        ObservableField observableFieldY0;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widgetitem.dishfirst.p pVar = (in.swiggy.android.widgetitem.dishfirst.p) this.z;
        int i3 = 0;
        z = false;
        boolean z2 = false;
        if ((31 & j2) != 0) {
            j3 = 0;
            int i4 = 2;
            if ((j2 & 24) == 0 || pVar == null) {
                iB = 0;
                aVar = null;
            } else {
                aVar = (in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a) this.A;
                if (aVar == null) {
                    aVar = new in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a(i4);
                    this.A = aVar;
                }
                aVar.b = pVar;
                iB = pVar.b();
            }
            if ((j2 & 25) != 0) {
                j5 = 28;
                ObservableInt observableInt = pVar != null ? pVar.W1 : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
                if ((j2 & 26) != 0) {
                    if (pVar != null) {
                        observableFieldY0 = pVar.Y0();
                    } else {
                        observableFieldY0 = null;
                    }
                    j4 = 26;
                    R(1, observableFieldY0);
                    if (observableFieldY0 != null) {
                        c0Var = (in.swiggy.dls.componentkit.menuitem.c0) observableFieldY0.e();
                    }
                    if ((j2 & j5) != 0) {
                        if (pVar != null) {
                            observableBoolean = pVar.a2.f79511e;
                        } else {
                            observableBoolean = null;
                        }
                        R(2, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                        }
                    }
                    z = z2;
                    i3 = iB;
                } else {
                    j4 = 26;
                }
                c0Var = null;
                if ((j2 & j5) != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.a2.f79511e;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    }
                }
                z = z2;
                i3 = iB;
            } else {
                j5 = 28;
            }
            i2 = 0;
            if ((j2 & 26) != 0) {
                if (pVar != null) {
                    observableFieldY0 = pVar.Y0();
                } else {
                    observableFieldY0 = null;
                }
                j4 = 26;
                R(1, observableFieldY0);
                if (observableFieldY0 != null) {
                    c0Var = (in.swiggy.dls.componentkit.menuitem.c0) observableFieldY0.e();
                }
                if ((j2 & j5) != 0) {
                    if (pVar != null) {
                        observableBoolean = pVar.a2.f79511e;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    }
                }
                z = z2;
                i3 = iB;
            } else {
                j4 = 26;
            }
            c0Var = null;
            if ((j2 & j5) != 0) {
                if (pVar != null) {
                    observableBoolean = pVar.a2.f79511e;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                }
            }
            z = z2;
            i3 = iB;
        } else {
            j3 = 0;
            j4 = 26;
            j5 = 28;
            z = false;
            i2 = 0;
            aVar = null;
            c0Var = null;
        }
        if ((j2 & 24) != j3) {
            com.facebook.appevents.c.k0((RecommendedMenuItemValueOffer) this.y, i3);
            com.facebook.appevents.c.o0((RecommendedMenuItemValueOffer) this.y, aVar);
        }
        if ((j2 & j4) != j3) {
            ((RecommendedMenuItemValueOffer) this.y).setDataModel(c0Var);
        }
        if ((j2 & j5) != j3) {
            ((RecommendedMenuItemValueOffer) this.y).setOfferUnLockedState(z);
        }
        if ((j2 & 25) != j3) {
            ((RecommendedMenuItemValueOffer) this.y).setQuantity(i2);
        }
    }

    private final void e0() {
        long j2;
        long j3;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        in.swiggy.android.widget.instamart.item.component.carousel.b bVar;
        String str2;
        String str3;
        Drawable drawable;
        String str4;
        in.swiggy.android.widget.grid.dish.first.compose.j0 j0Var;
        String str5;
        in.swiggy.android.widget.instamart.item.component.carousel.b bVar2;
        int i6;
        in.swiggy.android.widget.grid.dish.first.compose.j0 j0Var2;
        Drawable drawable2;
        int i7;
        String str6;
        int i8;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.widget.multisizemxn.item.g gVar = (in.swiggy.android.widget.multisizemxn.item.g) this.z;
        Boolean bool = (Boolean) this.A;
        long j4 = 11 & j2;
        long j5 = 10;
        if (j4 != 0) {
            if ((j2 & 10) == 0 || gVar == null) {
                str5 = null;
                bVar2 = null;
                str = null;
                i6 = 0;
                j0Var2 = null;
                drawable2 = null;
                i7 = 0;
                i3 = 0;
                str6 = null;
                str2 = null;
                i8 = 0;
            } else {
                i3 = gVar.q;
                str6 = gVar.t;
                str2 = gVar.v;
                i8 = gVar.x;
                bVar2 = gVar.z;
                str = gVar.w;
                i6 = gVar.r;
                j0Var2 = gVar.E;
                i7 = gVar.y;
                drawable2 = (Drawable) gVar.s.getF87262a();
                str5 = gVar.n;
            }
            ObservableBoolean observableBoolean = gVar != null ? gVar.u : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            str4 = str5;
            j0Var = j0Var2;
            drawable = drawable2;
            i4 = i7;
            str3 = str6;
            i5 = i8;
            bVar = bVar2;
            i2 = i6;
        } else {
            j2 = j2;
            j3 = 0;
            j5 = 10;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            str = null;
            bVar = null;
            str2 = null;
            str3 = null;
            drawable = null;
            str4 = null;
            j0Var = null;
        }
        if ((j2 & 12) != j3) {
            kotlin.jvm.internal.m.e((DLSLottieAnimationView) this.y, bool);
        }
        if ((j2 & j5) != j3) {
            com.facebook.appevents.c.k0((DLSLottieAnimationView) this.y, i2);
            com.facebook.appevents.c.l0((DLSLottieAnimationView) this.y, i3);
            DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) this.y;
            dLSLottieAnimationView.getClass();
            bVar.getClass();
            dLSLottieAnimationView.f13953e.b.addUpdateListener(bVar);
            in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.y, str3, i4, i5, drawable, str4, j0Var, null, null, null, null, Boolean.FALSE);
            com.facebook.appevents.c.W((DLSLottieAnimationView) this.y, str, null, null, null, null);
            if (androidx.databinding.z.p >= 4) {
                ((DLSLottieAnimationView) this.y).setContentDescription(str2);
            }
        }
        if (j4 != 0) {
            ((DLSLottieAnimationView) this.y).setIsInForeground(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0167  */
    /* JADX WARN: Code duplicated, block: B:61:0x0170  */
    /* JADX WARN: Code duplicated, block: B:64:0x017b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
    /* JADX WARN: Code duplicated, block: B:69:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x018d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0190  */
    /* JADX WARN: Code duplicated, block: B:74:0x0197  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:94:0x0212  */
    private final void f0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        float f3;
        long j7;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        Map map;
        String str;
        in.swiggy.android.commonsui.utils.dls.j jVar;
        int i3;
        String str2;
        Map map2;
        String str3;
        in.swiggy.android.widget.grid.dish.first.compose.j0 j0Var;
        String str4;
        String str5;
        Map map3;
        String str6;
        Drawable drawable;
        Uri uri;
        Boolean bool;
        in.swiggy.android.widget.multisizemxn.item.m mVar;
        in.swiggy.android.widget.multisizemxn.item.p pVar;
        in.swiggy.android.widget.multisizemxn.item.b bVar;
        BusinessLine businessLine;
        int i4;
        boolean z5;
        int i5;
        Map map4;
        in.swiggy.android.commonsui.utils.dls.j jVar2;
        String str7;
        in.swiggy.android.widget.grid.dish.first.compose.j0 j0Var2;
        Map map5;
        Boolean bool2;
        in.swiggy.android.widget.multisizemxn.item.p pVar2;
        BusinessLine businessLine2;
        float f4;
        long j8;
        int i6;
        String str8;
        String str9;
        in.swiggy.android.widget.multisizemxn.item.m mVar2;
        Uri uri2;
        String str10;
        int i7;
        boolean z6;
        Boolean bool3;
        in.swiggy.android.widget.multisizemxn.item.p pVar3;
        boolean z7;
        String str11;
        in.swiggy.android.widget.grid.dish.first.compose.j0 j0Var3;
        String str12;
        int i8;
        in.swiggy.android.widget.multisizemxn.item.b bVar2;
        boolean zBooleanValue;
        int i9;
        Drawable drawable2;
        String str13;
        boolean z8;
        Map map6;
        Map map7;
        BusinessLine businessLine3;
        in.swiggy.android.commonsui.utils.dls.j jVar3;
        ObservableBoolean observableBoolean;
        boolean z9;
        Map map8;
        Map map9;
        ObservableField observableField;
        int i10;
        ObservableField observableField2;
        ObservableBoolean observableBoolean2;
        boolean z10;
        ObservableField observableField3;
        in.swiggy.android.widget.multisizemxn.view.f fVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget.multisizemxn.item.r rVar = (in.swiggy.android.widget.multisizemxn.item.r) this.A;
        long j9 = 255 & j2;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            if ((j2 & 192) != 0) {
                if (rVar != null) {
                    i6 = rVar.u;
                    i2 = rVar.t;
                    j3 = 200;
                    str8 = rVar.N;
                    fVar = rVar.f75990l;
                    j4 = 224;
                    str9 = rVar.H;
                    mVar2 = (in.swiggy.android.widget.multisizemxn.item.m) rVar.U.getF87262a();
                    j5 = 193;
                    j8 = rVar.K;
                    j6 = 196;
                    uri2 = rVar.J;
                    str10 = rVar.O;
                } else {
                    j3 = 200;
                    j4 = 224;
                    j5 = 193;
                    j6 = 196;
                    j8 = 0;
                    i2 = 0;
                    i6 = 0;
                    str8 = null;
                    fVar = null;
                    str9 = null;
                    mVar2 = null;
                    uri2 = null;
                    str10 = null;
                }
                if (fVar != null) {
                    float f6 = fVar.b;
                    f4 = fVar.f76010a;
                    f5 = f6;
                } else {
                    f4 = 0.0f;
                }
            } else {
                j3 = 200;
                j4 = 224;
                j5 = 193;
                j6 = 196;
                f4 = 0.0f;
                j8 = 0;
                i2 = 0;
                i6 = 0;
                str8 = null;
                str9 = null;
                mVar2 = null;
                uri2 = null;
                str10 = null;
            }
            if ((j2 & 208) != 0) {
                if (rVar != null) {
                    pVar3 = rVar.G;
                    i7 = 1;
                    observableField3 = rVar.E;
                    z10 = rVar.v;
                } else {
                    i7 = 1;
                    z10 = false;
                    pVar3 = null;
                    observableField3 = null;
                }
                R(4, observableField3);
                bool3 = observableField3 != null ? (Boolean) observableField3.e() : null;
                z6 = !z10;
            } else {
                j2 = j2;
                i7 = 1;
                z6 = false;
                bool3 = null;
                pVar3 = null;
            }
            if ((j2 & j6) != 0) {
                if (rVar != null) {
                    in.swiggy.android.widget.grid.dish.first.compose.j0 j0Var4 = rVar.V;
                    ObservableBoolean observableBoolean3 = rVar.y;
                    str12 = rVar.B;
                    i8 = rVar.Q;
                    bVar2 = rVar.M;
                    zBooleanValue = ((Boolean) rVar.C.getF87262a()).booleanValue();
                    i9 = rVar.P;
                    drawable2 = (Drawable) rVar.A.getF87262a();
                    str13 = "StaggeredLottieItemViewModel";
                    str11 = rVar.D;
                    observableBoolean2 = observableBoolean3;
                    j0Var3 = j0Var4;
                } else {
                    observableBoolean2 = null;
                    str11 = null;
                    j0Var3 = null;
                    str12 = null;
                    i8 = 0;
                    bVar2 = null;
                    zBooleanValue = false;
                    i9 = 0;
                    drawable2 = null;
                    str13 = null;
                }
                bool = bool3;
                R(2, observableBoolean2);
                z7 = observableBoolean2 != null ? observableBoolean2.b : false;
            } else {
                z6 = z6;
                bool = bool3;
                z7 = false;
                str11 = null;
                j0Var3 = null;
                str12 = null;
                i8 = 0;
                bVar2 = null;
                zBooleanValue = false;
                i9 = 0;
                drawable2 = null;
                str13 = null;
            }
            if ((j2 & 227) != 0) {
                in.swiggy.android.widget.multisizemxn.item.d dVar = rVar != null ? (in.swiggy.android.widget.multisizemxn.item.d) rVar.F.getF87262a() : null;
                if ((j2 & j5) != 0) {
                    z8 = z7;
                    ObservableField observableField4 = dVar != null ? dVar.f75925k : null;
                    pVar = pVar3;
                    R(0, observableField4);
                    map8 = observableField4 != null ? (Map) observableField4.e() : null;
                    if ((j2 & 194) != 0) {
                        if (dVar != null) {
                            observableField2 = dVar.f75924j;
                            i10 = i7;
                        } else {
                            i10 = i7;
                            observableField2 = null;
                        }
                        R(i10, observableField2);
                        map9 = observableField2 != null ? (Map) observableField2.e() : null;
                        if ((j2 & j4) != 0) {
                            if (dVar != null) {
                                observableField = dVar.f75923i;
                            } else {
                                observableField = null;
                            }
                            R(5, observableField);
                            if (observableField != null) {
                                map7 = (Map) observableField.e();
                                map6 = map9;
                                map3 = map8;
                            }
                            if ((j2 & 194) != 0 || rVar == null) {
                                businessLine3 = null;
                                jVar3 = null;
                            } else {
                                BusinessLine businessLine4 = rVar.r;
                                jVar3 = rVar.s;
                                businessLine3 = businessLine4;
                            }
                            if ((j2 & j3) != 0) {
                                if (rVar != null) {
                                    observableBoolean = rVar.L;
                                } else {
                                    observableBoolean = null;
                                }
                                businessLine = businessLine3;
                                R(3, observableBoolean);
                                if (observableBoolean != null) {
                                    z9 = observableBoolean.b;
                                } else {
                                    z9 = false;
                                }
                                str5 = str12;
                                i4 = i8;
                                z5 = zBooleanValue;
                                i5 = i9;
                                drawable = drawable2;
                                uri = uri2;
                                f3 = f5;
                                map2 = map7;
                                str4 = str11;
                                j0Var = j0Var3;
                                z4 = !z9;
                                str6 = str9;
                                z2 = z8;
                                i3 = i6;
                                mVar = mVar2;
                                map = map6;
                                z3 = z9;
                                z = z6;
                                f2 = f4;
                                jVar = jVar3;
                                bVar = bVar2;
                                j7 = j8;
                                str2 = str8;
                                str = str10;
                                str3 = str13;
                            } else {
                                businessLine = businessLine3;
                                z = z6;
                                str5 = str12;
                                i4 = i8;
                                z5 = zBooleanValue;
                                i5 = i9;
                                drawable = drawable2;
                                z2 = z8;
                                f2 = f4;
                                mVar = mVar2;
                                uri = uri2;
                                f3 = f5;
                                jVar = jVar3;
                                map2 = map7;
                                str4 = str11;
                                j0Var = j0Var3;
                                bVar = bVar2;
                                z4 = false;
                                str6 = str9;
                                j7 = j8;
                                i3 = i6;
                                str2 = str8;
                                str = str10;
                                str3 = str13;
                                map = map6;
                                z3 = false;
                            }
                        }
                        map6 = map9;
                        map3 = map8;
                    } else {
                        map8 = map8;
                    }
                    if ((j2 & j4) != 0) {
                        if (dVar != null) {
                            observableField = dVar.f75923i;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            map7 = (Map) observableField.e();
                            map6 = map9;
                            map3 = map8;
                        }
                        if ((j2 & 194) != 0) {
                            businessLine3 = null;
                            jVar3 = null;
                        } else {
                            businessLine3 = null;
                            jVar3 = null;
                        }
                        if ((j2 & j3) != 0) {
                            if (rVar != null) {
                                observableBoolean = rVar.L;
                            } else {
                                observableBoolean = null;
                            }
                            businessLine = businessLine3;
                            R(3, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            } else {
                                z9 = false;
                            }
                            str5 = str12;
                            i4 = i8;
                            z5 = zBooleanValue;
                            i5 = i9;
                            drawable = drawable2;
                            uri = uri2;
                            f3 = f5;
                            map2 = map7;
                            str4 = str11;
                            j0Var = j0Var3;
                            z4 = !z9;
                            str6 = str9;
                            z2 = z8;
                            i3 = i6;
                            mVar = mVar2;
                            map = map6;
                            z3 = z9;
                            z = z6;
                            f2 = f4;
                            jVar = jVar3;
                            bVar = bVar2;
                            j7 = j8;
                            str2 = str8;
                            str = str10;
                            str3 = str13;
                        } else {
                            businessLine = businessLine3;
                            z = z6;
                            str5 = str12;
                            i4 = i8;
                            z5 = zBooleanValue;
                            i5 = i9;
                            drawable = drawable2;
                            z2 = z8;
                            f2 = f4;
                            mVar = mVar2;
                            uri = uri2;
                            f3 = f5;
                            jVar = jVar3;
                            map2 = map7;
                            str4 = str11;
                            j0Var = j0Var3;
                            bVar = bVar2;
                            z4 = false;
                            str6 = str9;
                            j7 = j8;
                            i3 = i6;
                            str2 = str8;
                            str = str10;
                            str3 = str13;
                            map = map6;
                            z3 = false;
                        }
                    }
                    map6 = map9;
                    map3 = map8;
                } else {
                    z8 = z7;
                    pVar = pVar3;
                }
                if ((j2 & 194) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.f75924j;
                        i10 = i7;
                    } else {
                        i10 = i7;
                        observableField2 = null;
                    }
                    R(i10, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j2 & j4) != 0) {
                        if (dVar != null) {
                            observableField = dVar.f75923i;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            map7 = (Map) observableField.e();
                            map6 = map9;
                            map3 = map8;
                        }
                        if ((j2 & 194) != 0) {
                            businessLine3 = null;
                            jVar3 = null;
                        } else {
                            businessLine3 = null;
                            jVar3 = null;
                        }
                        if ((j2 & j3) != 0) {
                            if (rVar != null) {
                                observableBoolean = rVar.L;
                            } else {
                                observableBoolean = null;
                            }
                            businessLine = businessLine3;
                            R(3, observableBoolean);
                            if (observableBoolean != null) {
                                z9 = observableBoolean.b;
                            } else {
                                z9 = false;
                            }
                            str5 = str12;
                            i4 = i8;
                            z5 = zBooleanValue;
                            i5 = i9;
                            drawable = drawable2;
                            uri = uri2;
                            f3 = f5;
                            map2 = map7;
                            str4 = str11;
                            j0Var = j0Var3;
                            z4 = !z9;
                            str6 = str9;
                            z2 = z8;
                            i3 = i6;
                            mVar = mVar2;
                            map = map6;
                            z3 = z9;
                            z = z6;
                            f2 = f4;
                            jVar = jVar3;
                            bVar = bVar2;
                            j7 = j8;
                            str2 = str8;
                            str = str10;
                            str3 = str13;
                        } else {
                            businessLine = businessLine3;
                            z = z6;
                            str5 = str12;
                            i4 = i8;
                            z5 = zBooleanValue;
                            i5 = i9;
                            drawable = drawable2;
                            z2 = z8;
                            f2 = f4;
                            mVar = mVar2;
                            uri = uri2;
                            f3 = f5;
                            jVar = jVar3;
                            map2 = map7;
                            str4 = str11;
                            j0Var = j0Var3;
                            bVar = bVar2;
                            z4 = false;
                            str6 = str9;
                            j7 = j8;
                            i3 = i6;
                            str2 = str8;
                            str = str10;
                            str3 = str13;
                            map = map6;
                            z3 = false;
                        }
                    }
                    map6 = map9;
                    map3 = map8;
                } else {
                    map8 = map8;
                }
                if ((j2 & j4) != 0) {
                    if (dVar != null) {
                        observableField = dVar.f75923i;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        map7 = (Map) observableField.e();
                        map6 = map9;
                        map3 = map8;
                    }
                    if ((j2 & 194) != 0) {
                        businessLine3 = null;
                        jVar3 = null;
                    } else {
                        businessLine3 = null;
                        jVar3 = null;
                    }
                    if ((j2 & j3) != 0) {
                        if (rVar != null) {
                            observableBoolean = rVar.L;
                        } else {
                            observableBoolean = null;
                        }
                        businessLine = businessLine3;
                        R(3, observableBoolean);
                        if (observableBoolean != null) {
                            z9 = observableBoolean.b;
                        } else {
                            z9 = false;
                        }
                        str5 = str12;
                        i4 = i8;
                        z5 = zBooleanValue;
                        i5 = i9;
                        drawable = drawable2;
                        uri = uri2;
                        f3 = f5;
                        map2 = map7;
                        str4 = str11;
                        j0Var = j0Var3;
                        z4 = !z9;
                        str6 = str9;
                        z2 = z8;
                        i3 = i6;
                        mVar = mVar2;
                        map = map6;
                        z3 = z9;
                        z = z6;
                        f2 = f4;
                        jVar = jVar3;
                        bVar = bVar2;
                        j7 = j8;
                        str2 = str8;
                        str = str10;
                        str3 = str13;
                    } else {
                        businessLine = businessLine3;
                        z = z6;
                        str5 = str12;
                        i4 = i8;
                        z5 = zBooleanValue;
                        i5 = i9;
                        drawable = drawable2;
                        z2 = z8;
                        f2 = f4;
                        mVar = mVar2;
                        uri = uri2;
                        f3 = f5;
                        jVar = jVar3;
                        map2 = map7;
                        str4 = str11;
                        j0Var = j0Var3;
                        bVar = bVar2;
                        z4 = false;
                        str6 = str9;
                        j7 = j8;
                        i3 = i6;
                        str2 = str8;
                        str = str10;
                        str3 = str13;
                        map = map6;
                        z3 = false;
                    }
                }
                map6 = map9;
                map3 = map8;
            } else {
                z8 = z7;
                pVar = pVar3;
                map3 = null;
                map6 = null;
            }
            map7 = null;
            if ((j2 & 194) != 0) {
                businessLine3 = null;
                jVar3 = null;
            } else {
                businessLine3 = null;
                jVar3 = null;
            }
            if ((j2 & j3) != 0) {
                if (rVar != null) {
                    observableBoolean = rVar.L;
                } else {
                    observableBoolean = null;
                }
                businessLine = businessLine3;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z9 = observableBoolean.b;
                } else {
                    z9 = false;
                }
                str5 = str12;
                i4 = i8;
                z5 = zBooleanValue;
                i5 = i9;
                drawable = drawable2;
                uri = uri2;
                f3 = f5;
                map2 = map7;
                str4 = str11;
                j0Var = j0Var3;
                z4 = !z9;
                str6 = str9;
                z2 = z8;
                i3 = i6;
                mVar = mVar2;
                map = map6;
                z3 = z9;
                z = z6;
                f2 = f4;
                jVar = jVar3;
                bVar = bVar2;
                j7 = j8;
                str2 = str8;
                str = str10;
                str3 = str13;
            } else {
                businessLine = businessLine3;
                z = z6;
                str5 = str12;
                i4 = i8;
                z5 = zBooleanValue;
                i5 = i9;
                drawable = drawable2;
                z2 = z8;
                f2 = f4;
                mVar = mVar2;
                uri = uri2;
                f3 = f5;
                jVar = jVar3;
                map2 = map7;
                str4 = str11;
                j0Var = j0Var3;
                bVar = bVar2;
                z4 = false;
                str6 = str9;
                j7 = j8;
                i3 = i6;
                str2 = str8;
                str = str10;
                str3 = str13;
                map = map6;
                z3 = false;
            }
        } else {
            j2 = j2;
            j3 = 200;
            j4 = 224;
            j5 = 193;
            j6 = 196;
            f2 = 0.0f;
            f3 = 0.0f;
            j7 = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i2 = 0;
            map = null;
            str = null;
            jVar = null;
            i3 = 0;
            str2 = null;
            map2 = null;
            str3 = null;
            j0Var = null;
            str4 = null;
            str5 = null;
            map3 = null;
            str6 = null;
            drawable = null;
            uri = null;
            bool = null;
            mVar = null;
            pVar = null;
            bVar = null;
            businessLine = null;
            i4 = 0;
            z5 = false;
            i5 = 0;
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0((DLSLottieAnimationView) this.y, z4);
            com.facebook.appevents.c.z0((AppCompatImageView) this.z, z3);
        }
        if ((j2 & 192) != 0) {
            com.facebook.appevents.c.k0((DLSLottieAnimationView) this.y, i3);
            com.facebook.appevents.c.l0((DLSLottieAnimationView) this.y, i2);
            jVar2 = jVar;
            map4 = map;
            j0Var2 = j0Var;
            map5 = map3;
            bool2 = bool;
            businessLine2 = businessLine;
            str7 = str3;
            pVar2 = pVar;
            com.facebook.appevents.c.W((DLSLottieAnimationView) this.y, str, null, null, null, null);
            androidx.compose.foundation.text.contextmenu.internal.z.U((AppCompatImageView) this.z, i2);
            androidx.compose.foundation.text.contextmenu.internal.z.R((AppCompatImageView) this.z, i3);
            in.swiggy.android.commonsui.bindingadapters.u.e((AppCompatImageView) this.z, str6, drawable, BucketKey$BucketKeyValue.MODERATE_LOW, f2, f3, bVar, uri, j7, mVar);
            com.facebook.appevents.c.W((AppCompatImageView) this.z, str, null, null, null, null);
            if (androidx.databinding.z.p >= 4) {
                ((DLSLottieAnimationView) this.y).setContentDescription(str2);
                ((AppCompatImageView) this.z).setContentDescription(str2);
            }
        } else {
            map4 = map;
            jVar2 = jVar;
            str7 = str3;
            j0Var2 = j0Var;
            map5 = map3;
            bool2 = bool;
            pVar2 = pVar;
            businessLine2 = businessLine;
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.x((DLSLottieAnimationView) this.y, map2);
        }
        if ((j2 & j6) != 0) {
            ((DLSLottieAnimationView) this.y).setIsInForeground(z2);
            in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.y, str5, i4, i5, drawable, str7, j0Var2, str4, Boolean.valueOf(z5), null, bVar, Boolean.valueOf(z2));
        }
        if ((j2 & j5) != 0) {
            com.payu.otpparser.d.b0((DLSLottieAnimationView) this.y, map5);
        }
        if ((j2 & 208) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.a((DLSLottieAnimationView) this.y, pVar2, bool2, z, false);
        }
        if ((j2 & 194) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.s((DLSLottieAnimationView) this.y, map4, businessLine2, jVar2);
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
            case 1:
                return false;
            case 2:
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
            case 3:
                return false;
            case 4:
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
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 32;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 7:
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
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 9:
                return false;
            case 10:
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
            case 12:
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
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 32;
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
                this.z = (in.swiggy.android.track.v4.viewmodels.immersiveads.m) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.web.intentChooser.e) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.clustercard.i) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.clustercard.itemwidget.tab.b) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.instamart_widgets_kit.userpasswidget.a) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.widget.rxcards.viewmodels.item.p) obj;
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
                this.y = (in.swiggy.android.widget.rxcards.viewmodels.e) obj;
                synchronized (this) {
                    this.x |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.instamart.item.grid.viewModel.h0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.z = (d1) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.A = (b2) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget_item_dinersone_restaurant.j) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget_item_dinersone_restaurant.n) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.widget_item_dinersone_restaurant.t) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widgetitem.dishfirst.o) obj;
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
                this.z = (in.swiggy.android.widgetitem.dishfirst.p) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 == i2) {
                    this.z = (in.swiggy.android.widget.multisizemxn.item.g) obj;
                    synchronized (this) {
                        this.x |= 2;
                        break;
                    }
                    c(225);
                    C();
                    return true;
                }
                if (224 != i2) {
                    return false;
                }
                this.A = (Boolean) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(224);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.widget.multisizemxn.item.r) obj;
                synchronized (this) {
                    this.x |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.primaryfilters.internal.n) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x023b  */
    /* JADX WARN: Code duplicated, block: B:150:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0261  */
    /* JADX WARN: Code duplicated, block: B:152:0x0264  */
    /* JADX WARN: Code duplicated, block: B:155:0x026a  */
    /* JADX WARN: Code duplicated, block: B:156:0x026d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0291  */
    /* JADX WARN: Code duplicated, block: B:168:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x029d  */
    /* JADX WARN: Code duplicated, block: B:172:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0395  */
    /* JADX WARN: Code duplicated, block: B:230:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:251:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:259:0x03fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:261:0x0401  */
    /* JADX WARN: Code duplicated, block: B:264:0x0407  */
    /* JADX WARN: Code duplicated, block: B:265:0x040a  */
    /* JADX WARN: Code duplicated, block: B:268:0x0411 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x0413  */
    /* JADX WARN: Code duplicated, block: B:270:0x0416  */
    /* JADX WARN: Code duplicated, block: B:273:0x041d  */
    /* JADX WARN: Code duplicated, block: B:274:0x0420  */
    /* JADX WARN: Code duplicated, block: B:277:0x0427 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:282:0x0441  */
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
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        q qVar;
        boolean z2;
        boolean zG;
        boolean zG2;
        long j3;
        Drawable drawable;
        long j4;
        long j5;
        float f2;
        androidx.databinding.q qVar2;
        int i2;
        int i3;
        in.swiggy.android.feature.scenes.viewmodel.a aVar;
        int iM0;
        b1 b1Var;
        int i4;
        int i5;
        boolean z3;
        int iM1;
        int iM2;
        int iM3;
        in.swiggy.android.widget.clustercard.h hVar;
        int iM4;
        boolean z4;
        HashMap map;
        final int i6;
        int i7;
        int iIntValue;
        int iIntValue2;
        int i8;
        int iM5;
        int iM6;
        float f3;
        int i9;
        boolean zG3;
        float f4;
        ObservableInt observableInt;
        ObservableField observableField;
        long j6;
        boolean z5;
        int i10;
        long j7;
        int i11;
        int i12;
        int i13;
        long j8;
        in.swiggy.android.widget.rxcards.viewmodels.item.m mVar;
        in.swiggy.dls.componentkit.restaurantcollection.e eVarY0;
        long j9;
        long j10;
        RestoNetworkState restoNetworkState;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.g0 g0Var;
        int i14;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.l lVar;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        long j11;
        Drawable drawable2;
        int i15;
        int i16;
        int i17;
        long j12;
        long j13;
        in.swiggy.dls.im.componentkit.items.n0 n0Var;
        in.swiggy.dls.im.componentkit.items.n0 n0VarF1;
        int i18;
        int i19;
        in.swiggy.android.splash_revamped.databinding.c cVar2;
        ObservableBoolean observableBoolean5;
        ObservableInt observableInt2;
        long j14;
        TextStyleV2 textStyleV2;
        String str;
        boolean z10;
        TextColor textColor;
        long j15;
        int iIntValue3;
        String name;
        String string;
        LocalOfferPresentationV2 vendorOffer;
        long j16;
        in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar2;
        VegModeState vegModeState;
        int i20 = this.w;
        int i21 = 4;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        aVar = null;
        in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar3 = null;
        VegModeState vegModeState2 = null;
        String locality = null;
        in.swiggy.android.widget_item_dinersone_restaurant.view.featured.datamodels.a aVar4 = null;
        String str2 = null;
        in.swiggy.android.splash_revamped.databinding.c cVar3 = null;
        String str3 = null;
        lVarF1 = null;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.l lVarF1 = null;
        in.swiggy.dls.componentkit.restaurantcollection.e eVar = null;
        long j17 = 0;
        int i22 = 0;
        int iIntValue4 = 0;
        z = false;
        z = false;
        boolean z11 = false;
        int i23 = 0;
        boolean z12 = false;
        int i24 = 0;
        switch (i20) {
            case 0:
                LifeCycleVideoViewConstants lifeCycleVideoViewConstants = null;
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.track.v4.viewmodels.immersiveads.m mVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.m) this.z;
                if ((j2 & 31) != 0) {
                    if ((j2 & 25) != 0) {
                        ObservableField observableField2 = mVar2 != null ? mVar2.E : null;
                        zG = false;
                        R(0, observableField2);
                        zG2 = androidx.databinding.z.G(observableField2 != null ? (Boolean) observableField2.e() : null);
                    } else {
                        zG = false;
                        zG2 = false;
                    }
                    if ((j2 & 26) != 0) {
                        ObservableField observableField3 = mVar2 != null ? mVar2.G : null;
                        R(1, observableField3);
                        zG = androidx.databinding.z.G(observableField3 != null ? (Boolean) observableField3.e() : null);
                    }
                    if ((j2 & 24) == 0 || mVar2 == null) {
                        exoPlayerCustomVideoModel = null;
                        qVar = null;
                    } else {
                        q qVar3 = (q) this.A;
                        if (qVar3 == null) {
                            qVar3 = new q(i21);
                            this.A = qVar3;
                        }
                        qVar = qVar3;
                        qVar.b = mVar2;
                        exoPlayerCustomVideoModel = mVar2.I;
                    }
                    if ((j2 & 28) != 0) {
                        ObservableField observableField4 = mVar2 != null ? mVar2.D : null;
                        R(2, observableField4);
                        if (observableField4 != null) {
                            lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) observableField4.e();
                        }
                    }
                    z2 = zG;
                    z = zG2;
                } else {
                    z = false;
                    exoPlayerCustomVideoModel = null;
                    qVar = null;
                    z2 = false;
                }
                if ((j2 & 24) != 0) {
                    com.facebook.appevents.c.o0((ExoPlayerCustomVideoView) this.y, qVar);
                    ((ExoPlayerCustomVideoView) this.y).bindViewModel(exoPlayerCustomVideoModel);
                }
                if ((j2 & 25) != 0) {
                    ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) this.y;
                    exoPlayerCustomVideoView.getClass();
                    exoPlayerCustomVideoView.setVideoMuted(z);
                }
                if ((j2 & 26) != 0) {
                    ExoPlayerCustomVideoView exoPlayerCustomVideoView2 = (ExoPlayerCustomVideoView) this.y;
                    exoPlayerCustomVideoView2.getClass();
                    exoPlayerCustomVideoView2.setVideoPlaying(z2);
                }
                if ((j2 & 28) != 0) {
                    com.facebook.appevents.c.I((ExoPlayerCustomVideoView) this.y, lifeCycleVideoViewConstants);
                    return;
                }
                return;
            case 1:
                String str4 = null;
                synchronized (this) {
                    j3 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.web.intentChooser.e eVar2 = (in.swiggy.android.web.intentChooser.e) this.A;
                long j18 = j3 & 3;
                if (j18 == 0 || eVar2 == null) {
                    drawable = null;
                } else {
                    str4 = eVar2.f68572a;
                    drawable = eVar2.b;
                }
                if (j18 != 0) {
                    ((ImageView) this.y).setImageDrawable(drawable);
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str4);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.clustercard.i iVar = (in.swiggy.android.widget.clustercard.i) this.z;
                if ((j4 & 31) != 0) {
                    if ((j4 & 24) == 0 || iVar == null) {
                        j5 = 27;
                        i8 = 0;
                        iM5 = 0;
                        map = null;
                        aVar = null;
                        iM0 = 0;
                        b1Var = null;
                        z3 = false;
                        iM1 = 0;
                        iM2 = 0;
                        iM3 = 0;
                        hVar = null;
                        iM4 = 0;
                        iM6 = 0;
                    } else {
                        z3 = !iVar.i1();
                        iM3 = iVar.M0(iVar.V0().getLeft());
                        hVar = iVar.e1;
                        iM4 = iVar.M0(iVar.V0().getTop());
                        j5 = 27;
                        iM1 = iVar.M0(iVar.V0().getRight());
                        iM2 = iVar.M0(iVar.V0().getBottom());
                        iM0 = iVar.M0(iVar.a1().getTop() + 4.0f);
                        b1Var = (b1) iVar.U.getF87262a();
                        map = (HashMap) iVar.V.getF87262a();
                        int iM7 = iVar.M0(iVar.a1().getLeft());
                        iM5 = iVar.M0(iVar.a1().getBottom());
                        aVar = iVar.W;
                        iM6 = iVar.M0(iVar.a1().getRight());
                        i8 = iM7;
                    }
                    if ((j4 & j5) != j17) {
                        if (iVar != null) {
                            ObservableInt observableInt3 = iVar.P;
                            ObservableField observableField5 = iVar.Q;
                            f4 = iVar.R;
                            observableInt = observableInt3;
                            observableField = observableField5;
                        } else {
                            f4 = 0.0f;
                            observableInt = null;
                            observableField = null;
                        }
                        R(0, observableInt);
                        R(1, observableField);
                        int i25 = observableInt != null ? observableInt.b : 0;
                        zG3 = androidx.databinding.z.G(observableField != null ? (Boolean) observableField.e() : null);
                        i9 = i25;
                        f3 = f4;
                    } else {
                        iM5 = iM5;
                        f3 = 0.0f;
                        i9 = 0;
                        zG3 = false;
                    }
                    if ((j4 & 28) != j17) {
                        f2 = f3;
                        qVar2 = iVar != null ? iVar.z : null;
                        int i26 = i9;
                        T(2, qVar2);
                        int i27 = iM6;
                        z4 = zG3;
                        i3 = i27;
                        i2 = i8;
                        i4 = iM5;
                        i5 = i26;
                    } else {
                        f2 = f3;
                        int i28 = i9;
                        int i29 = iM6;
                        z4 = zG3;
                        i3 = i29;
                        i2 = i8;
                        i4 = iM5;
                        i5 = i28;
                        qVar2 = null;
                    }
                } else {
                    j17 = 0;
                    j5 = 27;
                    f2 = 0.0f;
                    qVar2 = null;
                    i2 = 0;
                    i3 = 0;
                    aVar = null;
                    iM0 = 0;
                    b1Var = null;
                    i4 = 0;
                    i5 = 0;
                    z3 = false;
                    iM1 = 0;
                    iM2 = 0;
                    iM3 = 0;
                    hVar = null;
                    iM4 = 0;
                    z4 = false;
                    map = null;
                }
                boolean z13 = z3;
                if ((j4 & 24) != j17) {
                    in.swiggy.android.network.interceptors.v.E((RecyclerView) this.y, iM3);
                    in.swiggy.android.network.interceptors.v.F((RecyclerView) this.y, iM4);
                    in.swiggy.android.network.interceptors.v.B((RecyclerView) this.y, iM1);
                    in.swiggy.android.network.interceptors.v.A((RecyclerView) this.y, iM2);
                    RecyclerView recyclerView = (RecyclerView) this.y;
                    ArgbEvaluator argbEvaluator = in.swiggy.android.widget.clustercard.c.f69270a;
                    recyclerView.getClass();
                    if (z13) {
                        in.swiggy.android.widget.clustercard.c.a(recyclerView);
                        if (recyclerView.getTag(in.swiggy.android.widget.clustercard.x.cluster_card_snap_attach_listener_tag) == null) {
                            com.google.android.material.internal.m mVar3 = new com.google.android.material.internal.m(8);
                            recyclerView.addOnAttachStateChangeListener(mVar3);
                            recyclerView.setTag(in.swiggy.android.widget.clustercard.x.cluster_card_snap_attach_listener_tag, mVar3);
                        }
                    } else {
                        Object tag = recyclerView.getTag(in.swiggy.android.widget.clustercard.x.cluster_card_snap_helper_tag);
                        in.swiggy.android.widget.clustercard.s sVar = tag instanceof in.swiggy.android.widget.clustercard.s ? (in.swiggy.android.widget.clustercard.s) tag : null;
                        if (sVar != null) {
                            sVar.b(null);
                        }
                        recyclerView.setTag(in.swiggy.android.widget.clustercard.x.cluster_card_snap_helper_tag, null);
                        recyclerView.setOnFlingListener(null);
                    }
                    RecyclerView recyclerView2 = (RecyclerView) this.y;
                    recyclerView2.getClass();
                    if (iVar != null) {
                        if (recyclerView2.getTag(in.swiggy.android.widget.clustercard.x.cluster_card_auto_scroll_tag) == iVar) {
                            Integer num = (Integer) iVar.Y.getValue();
                            if (num != null && (iIntValue2 = num.intValue()) > 0) {
                                recyclerView2.post(new in.swiggy.android.widget.clustercard.e(iIntValue2, recyclerView2, iVar));
                            }
                        } else {
                            recyclerView2.setTag(in.swiggy.android.widget.clustercard.x.cluster_card_auto_scroll_tag, iVar);
                            Integer num2 = (Integer) iVar.Y.getValue();
                            int iIntValue5 = num2 != null ? num2.intValue() : 0;
                            if (iIntValue5 <= 0 || iVar.z.size() <= iIntValue5) {
                                recyclerView2.u0(0);
                                i7 = 1;
                                recyclerView2.post(new in.swiggy.android.widget.clustercard.b(1, recyclerView2, iVar));
                            } else {
                                Integer num3 = (Integer) iVar.Y.getValue();
                                if (num3 != null && (iIntValue = num3.intValue()) > 0) {
                                    recyclerView2.post(new in.swiggy.android.widget.clustercard.e(iIntValue, recyclerView2, iVar));
                                }
                                recyclerView2.post(new in.swiggy.android.widget.clustercard.b(0, recyclerView2, iVar));
                            }
                        }
                        i7 = 1;
                    } else {
                        i7 = 1;
                    }
                    RecyclerView recyclerView3 = (RecyclerView) this.y;
                    recyclerView3.getClass();
                    if (b1Var != null) {
                        int itemDecorationCount = recyclerView3.getItemDecorationCount() - i7;
                        while (true) {
                            if (-1 < itemDecorationCount) {
                                b1 b1VarV = recyclerView3.V(itemDecorationCount);
                                b1VarV.getClass();
                                if (b1VarV != b1Var) {
                                    if (b1VarV instanceof in.swiggy.android.widget.clustercard.m) {
                                        recyclerView3.m0(itemDecorationCount);
                                    }
                                    itemDecorationCount--;
                                }
                            } else {
                                recyclerView3.h(b1Var);
                            }
                        }
                    }
                    in.swiggy.android.mvvm.bindingadapters.b.x0((RecyclerView) this.y, aVar);
                    in.swiggy.android.mvvm.bindingadapters.b.K0((RecyclerView) this.y, map, false, false, null, null, 0, 0, null, false, null);
                    RecyclerView recyclerView4 = (RecyclerView) this.y;
                    recyclerView4.p();
                    recyclerView4.l(hVar);
                    in.swiggy.android.network.interceptors.v.E((LinearLayout) this.A, i2);
                    in.swiggy.android.network.interceptors.v.F((LinearLayout) this.A, iM0);
                    in.swiggy.android.network.interceptors.v.B((LinearLayout) this.A, i3);
                    in.swiggy.android.network.interceptors.v.A((LinearLayout) this.A, i4);
                }
                if ((j4 & 16) != j17) {
                    RecyclerView recyclerView5 = (RecyclerView) this.y;
                    ArgbEvaluator argbEvaluator2 = in.swiggy.android.widget.clustercard.c.f69270a;
                    recyclerView5.getClass();
                    if (recyclerView5.getTag(in.swiggy.android.widget.clustercard.x.cluster_card_touch_helper_tag) == null) {
                        in.swiggy.android.widget.clustercard.t tVar = new in.swiggy.android.widget.clustercard.t();
                        recyclerView5.k(tVar);
                        recyclerView5.setTag(in.swiggy.android.widget.clustercard.x.cluster_card_touch_helper_tag, tVar);
                    }
                    in.swiggy.android.commonsui.bindingadapters.g.u0((RecyclerView) this.y, true);
                }
                if ((j4 & 28) != j17) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.y, qVar2);
                }
                if ((j4 & j5) != j17) {
                    final LinearLayout linearLayout = (LinearLayout) this.A;
                    ArgbEvaluator argbEvaluator3 = in.swiggy.android.widget.clustercard.c.f69270a;
                    linearLayout.getClass();
                    Object tag2 = linearLayout.getTag(in.swiggy.android.widget.clustercard.x.cluster_card_bg_animator_tag);
                    ValueAnimator valueAnimator = tag2 instanceof ValueAnimator ? (ValueAnimator) tag2 : null;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (i5 == 0) {
                        linearLayout.setBackground(null);
                        linearLayout.setTag(in.swiggy.android.widget.clustercard.x.cluster_card_bg_color_tag, null);
                        linearLayout.setTag(in.swiggy.android.widget.clustercard.x.cluster_card_bg_animator_tag, null);
                        return;
                    }
                    if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f2 = 0.2f;
                    }
                    final float f6 = f2;
                    Object tag3 = linearLayout.getTag(in.swiggy.android.widget.clustercard.x.cluster_card_bg_color_tag);
                    final Integer num4 = tag3 instanceof Integer ? (Integer) tag3 : null;
                    if (!z4 || num4 == null || num4.intValue() == i5) {
                        i6 = i5;
                        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb((int) (255.0f * f6), Color.red(i6), Color.green(i6), Color.blue(i6)), -1}));
                    } else {
                        int iIntValue6 = num4.intValue();
                        final GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb((int) (255.0f * f6), Color.red(iIntValue6), Color.green(iIntValue6), Color.blue(iIntValue6)), -1});
                        linearLayout.setBackground(gradientDrawable);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        valueAnimatorOfFloat.setDuration(200L);
                        i6 = i5;
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.widget.clustercard.a
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                ArgbEvaluator argbEvaluator4 = c.f69270a;
                                valueAnimator2.getClass();
                                Object objEvaluate = c.f69270a.evaluate(valueAnimator2.getAnimatedFraction(), num4, Integer.valueOf(i6));
                                objEvaluate.getClass();
                                int iIntValue7 = ((Integer) objEvaluate).intValue();
                                int i30 = Build.VERSION.SDK_INT;
                                float f7 = f6;
                                if (i30 < 29) {
                                    linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb((int) (255.0f * f7), Color.red(iIntValue7), Color.green(iIntValue7), Color.blue(iIntValue7)), -1}));
                                } else {
                                    int iArgb = Color.argb((int) (255.0f * f7), Color.red(iIntValue7), Color.green(iIntValue7), Color.blue(iIntValue7));
                                    if (i30 >= 29) {
                                        gradientDrawable.setColors(new int[]{iArgb, -1});
                                    }
                                }
                            }
                        });
                        valueAnimatorOfFloat.start();
                        linearLayout.setTag(in.swiggy.android.widget.clustercard.x.cluster_card_bg_animator_tag, valueAnimatorOfFloat);
                    }
                    linearLayout.setTag(in.swiggy.android.widget.clustercard.x.cluster_card_bg_color_tag, Integer.valueOf(i6));
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j6 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.clustercard.itemwidget.tab.b bVar = (in.swiggy.android.widget.clustercard.itemwidget.tab.b) this.y;
                long j19 = j6 & 3;
                if (j19 == 0 || bVar == null) {
                    z5 = false;
                    i10 = 0;
                } else {
                    boolean zBooleanValue = ((Boolean) bVar.f69393d.getF87262a()).booleanValue();
                    i10 = bVar.b;
                    i22 = bVar.f69391a;
                    z5 = zBooleanValue;
                }
                if (j19 != 0) {
                    kotlin.jvm.internal.m.c0(i22, (ShimmerFrameLayout) this.z);
                    androidx.compose.foundation.text.contextmenu.internal.z.W((ShimmerFrameLayout) this.z, z5);
                    kotlin.jvm.internal.m.c0(i10, (FrameLayout) this.A);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.instamart_widgets_kit.userpasswidget.a aVar5 = (in.swiggy.android.instamart_widgets_kit.userpasswidget.a) this.z;
                long j20 = 7 & j7;
                if (j20 != 0) {
                    if ((j7 & 6) == 0 || aVar5 == null) {
                        i12 = 0;
                        i13 = 0;
                    } else {
                        in.swiggy.android.instamart_widgets.userpasswidget.f fVar = (in.swiggy.android.instamart_widgets.userpasswidget.f) aVar5;
                        i13 = fVar.f54942j;
                        i12 = fVar.f54943k;
                    }
                    ObservableInt observableIntS3 = aVar5 != null ? ((in.swiggy.android.instamart_widgets.userpasswidget.f) aVar5).S3() : null;
                    R(0, observableIntS3);
                    i11 = observableIntS3 != null ? observableIntS3.b : 0;
                    i24 = i13;
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                if ((j7 & 6) != 0) {
                    ItemPassClusterCardComponent itemPassClusterCardComponent = (ItemPassClusterCardComponent) this.y;
                    itemPassClusterCardComponent.getClass();
                    if (aVar5 != null) {
                        itemPassClusterCardComponent.m(aVar5);
                    }
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.N((MaterialCardView) this.A, i24, i12);
                }
                if (j20 != 0) {
                    ItemPassClusterCardComponent itemPassClusterCardComponent2 = (ItemPassClusterCardComponent) this.y;
                    itemPassClusterCardComponent2.getClass();
                    itemPassClusterCardComponent2.f69317a.b.B(i11);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j8 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.item.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.item.p) this.A;
                long j21 = 7 & j8;
                if (j21 != 0) {
                    if ((j8 & 6) == 0 || pVar == null) {
                        mVar = null;
                        eVarY0 = null;
                    } else {
                        mVar = pVar.C1;
                        eVarY0 = pVar.Y0();
                    }
                    ObservableBoolean observableBoolean6 = pVar != null ? pVar.T1 : null;
                    R(0, observableBoolean6);
                    z12 = observableBoolean6 != null ? observableBoolean6.b : false;
                    eVar = eVarY0;
                } else {
                    mVar = null;
                }
                if ((j8 & 6) != 0) {
                    ((RestaurantCollectionItem) this.y).setDataModel(eVar);
                    androidx.transition.h.S((ConstraintLayout) this.z, Haptic.Weak, mVar);
                }
                if (j21 != 0) {
                    ((RestaurantCollectionItem) this.y).setFavorite(z12);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j9 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.rxcards.viewmodels.e eVar3 = (in.swiggy.android.widget.rxcards.viewmodels.e) this.y;
                if ((255 & j9) != 0) {
                    if ((j9 & 193) == 0) {
                        z6 = false;
                    } else {
                        ObservableBoolean observableBoolean7 = eVar3 != null ? eVar3.Q2 : null;
                        R(0, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z6 = observableBoolean7.b;
                        } else {
                            z6 = false;
                        }
                    }
                    if ((j9 & 194) == 0) {
                        g0Var = null;
                    } else {
                        ObservableField observableField6 = eVar3 != null ? eVar3.g2 : null;
                        R(1, observableField6);
                        if (observableField6 != null) {
                            g0Var = (in.swiggy.dls.componentkit.restaurantlist.datamodels.g0) observableField6.e();
                        } else {
                            g0Var = null;
                        }
                    }
                    if ((j9 & 204) != 0) {
                        in.swiggy.android.widget.rxcards.explicitsignals.helper.c cVarP0 = eVar3 != null ? eVar3.P0() : null;
                        if ((j9 & 196) != 0) {
                            j10 = 200;
                            ObservableField observableField7 = cVarP0 != null ? cVarP0.u : null;
                            R(2, observableField7);
                            if (observableField7 != null) {
                                restoNetworkState = (RestoNetworkState) observableField7.e();
                            }
                            if ((j9 & j10) == 0) {
                                if (cVarP0 != null) {
                                    observableBoolean4 = cVarP0.v;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(3, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z7 = observableBoolean4.b;
                                }
                            }
                            if ((j9 & 208) == 0) {
                                z8 = false;
                            } else {
                                if (eVar3 != null) {
                                    observableBoolean3 = eVar3.I2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(4, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z8 = observableBoolean3.b;
                                } else {
                                    z8 = false;
                                }
                            }
                            if ((j9 & 224) == 0) {
                                z9 = false;
                            } else {
                                if (eVar3 != null) {
                                    observableBoolean2 = eVar3.f2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(5, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z9 = observableBoolean2.b;
                                } else {
                                    z9 = false;
                                }
                            }
                            if ((j9 & 192) != 0 || eVar3 == null) {
                                i14 = 0;
                                cVar = null;
                            } else {
                                lVarF1 = eVar3.f1();
                                cVar = (in.swiggy.android.splash_revamped.databinding.c) this.A;
                                if (cVar == null) {
                                    cVar = new in.swiggy.android.splash_revamped.databinding.c(19);
                                    this.A = cVar;
                                }
                                cVar.b = eVar3;
                                i14 = eVar3.F2;
                            }
                        } else {
                            j10 = 200;
                        }
                        restoNetworkState = null;
                        if ((j9 & j10) == 0) {
                            if (cVarP0 != null) {
                                observableBoolean4 = cVarP0.v;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(3, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z7 = observableBoolean4.b;
                            }
                        }
                        if ((j9 & 208) == 0) {
                            z8 = false;
                        } else {
                            if (eVar3 != null) {
                                observableBoolean3 = eVar3.I2;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(4, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                        }
                        if ((j9 & 224) == 0) {
                            z9 = false;
                        } else {
                            if (eVar3 != null) {
                                observableBoolean2 = eVar3.f2;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z9 = observableBoolean2.b;
                            } else {
                                z9 = false;
                            }
                        }
                        if ((j9 & 192) != 0) {
                            i14 = 0;
                            cVar = null;
                        } else {
                            i14 = 0;
                            cVar = null;
                        }
                    } else {
                        j10 = 200;
                        restoNetworkState = null;
                    }
                    z7 = false;
                    if ((j9 & 208) == 0) {
                        z8 = false;
                    } else {
                        if (eVar3 != null) {
                            observableBoolean3 = eVar3.I2;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(4, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                    }
                    if ((j9 & 224) == 0) {
                        z9 = false;
                    } else {
                        if (eVar3 != null) {
                            observableBoolean2 = eVar3.f2;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z9 = observableBoolean2.b;
                        } else {
                            z9 = false;
                        }
                    }
                    if ((j9 & 192) != 0) {
                        i14 = 0;
                        cVar = null;
                    } else {
                        i14 = 0;
                        cVar = null;
                    }
                } else {
                    j10 = 200;
                    restoNetworkState = null;
                    g0Var = null;
                    i14 = 0;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                    z9 = false;
                    cVar = null;
                }
                if ((j9 & 192) != 0) {
                    com.facebook.appevents.c.l0((RestaurantCardItem) this.z, i14);
                    ((RestaurantCardItem) this.z).setDataModel(lVarF1);
                    androidx.transition.h.S((RestaurantCardItem) this.z, Haptic.Weak, cVar);
                }
                if ((j9 & 224) != 0) {
                    ((RestaurantCardItem) this.z).setFavorite(z9);
                }
                if ((j9 & 194) != 0) {
                    ((RestaurantCardItem) this.z).l(g0Var);
                }
                if ((j9 & j10) != 0) {
                    ((RestaurantCardItem) this.z).setCrossIcon(z7);
                }
                if ((j9 & 196) != 0) {
                    ((RestaurantCardItem) this.z).setRestoLoadingState(restoNetworkState);
                }
                if ((j9 & 193) != 0) {
                    RestaurantCardItem restaurantCardItem = (RestaurantCardItem) this.z;
                    restaurantCardItem.getClass();
                    if (z6) {
                        restaurantCardItem.j();
                    }
                }
                if ((j9 & 208) != 0) {
                    RestaurantCardItem restaurantCardItem2 = (RestaurantCardItem) this.z;
                    restaurantCardItem2.getClass();
                    if (z8) {
                        in.swiggy.dls.componentkit.util.b bVar2 = restaurantCardItem2.f81749d;
                        if (bVar2 != null) {
                            bVar2.a();
                        }
                        LottieAnimationView lottieAnimationView = restaurantCardItem2.f81748c;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.k();
                        }
                        in.swiggy.android.controllerservices.impl.a aVar6 = restaurantCardItem2.f81753h;
                        if (aVar6 != null && (lVar = restaurantCardItem2.f81747a) != null && (observableBoolean = lVar.f81791k) != null) {
                            observableBoolean.y3(aVar6);
                        }
                        z0 z0Var = restaurantCardItem2.f81754i;
                        if (z0Var != null) {
                            restaurantCardItem2.b.s.p0(z0Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j11 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.instamart.item.grid.viewModel.h0 h0Var = (in.swiggy.android.widget.instamart.item.grid.viewModel.h0) this.y;
                long j22 = j11 & 3;
                if (j22 == 0 || h0Var == null) {
                    drawable2 = null;
                    i15 = 0;
                    i16 = 0;
                    i17 = 0;
                } else {
                    Drawable drawableF = h0Var.f74212a.f74130h.f(in.swiggy.dls.im.componentkit.c.instamart_placeholder);
                    int i30 = h0Var.f74214d;
                    int i31 = h0Var.f74215e;
                    int i32 = h0Var.f74216f;
                    String str5 = (String) h0Var.f74219i.getF87262a();
                    i15 = h0Var.f74217g;
                    drawable2 = drawableF;
                    str3 = str5;
                    i17 = i31;
                    i16 = i30;
                    i23 = i32;
                }
                if (j22 != 0) {
                    kotlin.jvm.internal.m.k0(i23, (FrameLayout) this.z);
                    kotlin.jvm.internal.m.c0(i15, (FrameLayout) this.z);
                    androidx.compose.foundation.text.contextmenu.internal.z.U((AppCompatImageView) this.A, i16);
                    androidx.compose.foundation.text.contextmenu.internal.z.R((AppCompatImageView) this.A, i17);
                    com.google.android.play.core.splitinstall.l.J((AppCompatImageView) this.A, str3, drawable2, BucketKey$BucketKeyValue.MODERATE_HIGH);
                    return;
                }
                return;
            case 8:
                synchronized (this) {
                    j12 = this.x;
                    this.x = 0L;
                    break;
                }
                d1 d1Var = (d1) this.z;
                long j23 = 48;
                if ((63 & j12) != 0) {
                    if ((j12 & 49) == 0) {
                        i19 = 0;
                    } else {
                        ObservableInt observableInt4 = d1Var != null ? d1Var.C : null;
                        R(0, observableInt4);
                        if (observableInt4 != null) {
                            i19 = observableInt4.b;
                        } else {
                            i19 = 0;
                        }
                    }
                    if ((j12 & 50) != 0) {
                        j13 = 56;
                        ObservableField observableField8 = d1Var != null ? d1Var.g1 : null;
                        R(1, observableField8);
                        if (observableField8 != null) {
                            n0Var = (in.swiggy.dls.im.componentkit.items.n0) observableField8.e();
                        }
                        if ((j12 & 52) == 0) {
                            i18 = 0;
                        } else {
                            if (d1Var != null) {
                                observableInt2 = d1Var.q;
                            } else {
                                observableInt2 = null;
                            }
                            R(2, observableInt2);
                            if (observableInt2 != null) {
                                i18 = observableInt2.b;
                            } else {
                                i18 = 0;
                            }
                        }
                        if ((j12 & 48) != 0 || d1Var == null) {
                            j23 = 48;
                            n0VarF1 = null;
                            cVar2 = null;
                        } else {
                            n0VarF1 = d1Var.F1();
                            cVar2 = (in.swiggy.android.splash_revamped.databinding.c) this.A;
                            if (cVar2 == null) {
                                cVar2 = new in.swiggy.android.splash_revamped.databinding.c(24);
                                this.A = cVar2;
                            }
                            cVar2.b = d1Var;
                        }
                        if ((j12 & j13) != 0) {
                            observableBoolean5 = d1Var != null ? d1Var.r : null;
                            R(3, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z11 = observableBoolean5.b;
                            }
                        }
                        cVar3 = cVar2;
                    } else {
                        j13 = 56;
                    }
                    n0Var = null;
                    if ((j12 & 52) == 0) {
                        i18 = 0;
                    } else {
                        if (d1Var != null) {
                            observableInt2 = d1Var.q;
                        } else {
                            observableInt2 = null;
                        }
                        R(2, observableInt2);
                        if (observableInt2 != null) {
                            i18 = observableInt2.b;
                        } else {
                            i18 = 0;
                        }
                    }
                    if ((j12 & 48) != 0) {
                        j23 = 48;
                        n0VarF1 = null;
                        cVar2 = null;
                    } else {
                        j23 = 48;
                        n0VarF1 = null;
                        cVar2 = null;
                    }
                    if ((j12 & j13) != 0) {
                        if (d1Var != null) {
                        }
                        R(3, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z11 = observableBoolean5.b;
                        }
                    }
                    cVar3 = cVar2;
                } else {
                    j23 = 48;
                    j13 = 56;
                    n0Var = null;
                    n0VarF1 = null;
                    i18 = 0;
                    i19 = 0;
                }
                if ((j12 & j23) != 0) {
                    com.facebook.appevents.c.o0((OpenItemV3CrossSellComponent) this.y, cVar3);
                    ((OpenItemV3CrossSellComponent) this.y).setDataModel(n0VarF1);
                }
                if ((j12 & 50) != 0) {
                    ((OpenItemV3CrossSellComponent) this.y).setUpdatedDataModel(n0Var);
                }
                if ((j12 & j13) != 0) {
                    ((OpenItemV3CrossSellComponent) this.y).b(z11);
                }
                if ((j12 & 52) != 0) {
                    ((OpenItemV3CrossSellComponent) this.y).setQuantity(i18);
                }
                if ((j12 & 49) != 0) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.U((OpenItemV3CrossSellComponent) this.y, d1Var, i19);
                    return;
                }
                return;
            case 9:
                synchronized (this) {
                    j14 = this.x;
                    this.x = 0L;
                    break;
                }
                b2 b2Var = (b2) this.A;
                long j24 = j14 & 3;
                if (j24 == 0 || b2Var == null) {
                    textStyleV2 = null;
                    str = null;
                    z10 = false;
                    textColor = null;
                } else {
                    TextStyleV2 textStyleV3 = b2Var.f74168c;
                    str = b2Var.f74170e;
                    boolean z14 = b2Var.b;
                    String str6 = b2Var.f74167a;
                    textColor = b2Var.f74169d;
                    textStyleV2 = textStyleV3;
                    str2 = str6;
                    z10 = z14;
                }
                if (j24 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.y, str2);
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str);
                    in.swiggy.android.commons.utils.c.X((DlsTextView) this.z, textStyleV2);
                    com.facebook.appevents.c.e0((DlsTextView) this.z, textColor);
                    in.swiggy.android.widget.grid.rxcards.view.di.b.k0((DlsTextView) this.z, z10);
                    return;
                }
                return;
            case 10:
                synchronized (this) {
                    j15 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget_item_dinersone_restaurant.j jVar = (in.swiggy.android.widget_item_dinersone_restaurant.j) this.z;
                long j25 = j15 & 3;
                if (j25 == 0 || jVar == null) {
                    iIntValue3 = 0;
                } else {
                    DinersoneRestaurantEntity dinersoneRestaurantEntity = jVar.N;
                    DinersoneRestaurant data = dinersoneRestaurantEntity.getData();
                    List listR0 = jVar.R0(null, null);
                    AccessibilityData accessibility = dinersoneRestaurantEntity.getData().getAccessibility();
                    if ((accessibility == null || (name = accessibility.getAltText()) == null) && (name = dinersoneRestaurantEntity.getData().getName()) == null) {
                        name = "";
                    }
                    AccessibilityData accessibility2 = dinersoneRestaurantEntity.getData().getAccessibility();
                    if (accessibility2 == null || (string = accessibility2.getAltTextCta()) == null) {
                        string = jVar.T0().getString(in.swiggy.android.widget_item_dinersone_restaurant_kit.i.action_open);
                    }
                    LocalOfferInfoV3 offerInfoV3 = data.getOfferInfoV3();
                    String title = (offerInfoV3 == null || (vendorOffer = offerInfoV3.getVendorOffer()) == null) ? null : vendorOffer.getTitle();
                    String name2 = data.getName();
                    LocationInfo locationInfo = data.getLocationInfo();
                    String landmarkName = locationInfo != null ? locationInfo.getLandmarkName() : null;
                    if (landmarkName == null || landmarkName.length() == 0) {
                        locality = data.getLocality();
                    } else {
                        LocationInfo locationInfo2 = data.getLocationInfo();
                        if (locationInfo2 != null) {
                            locality = locationInfo2.getLandmarkName();
                        }
                    }
                    in.swiggy.android.widget_item_dinersone_restaurant.view.featured.datamodels.a aVar7 = new in.swiggy.android.widget_item_dinersone_restaurant.view.featured.datamodels.a(title, name2, locality, data.getPromoted(), (in.swiggy.android.dls.imageloading.e) CollectionsKt.U(listR0), new in.swiggy.android.dls.a(name, string), new in.swiggy.android.widget_item_dinersone_restaurant.h(jVar, 0));
                    iIntValue4 = ((Number) jVar.O.getF87262a()).intValue();
                    iIntValue3 = ((Number) jVar.P.getF87262a()).intValue();
                    aVar4 = aVar7;
                }
                if ((j15 & 2) != 0) {
                    com.facebook.appevents.c.o0((FeaturedDineoutRXListingItem) this.y, (in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a) this.A);
                }
                if (j25 != 0) {
                    ((FeaturedDineoutRXListingItem) this.y).setDataModel(aVar4);
                    com.facebook.appevents.c.l0((FeaturedDineoutRXListingItem) this.y, iIntValue4);
                    com.facebook.appevents.c.k0((FeaturedDineoutRXListingItem) this.y, iIntValue3);
                    return;
                }
                return;
            case 11:
                Z();
                return;
            case 12:
                a0();
                return;
            case 13:
                c0();
                return;
            case 14:
                d0();
                return;
            case 15:
                e0();
                return;
            case 16:
                f0();
                return;
            default:
                synchronized (this) {
                    j16 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.widget.primaryfilters.internal.n nVar = (in.swiggy.android.widget.primaryfilters.internal.n) this.z;
                if ((15 & j16) != 0) {
                    if ((j16 & 13) == 0) {
                        vegModeState = null;
                    } else {
                        ObservableField observableField9 = nVar != null ? nVar.f76468l : null;
                        R(0, observableField9);
                        if (observableField9 != null) {
                            vegModeState = (VegModeState) observableField9.e();
                        } else {
                            vegModeState = null;
                        }
                    }
                    if ((j16 & 14) != 0) {
                        ObservableFloat observableFloat = nVar != null ? nVar.f76465i : null;
                        R(1, observableFloat);
                        if (observableFloat != null) {
                            f5 = observableFloat.b;
                        }
                    }
                    if ((j16 & 12) != 0 && nVar != null) {
                        in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a aVar8 = (in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a) this.A;
                        if (aVar8 == null) {
                            aVar8 = new in.swiggy.android.widget_item_dinersone_restaurant.generated.callback.a(7);
                            this.A = aVar8;
                        }
                        aVar3 = aVar8;
                        aVar3.b = nVar;
                    }
                    aVar2 = aVar3;
                    vegModeState2 = vegModeState;
                } else {
                    aVar2 = null;
                }
                float f7 = f5;
                if ((13 & j16) != 0) {
                    ((DiscoveryVegToggle) this.y).setDataModel(vegModeState2);
                }
                if ((j16 & 14) != 0) {
                    ((DiscoveryVegToggle) this.y).setToggleScaleFactor(f7);
                }
                if ((j16 & 12) != 0) {
                    androidx.transition.h.S((DiscoveryVegToggle) this.y, Haptic.Neutral, aVar2);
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
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 16L;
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
                    this.x = 16L;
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
                    this.x = 4L;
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
                    this.x = 128L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.x = 8L;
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
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.x = 128L;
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
