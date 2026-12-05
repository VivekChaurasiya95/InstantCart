package in.swiggy.android.tejas.im.configs;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.im.v1.CartConstraints;
import com.swiggy.im.v1.CustomizedItemCard;
import com.swiggy.im.v1.Discount;
import com.swiggy.im.v1.DiscountInfo;
import com.swiggy.im.v1.FeatureFlags;
import com.swiggy.im.v1.ItemPassDetails;
import com.swiggy.im.v1.PageConfigs;
import com.swiggy.im.v1.PdpPageConfigs;
import com.swiggy.im.v1.PodDetails;
import com.swiggy.im.v1.PrintDetails;
import com.swiggy.im.v1.ReelPageConfigs;
import com.swiggy.im.v1.ServiceabilityDetails;
import com.swiggy.im.v1.ServiceabilityStatus;
import com.swiggy.im.v1.Sla;
import com.swiggy.im.v1.StickyBar;
import com.swiggy.im.v1.ThemeConfig;
import com.swiggy.im.v1.UserPass;
import com.swiggy.im.v1.UserPassDetails;
import defpackage.w;
import in.swiggy.android.instamart_base.store.ServiceabilityType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.data.CTA;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final CtaTransformer cta;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c customizeItemCardTransformer;

    @NotNull
    private final dagger.a wireGsonProvider;

    public e(CtaTransformer ctaTransformer, dagger.a aVar, b bVar) {
        aVar.getClass();
        this.cta = ctaTransformer;
        this.wireGsonProvider = aVar;
        this.customizeItemCardTransformer = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.instamart_base.store.data.h hVar;
        Cta cta;
        in.swiggy.android.instamart_base.store.p pVar;
        String str;
        String json;
        List listE0;
        ServiceabilityType serviceabilityType;
        o oVar;
        StylizedText text;
        String json2;
        ReelPageConfigs.HeaderInfo.Image image;
        String message;
        String message2;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = homeConfigData.getPageConfig().getConfig_info().iterator();
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            String str2 = "";
            if ((card != null ? (PageConfigs) card.unpackOrNull(PageConfigs.ADAPTER) : null) != null) {
                PageConfigs pageConfigs = (PageConfigs) card.unpack(PageConfigs.ADAPTER);
                int layout_id = pageConfigs.getLayout_id();
                ArrayList arrayList2 = new ArrayList(b0.q(pageConfigs.getPod_details_list(), 10));
                for (Iterator it2 = r5.iterator(); it2.hasNext(); it2 = it2) {
                    PodDetails podDetails = (PodDetails) it2.next();
                    podDetails.getClass();
                    ServiceabilityDetails serviceability_details = podDetails.getServiceability_details();
                    if (serviceability_details == null) {
                        serviceability_details = new ServiceabilityDetails(null, null, null, null, 15, null);
                    }
                    ServiceabilityStatus serviceability_status = serviceability_details.getServiceability_status();
                    serviceability_status.getClass();
                    in.swiggy.android.instamart_base.store.ServiceabilityStatus serviceabilityStatus = serviceability_status.equals(ServiceabilityStatus.SERVICEABILITY_STATUS_SERVICEABLE.INSTANCE) ? in.swiggy.android.instamart_base.store.ServiceabilityStatus.SERVICEABLE : (!serviceability_status.equals(ServiceabilityStatus.SERVICEABILITY_STATUS_NON_SERVICEABLE.INSTANCE) && serviceability_status.equals(ServiceabilityStatus.SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER.INSTANCE)) ? in.swiggy.android.instamart_base.store.ServiceabilityStatus.SERVICEABLE_WITH_BANNER : in.swiggy.android.instamart_base.store.ServiceabilityStatus.NON_SERVICEABLE;
                    String pod_id = podDetails.getPod_id();
                    PodDetails.Priority priority = podDetails.getPriority();
                    priority.getClass();
                    StoreType storeType = priority.equals(PodDetails.Priority.PRIORITY_PRIMARY.INSTANCE) ? StoreType.PRIMARY : priority.equals(PodDetails.Priority.PRIORITY_SECONDARY.INSTANCE) ? StoreType.SECONDARY : StoreType.INVALID;
                    CartConstraints cart_constraints = podDetails.getCart_constraints();
                    int max_allowed_item_count = cart_constraints != null ? cart_constraints.getMax_allowed_item_count() : 0;
                    CartConstraints cart_constraints2 = podDetails.getCart_constraints();
                    double max_allowed_volume_in_cc = cart_constraints2 != null ? cart_constraints2.getMax_allowed_volume_in_cc() : 0.0d;
                    CartConstraints cart_constraints3 = podDetails.getCart_constraints();
                    double max_allowed_weight_in_grams = cart_constraints3 != null ? cart_constraints3.getMax_allowed_weight_in_grams() : 0.0d;
                    CartConstraints cart_constraints4 = podDetails.getCart_constraints();
                    CartConstraints.BulkCartConstraints bulk_cart_constraints = cart_constraints4 != null ? cart_constraints4.getBulk_cart_constraints() : null;
                    int min_item_count = bulk_cart_constraints != null ? bulk_cart_constraints.getMin_item_count() : 0;
                    double min_weight_in_grams = bulk_cart_constraints != null ? bulk_cart_constraints.getMin_weight_in_grams() : 0.0d;
                    if (min_item_count == 0) {
                        min_item_count = 100000;
                    }
                    if (min_weight_in_grams == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        min_weight_in_grams = 9999999.0d;
                    }
                    in.swiggy.android.instamart_base.store.c cVar = new in.swiggy.android.instamart_base.store.c(min_item_count, min_weight_in_grams);
                    com.swiggy.im.v1.ServiceabilityType serviceability_type = serviceability_details.getServiceability_type();
                    serviceability_type.getClass();
                    if (serviceability_type.equals(com.swiggy.im.v1.ServiceabilityType.SERVICEABILITY_TYPE_FAST_SERVICEABLE.INSTANCE)) {
                        serviceabilityType = ServiceabilityType.FAST_SERVICEABLE;
                    } else if (serviceability_type.equals(com.swiggy.im.v1.ServiceabilityType.SERVICEABILITY_TYPE_REGULAR_SERVICEABLE.INSTANCE)) {
                        serviceabilityType = ServiceabilityType.REGULAR_SERVICEABLE;
                    } else if (serviceability_type.equals(com.swiggy.im.v1.ServiceabilityType.SERVICEABILITY_TYPE_DEFAULT.INSTANCE)) {
                        serviceabilityType = ServiceabilityType.DEFAULT;
                    } else {
                        serviceabilityType = serviceability_type.equals(com.swiggy.im.v1.ServiceabilityType.SERVICEABILITY_TYPE_INVALID.INSTANCE) ? ServiceabilityType.SERVICEABILITY_TYPE_INVALID : ServiceabilityType.REGULAR_SERVICEABLE;
                    }
                    ServiceabilityType serviceabilityType2 = serviceabilityType;
                    Sla sla = serviceability_details.getSla();
                    if (sla == null) {
                        sla = new Sla(null, null, null, null, null, false, null, 127, null);
                    }
                    serviceabilityStatus.getClass();
                    arrayList2.add(new in.swiggy.android.instamart_base.store.l(pod_id, max_allowed_item_count, max_allowed_weight_in_grams, max_allowed_volume_in_cc, cVar, serviceabilityStatus, serviceabilityType2, storeType, new in.swiggy.android.instamart_base.store.i(w.m(sla.getValue_(), " ", sla.getUnit()), sla.getBackground_color(), sla.getText_color(), serviceabilityStatus == in.swiggy.android.instamart_base.store.ServiceabilityStatus.SERVICEABLE || serviceabilityStatus == in.swiggy.android.instamart_base.store.ServiceabilityStatus.SERVICEABLE_WITH_SLOT, sla.getIcon())));
                }
                DiscountInfo discount_info = pageConfigs.getDiscount_info();
                if (discount_info != null) {
                    List<Discount> coupon_less_discount = discount_info.getCoupon_less_discount();
                    ArrayList arrayList3 = new ArrayList(b0.q(coupon_less_discount, 10));
                    for (Discount discount : coupon_less_discount) {
                        discount.getClass();
                        String description = discount.getDescription();
                        String short_description = discount.getShort_description();
                        String discount_type = discount.getDiscount_type();
                        String logo_id = discount.getLogo_id();
                        String title = discount.getTitle();
                        String sub_title = discount.getSub_title();
                        List<String> tnc = discount.getTnc();
                        if (tnc == null || (listE0 = CollectionsKt.E0(tnc)) == null) {
                            listE0 = EmptyList.f87280a;
                        }
                        List list = listE0;
                        String coupon_code = discount.getCoupon_code();
                        Boolean boolValueOf = Boolean.valueOf(discount.getSuper_offer());
                        Double dValueOf = Double.valueOf(discount.getDiscount_cap());
                        String valid_till = discount.getValid_till();
                        String offer_id = discount.getOffer_id();
                        Double dValueOf2 = Double.valueOf(discount.getMinimum_order_value());
                        Double dValueOf3 = Double.valueOf(discount.getDiscount_value());
                        Discount.Nudge nudge = discount.getNudge();
                        if (nudge == null) {
                            nudge = new Discount.Nudge(null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0, 0, null, null, 127, null);
                        }
                        String message3 = nudge.getMessage();
                        String logo_id2 = nudge.getLogo_id();
                        Double dValueOf4 = Double.valueOf(nudge.getThreshold());
                        Integer numValueOf = Integer.valueOf(nudge.getFrequency());
                        Integer numValueOf2 = Integer.valueOf(nudge.getTimeout());
                        Discount.Nudge.CTA cta2 = nudge.getCta();
                        if (cta2 == null) {
                            cta2 = new Discount.Nudge.CTA(null, null, null, 7, null);
                        }
                        in.swiggy.android.instamart_base.store.data.n nVar = new in.swiggy.android.instamart_base.store.data.n(message3, logo_id2, dValueOf4, numValueOf, numValueOf2, new CTA(cta2.getText(), cta2.getLink()));
                        String prev_mov_text = discount.getPrev_mov_text();
                        String post_mov_text = discount.getPost_mov_text();
                        String discount_on_type = discount.getDiscount_on_type();
                        Discount.InclusiveOfferTag inclusive_offer_tag = discount.getInclusive_offer_tag();
                        arrayList3.add(new in.swiggy.android.instamart_base.store.data.e(description, short_description, discount_type, logo_id, title, sub_title, list, coupon_code, boolValueOf, dValueOf, valid_till, offer_id, dValueOf2, dValueOf3, nVar, prev_mov_text, post_mov_text, discount_on_type, inclusive_offer_tag != null ? new in.swiggy.android.instamart_base.store.data.k(inclusive_offer_tag.getText(), inclusive_offer_tag.getAvail_msg(), inclusive_offer_tag.getPrev_mov_text(), inclusive_offer_tag.getPost_mov_text()) : null));
                    }
                    hVar = new in.swiggy.android.instamart_base.store.data.h(b0.r(z.c(arrayList3)));
                } else {
                    hVar = null;
                }
                boolean show_im_launcher_dialog = pageConfigs.getShow_im_launcher_dialog();
                String meta_info = pageConfigs.getMeta_info();
                boolean show_ai_search_results = pageConfigs.getShow_ai_search_results();
                boolean contextual_discovery_widget_shown_on_srp = pageConfigs.getContextual_discovery_widget_shown_on_srp();
                CtaTransformer ctaTransformer = this.cta;
                PrintDetails print_details = pageConfigs.getPrint_details();
                if (print_details == null || (cta = print_details.getUpload_cta()) == null) {
                    cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                }
                in.swiggy.android.tejas.commons.listing.cta.model.CTA ctaTransform = ctaTransformer.transform(cta);
                l lVar = ctaTransform != null ? new l(ctaTransform) : null;
                CartConstraints cart_constraints5 = pageConfigs.getCart_constraints();
                if (cart_constraints5 != null) {
                    int max_allowed_item_count2 = cart_constraints5.getMax_allowed_item_count();
                    double max_allowed_volume_in_cc2 = cart_constraints5.getMax_allowed_volume_in_cc();
                    double max_allowed_weight_in_grams2 = cart_constraints5.getMax_allowed_weight_in_grams();
                    CartConstraints.BulkCartConstraints bulk_cart_constraints2 = cart_constraints5.getBulk_cart_constraints();
                    int min_item_count2 = bulk_cart_constraints2 != null ? bulk_cart_constraints2.getMin_item_count() : 0;
                    double min_weight_in_grams2 = bulk_cart_constraints2 != null ? bulk_cart_constraints2.getMin_weight_in_grams() : 0.0d;
                    if (min_item_count2 == 0) {
                        min_item_count2 = 100000;
                    }
                    if (min_weight_in_grams2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        min_weight_in_grams2 = 9999999.0d;
                    }
                    pVar = new in.swiggy.android.instamart_base.store.p(max_allowed_item_count2, max_allowed_weight_in_grams2, max_allowed_volume_in_cc2, new in.swiggy.android.instamart_base.store.c(min_item_count2, min_weight_in_grams2));
                } else {
                    pVar = null;
                }
                FeatureFlags feature_flags = pageConfigs.getFeature_flags();
                if (feature_flags == null) {
                    str = null;
                    feature_flags = new FeatureFlags(false, null, 3, null);
                } else {
                    str = null;
                }
                in.swiggy.android.instamart_base.store.f fVar = new in.swiggy.android.instamart_base.store.f(feature_flags.getAssortment_3_enabled());
                try {
                    json = GsonInstrumentation.toJson(((in.swiggy.android.tejas.utils.k) ((in.swiggy.android.tejas.im.utils.a) this.wireGsonProvider.get())).a(), pageConfigs);
                } catch (Exception unused) {
                    json = str;
                }
                ThemeConfig theme_config = pageConfigs.getTheme_config();
                p pVar2 = theme_config != null ? new p(theme_config.getBackground_color()) : str;
                l lVar2 = lVar;
                in.swiggy.android.instamart_base.store.p pVar3 = pVar;
                String widget_pagination_state = pageConfigs.getWidget_pagination_state();
                UserPassDetails user_pass_details = pageConfigs.getUser_pass_details();
                Object user_pass = user_pass_details != null ? user_pass_details.getUser_pass() : str;
                if (user_pass == null) {
                    user_pass = EmptyList.f87280a;
                }
                List<UserPass> list2 = (Iterable) user_pass;
                ArrayList arrayList4 = new ArrayList(b0.q(list2, 10));
                for (UserPass userPass : list2) {
                    String spin_id = userPass.getSpin_id();
                    int max_usage = userPass.getMax_usage();
                    int redeemed_count = userPass.getRedeemed_count();
                    UserPass.Comms comms = userPass.getComms();
                    String title2 = comms != null ? comms.getTitle() : str;
                    String str3 = title2 == null ? "" : title2;
                    UserPass.Comms comms2 = userPass.getComms();
                    String description2 = comms2 != null ? comms2.getDescription() : str;
                    arrayList4.add(new r(spin_id, str3, max_usage, redeemed_count, description2 == null ? "" : description2));
                }
                arrayList.add(new i(layout_id, arrayList2, hVar, Boolean.valueOf(show_im_launcher_dialog), meta_info, Boolean.valueOf(show_ai_search_results), Boolean.valueOf(contextual_discovery_widget_shown_on_srp), pVar3, fVar, lVar2, json, pVar2, widget_pagination_state, arrayList4));
            } else if ((card != null ? (PdpPageConfigs) card.unpackOrNull(PdpPageConfigs.ADAPTER) : null) != null) {
                PdpPageConfigs pdpPageConfigs = (PdpPageConfigs) card.unpack(PdpPageConfigs.ADAPTER);
                int pdp_landing_page_image_index = pdpPageConfigs.getPdp_landing_page_image_index();
                int pdp_view_similar_index = pdpPageConfigs.getPdp_view_similar_index();
                StickyBar sticky_bar = pdpPageConfigs.getSticky_bar();
                if (sticky_bar == null || (text = sticky_bar.getText()) == null) {
                    oVar = null;
                } else {
                    CtaTransformer ctaTransformer2 = this.cta;
                    Cta cta3 = text.getCta();
                    if (cta3 == null) {
                        cta3 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                    }
                    in.swiggy.android.tejas.commons.listing.cta.model.CTA ctaTransform2 = ctaTransformer2.transform(cta3);
                    if (ctaTransform2 == null) {
                        ctaTransform2 = new in.swiggy.android.tejas.commons.listing.cta.model.CTA("", null, null, null, null, null, null, null, null, null, null, null, 4094, null);
                    }
                    oVar = new o(text.getBackground_color(), text.getBody(), text.getStart_image_id(), ctaTransform2);
                }
                arrayList.add(new f(pdp_landing_page_image_index, pdp_view_similar_index, oVar));
            } else if ((card != null ? (ReelPageConfigs) card.unpackOrNull(ReelPageConfigs.ADAPTER) : null) != null) {
                ReelPageConfigs reelPageConfigs = (ReelPageConfigs) card.unpack(ReelPageConfigs.ADAPTER);
                Integer numValueOf3 = Integer.valueOf(reelPageConfigs.getTotal_reels());
                try {
                    json2 = GsonInstrumentation.toJson(((in.swiggy.android.tejas.utils.k) ((in.swiggy.android.tejas.im.utils.a) this.wireGsonProvider.get())).a(), reelPageConfigs);
                } catch (Exception unused2) {
                    json2 = null;
                }
                ReelPageConfigs.HeaderInfo header_info = reelPageConfigs.getHeader_info();
                String image_path = (header_info == null || (image = header_info.getImage()) == null) ? null : image.getImage_path();
                arrayList.add(new n(numValueOf3, json2, new m(image_path != null ? image_path : "")));
            } else if ((card != null ? (ItemPassDetails) card.unpackOrNull(ItemPassDetails.ADAPTER) : null) != null) {
                ItemPassDetails itemPassDetails = (ItemPassDetails) card.unpack(ItemPassDetails.ADAPTER);
                String pass_id = itemPassDetails.getPass_id();
                int validity_in_days = itemPassDetails.getValidity_in_days();
                int max_usage2 = itemPassDetails.getMax_usage();
                int max_selectable_items = itemPassDetails.getMax_selectable_items();
                ItemPassDetails.ToastComms maximum_items_selected_comms = itemPassDetails.getMaximum_items_selected_comms();
                if (maximum_items_selected_comms == null || (message = maximum_items_selected_comms.getMessage()) == null) {
                    message = "";
                }
                q qVar = new q(message);
                ItemPassDetails.ToastComms disabled_item_selected_comms = itemPassDetails.getDisabled_item_selected_comms();
                if (disabled_item_selected_comms != null && (message2 = disabled_item_selected_comms.getMessage()) != null) {
                    str2 = message2;
                }
                arrayList.add(new k(pass_id, validity_in_days, max_usage2, max_selectable_items, qVar, new q(str2)));
            } else if ((card != null ? (CustomizedItemCard) card.unpackOrNull(CustomizedItemCard.ADAPTER) : null) != null) {
                CustomizeItemCardEntity customizeItemCardEntity = (CustomizeItemCardEntity) this.customizeItemCardTransformer.transform((CustomizedItemCard) card.unpack(CustomizedItemCard.ADAPTER));
                if (customizeItemCardEntity != null) {
                    arrayList.add(new j(customizeItemCardEntity.getData()));
                }
            } else if ((card != null ? (Cta) card.unpackOrNull(Cta.ADAPTER) : null) != null) {
                in.swiggy.android.tejas.commons.listing.cta.model.CTA ctaTransform3 = this.cta.transform((Cta) card.unpack(Cta.ADAPTER));
                if (ctaTransform3 != null) {
                    arrayList.add(new c(ctaTransform3));
                }
            }
        }
        return arrayList;
    }
}
