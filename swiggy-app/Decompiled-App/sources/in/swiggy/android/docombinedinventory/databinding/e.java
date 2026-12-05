package in.swiggy.android.docombinedinventory.databinding;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.iap.t;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.bindingadapters.r;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.commonsui.viewpager.circleIndicator.CirclePageIndicator;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.imPdp.viewmodels.m0;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentViewModel;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.b0;
import in.swiggy.android.mxn.bindingadapters.c0;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.mxn.databinding.p1;
import in.swiggy.android.mxn.databinding.q1;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.LargeEntityTileWidget;
import in.swiggy.android.mxn.feature.stackedwidget.tabs.n;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetData;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetPosition;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CategoryItemBorderStyle;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.h;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.i;
import in.swiggy.android.track.q;
import in.swiggy.android.track.v4.viewmodels.widgetvm.p;
import in.swiggy.android.track.views.ClippedOverflowLayout;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.eatapp.DynamicBanner;
import in.swiggy.dls.componentkit.reminderWidgetV2.ui.ReminderWidgetV2Item;
import in.swiggy.dls.componentkit.segmentchip.DlsCkSegmentChip;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.CombinedInventoryDisplayType;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealGuestCountWidgetV2;
import in.swiggy.dls.do_component_kit.dineout.stackedwidget.DineoutCustomSizeImageTab;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageProgressBarTab;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageSquareTab;
import in.swiggy.dls.im.componentkit.stackedWidget.StackedWidgetImageTab;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z implements in.swiggy.android.instamart_widgets.generated.callback.a, in.swiggy.android.mxn.generated.callback.a {
    public Object A;
    public final /* synthetic */ int w;
    public Object x;
    public long y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view, int i2) {
        super(0, view, gVar);
        this.w = i2;
        int i3 = 6;
        switch (i2) {
            case 1:
                Object[] objArrX = z.x(gVar, view, 2, null, null);
                CroutonView croutonView = (CroutonView) objArrX[1];
                super(3, view, gVar);
                this.z = croutonView;
                this.y = -1L;
                croutonView.setTag(null);
                FrameLayout frameLayout = (FrameLayout) objArrX[0];
                this.x = frameLayout;
                frameLayout.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.y = -1L;
                DlsTextView dlsTextView = (DlsTextView) objArrX2[0];
                this.z = dlsTextView;
                dlsTextView.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = z.x(gVar, view, 3, null, null);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX3[0];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX3[1];
                super(2, view, gVar);
                this.x = swiggyCommonRecyclerView;
                this.y = -1L;
                constraintLayout.setTag(null);
                swiggyCommonRecyclerView.setTag(null);
                View view2 = (View) objArrX3[2];
                this.A = view2;
                view2.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView2 = (DlsTextView) objArrX4[1];
                RecyclerView recyclerView = (RecyclerView) objArrX4[2];
                super(2, view, gVar);
                this.x = dlsTextView2;
                this.z = recyclerView;
                this.y = -1L;
                dlsTextView2.setTag(null);
                recyclerView.setTag(null);
                ((LinearLayout) objArrX4[0]).setTag(null);
                K(view);
                t();
                break;
            case 5:
                DlsTextView dlsTextView3 = (DlsTextView) z.x(gVar, view, 1, null, null)[0];
                super(6, view, gVar);
                this.x = dlsTextView3;
                this.y = -1L;
                dlsTextView3.setTag(null);
                K(view);
                this.A = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i3);
                t();
                break;
            case 6:
                Object[] objArrX5 = z.x(gVar, view, 3, null, null);
                View view3 = (View) objArrX5[2];
                DlsTextView dlsTextView4 = (DlsTextView) objArrX5[1];
                super(0, view, gVar);
                this.x = view3;
                this.z = dlsTextView4;
                this.y = -1L;
                view3.setTag(null);
                ((LinearLayout) objArrX5[0]).setTag(null);
                dlsTextView4.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX6 = z.x(gVar, view, 3, null, null);
                View view4 = (View) objArrX6[2];
                super(1, view, gVar);
                this.x = view4;
                this.y = -1L;
                view4.setTag(null);
                ((LinearLayout) objArrX6[0]).setTag(null);
                FullWidthButton fullWidthButton = (FullWidthButton) objArrX6[1];
                this.A = fullWidthButton;
                fullWidthButton.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX7 = z.x(gVar, view, 3, null, null);
                LinearLayout linearLayout = (LinearLayout) objArrX7[0];
                DlsTextView dlsTextView5 = (DlsTextView) objArrX7[2];
                ImageView imageView = (ImageView) objArrX7[1];
                super(2, view, gVar);
                this.x = dlsTextView5;
                this.z = imageView;
                this.y = -1L;
                linearLayout.setTag(null);
                dlsTextView5.setTag(null);
                imageView.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX8 = z.x(gVar, view, 3, null, null);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX8[0];
                View view5 = (View) objArrX8[1];
                DlsTextView dlsTextView6 = (DlsTextView) objArrX8[2];
                super(3, view, gVar);
                this.x = view5;
                this.z = dlsTextView6;
                this.y = -1L;
                constraintLayout2.setTag(null);
                view5.setTag(null);
                dlsTextView6.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX9 = z.x(gVar, view, 2, null, null);
                DlsTextView dlsTextView7 = (DlsTextView) objArrX9[1];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX9[0];
                super(0, view, gVar);
                this.x = dlsTextView7;
                this.y = -1L;
                dlsTextView7.setTag(null);
                constraintLayout3.setTag(null);
                K(view);
                t();
                break;
            case 11:
                Object[] objArrX10 = z.x(gVar, view, 3, null, null);
                View view6 = (View) objArrX10[2];
                DlsTextView dlsTextView8 = (DlsTextView) objArrX10[1];
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX10[0];
                super(1, view, gVar);
                this.x = view6;
                this.z = dlsTextView8;
                this.y = -1L;
                view6.setTag(null);
                dlsTextView8.setTag(null);
                constraintLayout4.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX11 = z.x(gVar, view, 2, null, null);
                super(1, view, gVar);
                this.y = -1L;
                ((ConstraintLayout) objArrX11[0]).setTag(null);
                DynamicBanner dynamicBanner = (DynamicBanner) objArrX11[1];
                this.z = dynamicBanner;
                dynamicBanner.setTag(null);
                K(view);
                this.A = new c1(this, 10);
                t();
                break;
            case 13:
                Object[] objArrX12 = z.x(gVar, view, 1, null, null);
                super(3, view, gVar);
                this.y = -1L;
                DlsCkSegmentChip dlsCkSegmentChip = (DlsCkSegmentChip) objArrX12[0];
                this.z = dlsCkSegmentChip;
                dlsCkSegmentChip.setTag(null);
                K(view);
                t();
                break;
            case 14:
                Object[] objArrX13 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.y = -1L;
                DineoutCustomSizeImageTab dineoutCustomSizeImageTab = (DineoutCustomSizeImageTab) objArrX13[0];
                this.z = dineoutCustomSizeImageTab;
                dineoutCustomSizeImageTab.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX14 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.y = -1L;
                StackedWidgetImageTab stackedWidgetImageTab = (StackedWidgetImageTab) objArrX14[0];
                this.z = stackedWidgetImageTab;
                stackedWidgetImageTab.setTag(null);
                K(view);
                t();
                break;
            case 16:
                Object[] objArrX15 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.y = -1L;
                StackedWidgetImageProgressBarTab stackedWidgetImageProgressBarTab = (StackedWidgetImageProgressBarTab) objArrX15[0];
                this.z = stackedWidgetImageProgressBarTab;
                stackedWidgetImageProgressBarTab.setTag(null);
                K(view);
                t();
                break;
            case 17:
                Object[] objArrX16 = z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.y = -1L;
                StackedWidgetImageSquareTab stackedWidgetImageSquareTab = (StackedWidgetImageSquareTab) objArrX16[0];
                this.z = stackedWidgetImageSquareTab;
                stackedWidgetImageSquareTab.setTag(null);
                K(view);
                t();
                break;
            case 18:
                Object[] objArrX17 = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.y = -1L;
                LargeEntityTileWidget largeEntityTileWidget = (LargeEntityTileWidget) objArrX17[0];
                this.z = largeEntityTileWidget;
                largeEntityTileWidget.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX18 = z.x(gVar, view, 2, null, null);
                FrameLayout frameLayout2 = (FrameLayout) objArrX18[0];
                ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX18[1];
                super(0, view, gVar);
                this.x = frameLayout2;
                this.z = shapeableImageView;
                this.y = -1L;
                frameLayout2.setTag(null);
                shapeableImageView.setTag(null);
                K(view);
                t();
                break;
            case 20:
                ReminderWidgetV2Item reminderWidgetV2Item = (ReminderWidgetV2Item) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.x = reminderWidgetV2Item;
                this.y = -1L;
                reminderWidgetV2Item.setTag(null);
                K(view);
                t();
                break;
            case 21:
                Object[] objArrX19 = z.x(gVar, view, 2, null, null);
                super(0, view, gVar);
                this.y = -1L;
                MaterialCardView materialCardView = (MaterialCardView) objArrX19[0];
                this.z = materialCardView;
                materialCardView.setTag(null);
                DlsTextView dlsTextView9 = (DlsTextView) objArrX19[1];
                this.A = dlsTextView9;
                dlsTextView9.setTag(null);
                K(view);
                t();
                break;
            case 22:
                Object[] objArrX20 = z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView10 = (DlsTextView) objArrX20[2];
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX20[0];
                DlsTextView dlsTextView11 = (DlsTextView) objArrX20[1];
                super(0, view, gVar);
                this.x = dlsTextView10;
                this.z = dlsTextView11;
                this.y = -1L;
                dlsTextView10.setTag(null);
                constraintLayout5.setTag(null);
                dlsTextView11.setTag(null);
                K(view);
                t();
                break;
            case 23:
                Object[] objArrX21 = z.x(gVar, view, 2, null, null);
                ImageView imageView2 = (ImageView) objArrX21[1];
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrX21[0];
                super(0, view, gVar);
                this.x = imageView2;
                this.z = constraintLayout6;
                this.y = -1L;
                imageView2.setTag(null);
                constraintLayout6.setTag(null);
                K(view);
                t();
                break;
            case 24:
                Object[] objArrX22 = z.x(gVar, view, 2, null, null);
                ProgressBar progressBar = (ProgressBar) objArrX22[1];
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrX22[0];
                super(1, view, gVar);
                this.x = progressBar;
                this.z = constraintLayout7;
                this.y = -1L;
                progressBar.setTag(null);
                constraintLayout7.setTag(null);
                K(view);
                t();
                break;
            case 25:
                Object[] objArrX23 = z.x(gVar, view, 2, null, null);
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrX23[0];
                AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) objArrX23[1];
                super(2, view, gVar);
                this.x = appCompatRadioButton;
                this.y = -1L;
                constraintLayout8.setTag(null);
                appCompatRadioButton.setTag(null);
                K(view);
                t();
                break;
            case 26:
                Object[] objArrX24 = z.x(gVar, view, 4, null, null);
                super(0, view, gVar);
                this.y = -1L;
                ((ShimmerFrameLayout) objArrX24[0]).setTag(null);
                ((LinearLayoutCompat) objArrX24[1]).setTag(null);
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX24[2];
                this.z = linearLayoutCompat;
                linearLayoutCompat.setTag(null);
                View view7 = (View) objArrX24[3];
                this.A = view7;
                view7.setTag(null);
                K(view);
                t();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Object[] objArrX25 = z.x(gVar, view, 3, null, null);
                LinearLayout linearLayout2 = (LinearLayout) objArrX25[0];
                super(5, view, gVar);
                this.y = -1L;
                linearLayout2.setTag(null);
                CardContainer cardContainer = (CardContainer) objArrX25[1];
                this.z = cardContainer;
                cardContainer.setTag(null);
                SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = (SwiggyCommonRecyclerView) objArrX25[2];
                this.A = swiggyCommonRecyclerView2;
                swiggyCommonRecyclerView2.setTag(null);
                K(view);
                t();
                break;
            case 28:
                Object[] objArrX26 = z.x(gVar, view, 3, null, null);
                CirclePageIndicator circlePageIndicator = (CirclePageIndicator) objArrX26[2];
                ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrX26[0];
                ViewPager2 viewPager2 = (ViewPager2) objArrX26[1];
                super(6, view, gVar);
                this.x = circlePageIndicator;
                this.z = viewPager2;
                this.y = -1L;
                circlePageIndicator.setTag(null);
                constraintLayout9.setTag(null);
                viewPager2.setTag(null);
                K(view);
                t();
                break;
            case 29:
                Object[] objArrX27 = z.x(gVar, view, 2, null, null);
                ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) objArrX27[1];
                super(3, view, gVar);
                this.x = exoPlayerCustomVideoView;
                this.y = -1L;
                exoPlayerCustomVideoView.setTag(null);
                ((ClippedOverflowLayout) objArrX27[0]).setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX28 = z.x(gVar, view, 2, null, null);
                FrameLayout frameLayout3 = (FrameLayout) objArrX28[0];
                BuyDealGuestCountWidgetV2 buyDealGuestCountWidgetV2 = (BuyDealGuestCountWidgetV2) objArrX28[1];
                this.x = frameLayout3;
                this.z = buyDealGuestCountWidgetV2;
                this.y = -1L;
                frameLayout3.setTag(null);
                buyDealGuestCountWidgetV2.setTag(null);
                K(view);
                t();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011e  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        androidx.appcompat.app.c cVar;
        in.swiggy.dls.componentkit.segmentchip.b bVar;
        boolean z;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        n nVar = (n) this.x;
        long j6 = 31 & j2;
        long j7 = 24;
        long j8 = 25;
        boolean z2 = false;
        int iF = 0;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableField = nVar != null ? nVar.f59289j : null;
                R(0, observableField);
                fD = z.D(observableField != null ? (Float) observableField.e() : null);
            }
            j3 = 0;
            if ((j2 & 24) == 0 || nVar == null) {
                j4 = 28;
                j5 = 26;
                cVar = null;
                bVar = null;
            } else {
                j4 = 28;
                Tab tab = nVar.f59281a;
                j5 = 26;
                String title = tab.getTitle();
                k kVar = nVar.f59283d;
                bVar = new in.swiggy.dls.componentkit.segmentchip.b(title, new in.swiggy.android.dls.a(String.format(kVar.getString(in.swiggy.android.mxn.n.a11y_segment_chip), Arrays.copyOf(new Object[]{tab.getTitle()}, 1)), kVar.getString(in.swiggy.android.mxn.n.a11y_cta_segment_chip)), new in.swiggy.dls.componentkit.segmentchip.a((in.swiggy.android.dlsutils.e.h(tab.getSelectedBgColor()) ? tab.getSelectedBgColor() : "text_color_highest_emphasis").toString(), (in.swiggy.android.dlsutils.e.h(tab.getUnselectedBgColor()) ? tab.getUnselectedBgColor() : "text_color_highest_emphasis_inverse").toString(), in.swiggy.android.dlsutils.e.c(tab.getSelectedTextColor(), "text_color_highest_emphasis_inverse"), in.swiggy.android.dlsutils.e.c(tab.getUnselectedTextColor(), "text_color_high_emphasis"), (in.swiggy.android.dlsutils.e.h(tab.getSelectedBorderColor()) ? tab.getSelectedBorderColor() : "text_color_highest_emphasis").toString(), (in.swiggy.android.dlsutils.e.h(tab.getUnselectedBorderColor()) ? tab.getUnselectedBorderColor() : "text_color_highest_emphasis_inverse").toString()), new in.swiggy.android.mxn.feature.stackedwidget.tabs.a(nVar, 1));
                cVar = (androidx.appcompat.app.c) this.A;
                if (cVar == null) {
                    cVar = new androidx.appcompat.app.c(8);
                    this.A = cVar;
                }
                cVar.b = nVar;
            }
            if ((j2 & j5) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = nVar != null ? nVar.f59287h : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & j4) != 0) {
                ObservableField observableField2 = nVar != null ? nVar.f59288i : null;
                R(2, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            }
            i2 = iF;
            z2 = z;
        } else {
            j3 = 0;
            j7 = 24;
            j8 = 25;
            j4 = 28;
            j5 = 26;
            i2 = 0;
            cVar = null;
            bVar = null;
        }
        float f2 = fD;
        if ((j2 & j7) != j3) {
            ((DlsCkSegmentChip) this.z).setDataModel(bVar);
            ((DlsCkSegmentChip) this.z).setChipClickListener(cVar);
        }
        if ((j2 & j5) != j3) {
            ((DlsCkSegmentChip) this.z).setChecked(z2);
        }
        if ((j2 & j4) != j3) {
            ((DlsCkSegmentChip) this.z).setBackgroundOverlay(i2);
        }
        if ((j2 & j8) != j3) {
            ((DlsCkSegmentChip) this.z).setBackgroundOverlayAlpha(f2);
        }
    }

    private final void a0() {
        long j2;
        in.swiggy.dls.do_component_kit.dineout.stackedwidget.a aVar;
        c1 c1Var;
        in.swiggy.dls.do_component_kit.dineout.stackedwidget.a aVar2;
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.tabs.c cVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.c) this.x;
        long j3 = 7 & j2;
        boolean z = false;
        Function0<Unit> function0 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || cVar == null) {
                c1Var = null;
                aVar2 = null;
            } else {
                c1Var = (c1) this.A;
                if (c1Var == null) {
                    c1Var = new c1(3);
                    this.A = c1Var;
                }
                c1Var.b = cVar;
                Tab tab = cVar.f59229a;
                int iN = cVar.f59231d.n(in.swiggy.android.commonsui.ui.g.dimen_64dp);
                i iVar = cVar.f59235h;
                h hVarD = iVar.d();
                Integer numA = cVar.a(hVarD != null ? hVarD.b() : null);
                int iIntValue = numA != null ? numA.intValue() : iN;
                h hVarD2 = iVar.d();
                Integer numA2 = cVar.a(hVarD2 != null ? hVarD2.a() : null);
                if (numA2 != null) {
                    iN = numA2.intValue();
                }
                int i2 = iN;
                boolean zIsSelected = tab.isSelected();
                String title = tab.getTitle();
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(tab.getSelectedTextColor(), "text_color_high_emphasis");
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(tab.getUnselectedTextColor(), "text_color_high_emphasis");
                LabelFont titleSelectedFont = tab.getTitleSelectedFont();
                if (titleSelectedFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                    textStyleV2L0 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                }
                TextStyleV2 textStyleV2 = textStyleV2L0;
                LabelFont titleUnselectedFont = tab.getTitleUnselectedFont();
                if (titleUnselectedFont == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L1 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                }
                aVar2 = new in.swiggy.dls.do_component_kit.dineout.stackedwidget.a(zIsSelected, title, textColorC, textColorC2, textStyleV2, textStyleV2L1, new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), cVar.f59233f, cVar.f59234g), iIntValue, i2, cVar.f59236i, new in.swiggy.android.mxn.feature.stackedwidget.tabs.a(cVar, 0));
            }
            ObservableBoolean observableBoolean = cVar != null ? cVar.f59240m : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            function0 = c1Var;
            aVar = aVar2;
        } else {
            aVar = null;
        }
        if (j3 != 0) {
            ((DineoutCustomSizeImageTab) this.z).setChecked(z);
        }
        if ((j2 & 6) != 0) {
            ((DineoutCustomSizeImageTab) this.z).setClickListener(function0);
            ((DineoutCustomSizeImageTab) this.z).setDataModel(aVar);
        }
    }

    private final void c0() {
        long j2;
        int i2;
        String title;
        in.swiggy.dls.im.componentkit.stackedWidget.c cVarA;
        p1 p1Var;
        Tab tab;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.tabs.h hVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.h) this.x;
        long j3 = 7 & j2;
        boolean z = false;
        Function0<Unit> function0 = null;
        if (j3 != 0) {
            if ((j2 & 6) != 0) {
                if (hVar != null) {
                    tab = hVar.f59246a;
                    p1Var = (p1) this.A;
                    if (p1Var == null) {
                        p1Var = new p1(0);
                        this.A = p1Var;
                    }
                    p1Var.b = hVar;
                    cVarA = hVar.a();
                    i2 = hVar.f59255k;
                } else {
                    i2 = 0;
                    tab = null;
                    p1Var = null;
                    cVarA = null;
                }
                title = tab != null ? tab.getTitle() : null;
            } else {
                i2 = 0;
                title = null;
                p1Var = null;
                cVarA = null;
            }
            ObservableBoolean observableBoolean = hVar != null ? hVar.f59256l : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            function0 = p1Var;
        } else {
            i2 = 0;
            title = null;
            cVarA = null;
        }
        if (j3 != 0) {
            ((StackedWidgetImageTab) this.z).setChecked(z);
        }
        if ((j2 & 6) != 0) {
            ((StackedWidgetImageTab) this.z).setClickListener(function0);
            ((StackedWidgetImageTab) this.z).setDataModel(cVarA);
            ((StackedWidgetImageTab) this.z).setStartMargin(i2);
            ((StackedWidgetImageTab) this.z).setTabLabel(title);
        }
    }

    private final void d0() {
        long j2;
        long j3;
        int i2;
        int i3;
        in.swiggy.dls.im.componentkit.stackedWidget.c cVar;
        String title;
        String str;
        c1 c1Var;
        in.swiggy.dls.im.componentkit.stackedWidget.d dVar;
        in.swiggy.dls.im.componentkit.stackedWidget.a aVar;
        ObjectAnimator objectAnimator;
        String subTitle;
        c1 c1Var2;
        in.swiggy.dls.im.componentkit.stackedWidget.c cVar2;
        Tab tab;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.tabs.i iVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.i) this.x;
        long j4 = 7 & j2;
        long j5 = 6;
        boolean z = false;
        if (j4 != 0) {
            if ((j2 & 6) != 0) {
                if (iVar != null) {
                    c1Var2 = (c1) this.A;
                    if (c1Var2 == null) {
                        c1Var2 = new c1(4);
                        this.A = c1Var2;
                    }
                    c1Var2.b = iVar;
                    dVar = iVar.f59267l;
                    i3 = iVar.f59264i;
                    tab = iVar.f59257a;
                    aVar = iVar.f59266k;
                    boolean zIsSelected = tab.isSelected();
                    int iF = in.swiggy.android.dlsutils.e.f(tab.getSelectedTextColor(), "button_background_primary");
                    TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    cVar2 = new in.swiggy.dls.im.componentkit.stackedWidget.c(zIsSelected, in.swiggy.android.dlsutils.e.g(iF, textColor), in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(tab.getUnselectedTextColor(), "button_background_primary"), textColor), tab.getSelectedBgColor(), tab.getUnselectedBgColor(), tab.getSelectedBorderColor(), new in.swiggy.android.dls.imageloading.e(tab.getImageUrl(), iVar.f59259d, iVar.f59260e), new in.swiggy.android.dochatbot.databinding.b(iVar, 11), iVar.f59262g == BusinessLine.Dineout, false, iVar.f59265j);
                    i2 = iVar.f59263h;
                } else {
                    i2 = 0;
                    i3 = 0;
                    c1Var2 = null;
                    dVar = null;
                    tab = null;
                    aVar = null;
                    cVar2 = null;
                }
                if (tab != null) {
                    subTitle = tab.getSubTitle();
                    title = tab.getTitle();
                } else {
                    subTitle = null;
                    title = null;
                }
            } else {
                j3 = 0;
                j5 = 6;
                i2 = 0;
                i3 = 0;
                subTitle = null;
                title = null;
                c1Var2 = null;
                dVar = null;
                aVar = null;
                cVar2 = null;
            }
            ObservableBoolean observableBoolean = iVar != null ? iVar.f59268m : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            str = subTitle;
            c1Var = c1Var2;
            cVar = cVar2;
        } else {
            j3 = 0;
            j5 = 6;
            i2 = 0;
            i3 = 0;
            cVar = null;
            title = null;
            str = null;
            c1Var = null;
            dVar = null;
            aVar = null;
        }
        if (j4 != 0) {
            ((StackedWidgetImageProgressBarTab) this.z).setChecked(z);
        }
        if ((j2 & j5) != j3) {
            ((StackedWidgetImageProgressBarTab) this.z).setClickListener(c1Var);
            ((StackedWidgetImageProgressBarTab) this.z).setDataModel(cVar);
            ((StackedWidgetImageProgressBarTab) this.z).setProgressBarStyleConfig(aVar);
            ((StackedWidgetImageProgressBarTab) this.z).setStartMargin(i3);
            ((StackedWidgetImageProgressBarTab) this.z).setTabFontStyles(dVar);
            ((StackedWidgetImageProgressBarTab) this.z).setTabLabel(title);
            ((StackedWidgetImageProgressBarTab) this.z).setTabSubtitle(str);
            ((StackedWidgetImageProgressBarTab) this.z).setTabWidth(i2);
            StackedWidgetImageProgressBarTab stackedWidgetImageProgressBarTab = (StackedWidgetImageProgressBarTab) this.z;
            stackedWidgetImageProgressBarTab.getClass();
            if (iVar == null) {
                return;
            }
            iVar.n = new in.swiggy.android.imshoppinglist.databinding.f(stackedWidgetImageProgressBarTab, 5);
            if (!iVar.o || (objectAnimator = stackedWidgetImageProgressBarTab.f84244k) == null) {
                return;
            }
            objectAnimator.pause();
        }
    }

    private final void e0() {
        long j2;
        int i2;
        String title;
        in.swiggy.dls.im.componentkit.stackedWidget.c cVarA;
        p1 p1Var;
        Tab tab;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.tabs.h hVar = (in.swiggy.android.mxn.feature.stackedwidget.tabs.h) this.x;
        long j3 = 7 & j2;
        boolean z = false;
        Function0<Unit> function0 = null;
        if (j3 != 0) {
            if ((j2 & 6) != 0) {
                if (hVar != null) {
                    tab = hVar.f59246a;
                    p1Var = (p1) this.A;
                    if (p1Var == null) {
                        p1Var = new p1(1);
                        this.A = p1Var;
                    }
                    p1Var.b = hVar;
                    cVarA = hVar.a();
                    i2 = hVar.f59255k;
                } else {
                    i2 = 0;
                    tab = null;
                    p1Var = null;
                    cVarA = null;
                }
                title = tab != null ? tab.getTitle() : null;
            } else {
                i2 = 0;
                title = null;
                p1Var = null;
                cVarA = null;
            }
            ObservableBoolean observableBoolean = hVar != null ? hVar.f59256l : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            function0 = p1Var;
        } else {
            i2 = 0;
            title = null;
            cVarA = null;
        }
        if (j3 != 0) {
            ((StackedWidgetImageSquareTab) this.z).setChecked(z);
        }
        if ((j2 & 6) != 0) {
            ((StackedWidgetImageSquareTab) this.z).setClickListener(function0);
            ((StackedWidgetImageSquareTab) this.z).setDataModel(cVarA);
            ((StackedWidgetImageSquareTab) this.z).setStartMargin(i2);
            ((StackedWidgetImageSquareTab) this.z).setTabLabel(title);
        }
    }

    private final void f0() {
        long j2;
        q1 q1Var;
        float f2;
        int iR0;
        float f3;
        in.swiggy.android.mxn.feature.dineout.entityTile.model.a aVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k kVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k) this.x;
        long j3 = j2 & 3;
        int i2 = 0;
        if (j3 == 0 || kVar == null) {
            q1Var = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            iR0 = 0;
            f3 = 0.0f;
            aVar = null;
        } else {
            int iT0 = kVar.T0();
            iR0 = kVar.R0();
            float fFloatValue = ((Number) kVar.J.getF87262a()).floatValue();
            q1Var = (q1) this.A;
            if (q1Var == null) {
                q1Var = new q1(0);
                this.A = q1Var;
            }
            q1Var.b = kVar;
            float fFloatValue2 = ((Number) kVar.K.getF87262a()).floatValue();
            aVar = (in.swiggy.android.mxn.feature.dineout.entityTile.model.a) kVar.A0.getF87262a();
            f2 = fFloatValue2;
            i2 = iT0;
            f3 = fFloatValue;
        }
        if (j3 != 0) {
            m.k0(i2, (LargeEntityTileWidget) this.z);
            m.c0(iR0, (LargeEntityTileWidget) this.z);
            m.i0((LargeEntityTileWidget) this.z, f3);
            m.f0((LargeEntityTileWidget) this.z, f3);
            m.e0((LargeEntityTileWidget) this.z, f2);
            ((LargeEntityTileWidget) this.z).setPostMuteIconClick(q1Var);
            ((LargeEntityTileWidget) this.z).setDataModel(aVar);
            ((LargeEntityTileWidget) this.z).setVm(kVar);
        }
    }

    private final void i0() {
        long j2;
        float f2;
        float fA;
        float opacity;
        float fD;
        float fB;
        String strD;
        int iE;
        int iE2;
        int iE3;
        int iA;
        int iE4;
        String color;
        int iE5;
        AssetPosition position;
        int iE6;
        int i2;
        String str;
        AssetPosition assetPosition;
        int i3;
        float f3;
        AssetStyle style;
        WidgetMargin margin;
        AssetStyle style2;
        WidgetMargin margin2;
        AssetStyle style3;
        AssetStyle style4;
        CategoryItemBorderStyle borderStyle;
        AssetStyle style5;
        WidgetMargin margin3;
        AssetStyle style6;
        CategoryItemBorderStyle borderStyle2;
        AssetStyle style7;
        CategoryItemBorderStyle borderStyle3;
        AssetStyle style8;
        WidgetMargin margin4;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.grid.utils.a aVar = (in.swiggy.android.mxn.grid.utils.a) this.A;
        int i4 = ((j2 & 3) > 0L ? 1 : ((j2 & 3) == 0L ? 0 : -1));
        if (i4 == 0 || aVar == null) {
            i4 = i4;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            fA = 0.0f;
            opacity = 0.0f;
            fD = 0.0f;
            fB = 0.0f;
            strD = null;
            iE = 0;
            iE2 = 0;
            iE3 = 0;
            iA = 0;
            iE4 = 0;
            color = null;
            iE5 = 0;
            position = null;
            iE6 = 0;
            i2 = 0;
        } else {
            AssetData assetData = aVar.f59484a;
            iE4 = (assetData == null || (style8 = assetData.getStyle()) == null || (margin4 = style8.getMargin()) == null) ? 0 : (int) in.swiggy.android.utils.k.e(margin4.getTop(), aVar.b);
            AssetData assetData2 = aVar.f59484a;
            color = (assetData2 == null || (style7 = assetData2.getStyle()) == null || (borderStyle3 = style7.getBorderStyle()) == null) ? null : borderStyle3.getColor();
            AssetData assetData3 = aVar.f59484a;
            opacity = (assetData3 == null || (style6 = assetData3.getStyle()) == null || (borderStyle2 = style6.getBorderStyle()) == null) ? 1.0f : borderStyle2.getOpacity();
            AssetData assetData4 = aVar.f59484a;
            iE5 = (assetData4 == null || (style5 = assetData4.getStyle()) == null || (margin3 = style5.getMargin()) == null) ? 0 : (int) in.swiggy.android.utils.k.e(margin3.getBottom(), aVar.b);
            AssetData assetData5 = aVar.f59484a;
            fD = (assetData5 == null || (style4 = assetData5.getStyle()) == null || (borderStyle = style4.getBorderStyle()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : in.swiggy.android.utils.k.d(borderStyle.getRadius(), aVar.b);
            fB = aVar.b();
            AssetData assetData6 = aVar.f59484a;
            if (assetData6 == null || (style3 = assetData6.getStyle()) == null || (position = style3.getPosition()) == null) {
                position = AssetPosition.POSITION_INVALID;
            }
            AssetData assetData7 = aVar.f59484a;
            iE6 = (assetData7 == null || (style2 = assetData7.getStyle()) == null || (margin2 = style2.getMargin()) == null) ? 0 : (int) in.swiggy.android.utils.k.e(margin2.getStart(), aVar.b);
            AssetData assetData8 = aVar.f59484a;
            iE2 = (assetData8 == null || (style = assetData8.getStyle()) == null || (margin = style.getMargin()) == null) ? 0 : (int) in.swiggy.android.utils.k.e(margin.getEnd(), aVar.b);
            AssetData assetData9 = aVar.f59484a;
            if (assetData9 != null) {
                int height = assetData9.getHeight();
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                iE3 = (int) in.swiggy.android.utils.k.e(height, aVar.b);
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                iE3 = -2;
            }
            AssetData assetData10 = aVar.f59484a;
            int iE7 = assetData10 != null ? (int) in.swiggy.android.utils.k.e(assetData10.getWidth(), aVar.b) : -1;
            if (iE7 <= 0) {
                iA = -2;
                f3 = 2.0f;
            } else {
                f3 = 2.0f;
                iA = iE7 + ((int) (aVar.a() * 2.0f)) + ((int) (aVar.b() * 2.0f));
            }
            AssetData assetData11 = aVar.f59484a;
            int iE8 = assetData11 != null ? (int) in.swiggy.android.utils.k.e(assetData11.getHeight(), aVar.b) : -2;
            int iA2 = iE8 > 0 ? iE8 + ((int) (aVar.a() * f3)) + ((int) (aVar.b() * f3)) : -2;
            fA = aVar.a();
            AssetData assetData12 = aVar.f59484a;
            iE = assetData12 != null ? (int) in.swiggy.android.utils.k.e(assetData12.getWidth(), aVar.b) : -1;
            strD = aVar.d();
            i2 = iA2;
        }
        if (i4 != 0) {
            String str2 = color;
            com.facebook.appevents.c.l0((FrameLayout) this.x, iA);
            com.facebook.appevents.c.k0((FrameLayout) this.x, i2);
            FrameLayout frameLayout = (FrameLayout) this.x;
            int i5 = c0.f58299a;
            frameLayout.getClass();
            ShapeableImageView shapeableImageView = (ShapeableImageView) frameLayout.findViewById(in.swiggy.android.mxn.k.dineout_foreground_image);
            if (fB <= f2 || str2 == null || str2.length() == 0) {
                str = strD;
                assetPosition = position;
                if (shapeableImageView != null) {
                    com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                    mVar.b(fD);
                    shapeableImageView.setShapeAppearanceModel(mVar.a());
                }
            } else {
                try {
                    int color2 = Color.parseColor(str2);
                    assetPosition = position;
                    try {
                        str = strD;
                        try {
                            int iArgb = Color.argb((int) (opacity * 255.0f), Color.red(color2), Color.green(color2), Color.blue(color2));
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(0);
                            gradientDrawable.setCornerRadius(fD + fA + fB);
                            int i6 = (int) fB;
                            gradientDrawable.setStroke(i6, iArgb);
                            gradientDrawable.setColor(0);
                            frameLayout.setBackground(gradientDrawable);
                            frameLayout.setPadding(i6, i6, i6, i6);
                            if (shapeableImageView != null) {
                                if (fD < f2) {
                                    fD = f2;
                                }
                                com.google.android.material.shape.m mVar2 = new com.google.android.material.shape.m();
                                mVar2.b(fD);
                                shapeableImageView.setShapeAppearanceModel(mVar2.a());
                                ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
                                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                                if (layoutParams2 != null) {
                                    int i7 = (int) fA;
                                    layoutParams2.setMargins(i7, i7, i7, i7);
                                }
                                if (iE > 0 && layoutParams2 != null) {
                                    layoutParams2.width = iE;
                                }
                                if (iE3 > 0 && layoutParams2 != null) {
                                    layoutParams2.height = iE3;
                                }
                                shapeableImageView.setLayoutParams(layoutParams2);
                            }
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        str = strD;
                    }
                } catch (Exception unused3) {
                    str = strD;
                    assetPosition = position;
                }
            }
            FrameLayout frameLayout2 = (FrameLayout) this.x;
            frameLayout2.getClass();
            ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
            FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                int i8 = assetPosition == null ? -1 : b0.b[assetPosition.ordinal()];
                if (i8 != 1) {
                    i3 = i8 != 2 ? 17 : 81;
                } else {
                    i3 = 49;
                }
                layoutParams4.gravity = i3;
                layoutParams4.setMargins(iE6, iE4, iE2, iE5);
                frameLayout2.setLayoutParams(layoutParams4);
            }
            androidx.compose.foundation.text.contextmenu.internal.z.D((ShapeableImageView) this.z, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    private final void j0() {
        long j2;
        long j3;
        long j4;
        int i2;
        in.swiggy.android.dls.imageloading.e eVar;
        TextColor textColor;
        in.swiggy.android.dls.imageloading.e eVar2;
        TextColor textColor2;
        in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d dVarF0;
        c1 c1Var;
        TextColor textColor3;
        int i3;
        in.swiggy.android.dls.imageloading.e eVar3;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b bVar = (in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b) this.z;
        long j5 = 12;
        long j6 = 13;
        int i4 = 0;
        in.swiggy.android.dls.imageloading.e eVar4 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = bVar != null ? bVar.p : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 12) == 0 || bVar == null) {
                j4 = 14;
                eVar = null;
                textColor = null;
                eVar3 = null;
                eVar2 = null;
                textColor2 = null;
                dVarF0 = null;
                c1Var = null;
                textColor3 = null;
            } else {
                textColor3 = bVar.u;
                eVar = bVar.s;
                textColor = bVar.w;
                j4 = 14;
                eVar3 = bVar.t;
                eVar2 = bVar.r;
                textColor2 = bVar.v;
                dVarF0 = bVar.F0();
                c1Var = (c1) this.A;
                if (c1Var == null) {
                    c1Var = new c1(8);
                    this.A = c1Var;
                }
                c1Var.b = bVar;
            }
            if ((j2 & j4) != j3) {
                ObservableInt observableInt2 = bVar != null ? bVar.y : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                }
            }
            eVar4 = eVar3;
            i2 = i4;
            i4 = i3;
        } else {
            j3 = 0;
            j5 = 12;
            j6 = 13;
            j4 = 14;
            i2 = 0;
            eVar = null;
            textColor = null;
            eVar2 = null;
            textColor2 = null;
            dVarF0 = null;
            c1Var = null;
            textColor3 = null;
        }
        if ((j2 & j6) != j3) {
            com.facebook.appevents.c.k0((ReminderWidgetV2Item) this.x, i4);
        }
        if ((j2 & j5) != j3) {
            ((ReminderWidgetV2Item) this.x).setCtaMetaImageDataValue(eVar4);
            ((ReminderWidgetV2Item) this.x).setDataModel(dVarF0);
            ((ReminderWidgetV2Item) this.x).setHeaderImageDataValue(eVar);
            ((ReminderWidgetV2Item) this.x).setHeaderTitleColorValue(textColor3);
            ((ReminderWidgetV2Item) this.x).setLeftCtaTextColor(textColor);
            ((ReminderWidgetV2Item) this.x).setProductImageValue(eVar2);
            ((ReminderWidgetV2Item) this.x).setSubTitleColorValue(textColor2);
            androidx.transition.h.S((ReminderWidgetV2Item) this.x, Haptic.Weak, c1Var);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.l0((ReminderWidgetV2Item) this.x, i2);
        }
    }

    private final void l0() {
        long j2;
        String str;
        in.swiggy.android.feature.home.b bVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.instamart.shoppingList.i iVar = (in.swiggy.android.mxn.instamart.shoppingList.i) this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || iVar == null) {
            str = null;
            bVar = null;
        } else {
            str = iVar.f59957a;
            bVar = iVar.b;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0((MaterialCardView) this.z, bVar);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
        }
    }

    private final void m0() {
        long j2;
        String str;
        String str2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.orderdetails.viewmodel.h hVar = (in.swiggy.android.orderdetails.viewmodel.h) this.A;
        long j3 = j2 & 3;
        if (j3 == 0 || hVar == null) {
            str = null;
            str2 = null;
        } else {
            str = hVar.f61225a;
            str2 = hVar.b;
        }
        if (j3 != 0) {
            ((DlsTextView) this.x).setText(str2);
            ((DlsTextView) this.z).setText(str);
        }
    }

    private final void n0() {
        long j2;
        String str;
        int i2;
        Drawable drawable;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.pagination.viewmodels.e eVar = (in.swiggy.android.pagination.viewmodels.e) this.A;
        long j3 = j2 & 3;
        if (j3 == 0 || eVar == null) {
            str = null;
            i2 = 0;
            drawable = null;
        } else {
            i2 = eVar.f61625a;
            str = eVar.f61629f;
            drawable = eVar.b;
        }
        if (j3 != 0) {
            ImageView imageView = (ImageView) this.x;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
            try {
                in.swiggy.android.commonsui.glide.e eVar2 = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
                if (TextUtils.isEmpty(str)) {
                    eVar2.t("").a(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().w(drawable)).c()).P(imageView);
                } else {
                    ((l) eVar2.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str)).a(new in.swiggy.android.commonsui.glide.b().w(drawable)).P(imageView);
                }
            } catch (Throwable th) {
                w.l("l", th);
            }
            m.X((ConstraintLayout) this.z, i2);
        }
    }

    private final void p0() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.pagination.viewmodels.f fVar = (in.swiggy.android.pagination.viewmodels.f) this.A;
        long j3 = 7 & j2;
        int i3 = 0;
        if (j3 != 0) {
            i2 = ((j2 & 6) == 0 || fVar == null) ? 0 : fVar.f61631c;
            ObservableInt observableInt = fVar != null ? fVar.f61632d : null;
            R(0, observableInt);
            if (observableInt != null) {
                i3 = observableInt.b;
            }
        } else {
            i2 = 0;
        }
        if (j3 != 0 && z.p >= 21) {
            ((ProgressBar) this.x).setIndeterminateTintList(ColorStateList.valueOf(i3));
        }
        if ((j2 & 6) == 0 || z.p < 16) {
            return;
        }
        ((ConstraintLayout) this.z).setBackground(new ColorDrawable(i2));
    }

    private final void q0() {
        long j2;
        long j3;
        int iF;
        String str;
        c1 c1Var;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        in.swiggy.android.searchpagecommons.filterpopup.b bVar = (in.swiggy.android.searchpagecommons.filterpopup.b) this.z;
        boolean z = false;
        c1 c1Var2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || bVar == null) {
                c1Var = null;
                str = null;
            } else {
                c1Var = (c1) this.A;
                if (c1Var == null) {
                    c1Var = new c1(24);
                    this.A = c1Var;
                }
                c1Var.b = bVar;
                str = bVar.f63827e;
            }
            if ((j2 & 13) != 0) {
                ObservableField observableField = bVar != null ? bVar.f63829g : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 14) != j3) {
                ObservableBoolean observableBoolean = bVar != null ? bVar.f63828f : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            }
            c1Var2 = c1Var;
        } else {
            j3 = 0;
            iF = 0;
            str = null;
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.o0((AppCompatRadioButton) this.x, c1Var2);
            com.bumptech.glide.d.y0((AppCompatRadioButton) this.x, str);
        }
        if ((j2 & 14) != j3) {
            in.swiggy.android.utils.toolargetool.d.F((AppCompatRadioButton) this.x, z);
        }
        if ((j2 & 13) != j3) {
            com.facebook.appevents.c.y0((AppCompatRadioButton) this.x, iF);
        }
    }

    private final void t0() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.searchresults.shimmer.d dVar = (in.swiggy.android.searchresults.shimmer.d) this.x;
        long j3 = j2 & 3;
        boolean z = (j3 == 0 || dVar == null) ? false : dVar.f64116a;
        if (j3 != 0) {
            com.facebook.appevents.c.z0((LinearLayoutCompat) this.z, z);
            com.facebook.appevents.c.z0((View) this.A, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void v0() {
        long j2;
        long j3;
        ObservableArrayList observableArrayList;
        int iF;
        int iF2;
        in.swiggy.android.dls.cardcontainer.a aVar;
        int i2;
        int iF3;
        int iF4;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        p pVar = (p) this.x;
        long j4 = 64 & j2;
        HashMap map = j4 != 0 ? (HashMap) q.f66378h.getF87262a() : null;
        long j5 = 104;
        if ((127 & j2) != 0) {
            in.swiggy.android.dls.cardcontainer.a aVar2 = ((j2 & 96) == 0 || pVar == null) ? null : pVar.p;
            j3 = 0;
            if ((j2 & 97) != 0) {
                MutableLiveData mutableLiveData = pVar != null ? pVar.t : null;
                O(0, mutableLiveData);
                iF = z.F(mutableLiveData != null ? (Integer) mutableLiveData.getValue() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 98) != 0) {
                MutableLiveData mutableLiveData2 = pVar != null ? pVar.s : null;
                O(1, mutableLiveData2);
                iF2 = z.F(mutableLiveData2 != null ? (Integer) mutableLiveData2.getValue() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 100) != 0) {
                MutableLiveData mutableLiveData3 = pVar != null ? pVar.u : null;
                O(2, mutableLiveData3);
                iF4 = z.F(mutableLiveData3 != null ? (Integer) mutableLiveData3.getValue() : null);
            } else {
                iF4 = 0;
            }
            if ((j2 & 104) != 0) {
                MutableLiveData mutableLiveData4 = pVar != null ? pVar.r : null;
                O(3, mutableLiveData4);
                iF3 = z.F(mutableLiveData4 != null ? (Integer) mutableLiveData4.getValue() : null);
            } else {
                iF3 = 0;
            }
            if ((j2 & 112) != 0) {
                observableArrayList = pVar != null ? pVar.q : null;
                T(4, observableArrayList);
                in.swiggy.android.dls.cardcontainer.a aVar3 = aVar2;
                i2 = iF4;
                aVar = aVar3;
            } else {
                in.swiggy.android.dls.cardcontainer.a aVar4 = aVar2;
                i2 = iF4;
                aVar = aVar4;
                observableArrayList = null;
            }
        } else {
            j3 = 0;
            j5 = 104;
            observableArrayList = null;
            iF = 0;
            iF2 = 0;
            aVar = null;
            i2 = 0;
            iF3 = 0;
        }
        if ((j2 & j5) != j3) {
            m.j0((CardContainer) this.z, iF3);
        }
        if ((j2 & 98) != j3) {
            m.e0((CardContainer) this.z, iF2);
        }
        if ((j2 & 97) != j3) {
            m.i0((CardContainer) this.z, iF);
        }
        if ((j2 & 100) != j3) {
            m.f0((CardContainer) this.z, i2);
        }
        if ((j2 & 96) != j3) {
            ((CardContainer) this.z).setDataModel(aVar);
        }
        if (j4 != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) this.A;
            Drawable drawableQ = com.bumptech.glide.e.q(swiggyCommonRecyclerView.getContext(), in.swiggy.android.commonsui.ui.h.dotted_line_2dp);
            drawableQ.getClass();
            swiggyCommonRecyclerView.h(new in.swiggy.android.commonsui.view.decorations.a(drawableQ));
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.A, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 112) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.A, observableArrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void w0() {
        long j2;
        long j3;
        long j4;
        int iF;
        int iF2;
        int iF3;
        int i2;
        boolean zG;
        ObservableArrayList observableArrayList;
        in.swiggy.android.track.v4.viewmodels.widgetvm.d dVar;
        float f2;
        int i3;
        v0 adapter;
        int size;
        MutableLiveData mutableLiveData;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.e eVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.e) this.A;
        long j5 = 255 & j2;
        long j6 = 208;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j5 != 0) {
            if ((j2 & 193) != 0) {
                MutableLiveData mutableLiveData2 = eVar != null ? eVar.q : null;
                O(0, mutableLiveData2);
                iF2 = z.F(mutableLiveData2 != null ? (Integer) mutableLiveData2.getValue() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 194) != 0) {
                j3 = 224;
                if (eVar != null) {
                    observableArrayList = eVar.p;
                    dVar = eVar.r;
                } else {
                    observableArrayList = null;
                    dVar = null;
                }
                T(1, observableArrayList);
                size = observableArrayList != null ? observableArrayList.size() : 0;
            } else {
                j3 = 224;
                size = 0;
                observableArrayList = null;
                dVar = null;
            }
            if ((j2 & 196) != 0) {
                j4 = 200;
                MutableLiveData mutableLiveData3 = eVar != null ? eVar.f67688l : null;
                O(2, mutableLiveData3);
                iF3 = z.F(mutableLiveData3 != null ? (Integer) mutableLiveData3.getValue() : null);
            } else {
                j4 = 200;
                iF3 = 0;
            }
            if ((j2 & 208) != 0) {
                if (eVar != null) {
                    i2 = eVar.f67685i;
                    mutableLiveData = eVar.f67687k;
                } else {
                    i2 = 0;
                    mutableLiveData = null;
                }
                O(4, mutableLiveData);
                zG = z.G(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
            } else {
                j6 = 208;
                i2 = 0;
                zG = false;
            }
            if ((j2 & j4) != 0) {
                MutableLiveData mutableLiveData4 = eVar != null ? eVar.f67689m : null;
                O(3, mutableLiveData4);
                fD = z.D(mutableLiveData4 != null ? (Float) mutableLiveData4.getValue() : null);
            }
            if ((j2 & j3) != 0) {
                MutableLiveData mutableLiveData5 = eVar != null ? eVar.f67686j : null;
                O(5, mutableLiveData5);
                iF = z.F(mutableLiveData5 != null ? (Integer) mutableLiveData5.getValue() : null);
            } else {
                iF = 0;
            }
            f2 = fD;
            i3 = size;
        } else {
            j6 = 208;
            j3 = 224;
            j4 = 200;
            iF = 0;
            iF2 = 0;
            iF3 = 0;
            i2 = 0;
            zG = false;
            observableArrayList = null;
            dVar = null;
            f2 = 0.0f;
            i3 = 0;
        }
        long j7 = j2 & 194;
        HashMap map = j7 != 0 ? (HashMap) q.f66375e.getF87262a() : null;
        if ((j2 & j4) != 0) {
            v.A((CirclePageIndicator) this.x, f2);
        }
        if ((j2 & 196) != 0) {
            m.d((CirclePageIndicator) this.x, iF3);
        }
        if ((j2 & j3) != 0) {
            CirclePageIndicator circlePageIndicator = (CirclePageIndicator) this.x;
            circlePageIndicator.getClass();
            circlePageIndicator.setCurrentItem(iF);
        }
        if (j7 != 0) {
            ((CirclePageIndicator) this.x).setTotalPagesCount(i3);
            u.q((ViewPager2) this.z, map, observableArrayList, false, dVar);
        }
        if ((j2 & 193) != 0) {
            m.d((ViewPager2) this.z, iF2);
        }
        if ((128 & j2) != 0) {
            ViewPager2 viewPager2 = (ViewPager2) this.z;
            viewPager2.getClass();
            WeakReference weakReference = new WeakReference(viewPager2);
            ViewPager2 viewPager3 = (ViewPager2) weakReference.get();
            if (viewPager3 != null) {
                in.swiggy.android.dodineoutwidgets.di.a.U(viewPager3, 0);
            }
            viewPager2.setOffscreenPageLimit(1);
            androidx.viewpager2.adapter.e eVar2 = new androidx.viewpager2.adapter.e(weakReference, 5);
            androidx.viewpager2.adapter.f fVar = new androidx.viewpager2.adapter.f(weakReference, 3);
            viewPager2.f(eVar2);
            View childAt = viewPager2.getChildAt(0);
            RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.v(fVar);
            }
            ViewPager2 viewPager4 = (ViewPager2) this.z;
            viewPager4.getClass();
            View childAt2 = viewPager4.getChildAt(0);
            RecyclerView recyclerView2 = childAt2 instanceof RecyclerView ? (RecyclerView) childAt2 : null;
            if (recyclerView2 != null) {
                recyclerView2.setNestedScrollingEnabled(false);
            }
        }
        if ((j2 & j6) != 0) {
            u.C((ViewPager2) this.z, zG, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 3:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 32;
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
                            this.y |= 1;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 10:
                return false;
            case 11:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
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
                            this.y |= 1;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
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
                            this.y |= 1;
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
                            this.y |= 1;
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
                            this.y |= 1;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 18:
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return false;
            case 20:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 21:
                return false;
            case 22:
                return false;
            case 23:
                return false;
            case 24:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 32;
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
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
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
                this.A = (j) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.A = (k0) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.x = (m0) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.z = (ShoppingListSearchFragmentViewModel) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.e) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.instamart_widgets.pdp.content.c) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.itemcollection.quicks.viewmodel.e) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.menu.category.d) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.menupage.subpages.couponcard.viewmodels.c cVar = (in.swiggy.android.menupage.subpages.couponcard.viewmodels.c) obj;
                R(1, cVar);
                this.A = cVar;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.menupage.subpages.couponcard.viewmodels.b) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.menupage.subpages.outletselector.viewmodels.a) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.menucommons.viewmodel.e) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.mxn.grid.viewmodels.eatapp.a) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.x = (n) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.mxn.feature.stackedwidget.tabs.c) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.mxn.feature.stackedwidget.tabs.h) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.mxn.feature.stackedwidget.tabs.i) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.mxn.feature.stackedwidget.tabs.h) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (67 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.mxn.grid.utils.a) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(67);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.mxn.instamart.shoppingList.i) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.orderdetails.viewmodel.h) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.pagination.viewmodels.e) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 24:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.pagination.viewmodels.f) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.searchpagecommons.filterpopup.b) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 26:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.searchresults.shimmer.d) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (225 != i2) {
                    return false;
                }
                this.x = (p) obj;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 28:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.track.v4.viewmodels.widgetvm.e) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.track.v4.viewmodels.immersiveads.m) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    @Override // in.swiggy.android.instamart_widgets.generated.callback.a
    public Unit a() {
        switch (this.w) {
            case 5:
                in.swiggy.android.instamart_widgets.pdp.content.c cVar = (in.swiggy.android.instamart_widgets.pdp.content.c) this.z;
                if (cVar != null) {
                    DlsTextView dlsTextView = (DlsTextView) this.x;
                    dlsTextView.getClass();
                    ObservableBoolean observableBoolean = cVar.f54763i;
                    if (!observableBoolean.b && !cVar.f54760f && dlsTextView.getLineCount() > 4 && cVar.o) {
                        observableBoolean.f(true);
                        Function0 function0 = cVar.f54758d;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }
                break;
            default:
                in.swiggy.android.mxn.grid.viewmodels.eatapp.a aVar = (in.swiggy.android.mxn.grid.viewmodels.eatapp.a) this.x;
                if (aVar != null) {
                    in.swiggy.android.mndutils.interfaces.p pVar = aVar.f59574g;
                    CTA action = aVar.f59569a.getAction();
                    in.swiggy.android.mndutils.interfaces.p.d(pVar, action != null ? action.getLink() : null, null, 6);
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x024e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0267  */
    /* JADX WARN: Code duplicated, block: B:225:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:252:0x0334  */
    /* JADX WARN: Code duplicated, block: B:253:0x033d  */
    /* JADX WARN: Code duplicated, block: B:257:0x034f  */
    /* JADX WARN: Code duplicated, block: B:259:0x0357  */
    /* JADX WARN: Code duplicated, block: B:260:0x035a  */
    /* JADX WARN: Code duplicated, block: B:263:0x0360  */
    /* JADX WARN: Code duplicated, block: B:308:0x0458  */
    /* JADX WARN: Code duplicated, block: B:322:0x047c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x047e  */
    /* JADX WARN: Code duplicated, block: B:324:0x0481  */
    /* JADX WARN: Code duplicated, block: B:327:0x0487  */
    /* JADX WARN: Code duplicated, block: B:328:0x048a  */
    /* JADX WARN: Code duplicated, block: B:330:0x048d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x048f  */
    /* JADX WARN: Code duplicated, block: B:332:0x0494  */
    /* JADX WARN: Code duplicated, block: B:333:0x0497  */
    /* JADX WARN: Code duplicated, block: B:336:0x04a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:338:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:341:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:342:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:344:0x04b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:345:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:346:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:348:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:349:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:350:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:353:0x04cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:354:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:355:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:358:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:359:0x04db  */
    /* JADX WARN: Code duplicated, block: B:403:0x055b A[PHI: r4 r5
  0x055b: PHI (r4v24 char) = (r4v59 char), (r4v27 char) binds: [B:388:0x053c, B:400:0x0555] A[DONT_GENERATE, DONT_INLINE]
  0x055b: PHI (r5v38 long) = (r5v37 long), (r5v40 long) binds: [B:388:0x053c, B:400:0x0555] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:449:0x061e  */
    /* JADX WARN: Code duplicated, block: B:490:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:588:0x0861  */
    /* JADX WARN: Code duplicated, block: B:620:0x08c7  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar;
        boolean z;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2;
        long j3;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        ObservableBoolean observableBoolean;
        long j4;
        float f2;
        TextColor textColor;
        Drawable drawableQ;
        String str2;
        w0 w0Var;
        float f3;
        Context context;
        int i3;
        boolean z4;
        boolean z5;
        long j5;
        boolean z6;
        in.swiggy.android.listingkit.f fVar;
        androidx.databinding.q qVar;
        androidx.recyclerview.widget.u uVar;
        in.swiggy.android.listingkit.c cVar;
        HashMap map;
        HashMap map2;
        androidx.databinding.q qVar2;
        long j6;
        String str3;
        androidx.databinding.q qVar3;
        long j7;
        long j8;
        int i4;
        boolean z7;
        int i5;
        int i6;
        int i7;
        TextStyleV2 textStyleV2;
        in.swiggy.android.dls.span.e eVar;
        long j9;
        boolean z8;
        TextUtils.TruncateAt truncateAt;
        long j10;
        long j11;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean2;
        boolean z9;
        ObservableBoolean observableBoolean3;
        long j12;
        String str4;
        in.swiggy.android.mvvm.utils.e eVar2;
        long j13;
        int i8;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float top;
        float right;
        in.swiggy.android.menu.category.c cVar2;
        in.swiggy.android.dls.button.c cVar3;
        in.swiggy.android.menu.category.c cVar4;
        float bottom;
        float left;
        in.swiggy.android.widget.commons.i iVar2;
        int i9;
        float f9;
        float f10;
        ObservableInt observableInt2;
        LabelSpacing labelSpacing;
        long j14;
        String str5;
        long j15;
        TextStyle textStyle;
        String str6;
        long j16;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        long j17;
        boolean z10;
        boolean z11;
        String str7;
        long j18;
        int i10;
        int i11;
        long j19;
        boolean z12;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        boolean zG;
        in.swiggy.android.track.databinding.q qVar4;
        int i12 = this.w;
        int i13 = 3;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        char c2 = 4;
        int i14 = 0;
        boolean zG2 = false;
        boolean z13 = false;
        int i15 = 0;
        boolean z14 = false;
        z = false;
        z = false;
        boolean z15 = false;
        int i16 = 0;
        char c3 = 0;
        boolean z16 = false;
        boolean z17 = false;
        long j20 = 0;
        String str8 = null;
        lifeCycleVideoViewConstants = null;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants2 = null;
        in.swiggy.android.track.databinding.q qVar5 = null;
        in.swiggy.dls.componentkit.eatapp.datamodel.a aVar3 = null;
        String str9 = null;
        String str10 = null;
        switch (i12) {
            case 0:
                synchronized (this) {
                    j2 = this.y;
                    this.y = 0L;
                    break;
                }
                j jVar = (j) this.A;
                long j21 = j2 & 3;
                if (j21 != 0) {
                    if (jVar != null) {
                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVarM0 = jVar.M0();
                        z = jVar.f45806i != CombinedInventoryDisplayType.DISPLAY_TYPE_DROPDOWN;
                        aVar2 = aVarM0;
                    } else {
                        z = false;
                        aVar2 = null;
                    }
                    if (j21 != 0) {
                        j2 = z ? j2 | 8 : j2 | 4;
                    }
                    i14 = z ? 0 : 8;
                    aVar = aVar2;
                } else {
                    aVar = null;
                }
                if ((j2 & 3) != 0) {
                    m.d((FrameLayout) this.x, i14);
                    ((BuyDealGuestCountWidgetV2) this.z).setDataModel(aVar);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.y;
                    this.y = 0L;
                    break;
                }
                k0 k0Var = (k0) this.A;
                if ((j3 & 31) != 0) {
                    if ((j3 & 25) == 0) {
                        str = null;
                    } else {
                        ObservableField observableField = k0Var != null ? k0Var.o2 : null;
                        R(0, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                        } else {
                            str = null;
                        }
                    }
                    if ((j3 & 26) != 0) {
                        if (k0Var != null) {
                            observableBoolean = k0Var.f49390h;
                            z3 = k0Var.f49389g;
                        } else {
                            z3 = false;
                            observableBoolean = null;
                        }
                        R(1, observableBoolean);
                        if ((j3 & 24) != 0) {
                            j3 |= z3 ? 64L : 32L;
                        }
                        boolean z18 = observableBoolean != null ? observableBoolean.b : false;
                        if ((j3 & 24) != 0) {
                            dimension = ((CroutonView) this.z).getResources().getDimension(z3 ? in.swiggy.android.dls.h.spacing_x_small : in.swiggy.android.dls.h.spacing_xx_small);
                        }
                        z2 = z18;
                        z16 = z3;
                    } else {
                        z2 = false;
                    }
                    if ((j3 & 28) == 0) {
                        iVar = null;
                    } else {
                        ObservableField observableField2 = k0Var != null ? k0Var.e1 : null;
                        R(2, observableField2);
                        if (observableField2 != null) {
                            iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField2.e();
                        } else {
                            iVar = null;
                        }
                    }
                    z17 = z2;
                } else {
                    z16 = false;
                    iVar = null;
                    str = null;
                }
                if ((16 & j3) != 0) {
                    in.swiggy.android.foodcartcommons.services.c.U((CroutonView) this.z);
                    CroutonView croutonView = (CroutonView) this.z;
                    com.facebook.appevents.c.W(croutonView, croutonView.getResources().getString(in.swiggy.android.foodcartcommons.f.accessibility_go_to_cart_page), null, null, null, null);
                }
                if ((j3 & 24) != 0) {
                    m.e0((CroutonView) this.z, dimension);
                }
                if ((j3 & 25) != 0 && z.p >= 4) {
                    ((CroutonView) this.z).setContentDescription(str);
                }
                if ((j3 & 28) != 0) {
                    ((CroutonView) this.z).setDataModel(iVar);
                }
                if ((j3 & 26) != 0) {
                    FrameLayout frameLayout = (FrameLayout) this.x;
                    frameLayout.getClass();
                    Context context2 = frameLayout.getContext();
                    context2.getClass();
                    if (com.facebook.appevents.c.E(context2) || z16) {
                        i2 = in.swiggy.dls.componentkit.f.transparent_drawable;
                    } else {
                        i2 = z17 ? in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg_dark : in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg;
                    }
                    frameLayout.setBackgroundResource(i2);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.y;
                    this.y = 0L;
                    break;
                }
                m0 m0Var = (m0) this.x;
                if ((j4 & 7) != 0) {
                    long j22 = j4 & 6;
                    if (j22 != 0) {
                        if (m0Var != null) {
                            str2 = m0Var.f52914d;
                            z4 = m0Var.f52916f;
                            w0Var = (w0) this.A;
                            if (w0Var == null) {
                                w0Var = new w0(25);
                                this.A = w0Var;
                            }
                            w0Var.b = m0Var;
                            z5 = m0Var.f52918h;
                        } else {
                            z4 = false;
                            z5 = false;
                            str2 = null;
                            w0Var = null;
                        }
                        if (j22 != 0) {
                            j4 = z4 ? j4 | FileUtils.ONE_KB : j4 | 512;
                        }
                        if ((j4 & 6) != 0) {
                            j4 |= z5 ? 64L : 32L;
                        }
                        float dimension2 = ((DlsTextView) this.z).getResources().getDimension(z4 ? in.swiggy.android.mxn.i.dimen_16dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp);
                        dimension = ((DlsTextView) this.z).getResources().getDimension(z5 ? in.swiggy.android.mxn.i.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_6dp);
                        f3 = dimension2;
                    } else {
                        f3 = 0.0f;
                        str2 = null;
                        w0Var = null;
                    }
                    ObservableBoolean observableBoolean4 = m0Var != null ? m0Var.f52919i : null;
                    R(0, observableBoolean4);
                    boolean z19 = observableBoolean4 != null ? observableBoolean4.b : false;
                    if ((j4 & 7) != 0) {
                        j4 |= z19 ? 272L : 136L;
                    }
                    textColor = z19 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_MED_EMPHASIS;
                    DlsTextView dlsTextView = (DlsTextView) this.z;
                    if (z19) {
                        context = dlsTextView.getContext();
                        i3 = in.swiggy.android.imPdp.l.bg_product_highlight_tab_selected;
                    } else {
                        context = dlsTextView.getContext();
                        i3 = in.swiggy.android.imPdp.l.bg_product_highlight_tab_unselected;
                    }
                    float f11 = f3;
                    drawableQ = com.bumptech.glide.e.q(context, i3);
                    f2 = f11;
                } else {
                    f2 = 0.0f;
                    textColor = null;
                    drawableQ = null;
                    str2 = null;
                    w0Var = null;
                }
                if ((j4 & 7) != 0) {
                    ((DlsTextView) this.z).setBackground(drawableQ);
                    ((DlsTextView) this.z).setTextColor(textColor);
                }
                if ((j4 & 6) != 0) {
                    com.facebook.appevents.c.o0((DlsTextView) this.z, w0Var);
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str2);
                    m.i0((DlsTextView) this.z, dimension);
                    m.f0((DlsTextView) this.z, f2);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j5 = this.y;
                    this.y = 0L;
                    break;
                }
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = (ShoppingListSearchFragmentViewModel) this.z;
                if ((15 & j5) != 0) {
                    if ((j5 & 12) == 0 || shoppingListSearchFragmentViewModel == null) {
                        fVar = null;
                        uVar = null;
                        cVar = null;
                        map2 = null;
                    } else {
                        fVar = (in.swiggy.android.listingkit.f) shoppingListSearchFragmentViewModel.w.getF87262a();
                        uVar = new androidx.recyclerview.widget.u(shoppingListSearchFragmentViewModel, 15);
                        cVar = (in.swiggy.android.listingkit.c) shoppingListSearchFragmentViewModel.r.getF87262a();
                        map2 = (HashMap) shoppingListSearchFragmentViewModel.o.getF87262a();
                    }
                    if ((j5 & 13) != 0) {
                        qVar2 = shoppingListSearchFragmentViewModel != null ? shoppingListSearchFragmentViewModel.f53262m : null;
                        T(0, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j5 & 14) == 0) {
                        z6 = false;
                    } else {
                        ObservableBoolean observableBoolean5 = shoppingListSearchFragmentViewModel != null ? shoppingListSearchFragmentViewModel.n : null;
                        R(1, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z6 = observableBoolean5.b;
                        } else {
                            z6 = false;
                        }
                    }
                    qVar = qVar2;
                    map = map2;
                } else {
                    z6 = false;
                    fVar = null;
                    qVar = null;
                    uVar = null;
                    cVar = null;
                    map = null;
                }
                if ((8 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.u0((SwiggyCommonRecyclerView) this.x, false);
                }
                if ((12 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.g.o0((SwiggyCommonRecyclerView) this.x, fVar);
                    in.swiggy.android.mvvm.bindingadapters.b.C0((SwiggyCommonRecyclerView) this.x, uVar);
                    in.swiggy.android.mvvm.bindingadapters.b.x0((SwiggyCommonRecyclerView) this.x, cVar);
                    in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.x, map, true, false, null, null, 0, 0, null, false, null);
                }
                if ((j5 & 13) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.x, qVar);
                }
                if ((j5 & 14) != 0) {
                    com.facebook.appevents.c.z0((View) this.A, z6);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j6 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.e eVar3 = (in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.e) this.A;
                if ((15 & j6) != 0) {
                    if ((j6 & 13) != 0) {
                        qVar3 = eVar3 != null ? eVar3.f53277h : null;
                        T(0, qVar3);
                    } else {
                        qVar3 = null;
                    }
                    if ((j6 & 14) == 0) {
                        str3 = null;
                    } else {
                        ObservableField observableField3 = eVar3 != null ? eVar3.f53279j : null;
                        R(1, observableField3);
                        if (observableField3 != null) {
                            str3 = (String) observableField3.e();
                        } else {
                            str3 = null;
                        }
                    }
                } else {
                    str3 = null;
                    qVar3 = null;
                }
                if ((j6 & 14) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str3);
                }
                if ((j6 & 13) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.z, qVar3);
                }
                if ((j6 & 8) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.K0((RecyclerView) this.z, t.E(), true, false, null, null, 0, 0, null, false, null);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j7 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.instamart_widgets.pdp.content.c cVar5 = (in.swiggy.android.instamart_widgets.pdp.content.c) this.z;
                if ((255 & j7) != 0) {
                    if ((j7 & 192) == 0 || cVar5 == null) {
                        i5 = 0;
                        textStyleV2 = null;
                    } else {
                        textStyleV2 = cVar5.f54761g;
                        i5 = cVar5.f54767m;
                    }
                    if ((j7 & 194) == 0) {
                        eVar = null;
                    } else {
                        ObservableField observableField4 = cVar5 != null ? cVar5.f54762h : null;
                        R(1, observableField4);
                        if (observableField4 != null) {
                            eVar = (in.swiggy.android.dls.span.e) observableField4.e();
                        } else {
                            eVar = null;
                        }
                    }
                    if ((j7 & 196) != 0) {
                        j8 = 224;
                        ObservableInt observableInt3 = cVar5 != null ? cVar5.f54766l : null;
                        R(2, observableInt3);
                        if (observableInt3 != null) {
                            i4 = observableInt3.b;
                        }
                        j10 = j7 & 201;
                        if (j10 != 0) {
                            if (cVar5 != null) {
                                observableBoolean3 = cVar5.f54764j;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(3, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z7 = observableBoolean3.b;
                            } else {
                                z7 = false;
                            }
                            if (j10 != 0) {
                                if (z7) {
                                    j7 |= 33280;
                                } else {
                                    j7 |= 16640;
                                }
                            }
                        } else {
                            z7 = false;
                        }
                        j11 = j7 & 208;
                        if (j11 != 0) {
                            if (cVar5 != null) {
                                observableBoolean2 = cVar5.f54765k;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(4, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z9 = observableBoolean2.b;
                            } else {
                                z9 = false;
                            }
                            if (j11 != 0) {
                                if (z9) {
                                    j7 |= 2048;
                                } else {
                                    j7 |= FileUtils.ONE_KB;
                                }
                            }
                            if (z9) {
                                i6 = 8388613;
                            } else {
                                i6 = 8388611;
                            }
                        } else {
                            i6 = 0;
                        }
                        if ((j7 & j8) == 0) {
                            i7 = 0;
                        } else {
                            if (cVar5 != null) {
                                observableInt = cVar5.n;
                            } else {
                                observableInt = null;
                            }
                            R(5, observableInt);
                            if (observableInt != null) {
                                i7 = observableInt.b;
                            } else {
                                i7 = 0;
                            }
                        }
                    } else {
                        j8 = 224;
                    }
                    i4 = 0;
                    j10 = j7 & 201;
                    if (j10 != 0) {
                        if (cVar5 != null) {
                            observableBoolean3 = cVar5.f54764j;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(3, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z7 = observableBoolean3.b;
                        } else {
                            z7 = false;
                        }
                        if (j10 != 0) {
                            if (z7) {
                                j7 |= 33280;
                            } else {
                                j7 |= 16640;
                            }
                        }
                    } else {
                        z7 = false;
                    }
                    j11 = j7 & 208;
                    if (j11 != 0) {
                        if (cVar5 != null) {
                            observableBoolean2 = cVar5.f54765k;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(4, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z9 = observableBoolean2.b;
                        } else {
                            z9 = false;
                        }
                        if (j11 != 0) {
                            if (z9) {
                                j7 |= 2048;
                            } else {
                                j7 |= FileUtils.ONE_KB;
                            }
                        }
                        if (z9) {
                            i6 = 8388613;
                        } else {
                            i6 = 8388611;
                        }
                    } else {
                        i6 = 0;
                    }
                    if ((j7 & j8) == 0) {
                        i7 = 0;
                    } else {
                        if (cVar5 != null) {
                            observableInt = cVar5.n;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            i7 = observableInt.b;
                        } else {
                            i7 = 0;
                        }
                    }
                } else {
                    j8 = 224;
                    i4 = 0;
                    z7 = false;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    textStyleV2 = null;
                    eVar = null;
                }
                if ((j7 & 16640) != 0) {
                    ObservableBoolean observableBoolean6 = cVar5 != null ? cVar5.f54763i : null;
                    R(0, observableBoolean6);
                    boolean z20 = observableBoolean6 != null ? observableBoolean6.b : false;
                    if ((j7 & 256) != 0) {
                        j7 |= z20 ? 131072L : 65536L;
                    }
                    j9 = 0;
                    z8 = (j7 & 16384) != 0 ? !z20 : false;
                    if ((j7 & 256) == 0) {
                        c2 = 0;
                    } else if (!z20) {
                        c2 = 65535;
                    }
                } else {
                    j9 = 0;
                    c2 = 0;
                    z8 = false;
                }
                long j23 = j7 & 201;
                if (j23 == j9) {
                    truncateAt = null;
                } else {
                    c3 = z7 ? (char) 65535 : c2;
                    z = z7 ? true : z8;
                    if (j23 != j9) {
                        j7 |= z ? 8192L : 4096L;
                    }
                    if (z) {
                        truncateAt = null;
                    } else {
                        truncateAt = TextUtils.TruncateAt.END;
                    }
                }
                if ((j7 & 201) != 0) {
                    ((DlsTextView) this.x).setEllipsize(truncateAt);
                    ((DlsTextView) this.x).setMaxLines(c3);
                }
                if ((j7 & j8) != 0) {
                    m.e0((DlsTextView) this.x, i7);
                }
                if ((j7 & 192) != 0) {
                    m.f0((DlsTextView) this.x, i5);
                    ((DlsTextView) this.x).setTextStyleV2(textStyleV2);
                }
                if ((j7 & 196) != 0) {
                    m.i0((DlsTextView) this.x, i4);
                }
                if ((128 & j7) != 0) {
                    DlsTextView dlsTextView2 = (DlsTextView) this.x;
                    in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2 = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.A;
                    dlsTextView2.getClass();
                    gVar2.getClass();
                    dlsTextView2.addOnLayoutChangeListener(new androidx.camera.view.f(gVar2, 5));
                }
                if ((j7 & 194) != 0) {
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.x, eVar);
                }
                if ((j7 & 208) != 0) {
                    ((DlsTextView) this.x).setGravity(i6);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j12 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.itemcollection.quicks.viewmodel.e eVar4 = (in.swiggy.android.itemcollection.quicks.viewmodel.e) this.A;
                long j24 = j12 & 3;
                if (j24 == 0 || eVar4 == null) {
                    str4 = null;
                    eVar2 = null;
                } else {
                    String str11 = eVar4.f55354d;
                    eVar2 = eVar4.f55355e;
                    str4 = str11;
                }
                if (j24 != 0) {
                    in.swiggy.android.widget.griddishfirst.view.di.a.R((View) this.x, eVar2);
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str4);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j13 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.menu.category.d dVar = (in.swiggy.android.menu.category.d) this.z;
                long j25 = j13 & 7;
                if (j25 != 0) {
                    long j26 = j13 & 6;
                    if (j26 != 0) {
                        if (dVar != null) {
                            labelSpacing = (LabelSpacing) dVar.f55683l.getF87262a();
                            cVar4 = dVar.f55684m;
                            cVar3 = (in.swiggy.android.dls.button.c) dVar.n.getF87262a();
                        } else {
                            labelSpacing = null;
                            cVar4 = null;
                            cVar3 = null;
                        }
                        if (labelSpacing != null) {
                            top = labelSpacing.getTop();
                            right = labelSpacing.getRight();
                            left = labelSpacing.getLeft();
                            bottom = labelSpacing.getBottom();
                        }
                        if (dVar != null) {
                            iVar2 = (in.swiggy.android.widget.commons.i) dVar.f55682k.getF87262a();
                        } else {
                            iVar2 = null;
                        }
                        if (j26 != 0 || iVar2 == null) {
                            i9 = 0;
                            f9 = 0.0f;
                            f4 = 0.0f;
                            f10 = 0.0f;
                        } else {
                            dimension = iVar2.f69586g;
                            i9 = iVar2.f69583d;
                            f9 = iVar2.f69588i;
                            f4 = iVar2.f69585f;
                            f10 = iVar2.f69587h;
                        }
                        if (iVar2 != null) {
                            observableInt2 = iVar2.f69584e;
                        } else {
                            observableInt2 = null;
                        }
                        R(0, observableInt2);
                        i8 = observableInt2 != null ? observableInt2.b : 0;
                        i16 = i9;
                        f6 = dimension;
                        dimension = f10;
                        f5 = f9;
                        cVar2 = cVar4;
                        f8 = bottom;
                        f7 = left;
                    } else {
                        cVar4 = null;
                        cVar3 = null;
                    }
                    bottom = 0.0f;
                    top = 0.0f;
                    right = 0.0f;
                    left = 0.0f;
                    if (dVar != null) {
                        iVar2 = (in.swiggy.android.widget.commons.i) dVar.f55682k.getF87262a();
                    } else {
                        iVar2 = null;
                    }
                    if (j26 != 0) {
                        i9 = 0;
                        f9 = 0.0f;
                        f4 = 0.0f;
                        f10 = 0.0f;
                    } else {
                        i9 = 0;
                        f9 = 0.0f;
                        f4 = 0.0f;
                        f10 = 0.0f;
                    }
                    if (iVar2 != null) {
                        observableInt2 = iVar2.f69584e;
                    } else {
                        observableInt2 = null;
                    }
                    R(0, observableInt2);
                    i8 = observableInt2 != null ? observableInt2.b : 0;
                    i16 = i9;
                    f6 = dimension;
                    dimension = f10;
                    f5 = f9;
                    cVar2 = cVar4;
                    f8 = bottom;
                    f7 = left;
                } else {
                    j20 = 0;
                    i8 = 0;
                    f4 = 0.0f;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    top = 0.0f;
                    right = 0.0f;
                    cVar2 = null;
                    cVar3 = null;
                }
                if ((j13 & 6) != j20) {
                    m.g0((View) this.x, dimension);
                    m.j0((View) this.x, f4);
                    m.h0((View) this.x, f5);
                    m.e0((View) this.x, f6);
                    ((View) this.x).setBackgroundColor(i16);
                    m.i0((FullWidthButton) this.A, f7);
                    m.j0((FullWidthButton) this.A, top);
                    m.f0((FullWidthButton) this.A, right);
                    m.e0((FullWidthButton) this.A, f8);
                    com.facebook.appevents.c.o0((FullWidthButton) this.A, cVar2);
                    ((FullWidthButton) this.A).setDataModel(cVar3);
                }
                if (j25 != 0) {
                    com.facebook.appevents.c.k0((View) this.x, i8);
                    return;
                }
                return;
            case 8:
                synchronized (this) {
                    j14 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.menupage.subpages.couponcard.viewmodels.c cVar6 = (in.swiggy.android.menupage.subpages.couponcard.viewmodels.c) this.A;
                long j27 = j14 & 7;
                if (j27 == 0) {
                    str5 = null;
                } else {
                    ObservableField observableField5 = cVar6 != null ? cVar6.v : null;
                    R(0, observableField5);
                    if (observableField5 != null) {
                        str5 = (String) observableField5.e();
                    } else {
                        str5 = null;
                    }
                }
                if (j27 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str5);
                }
                if ((j14 & 4) == 0 || z.p < 4) {
                    return;
                }
                ((ImageView) this.z).setContentDescription(null);
                return;
            case 9:
                synchronized (this) {
                    j15 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.menupage.subpages.couponcard.viewmodels.b bVar = (in.swiggy.android.menupage.subpages.couponcard.viewmodels.b) this.A;
                if ((j15 & 31) != 0) {
                    if ((j15 & 25) == 0) {
                        str6 = null;
                    } else {
                        ObservableField observableField6 = bVar != null ? bVar.f56574d : null;
                        R(0, observableField6);
                        if (observableField6 != null) {
                            str6 = (String) observableField6.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j15 & 26) == 0) {
                        textStyle = null;
                    } else {
                        ObservableField observableField7 = bVar != null ? bVar.f56575e : null;
                        R(1, observableField7);
                        if (observableField7 != null) {
                            textStyle = (TextStyle) observableField7.e();
                        } else {
                            textStyle = null;
                        }
                    }
                    if ((j15 & 28) != 0) {
                        ObservableBoolean observableBoolean7 = bVar != null ? bVar.f56576f : null;
                        R(2, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z15 = observableBoolean7.b;
                        }
                    }
                    str8 = str6;
                } else {
                    textStyle = null;
                }
                if ((j15 & 28) != 0) {
                    com.facebook.appevents.c.z0((View) this.x, z15);
                }
                if ((j15 & 25) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str8);
                }
                if ((j15 & 26) != 0) {
                    u.o((DlsTextView) this.z, textStyle);
                    return;
                }
                return;
            case 10:
                synchronized (this) {
                    j16 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.menupage.subpages.outletselector.viewmodels.a aVar4 = (in.swiggy.android.menupage.subpages.outletselector.viewmodels.a) this.z;
                long j28 = j16 & 3;
                if (j28 == 0 || aVar4 == null) {
                    gVar = null;
                } else {
                    str10 = aVar4.f56636d;
                    gVar = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.A;
                    if (gVar == null) {
                        gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(19);
                        this.A = gVar;
                    }
                    gVar.b = aVar4;
                }
                if (j28 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str10);
                    com.facebook.appevents.c.o0((DlsTextView) this.x, gVar);
                    return;
                }
                return;
            case 11:
                synchronized (this) {
                    j17 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.menucommons.viewmodel.e eVar5 = (in.swiggy.android.menucommons.viewmodel.e) this.A;
                long j29 = j17 & 7;
                if (j29 != 0) {
                    if ((j17 & 6) == 0 || eVar5 == null) {
                        z11 = false;
                        str7 = null;
                    } else {
                        str7 = eVar5.f56181a;
                        z11 = eVar5.b;
                    }
                    ObservableBoolean observableBoolean8 = eVar5 != null ? eVar5.f56184e : null;
                    R(0, observableBoolean8);
                    z10 = observableBoolean8 != null ? observableBoolean8.b : false;
                    str9 = str7;
                    z14 = z11;
                } else {
                    z10 = false;
                }
                if ((j17 & 6) != 0) {
                    com.facebook.appevents.c.z0((View) this.x, z14);
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str9);
                }
                if (j29 != 0) {
                    com.facebook.appevents.c.z0((DlsTextView) this.z, z10);
                    return;
                }
                return;
            case 12:
                synchronized (this) {
                    j18 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.mxn.grid.viewmodels.eatapp.a aVar5 = (in.swiggy.android.mxn.grid.viewmodels.eatapp.a) this.x;
                long j30 = j18 & 7;
                if (j30 != 0) {
                    if ((j18 & 6) == 0 || aVar5 == null) {
                        i11 = 0;
                        i10 = 0;
                    } else {
                        i11 = aVar5.f59570c;
                        i10 = aVar5.b;
                    }
                    ObservableField observableField8 = aVar5 != null ? aVar5.f59576i : null;
                    R(0, observableField8);
                    aVar3 = observableField8 != null ? (in.swiggy.dls.componentkit.eatapp.datamodel.a) observableField8.e() : null;
                    i15 = i11;
                } else {
                    i10 = 0;
                }
                if ((j18 & 6) != 0) {
                    com.facebook.appevents.c.k0((DynamicBanner) this.z, i15);
                    com.facebook.appevents.c.l0((DynamicBanner) this.z, i10);
                }
                if (j30 != 0) {
                    ((DynamicBanner) this.z).setDataModel(aVar3);
                }
                if ((j18 & 4) != 0) {
                    com.facebook.appevents.c.o0((DynamicBanner) this.z, (c1) this.A);
                    return;
                }
                return;
            case 13:
                Z();
                return;
            case 14:
                a0();
                return;
            case 15:
                c0();
                return;
            case 16:
                d0();
                return;
            case 17:
                e0();
                return;
            case 18:
                f0();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                i0();
                return;
            case 20:
                j0();
                return;
            case 21:
                l0();
                return;
            case 22:
                m0();
                return;
            case 23:
                n0();
                return;
            case 24:
                p0();
                return;
            case 25:
                q0();
                return;
            case 26:
                t0();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                v0();
                return;
            case 28:
                w0();
                return;
            default:
                synchronized (this) {
                    j19 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.track.v4.viewmodels.immersiveads.m mVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.m) this.z;
                if ((j19 & 31) != 0) {
                    if ((j19 & 25) != 0) {
                        ObservableField observableField9 = mVar != null ? mVar.E : null;
                        R(0, observableField9);
                        zG = z.G(observableField9 != null ? (Boolean) observableField9.e() : null);
                    } else {
                        zG = false;
                    }
                    if ((j19 & 26) != 0) {
                        ObservableField observableField10 = mVar != null ? mVar.G : null;
                        R(1, observableField10);
                        zG2 = z.G(observableField10 != null ? (Boolean) observableField10.e() : null);
                    }
                    if ((j19 & 24) == 0 || mVar == null) {
                        qVar4 = null;
                        exoPlayerCustomVideoModel = null;
                    } else {
                        qVar4 = (in.swiggy.android.track.databinding.q) this.A;
                        if (qVar4 == null) {
                            qVar4 = new in.swiggy.android.track.databinding.q(i13);
                            this.A = qVar4;
                        }
                        qVar4.b = mVar;
                        exoPlayerCustomVideoModel = mVar.I;
                    }
                    if ((j19 & 28) != 0) {
                        ObservableField observableField11 = mVar != null ? mVar.D : null;
                        R(2, observableField11);
                        if (observableField11 != null) {
                            lifeCycleVideoViewConstants2 = (LifeCycleVideoViewConstants) observableField11.e();
                        }
                    }
                    z12 = zG2;
                    lifeCycleVideoViewConstants = lifeCycleVideoViewConstants2;
                    z13 = zG;
                    qVar5 = qVar4;
                } else {
                    z12 = false;
                    lifeCycleVideoViewConstants = null;
                    exoPlayerCustomVideoModel = null;
                }
                if ((24 & j19) != 0) {
                    com.facebook.appevents.c.o0((ExoPlayerCustomVideoView) this.x, qVar5);
                    ((ExoPlayerCustomVideoView) this.x).bindViewModel(exoPlayerCustomVideoModel);
                }
                if ((j19 & 25) != 0) {
                    ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) this.x;
                    exoPlayerCustomVideoView.getClass();
                    exoPlayerCustomVideoView.setVideoMuted(z13);
                }
                if ((j19 & 26) != 0) {
                    ExoPlayerCustomVideoView exoPlayerCustomVideoView2 = (ExoPlayerCustomVideoView) this.x;
                    exoPlayerCustomVideoView2.getClass();
                    exoPlayerCustomVideoView2.setVideoPlaying(z12);
                }
                if ((j19 & 28) != 0) {
                    com.facebook.appevents.c.I((ExoPlayerCustomVideoView) this.x, lifeCycleVideoViewConstants);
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
                        return this.y != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            case 26:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th28) {
                        throw th28;
                    }
                }
            case 28:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th29) {
                        throw th29;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.y != 0;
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
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 26:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    this.y = 64L;
                    break;
                }
                C();
                return;
            case 28:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
        }
    }
}
