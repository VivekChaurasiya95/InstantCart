package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.instamart.item.component.BaseItemV4Component;
import in.swiggy.android.widget.instamart.item.component.SwiggyFlowView;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements androidx.viewbinding.a {
    public final ViewStub A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseItemV4Component f79201a;
    public final DlsStrikethroughTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsStrikethroughTextView f79202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Space f79203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OfferFlippingView f79204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f79205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MaxSaverPriceV2 f79206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Space f79207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewStub f79208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewStub f79209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ViewStub f79210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Space f79211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DlsTextView f79212m;
    public final Barrier n;
    public final Barrier o;
    public final Barrier p;
    public final DlsTextView q;
    public final LinearLayout r;
    public final DlsTextView s;
    public final DlsTextView t;
    public final View u;
    public final DlsTextView v;
    public final DlsTextView w;
    public final Barrier x;
    public final SwiggyFlowView y;
    public final SwiggyFlowView z;

    public s(BaseItemV4Component baseItemV4Component, DlsStrikethroughTextView dlsStrikethroughTextView, DlsStrikethroughTextView dlsStrikethroughTextView2, Space space, OfferFlippingView offerFlippingView, DlsTextView dlsTextView, MaxSaverPriceV2 maxSaverPriceV2, Space space2, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3, Space space3, DlsTextView dlsTextView2, Barrier barrier, Barrier barrier2, Barrier barrier3, DlsTextView dlsTextView3, LinearLayout linearLayout, DlsTextView dlsTextView4, DlsTextView dlsTextView5, View view, DlsTextView dlsTextView6, DlsTextView dlsTextView7, Barrier barrier4, SwiggyFlowView swiggyFlowView, SwiggyFlowView swiggyFlowView2, ViewStub viewStub4) {
        this.f79201a = baseItemV4Component;
        this.b = dlsStrikethroughTextView;
        this.f79202c = dlsStrikethroughTextView2;
        this.f79203d = space;
        this.f79204e = offerFlippingView;
        this.f79205f = dlsTextView;
        this.f79206g = maxSaverPriceV2;
        this.f79207h = space2;
        this.f79208i = viewStub;
        this.f79209j = viewStub2;
        this.f79210k = viewStub3;
        this.f79211l = space3;
        this.f79212m = dlsTextView2;
        this.n = barrier;
        this.o = barrier2;
        this.p = barrier3;
        this.q = dlsTextView3;
        this.r = linearLayout;
        this.s = dlsTextView4;
        this.t = dlsTextView5;
        this.u = view;
        this.v = dlsTextView6;
        this.w = dlsTextView7;
        this.x = barrier4;
        this.y = swiggyFlowView;
        this.z = swiggyFlowView2;
        this.A = viewStub4;
    }

    public static s a(BaseItemV4Component baseItemV4Component) {
        View viewU;
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
        if (dlsStrikethroughTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.actual_price_v2;
            DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
            if (dlsStrikethroughTextView2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.description_top_anchor;
                Space space = (Space) com.facebook.appevents.c.u(baseItemV4Component, i2);
                if (space != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.flip_container;
                    OfferFlippingView offerFlippingView = (OfferFlippingView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                    if (offerFlippingView != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.item_description;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                        if (dlsTextView != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag;
                            MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) com.facebook.appevents.c.u(baseItemV4Component, i2);
                            if (maxSaverPriceV2 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.max_saver_tag_bottom_spacer;
                                Space space2 = (Space) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                if (space2 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.offer_callout_container;
                                    ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                    if (viewStub != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.offer_tag;
                                        ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                        if (viewStub2 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.pass_price_tag;
                                            ViewStub viewStub3 = (ViewStub) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                            if (viewStub3 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.pass_price_tag_bottom_spacer;
                                                Space space3 = (Space) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                if (space3 != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.ppu;
                                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                    if (dlsTextView2 != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.prices_bottom_barrier;
                                                        Barrier barrier = (Barrier) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                        if (barrier != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.prices_end_barrier;
                                                            Barrier barrier2 = (Barrier) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                            if (barrier2 != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.ratingAndSlaBottomBarrier;
                                                                Barrier barrier3 = (Barrier) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                if (barrier3 != null) {
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.rating_count;
                                                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                    if (dlsTextView3 != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.rating_icon;
                                                                        if (((AppCompatImageView) com.facebook.appevents.c.u(baseItemV4Component, i2)) != null) {
                                                                            i2 = in.swiggy.android.widget_instamart_item.e.ratingSection;
                                                                            LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                            if (linearLayout != null) {
                                                                                i2 = in.swiggy.android.widget_instamart_item.e.rating_value;
                                                                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                                if (dlsTextView4 != null) {
                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.selling_price;
                                                                                    DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                                    if (dlsTextView5 != null && (viewU = com.facebook.appevents.c.u(baseItemV4Component, (i2 = in.swiggy.android.widget_instamart_item.e.sla_separator))) != null) {
                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.sla_text;
                                                                                        DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                                        if (dlsTextView6 != null) {
                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.slot_info_msg;
                                                                                            DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                                            if (dlsTextView7 != null) {
                                                                                                i2 = in.swiggy.android.widget_instamart_item.e.tags_bottom_barrier;
                                                                                                Barrier barrier4 = (Barrier) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                                                if (barrier4 != null) {
                                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.variant_quantity_tags;
                                                                                                    SwiggyFlowView swiggyFlowView = (SwiggyFlowView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                                                    if (swiggyFlowView != null) {
                                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.variation_tags_flow;
                                                                                                        SwiggyFlowView swiggyFlowView2 = (SwiggyFlowView) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                                                        if (swiggyFlowView2 != null) {
                                                                                                            i2 = in.swiggy.android.widget_instamart_item.e.view_similar_container;
                                                                                                            ViewStub viewStub4 = (ViewStub) com.facebook.appevents.c.u(baseItemV4Component, i2);
                                                                                                            if (viewStub4 != null) {
                                                                                                                return new s(baseItemV4Component, dlsStrikethroughTextView, dlsStrikethroughTextView2, space, offerFlippingView, dlsTextView, maxSaverPriceV2, space2, viewStub, viewStub2, viewStub3, space3, dlsTextView2, barrier, barrier2, barrier3, dlsTextView3, linearLayout, dlsTextView4, dlsTextView5, viewU, dlsTextView6, dlsTextView7, barrier4, swiggyFlowView, swiggyFlowView2, viewStub4);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(baseItemV4Component.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79201a;
    }
}
