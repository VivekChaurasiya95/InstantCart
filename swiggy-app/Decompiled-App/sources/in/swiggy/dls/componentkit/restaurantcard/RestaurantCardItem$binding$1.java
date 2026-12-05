package in.swiggy.dls.componentkit.restaurantcard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.commonsui.ui.databinding.j;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_instamart_item.databinding.z;
import in.swiggy.dls.common_component_kit.view.dotIndicator.CanvasDotIndicator;
import in.swiggy.dls.componentkit.databinding.a2;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.progresswheel.DlsCkProgressWheel;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class RestaurantCardItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, a2> {
    public static final RestaurantCardItem$binding$1 b = new RestaurantCardItem$binding$1(2, a2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkRestaurantCardItemBinding;", 0);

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
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_restaurant_card_item, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.ad_iv;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.badges_layout))) != null) {
            int i3 = in.swiggy.dls.componentkit.g.image1_iv;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewU, i3);
            if (appCompatImageView2 != null) {
                i3 = in.swiggy.dls.componentkit.g.image2_iv;
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(viewU, i3);
                if (appCompatImageView3 != null) {
                    i3 = in.swiggy.dls.componentkit.g.text1_tv;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewU, i3);
                    if (dlsTextView != null) {
                        i3 = in.swiggy.dls.componentkit.g.text2_tv;
                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewU, i3);
                        if (dlsTextView2 != null) {
                            in.swiggy.android.dls.databinding.e eVar = new in.swiggy.android.dls.databinding.e((LinearLayout) viewU, appCompatImageView2, appCompatImageView3, dlsTextView, dlsTextView2, 2);
                            i2 = in.swiggy.dls.componentkit.g.bottom_overlay;
                            View viewU8 = com.facebook.appevents.c.u(viewGroup, i2);
                            if (viewU8 == null || (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.bottom_overlay1))) == null || (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.bottom_overlay2))) == null) {
                                str = "Missing required view with ID: ";
                            } else {
                                i2 = in.swiggy.dls.componentkit.g.bottom_overlay3;
                                str = "Missing required view with ID: ";
                                View viewU9 = com.facebook.appevents.c.u(viewGroup, i2);
                                if (viewU9 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.card_container;
                                    CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (cardContainer != null) {
                                        i2 = in.swiggy.dls.componentkit.g.comms_1;
                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView3 != null) {
                                            i2 = in.swiggy.dls.componentkit.g.current_item;
                                            ItemView itemView = (ItemView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (itemView != null) {
                                                i2 = in.swiggy.dls.componentkit.g.description_1;
                                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (dlsTextView4 != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.description_1_iv;
                                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (appCompatImageView4 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.description_2;
                                                        DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (dlsTextView5 != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.dls_ck_restaurant_offers_layout;
                                                            obj3 = null;
                                                            View viewU10 = com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (viewU10 != null) {
                                                                int i4 = in.swiggy.dls.componentkit.g.expand_group;
                                                                Group group = (Group) com.facebook.appevents.c.u(viewU10, i4);
                                                                if (group != null) {
                                                                    i4 = in.swiggy.dls.componentkit.g.expand_icon;
                                                                    AppCompatImageView appCompatImageView5 = (AppCompatImageView) com.facebook.appevents.c.u(viewU10, i4);
                                                                    if (appCompatImageView5 != null) {
                                                                        i4 = in.swiggy.dls.componentkit.g.more_text;
                                                                        DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewU10, i4);
                                                                        if (dlsTextView6 != null) {
                                                                            i4 = in.swiggy.dls.componentkit.g.offer_image_1;
                                                                            if (((AppCompatImageView) com.facebook.appevents.c.u(viewU10, i4)) != null) {
                                                                                i4 = in.swiggy.dls.componentkit.g.offer_image_2;
                                                                                if (((AppCompatImageView) com.facebook.appevents.c.u(viewU10, i4)) != null) {
                                                                                    i4 = in.swiggy.dls.componentkit.g.offer_image_3;
                                                                                    AppCompatImageView appCompatImageView6 = (AppCompatImageView) com.facebook.appevents.c.u(viewU10, i4);
                                                                                    if (appCompatImageView6 != null) {
                                                                                        i4 = in.swiggy.dls.componentkit.g.offer_text_1;
                                                                                        if (((DlsTextView) com.facebook.appevents.c.u(viewU10, i4)) != null) {
                                                                                            i4 = in.swiggy.dls.componentkit.g.offer_text_2;
                                                                                            if (((DlsTextView) com.facebook.appevents.c.u(viewU10, i4)) != null) {
                                                                                                i4 = in.swiggy.dls.componentkit.g.offer_text_3;
                                                                                                DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(viewU10, i4);
                                                                                                if (dlsTextView7 != null) {
                                                                                                    j jVar = new j((ConstraintLayout) viewU10, (View) group, (View) appCompatImageView5, dlsTextView6, (View) appCompatImageView6, dlsTextView7, 5);
                                                                                                    i2 = in.swiggy.dls.componentkit.g.dls_ck_restaurant_offers_layout_v2;
                                                                                                    View viewU11 = com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                    if (viewU11 != null) {
                                                                                                        int i5 = in.swiggy.dls.componentkit.g.offer_image_1;
                                                                                                        AppCompatImageView appCompatImageView7 = (AppCompatImageView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                        if (appCompatImageView7 != null) {
                                                                                                            i5 = in.swiggy.dls.componentkit.g.offer_image_2;
                                                                                                            AppCompatImageView appCompatImageView8 = (AppCompatImageView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                            if (appCompatImageView8 != null) {
                                                                                                                i5 = in.swiggy.dls.componentkit.g.offer_image_3;
                                                                                                                AppCompatImageView appCompatImageView9 = (AppCompatImageView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                if (appCompatImageView9 != null) {
                                                                                                                    i5 = in.swiggy.dls.componentkit.g.offer_image_4;
                                                                                                                    AppCompatImageView appCompatImageView10 = (AppCompatImageView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                    if (appCompatImageView10 != null) {
                                                                                                                        i5 = in.swiggy.dls.componentkit.g.offer_image_5;
                                                                                                                        AppCompatImageView appCompatImageView11 = (AppCompatImageView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                        if (appCompatImageView11 != null) {
                                                                                                                            i5 = in.swiggy.dls.componentkit.g.offer_text_1;
                                                                                                                            DlsTextView dlsTextView8 = (DlsTextView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                            if (dlsTextView8 != null) {
                                                                                                                                i5 = in.swiggy.dls.componentkit.g.offer_text_2;
                                                                                                                                DlsTextView dlsTextView9 = (DlsTextView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                                if (dlsTextView9 != null) {
                                                                                                                                    i5 = in.swiggy.dls.componentkit.g.offer_text_3;
                                                                                                                                    DlsTextView dlsTextView10 = (DlsTextView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                                    if (dlsTextView10 != null) {
                                                                                                                                        i5 = in.swiggy.dls.componentkit.g.offer_text_4;
                                                                                                                                        DlsTextView dlsTextView11 = (DlsTextView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                                        if (dlsTextView11 != null) {
                                                                                                                                            i5 = in.swiggy.dls.componentkit.g.offer_text_5;
                                                                                                                                            DlsTextView dlsTextView12 = (DlsTextView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                                            if (dlsTextView12 != null) {
                                                                                                                                                i5 = in.swiggy.dls.componentkit.g.see_more_text;
                                                                                                                                                DlsTextView dlsTextView13 = (DlsTextView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                                                if (dlsTextView13 != null) {
                                                                                                                                                    i5 = in.swiggy.dls.componentkit.g.see_more_text_v2;
                                                                                                                                                    DlsTextView dlsTextView14 = (DlsTextView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                                                    if (dlsTextView14 != null && (viewU4 = com.facebook.appevents.c.u(viewU11, (i5 = in.swiggy.dls.componentkit.g.seperator_view))) != null) {
                                                                                                                                                        i5 = in.swiggy.dls.componentkit.g.top_offers_text;
                                                                                                                                                        DlsTextView dlsTextView15 = (DlsTextView) com.facebook.appevents.c.u(viewU11, i5);
                                                                                                                                                        if (dlsTextView15 != null) {
                                                                                                                                                            z zVar = new z((ConstraintLayout) viewU11, appCompatImageView7, appCompatImageView8, appCompatImageView9, appCompatImageView10, appCompatImageView11, dlsTextView8, dlsTextView9, dlsTextView10, dlsTextView11, dlsTextView12, dlsTextView13, dlsTextView14, viewU4, dlsTextView15);
                                                                                                                                                            i2 = in.swiggy.dls.componentkit.g.dls_ck_restaurant_unserviceable_comms_layout;
                                                                                                                                                            View viewU12 = com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                            if (viewU12 != null) {
                                                                                                                                                                i2 = in.swiggy.dls.componentkit.g.extra_actions_layout;
                                                                                                                                                                FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                if (frameLayout != null) {
                                                                                                                                                                    i2 = in.swiggy.dls.componentkit.g.fav_icon;
                                                                                                                                                                    if (((FrameLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null && (viewU5 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.fav_image))) != null) {
                                                                                                                                                                        AppCompatImageView appCompatImageView12 = (AppCompatImageView) viewU5;
                                                                                                                                                                        in.swiggy.android.blpathways.databinding.g gVar = new in.swiggy.android.blpathways.databinding.g(appCompatImageView12, appCompatImageView12, 2);
                                                                                                                                                                        i2 = in.swiggy.dls.componentkit.g.fav_lottie_stub;
                                                                                                                                                                        ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                        if (viewStub != null) {
                                                                                                                                                                            i2 = in.swiggy.dls.componentkit.g.image_recycler_view;
                                                                                                                                                                            AutoScrollRecyclerView autoScrollRecyclerView = (AutoScrollRecyclerView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                            if (autoScrollRecyclerView != null) {
                                                                                                                                                                                i2 = in.swiggy.dls.componentkit.g.in_session_personalisation_text;
                                                                                                                                                                                DlsTextView dlsTextView16 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                if (dlsTextView16 != null) {
                                                                                                                                                                                    i2 = in.swiggy.dls.componentkit.g.kebab_iv;
                                                                                                                                                                                    DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                    if (dlsIcon != null) {
                                                                                                                                                                                        i2 = in.swiggy.dls.componentkit.g.name;
                                                                                                                                                                                        DlsTextView dlsTextView17 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                        if (dlsTextView17 != null) {
                                                                                                                                                                                            i2 = in.swiggy.dls.componentkit.g.overlay_subtext1;
                                                                                                                                                                                            DlsTextView dlsTextView18 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                            if (dlsTextView18 != null) {
                                                                                                                                                                                                i2 = in.swiggy.dls.componentkit.g.overlay_subtext2;
                                                                                                                                                                                                DlsTextView dlsTextView19 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                                if (dlsTextView19 != null) {
                                                                                                                                                                                                    i2 = in.swiggy.dls.componentkit.g.personalisation_icon;
                                                                                                                                                                                                    AppCompatImageView appCompatImageView13 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                                    if (appCompatImageView13 != null) {
                                                                                                                                                                                                        i2 = in.swiggy.dls.componentkit.g.pulse_layout_iv;
                                                                                                                                                                                                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                                        if (imageView != null) {
                                                                                                                                                                                                            i2 = in.swiggy.dls.componentkit.g.resto_loading_icon;
                                                                                                                                                                                                            DlsCkProgressWheel dlsCkProgressWheel = (DlsCkProgressWheel) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                                            if (dlsCkProgressWheel != null) {
                                                                                                                                                                                                                i2 = in.swiggy.dls.componentkit.g.rx_dots;
                                                                                                                                                                                                                CanvasDotIndicator canvasDotIndicator = (CanvasDotIndicator) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                                                if (canvasDotIndicator != null && (viewU6 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.separator_view))) != null && (viewU7 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.sla_layout))) != null) {
                                                                                                                                                                                                                    int i6 = in.swiggy.dls.componentkit.g.free_del_tv;
                                                                                                                                                                                                                    DlsTextView dlsTextView20 = (DlsTextView) com.facebook.appevents.c.u(viewU7, i6);
                                                                                                                                                                                                                    if (dlsTextView20 != null) {
                                                                                                                                                                                                                        i6 = in.swiggy.dls.componentkit.g.sla_icon;
                                                                                                                                                                                                                        AppCompatImageView appCompatImageView14 = (AppCompatImageView) com.facebook.appevents.c.u(viewU7, i6);
                                                                                                                                                                                                                        if (appCompatImageView14 != null) {
                                                                                                                                                                                                                            i6 = in.swiggy.dls.componentkit.g.sla_separator;
                                                                                                                                                                                                                            AppCompatImageView appCompatImageView15 = (AppCompatImageView) com.facebook.appevents.c.u(viewU7, i6);
                                                                                                                                                                                                                            if (appCompatImageView15 != null) {
                                                                                                                                                                                                                                i6 = in.swiggy.dls.componentkit.g.sla_tv;
                                                                                                                                                                                                                                MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(viewU7, i6);
                                                                                                                                                                                                                                if (materialTextView != null) {
                                                                                                                                                                                                                                    in.swiggy.android.dls.databinding.e eVar2 = new in.swiggy.android.dls.databinding.e((ConstraintLayout) viewU7, dlsTextView20, appCompatImageView14, appCompatImageView15, materialTextView, 5);
                                                                                                                                                                                                                                    i2 = in.swiggy.dls.componentkit.g.swiggy_one_layout;
                                                                                                                                                                                                                                    View viewU13 = com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                                                                                                                    if (viewU13 != null) {
                                                                                                                                                                                                                                        int i7 = in.swiggy.dls.componentkit.g.swiggy_one_iv;
                                                                                                                                                                                                                                        AppCompatImageView appCompatImageView16 = (AppCompatImageView) com.facebook.appevents.c.u(viewU13, i7);
                                                                                                                                                                                                                                        if (appCompatImageView16 == null) {
                                                                                                                                                                                                                                            com.google.gson.internal.c.s(str.concat(viewU13.getResources().getResourceName(i7)));
                                                                                                                                                                                                                                            return null;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        FrameLayout frameLayout2 = (FrameLayout) viewU13;
                                                                                                                                                                                                                                        in.swiggy.android.clusterwidget.databinding.g gVar2 = new in.swiggy.android.clusterwidget.databinding.g(frameLayout2, (View) appCompatImageView16, frameLayout2, 7);
                                                                                                                                                                                                                                        int i8 = in.swiggy.dls.componentkit.g.top_overlay;
                                                                                                                                                                                                                                        View viewU14 = com.facebook.appevents.c.u(viewGroup, i8);
                                                                                                                                                                                                                                        if (viewU14 != null) {
                                                                                                                                                                                                                                            return new a2(viewGroup, appCompatImageView, eVar, viewU8, viewU2, viewU3, viewU9, cardContainer, dlsTextView3, itemView, dlsTextView4, appCompatImageView4, dlsTextView5, jVar, zVar, frameLayout, gVar, viewStub, autoScrollRecyclerView, dlsTextView16, dlsIcon, dlsTextView17, dlsTextView18, dlsTextView19, appCompatImageView13, imageView, dlsCkProgressWheel, canvasDotIndicator, viewU6, eVar2, gVar2, viewU14);
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        i2 = i8;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    com.google.gson.internal.c.s(str.concat(viewU7.getResources().getResourceName(i6)));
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
                                                                                                        com.google.gson.internal.c.s(str.concat(viewU11.getResources().getResourceName(i5)));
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
                                                                com.google.gson.internal.c.s(str.concat(viewU10.getResources().getResourceName(i4)));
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
                            obj3 = null;
                        }
                    }
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewU.getResources().getResourceName(i3)));
            return null;
        }
        str = "Missing required view with ID: ";
        obj3 = null;
        com.google.gson.internal.c.s(str.concat(viewGroup.getResources().getResourceName(i2)));
        return obj3;
    }
}
