package in.swiggy.dls.componentkit.searchbar.hint;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import in.swiggy.dls.common_component_kit.view.dotIndicator.CanvasDotIndicator;
import in.swiggy.dls.componentkit.databinding.h2;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.o;
import in.swiggy.dls.componentkit.snackbar.datamodels.SnackbarItem;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import in.swiggy.dls.do_component_kit.databinding.q1;
import in.swiggy.dls.do_component_kit.databinding.t;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.DineoutMediaContainerView;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;
import in.swiggy.dls.do_component_kit.vouchercard.ui.VoucherCardView;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import io.ktor.http.Url;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82022a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f82023c;

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f82022a = i2;
        this.b = obj;
        this.f82023c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        View viewU;
        View viewU2;
        View viewU3;
        int iQ;
        int i2 = this.f82022a;
        Object obj = this.f82023c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                h2 h2Var = ((SearchQueryHintLayout) obj2).f82002a;
                h2Var.b.setText((String) obj);
                h2Var.f80511c.setText("");
                h2Var.f80511c.setAlpha(1.0f);
                DlsTextView dlsTextView = h2Var.f80512d;
                dlsTextView.setText("");
                dlsTextView.setAlpha(1.0f);
                return Unit.f87273a;
            case 1:
                int i3 = SnackbarItem.f82048d;
                ((in.swiggy.dls.componentkit.snackbar.datamodels.a) obj2).b.invoke();
                Function0 function0 = ((SnackbarItem) obj).f82050c;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 2:
                int i4 = SnackbarItem.f82048d;
                ((in.swiggy.dls.componentkit.snackbar.datamodels.b) obj2).b.invoke();
                Function0 function1 = ((SnackbarItem) obj).f82050c;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.f87273a;
            case 3:
                ((Function1) obj2).invoke(((in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a) obj).f82488a);
                return Unit.f87273a;
            case 4:
                ((androidx.compose.ui.hapticfeedback.c) ((androidx.compose.ui.hapticfeedback.a) obj2)).a(3);
                ((Function0) obj).invoke();
                return Unit.f87273a;
            case 5:
                DineoutMediaContainerView dineoutMediaContainerView = (DineoutMediaContainerView) obj;
                int i5 = DineoutMediaContainerView.f82801f;
                LayoutInflater.from((Context) obj2).inflate(in.swiggy.dls.do_component_kit.g.dls_ck_dineout_media_container, dineoutMediaContainerView);
                int i6 = in.swiggy.dls.do_component_kit.f.ad_tv;
                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(dineoutMediaContainerView, i6);
                if (appCompatImageView != null && (viewU = com.facebook.appevents.c.u(dineoutMediaContainerView, (i6 = in.swiggy.dls.do_component_kit.f.bottom_arc))) != null) {
                    i6 = in.swiggy.dls.do_component_kit.f.custom_video_view;
                    ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) com.facebook.appevents.c.u(dineoutMediaContainerView, i6);
                    if (exoPlayerCustomVideoView != null) {
                        i6 = in.swiggy.dls.do_component_kit.f.default_image;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(dineoutMediaContainerView, i6);
                        if (appCompatImageView2 != null) {
                            i6 = in.swiggy.dls.do_component_kit.f.infinite_recycler_view;
                            AutoScrollRecyclerView autoScrollRecyclerView = (AutoScrollRecyclerView) com.facebook.appevents.c.u(dineoutMediaContainerView, i6);
                            if (autoScrollRecyclerView != null) {
                                i6 = in.swiggy.dls.do_component_kit.f.rx_dots;
                                CanvasDotIndicator canvasDotIndicator = (CanvasDotIndicator) com.facebook.appevents.c.u(dineoutMediaContainerView, i6);
                                if (canvasDotIndicator != null) {
                                    i6 = in.swiggy.dls.do_component_kit.f.vertical_list_fav_icon;
                                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(dineoutMediaContainerView, i6);
                                    if (dLSLottieAnimationView != null) {
                                        return new t(dineoutMediaContainerView, appCompatImageView, viewU, exoPlayerCustomVideoView, appCompatImageView2, autoScrollRecyclerView, canvasDotIndicator, dLSLottieAnimationView);
                                    }
                                }
                            }
                        }
                    }
                }
                com.google.gson.internal.c.s("Missing required view with ID: ".concat(dineoutMediaContainerView.getResources().getResourceName(i6)));
                return null;
            case 6:
                int dimensionPixelSize = ((ConstraintLayout) ((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.a) obj2).u.f44995d).getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_48dp);
                return j.a(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b) obj).f83200e, BusinessLine.Dineout, Integer.valueOf(dimensionPixelSize), Integer.valueOf(dimensionPixelSize), false, false, 994);
            case 7:
                int i7 = DetailHalfCardView.t;
                ((DetailHalfCardView) obj2).p((String) obj);
                return Unit.f87273a;
            case 8:
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar = (in.swiggy.dls.do_component_kit.vouchercard.datamodel.d) obj2;
                int i8 = VoucherCardView.f83338j;
                dVar.D.invoke();
                ((VoucherCardView) obj).l(dVar.v);
                return Unit.f87273a;
            case 9:
                int i9 = VoucherCardView.f83338j;
                AddItemButtonV2 addItemButtonV2 = ((q1) obj2).x;
                addItemButtonV2.B(addItemButtonV2.getQuantity() - 1);
                ((in.swiggy.dls.do_component_kit.vouchercard.datamodel.d) obj).f83311m.invoke();
                return Unit.f87273a;
            case 10:
                int i10 = InstamartCartCroutonV2.M;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Object systemService = ((Context) obj2).getSystemService("window");
                systemService.getClass();
                ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
                return Integer.valueOf(Math.min((int) ((InstamartCartCroutonV2) obj).getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_430dp), displayMetrics.widthPixels));
            case 11:
                InstamartCartCroutonV2 instamartCartCroutonV2 = (InstamartCartCroutonV2) obj2;
                FrameLayout frameLayout = (FrameLayout) obj;
                if (instamartCartCroutonV2.f83455k != null) {
                    h.y(frameLayout, 8, true);
                    h.y(instamartCartCroutonV2.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.b, 8, true);
                }
                return Unit.f87273a;
            case 12:
                OfferFlippingView offerFlippingView = (OfferFlippingView) obj;
                int i11 = OfferFlippingView.f83729l;
                LayoutInflater.from((Context) obj2).inflate(in.swiggy.dls.im.componentkit.e.im_ck_badges_flip_container, offerFlippingView);
                int i12 = in.swiggy.dls.im.componentkit.d.first_dotted_line;
                View viewU4 = com.facebook.appevents.c.u(offerFlippingView, i12);
                if (viewU4 != null) {
                    i12 = in.swiggy.dls.im.componentkit.d.first_view;
                    LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(offerFlippingView, i12);
                    if (linearLayout != null) {
                        i12 = in.swiggy.dls.im.componentkit.d.first_view_tv;
                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(offerFlippingView, i12);
                        if (dlsTextView2 != null) {
                            i12 = in.swiggy.dls.im.componentkit.d.flip_container;
                            if (((FrameLayout) com.facebook.appevents.c.u(offerFlippingView, i12)) != null && (viewU2 = com.facebook.appevents.c.u(offerFlippingView, (i12 = in.swiggy.dls.im.componentkit.d.inventory_separator))) != null) {
                                i12 = in.swiggy.dls.im.componentkit.d.inventoryText;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(offerFlippingView, i12);
                                if (dlsTextView3 != null) {
                                    i12 = in.swiggy.dls.im.componentkit.d.ivInventory;
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(offerFlippingView, i12);
                                    if (appCompatImageView3 != null && (viewU3 = com.facebook.appevents.c.u(offerFlippingView, (i12 = in.swiggy.dls.im.componentkit.d.second_dotted_line))) != null) {
                                        i12 = in.swiggy.dls.im.componentkit.d.second_view;
                                        LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(offerFlippingView, i12);
                                        if (linearLayout2 != null) {
                                            i12 = in.swiggy.dls.im.componentkit.d.second_view_tv;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(offerFlippingView, i12);
                                            if (dlsTextView4 != null) {
                                                return new in.swiggy.dls.im.componentkit.databinding.a(offerFlippingView, viewU4, linearLayout, dlsTextView2, viewU2, dlsTextView3, appCompatImageView3, viewU3, linearLayout2, dlsTextView4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                com.google.gson.internal.c.s("Missing required view with ID: ".concat(offerFlippingView.getResources().getResourceName(i12)));
                return null;
            case 13:
                return new in.swiggy.matchhours.ui.usecase.a((DLSLottieAnimationView) ((MatchHourFloatyView) obj2).f85149a.f79033j, new o((Context) obj, 6));
            case 14:
                in.swiggy.matchhours.ui.animation.message.b bVar = ((in.swiggy.matchhours.ui.animation.message.a) obj2).f85213a;
                TextView textView = bVar.f85216a;
                textView.setText((String) obj);
                textView.setAlpha(1.0f);
                textView.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                bVar.b.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            case 15:
                Url url = (Url) obj;
                String str = url.f86110e;
                if (((ArrayList) obj2).isEmpty() || (iQ = StringsKt.Q(str, IOUtils.DIR_SEPARATOR_UNIX, url.f86113h.f86106a.length() + 3, 4)) == -1) {
                    return "";
                }
                int iZ = StringsKt__StringsKt.z(str, new char[]{'?', '#'}, iQ, false);
                return iZ == -1 ? str.substring(iQ) : str.substring(iQ, iZ);
            default:
                return "Only found " + ((Ref$IntRef) obj2).f87427a + " digits in a row, but need to parse " + ((kotlinx.datetime.internal.format.parser.f) obj).b();
        }
    }
}
