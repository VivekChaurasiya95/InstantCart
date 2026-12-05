package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_instamart_item.databinding.z;
import in.swiggy.dls.componentkit.databinding.w0;
import in.swiggy.dls.componentkit.util.DlsWordEllipsisTextView;
import in.swiggy.dls.componentkit.view.BlockTouchFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class OrderTrackingStatusCardView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, w0> {
    public static final OrderTrackingStatusCardView$binding$1 b = new OrderTrackingStatusCardView$binding$1(2, w0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutStatusCardViewBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Object obj3;
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        View viewU6;
        View viewU7;
        View viewU8;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_layout_status_card_view, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.background_image;
        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (imageView != null) {
            i2 = in.swiggy.dls.componentkit.g.background_lottie;
            DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
            if (dLSLottieAnimationView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.bullet_1))) != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.bullet_2))) != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.bullet_connector))) != null) {
                i2 = in.swiggy.dls.componentkit.g.bullet_line_1;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.componentkit.g.bullet_line_2;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.dls.componentkit.g.bulleted_view;
                        Group group = (Group) com.facebook.appevents.c.u(viewGroup, i2);
                        if (group != null) {
                            i2 = in.swiggy.dls.componentkit.g.chest_of_drawer_container;
                            LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (linearLayout != null) {
                                i2 = in.swiggy.dls.componentkit.g.collapsed_header_lottie;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (lottieAnimationView != null && (viewU4 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.default_sla_view))) != null) {
                                    int i3 = in.swiggy.dls.componentkit.g.eta_time;
                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewU4, i3);
                                    if (dlsTextView3 != null) {
                                        i3 = in.swiggy.dls.componentkit.g.eta_unit;
                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewU4, i3);
                                        if (dlsTextView4 != null) {
                                            FrameLayout frameLayout = (FrameLayout) viewU4;
                                            in.swiggy.android.dls.databinding.h hVar = new in.swiggy.android.dls.databinding.h((ViewGroup) frameLayout, (View) dlsTextView3, (View) dlsTextView4, (View) frameLayout, 9);
                                            i2 = in.swiggy.dls.componentkit.g.delivery_instructions_header;
                                            DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView5 != null) {
                                                i2 = in.swiggy.dls.componentkit.g.delivery_instructions_header_container;
                                                LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (linearLayout2 != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.delivery_instructions_text;
                                                    DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView6 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.delivery_instructions_trailing_icon;
                                                        ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (imageView2 != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.divider;
                                                            str = "Missing required view with ID: ";
                                                            obj3 = null;
                                                            View viewU9 = com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (viewU9 != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.express_lottie_container;
                                                                ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (viewStub != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.express_sla_view;
                                                                    ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (viewStub2 != null) {
                                                                        i2 = in.swiggy.dls.componentkit.g.header_container;
                                                                        LinearLayout linearLayout3 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (linearLayout3 != null) {
                                                                            i2 = in.swiggy.dls.componentkit.g.header_icon;
                                                                            ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (imageView3 != null) {
                                                                                i2 = in.swiggy.dls.componentkit.g.header_text;
                                                                                DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                if (dlsTextView7 != null) {
                                                                                    i2 = in.swiggy.dls.componentkit.g.mini_map_expand_icon;
                                                                                    ImageView imageView4 = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                    if (imageView4 != null) {
                                                                                        i2 = in.swiggy.dls.componentkit.g.mini_map_holder;
                                                                                        BlockTouchFrameLayout blockTouchFrameLayout = (BlockTouchFrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                        if (blockTouchFrameLayout != null && (viewU5 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.minimized_mode_container))) != null) {
                                                                                            int i4 = in.swiggy.dls.componentkit.g.delivery_instructions_container;
                                                                                            LinearLayout linearLayout4 = (LinearLayout) com.facebook.appevents.c.u(viewU5, i4);
                                                                                            if (linearLayout4 != null) {
                                                                                                i4 = in.swiggy.dls.componentkit.g.delivery_instructions_header;
                                                                                                DlsTextView dlsTextView8 = (DlsTextView) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                if (dlsTextView8 != null) {
                                                                                                    i4 = in.swiggy.dls.componentkit.g.delivery_instructions_text;
                                                                                                    DlsTextView dlsTextView9 = (DlsTextView) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                    if (dlsTextView9 != null) {
                                                                                                        i4 = in.swiggy.dls.componentkit.g.delivery_instructions_trailing_icon;
                                                                                                        ImageView imageView5 = (ImageView) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                        if (imageView5 != null) {
                                                                                                            i4 = in.swiggy.dls.componentkit.g.leading_icon;
                                                                                                            ImageView imageView6 = (ImageView) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                            if (imageView6 != null) {
                                                                                                                i4 = in.swiggy.dls.componentkit.g.leading_text;
                                                                                                                DlsTextView dlsTextView10 = (DlsTextView) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                                if (dlsTextView10 != null) {
                                                                                                                    i4 = in.swiggy.dls.componentkit.g.minimized_content;
                                                                                                                    LinearLayout linearLayout5 = (LinearLayout) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                                    if (linearLayout5 != null) {
                                                                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) viewU5;
                                                                                                                        i4 = in.swiggy.dls.componentkit.g.minimized_top_header;
                                                                                                                        LinearLayout linearLayout6 = (LinearLayout) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                                        if (linearLayout6 != null) {
                                                                                                                            i4 = in.swiggy.dls.componentkit.g.order_status_subtitle;
                                                                                                                            DlsTextView dlsTextView11 = (DlsTextView) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                                            if (dlsTextView11 != null) {
                                                                                                                                i4 = in.swiggy.dls.componentkit.g.order_status_title;
                                                                                                                                DlsTextView dlsTextView12 = (DlsTextView) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                                                if (dlsTextView12 != null) {
                                                                                                                                    i4 = in.swiggy.dls.componentkit.g.secondary_cta_pill;
                                                                                                                                    ViewStub viewStub3 = (ViewStub) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                                                    if (viewStub3 != null && (viewU6 = com.facebook.appevents.c.u(viewU5, (i4 = in.swiggy.dls.componentkit.g.separator_indicator))) != null) {
                                                                                                                                        i4 = in.swiggy.dls.componentkit.g.trailing_text;
                                                                                                                                        DlsTextView dlsTextView13 = (DlsTextView) com.facebook.appevents.c.u(viewU5, i4);
                                                                                                                                        if (dlsTextView13 != null) {
                                                                                                                                            z zVar = new z(constraintLayout, linearLayout4, dlsTextView8, dlsTextView9, imageView5, imageView6, dlsTextView10, linearLayout5, constraintLayout, linearLayout6, dlsTextView11, dlsTextView12, viewStub3, viewU6, dlsTextView13);
                                                                                                                                            i2 = in.swiggy.dls.componentkit.g.modify_order_layout;
                                                                                                                                            ViewStub viewStub4 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                            if (viewStub4 != null && (viewU7 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.otgStampLottiePlaceHolder))) != null) {
                                                                                                                                                i2 = in.swiggy.dls.componentkit.g.primary_bottom_cta_container;
                                                                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                if (constraintLayout2 != null) {
                                                                                                                                                    i2 = in.swiggy.dls.componentkit.g.primary_bottom_text_container;
                                                                                                                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                    if (constraintLayout3 != null) {
                                                                                                                                                        i2 = in.swiggy.dls.componentkit.g.rating_items_row;
                                                                                                                                                        ViewStub viewStub5 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                        if (viewStub5 != null) {
                                                                                                                                                            i2 = in.swiggy.dls.componentkit.g.rating_view;
                                                                                                                                                            ViewStub viewStub6 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                            if (viewStub6 != null) {
                                                                                                                                                                i2 = in.swiggy.dls.componentkit.g.secondary_cta_pill;
                                                                                                                                                                ViewStub viewStub7 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                if (viewStub7 != null && (viewU8 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.sla_click_overlay))) != null) {
                                                                                                                                                                    i2 = in.swiggy.dls.componentkit.g.sla_container;
                                                                                                                                                                    FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                    if (frameLayout2 != null) {
                                                                                                                                                                        i2 = in.swiggy.dls.componentkit.g.sla_lottie;
                                                                                                                                                                        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                        if (dLSLottieAnimationView2 != null) {
                                                                                                                                                                            i2 = in.swiggy.dls.componentkit.g.status_2_line_subtitle;
                                                                                                                                                                            DlsWordEllipsisTextView dlsWordEllipsisTextView = (DlsWordEllipsisTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                            if (dlsWordEllipsisTextView != null) {
                                                                                                                                                                                i2 = in.swiggy.dls.componentkit.g.status_time_icon;
                                                                                                                                                                                ImageView imageView7 = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                if (imageView7 != null) {
                                                                                                                                                                                    i2 = in.swiggy.dls.componentkit.g.status_time_text;
                                                                                                                                                                                    DlsTextView dlsTextView14 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                    if (dlsTextView14 != null) {
                                                                                                                                                                                        i2 = in.swiggy.dls.componentkit.g.status_title;
                                                                                                                                                                                        DlsTextView dlsTextView15 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                        if (dlsTextView15 != null) {
                                                                                                                                                                                            i2 = in.swiggy.dls.componentkit.g.subtitle_barrier;
                                                                                                                                                                                            if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                                                                                                                                                                return new w0(viewGroup, imageView, dLSLottieAnimationView, viewU, viewU2, viewU3, dlsTextView, dlsTextView2, group, linearLayout, lottieAnimationView, hVar, dlsTextView5, linearLayout2, dlsTextView6, imageView2, viewU9, viewStub, viewStub2, linearLayout3, imageView3, dlsTextView7, imageView4, blockTouchFrameLayout, zVar, viewStub4, viewU7, constraintLayout2, constraintLayout3, viewStub5, viewStub6, viewStub7, viewU8, frameLayout2, dLSLottieAnimationView2, dlsWordEllipsisTextView, imageView7, dlsTextView14, dlsTextView15);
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
                                                                                            com.google.gson.internal.c.s(str.concat(viewU5.getResources().getResourceName(i4)));
                                                                                            return null;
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
                                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewU4.getResources().getResourceName(i3)));
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
            str = "Missing required view with ID: ";
            obj3 = null;
        } else {
            str = "Missing required view with ID: ";
            obj3 = null;
        }
        com.google.gson.internal.c.s(str.concat(viewGroup.getResources().getResourceName(i2)));
        return obj3;
    }
}
