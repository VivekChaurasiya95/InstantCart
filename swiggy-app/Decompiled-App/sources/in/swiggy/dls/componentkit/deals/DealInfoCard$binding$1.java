package in.swiggy.dls.componentkit.deals;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.facebook.appevents.c;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import in.swiggy.dls.common_component_kit.view.SemiCircleBackgroundView;
import in.swiggy.dls.componentkit.databinding.k;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class DealInfoCard$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, k> {
    public static final DealInfoCard$binding$1 b = new DealInfoCard$binding$1(2, k.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkDealsInfoCardBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_deals_info_card, viewGroup);
        int i2 = g.call_img;
        ImageView imageView = (ImageView) c.u(viewGroup, i2);
        if (imageView != null) {
            i2 = g.callout_text;
            DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
            if (dlsTextView != null) {
                i2 = g.card_view;
                SemiCircleBackgroundView semiCircleBackgroundView = (SemiCircleBackgroundView) c.u(viewGroup, i2);
                if (semiCircleBackgroundView != null) {
                    i2 = g.cta_1;
                    NormalButton normalButton = (NormalButton) c.u(viewGroup, i2);
                    if (normalButton != null) {
                        i2 = g.cta_2;
                        NormalButton normalButton2 = (NormalButton) c.u(viewGroup, i2);
                        if (normalButton2 != null && (viewU = c.u(viewGroup, (i2 = g.dash_line))) != null) {
                            i2 = g.date_container;
                            if (((ConstraintLayout) c.u(viewGroup, i2)) != null) {
                                i2 = g.day_group;
                                Group group = (Group) c.u(viewGroup, i2);
                                if (group != null) {
                                    i2 = g.deal_date;
                                    DlsTextView dlsTextView2 = (DlsTextView) c.u(viewGroup, i2);
                                    if (dlsTextView2 != null) {
                                        i2 = g.deal_date_exact;
                                        DlsTextView dlsTextView3 = (DlsTextView) c.u(viewGroup, i2);
                                        if (dlsTextView3 != null) {
                                            i2 = g.deal_date_time;
                                            DlsTextView dlsTextView4 = (DlsTextView) c.u(viewGroup, i2);
                                            if (dlsTextView4 != null) {
                                                i2 = g.deal_date_time_exact;
                                                DlsTextView dlsTextView5 = (DlsTextView) c.u(viewGroup, i2);
                                                if (dlsTextView5 != null) {
                                                    i2 = g.deal_number_of_tickets;
                                                    DlsTextView dlsTextView6 = (DlsTextView) c.u(viewGroup, i2);
                                                    if (dlsTextView6 != null) {
                                                        i2 = g.deal_number_of_tickets_text;
                                                        DlsTextView dlsTextView7 = (DlsTextView) c.u(viewGroup, i2);
                                                        if (dlsTextView7 != null) {
                                                            i2 = g.deal_status;
                                                            DlsTextView dlsTextView8 = (DlsTextView) c.u(viewGroup, i2);
                                                            if (dlsTextView8 != null) {
                                                                i2 = g.gradient_view;
                                                                GradientStrokedView gradientStrokedView = (GradientStrokedView) c.u(viewGroup, i2);
                                                                if (gradientStrokedView != null) {
                                                                    i2 = g.guest_container;
                                                                    if (((ConstraintLayout) c.u(viewGroup, i2)) != null) {
                                                                        i2 = g.guest_group;
                                                                        Group group2 = (Group) c.u(viewGroup, i2);
                                                                        if (group2 != null) {
                                                                            i2 = g.left_cut_icon;
                                                                            ImageView imageView2 = (ImageView) c.u(viewGroup, i2);
                                                                            if (imageView2 != null) {
                                                                                i2 = g.location_img;
                                                                                ImageView imageView3 = (ImageView) c.u(viewGroup, i2);
                                                                                if (imageView3 != null) {
                                                                                    i2 = g.nudge_call_out;
                                                                                    NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) c.u(viewGroup, i2);
                                                                                    if (nudgeCallOutView != null) {
                                                                                        i2 = g.offer_details_card;
                                                                                        FrameLayout frameLayout = (FrameLayout) c.u(viewGroup, i2);
                                                                                        if (frameLayout != null) {
                                                                                            i2 = g.offer_details_card_parent;
                                                                                            RelativeLayout relativeLayout = (RelativeLayout) c.u(viewGroup, i2);
                                                                                            if (relativeLayout != null) {
                                                                                                i2 = g.offer_image;
                                                                                                ImageView imageView4 = (ImageView) c.u(viewGroup, i2);
                                                                                                if (imageView4 != null) {
                                                                                                    i2 = g.offer_text;
                                                                                                    DlsTextView dlsTextView9 = (DlsTextView) c.u(viewGroup, i2);
                                                                                                    if (dlsTextView9 != null) {
                                                                                                        i2 = g.offer_text_more_v2;
                                                                                                        DlsTextView dlsTextView10 = (DlsTextView) c.u(viewGroup, i2);
                                                                                                        if (dlsTextView10 != null) {
                                                                                                            i2 = g.offer_text_v2;
                                                                                                            DlsTextView dlsTextView11 = (DlsTextView) c.u(viewGroup, i2);
                                                                                                            if (dlsTextView11 != null) {
                                                                                                                i2 = g.venue;
                                                                                                                DlsTextView dlsTextView12 = (DlsTextView) c.u(viewGroup, i2);
                                                                                                                if (dlsTextView12 != null) {
                                                                                                                    i2 = g.venue_address;
                                                                                                                    DlsTextView dlsTextView13 = (DlsTextView) c.u(viewGroup, i2);
                                                                                                                    if (dlsTextView13 != null && (viewU2 = c.u(viewGroup, (i2 = g.view_dummy))) != null) {
                                                                                                                        return new k(viewGroup, imageView, dlsTextView, semiCircleBackgroundView, normalButton, normalButton2, viewU, group, dlsTextView2, dlsTextView3, dlsTextView4, dlsTextView5, dlsTextView6, dlsTextView7, dlsTextView8, gradientStrokedView, group2, imageView2, imageView3, nudgeCallOutView, frameLayout, relativeLayout, imageView4, dlsTextView9, dlsTextView10, dlsTextView11, dlsTextView12, dlsTextView13, viewU2);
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
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
