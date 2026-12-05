package in.swiggy.android.accounts.order;

import android.util.ArrayMap;
import androidx.camera.core.impl.utils.executor.i;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BillingDetails;
import com.swiggy.gandalf.widgets.v2.BillingOrderItem;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.FooterInfo;
import com.swiggy.gandalf.widgets.v2.HeaderDetails;
import com.swiggy.gandalf.widgets.v2.LineItem;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.OrderDetails;
import com.swiggy.gandalf.widgets.v2.OrderDetailsBillingWidget;
import com.swiggy.gandalf.widgets.v2.PositionNetflixStyle;
import com.swiggy.gandalf.widgets.v2.ProductOrderDetails;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import com.swiggy.im.v1.AddToCartCard;
import com.swiggy.im.v1.PrintPreviewCard;
import com.swiggy.presentation.dinersone.v1.Overlay;
import com.swiggy.presentation.dinersone.v1.TileCaptionSection;
import com.swiggy.presentation.dinersone.v1.TileMedia;
import com.swiggy.presentation.dinersone.v1.TileMediaSection;
import com.swiggy.sf.foundation.gateway.v1.FeedbackOrderResponse;
import com.swiggy.sf.foundation.gateway.v1.FoodLaunchInfo;
import com.swiggy.sf.foundation.gateway.v1.Payment;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileOverlay;
import in.swiggy.android.tejas.commons.events.grid.model.PositionRankingWidget;
import in.swiggy.android.tejas.commons.events.grid.model.TileCaptionSectionV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileMediaSectionV1;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.events.grid.transformers.EntityTileTextContainerTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.events.grid.transformers.e;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.x0;
import in.swiggy.android.tejas.feature.order.history.model.g;
import in.swiggy.android.tejas.oldapi.network.responses.p;
import in.swiggy.android.tejas.oldapi.network.responses.q;
import in.swiggy.android.tejas.oldapi.network.responses.s;
import in.swiggy.android.tejas.print.data.v;
import in.swiggy.android.track.v4.data.trackactions.model.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29630a;
    public final in.swiggy.android.tejas.commons.transformers.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f29631c;

    public c(ContainerStyleV2Transformer containerStyleV2Transformer, e eVar) {
        this.f29630a = 5;
        this.b = containerStyleV2Transformer;
        this.f29631c = new EntityTileTextContainerTransformer(eVar);
    }

    public List a(Card card) {
        g gVar;
        card.getClass();
        AnyMessage card2 = card.getCard();
        if ((card2 != null ? (OrderDetails) card2.unpackOrNull(OrderDetails.ADAPTER) : null) != null) {
            return z.c((in.swiggy.android.tejas.feature.order.history.model.e) ((in.swiggy.android.tejas.feature.order.history.transformer.a) this.b).transform(card2.unpack(OrderDetails.ADAPTER)));
        }
        if ((card2 != null ? (ProductOrderDetails) card2.unpackOrNull(ProductOrderDetails.ADAPTER) : null) == null || (gVar = (g) ((in.swiggy.android.tejas.feature.order.history.transformer.c) this.f29631c).transform(card2.unpack(ProductOrderDetails.ADAPTER))) == null) {
            return null;
        }
        return z.c(gVar);
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0266  */
    /* JADX WARN: Code duplicated, block: B:131:0x026d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0271  */
    /* JADX WARN: Code duplicated, block: B:134:0x0276  */
    /* JADX WARN: Code duplicated, block: B:136:0x0279  */
    /* JADX WARN: Code duplicated, block: B:137:0x027c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0280  */
    /* JADX WARN: Code duplicated, block: B:140:0x0287  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:152:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:237:0x02f5 A[SYNTHETIC] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.tejas.print.data.b bVar;
        in.swiggy.android.track.v4.data.trackactions.model.a aVar;
        String info;
        LinearGradient linear_gradient;
        TextInfo text;
        TextInfo text2;
        BillingDetails billingDetails;
        boolean strike_through;
        boolean strike_through2;
        String info2;
        String str;
        String color;
        TextStyleV2 textStyleV2L0;
        boolean strike_through3;
        String str2;
        String color2;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV2L1;
        FontName font;
        LabelFont labelFontTransform;
        String info3;
        FontName font2;
        LabelFont labelFontTransform2;
        DlsFontV2 dlsFontV2B0;
        FontName font3;
        LabelFont labelFontTransform3;
        Analytics analytics;
        String link;
        String text3;
        TextInfo sub_title;
        TextInfo title;
        ArrayList arrayList;
        List<Media> media_files;
        int i2 = this.f29630a;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.f29631c;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.b;
        switch (i2) {
            case 0:
                return a((Card) obj);
            case 1:
                AnyMessage anyMessage = (AnyMessage) obj;
                anyMessage.getClass();
                ProtoAdapter<PrintPreviewCard> protoAdapter = PrintPreviewCard.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter) != null) {
                    v vVar = (v) ((in.swiggy.android.tejas.print.transformers.b) cVar2).transform(anyMessage.unpack(protoAdapter));
                    if (vVar != null) {
                        return z.c(vVar);
                    }
                } else {
                    ProtoAdapter<AddToCartCard> protoAdapter2 = AddToCartCard.ADAPTER;
                    if (anyMessage.unpackOrNull(protoAdapter2) != null && (bVar = (in.swiggy.android.tejas.print.data.b) ((in.swiggy.android.tejas.print.transformers.a) cVar).transform(anyMessage.unpack(protoAdapter2))) != null) {
                        return z.c(bVar);
                    }
                }
                return null;
            case 2:
                FoodLaunchInfo foodLaunchInfo = (FoodLaunchInfo) obj;
                foodLaunchInfo.getClass();
                if (foodLaunchInfo.equals(new FoodLaunchInfo(null, null, null, null, null, null, null, 127, null))) {
                    return null;
                }
                q qVar = new q();
                ArrayMap<String, String> arrayMap = new ArrayMap<>();
                arrayMap.putAll(foodLaunchInfo.getOptions());
                qVar.mSettingsList = arrayMap;
                ArrayMap<String, String> arrayMap2 = new ArrayMap<>();
                arrayMap2.putAll(foodLaunchInfo.getXp_config_params());
                qVar.xpConfigMap = arrayMap2;
                b bVar2 = (b) cVar;
                FeedbackOrderResponse feedback = foodLaunchInfo.getFeedback();
                if (feedback == null) {
                    feedback = new FeedbackOrderResponse(null, 0, null, 7, null);
                }
                qVar.mFeedbackData = (s) bVar2.transform(feedback);
                in.swiggy.android.launchApi.aggregated.transformers.abuse.a aVar2 = (in.swiggy.android.launchApi.aggregated.transformers.abuse.a) cVar2;
                Payment payment = foodLaunchInfo.getPayment();
                if (payment == null) {
                    payment = new Payment(null, null, null, 7, null);
                }
                qVar.croutonData = (p) aVar2.transform(payment);
                return qVar;
            case 3:
                OrderDetailsBillingWidget orderDetailsBillingWidget = (OrderDetailsBillingWidget) obj;
                orderDetailsBillingWidget.getClass();
                HeaderDetails header_details = orderDetailsBillingWidget.getHeader_details();
                Cta cta = header_details != null ? header_details.getCta() : null;
                HeaderDetails header_details2 = orderDetailsBillingWidget.getHeader_details();
                String info4 = (header_details2 == null || (title = header_details2.getTitle()) == null) ? null : title.getInfo();
                String str3 = info4 == null ? "" : info4;
                HeaderDetails header_details3 = orderDetailsBillingWidget.getHeader_details();
                String info5 = (header_details3 == null || (sub_title = header_details3.getSub_title()) == null) ? null : sub_title.getInfo();
                String str4 = info5 == null ? "" : info5;
                String str5 = (cta == null || (text3 = cta.getText()) == null || StringsKt.T(text3)) ? null : text3;
                String str6 = (cta == null || (link = cta.getLink()) == null || StringsKt.T(link)) ? null : link;
                AnalyticsData analyticsData = (cta == null || (analytics = cta.getAnalytics()) == null) ? null : (AnalyticsData) cVar.transform(analytics);
                List<BillingOrderItem> order_items = orderDetailsBillingWidget.getOrder_items();
                ArrayList arrayList2 = new ArrayList(b0.q(order_items, 10));
                for (BillingOrderItem billingOrderItem : order_items) {
                    VegClassifier veg_classifier = billingOrderItem.getVeg_classifier();
                    String item_name = billingOrderItem.getItem_name();
                    int item_quantity = billingOrderItem.getItem_quantity();
                    String item_price = billingOrderItem.getItem_price();
                    String customisation_text = billingOrderItem.getCustomisation_text();
                    arrayList2.add(new d(veg_classifier, item_name, item_quantity, item_price, !StringsKt.T(customisation_text) ? customisation_text : null));
                }
                BillingDetails billing_details = orderDetailsBillingWidget.getBilling_details();
                String total_bill_text = billing_details != null ? billing_details.getTotal_bill_text() : null;
                String str7 = total_bill_text == null ? "" : total_bill_text;
                BillingDetails billing_details2 = orderDetailsBillingWidget.getBilling_details();
                if (billing_details2 != null) {
                    List<LineItem> line_items = billing_details2.getLine_items();
                    ArrayList arrayList3 = new ArrayList(b0.q(line_items, 10));
                    for (LineItem lineItem : line_items) {
                        FontTransformer fontTransformer = (FontTransformer) cVar2;
                        TextInfo leading_text = lineItem.getLeading_text();
                        TextInfo trailing_text = lineItem.getTrailing_text();
                        TextInfo intermediate_text = lineItem.getIntermediate_text();
                        String info6 = leading_text != null ? leading_text.getInfo() : null;
                        String str8 = info6 == null ? "" : info6;
                        String color3 = leading_text != null ? leading_text.getColor() : null;
                        if (leading_text == null || (font3 = leading_text.getFont()) == null || (labelFontTransform3 = fontTransformer.transform(font3)) == null) {
                            billingDetails = billing_details2;
                        } else {
                            billingDetails = billing_details2;
                            DlsFontV2 dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontTransform3, null);
                            TextStyleV2 textStyleV2L2 = dlsFontV2B1 != null ? i.l0(dlsFontV2B1) : null;
                            strike_through = false;
                            if (leading_text != null) {
                                strike_through2 = leading_text.getStrike_through();
                            } else {
                                strike_through2 = false;
                            }
                            if (trailing_text != null) {
                                info2 = trailing_text.getInfo();
                            } else {
                                info2 = null;
                            }
                            if (info2 == null) {
                                str = "";
                            } else {
                                str = info2;
                            }
                            if (trailing_text != null) {
                                color = trailing_text.getColor();
                            } else {
                                color = null;
                            }
                            if (trailing_text != null || (font2 = trailing_text.getFont()) == null || (labelFontTransform2 = fontTransformer.transform(font2)) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontTransform2, null)) == null) {
                                textStyleV2L0 = null;
                            } else {
                                textStyleV2L0 = i.l0(dlsFontV2B0);
                            }
                            if (trailing_text != null) {
                                strike_through3 = trailing_text.getStrike_through();
                            } else {
                                strike_through3 = false;
                            }
                            if (intermediate_text != null || (info3 = intermediate_text.getInfo()) == null || StringsKt.T(info3)) {
                                str2 = null;
                            } else {
                                str2 = info3;
                            }
                            if (intermediate_text != null) {
                                color2 = intermediate_text.getColor();
                            } else {
                                color2 = null;
                            }
                            if (intermediate_text != null || (font = intermediate_text.getFont()) == null || (labelFontTransform = fontTransformer.transform(font)) == null) {
                                textStyleV2 = null;
                            } else {
                                textStyleV2 = null;
                                DlsFontV2 dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontTransform, null);
                                if (dlsFontV2B2 != null) {
                                    textStyleV2L1 = i.l0(dlsFontV2B2);
                                }
                                if (intermediate_text != null) {
                                    strike_through = intermediate_text.getStrike_through();
                                }
                                arrayList3.add(new in.swiggy.android.track.v4.data.trackactions.model.b(str8, color3, textStyleV2L2, strike_through2, str, color, textStyleV2L0, strike_through3, str2, color2, textStyleV2L1, strike_through));
                                billing_details2 = billingDetails;
                            }
                            textStyleV2L1 = textStyleV2;
                            if (intermediate_text != null) {
                                strike_through = intermediate_text.getStrike_through();
                            }
                            arrayList3.add(new in.swiggy.android.track.v4.data.trackactions.model.b(str8, color3, textStyleV2L2, strike_through2, str, color, textStyleV2L0, strike_through3, str2, color2, textStyleV2L1, strike_through));
                            billing_details2 = billingDetails;
                        }
                        strike_through = false;
                        if (leading_text != null) {
                            strike_through2 = leading_text.getStrike_through();
                        } else {
                            strike_through2 = false;
                        }
                        if (trailing_text != null) {
                            info2 = trailing_text.getInfo();
                        } else {
                            info2 = null;
                        }
                        if (info2 == null) {
                            str = "";
                        } else {
                            str = info2;
                        }
                        if (trailing_text != null) {
                            color = trailing_text.getColor();
                        } else {
                            color = null;
                        }
                        if (trailing_text != null) {
                            textStyleV2L0 = null;
                        } else {
                            textStyleV2L0 = null;
                        }
                        if (trailing_text != null) {
                            strike_through3 = trailing_text.getStrike_through();
                        } else {
                            strike_through3 = false;
                        }
                        if (intermediate_text != null) {
                            str2 = null;
                        } else {
                            str2 = null;
                        }
                        if (intermediate_text != null) {
                            color2 = intermediate_text.getColor();
                        } else {
                            color2 = null;
                        }
                        if (intermediate_text != null) {
                            textStyleV2 = null;
                            textStyleV2L1 = textStyleV2;
                        } else {
                            textStyleV2 = null;
                            textStyleV2L1 = textStyleV2;
                        }
                        if (intermediate_text != null) {
                            strike_through = intermediate_text.getStrike_through();
                        }
                        arrayList3.add(new in.swiggy.android.track.v4.data.trackactions.model.b(str8, color3, textStyleV2L2, strike_through2, str, color, textStyleV2L0, strike_through3, str2, color2, textStyleV2L1, strike_through));
                        billing_details2 = billingDetails;
                    }
                    BillingDetails billingDetails2 = billing_details2;
                    FooterInfo footer_info = billingDetails2.getFooter_info();
                    if (footer_info == null || (text2 = footer_info.getText()) == null || (info = text2.getInfo()) == null || StringsKt.T(info)) {
                        info = null;
                    }
                    FooterInfo footer_info2 = billingDetails2.getFooter_info();
                    String color4 = (footer_info2 == null || (text = footer_info2.getText()) == null) ? null : text.getColor();
                    FooterInfo footer_info3 = billingDetails2.getFooter_info();
                    aVar = new in.swiggy.android.track.v4.data.trackactions.model.a(arrayList3, info, color4, (footer_info3 == null || (linear_gradient = footer_info3.getLinear_gradient()) == null) ? null : new in.swiggy.android.track.v4.data.trackactions.model.c(linear_gradient.getGradient_direction(), linear_gradient.getColours(), linear_gradient.getOpacities()));
                } else {
                    aVar = null;
                }
                return new in.swiggy.android.track.v4.data.trackactions.model.e(str3, str4, str5, str6, analyticsData, arrayList2, str7, aVar);
            case 4:
                Overlay overlay = (Overlay) obj;
                overlay.getClass();
                if (overlay.equals(new Overlay(null, null, null, 7, null))) {
                    return null;
                }
                Ribbon ribbon = (Ribbon) CollectionsKt.firstOrNull(overlay.getRibbons());
                RestaurantRibbon restaurantRibbon = ribbon != null ? (RestaurantRibbon) ((x0) cVar2).transform(ribbon) : null;
                in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo.d dVar = (in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo.d) cVar;
                PositionNetflixStyle position_style = overlay.getPosition_style();
                if (position_style == null) {
                    position_style = new PositionNetflixStyle(null, null, 0, 0, null, null, null, null, null, 511, null);
                }
                return new EntityTileOverlay(restaurantRibbon, (PositionRankingWidget) dVar.transform(position_style));
            case 5:
                TileCaptionSection tileCaptionSection = (TileCaptionSection) obj;
                tileCaptionSection.getClass();
                if (tileCaptionSection.equals(new TileCaptionSection(null, null, null, 7, null))) {
                    return null;
                }
                ContainerStyleV2Transformer containerStyleV2Transformer = (ContainerStyleV2Transformer) cVar2;
                ContainerStyle container_style = tileCaptionSection.getContainer_style();
                if (container_style == null) {
                    container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
                }
                return new TileCaptionSectionV1((ContainerStyleV2) containerStyleV2Transformer.transform((Object) container_style), ((EntityTileTextContainerTransformer) cVar).transform(tileCaptionSection.getText_containers()));
            default:
                TileMediaSection tileMediaSection = (TileMediaSection) obj;
                tileMediaSection.getClass();
                if (tileMediaSection.equals(new TileMediaSection(null, null, null, 7, null))) {
                    return null;
                }
                TileMedia media = tileMediaSection.getMedia();
                if (media == null || (media_files = media.getMedia_files()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    Iterator<T> it = media_files.iterator();
                    while (it.hasNext()) {
                        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media media2 = (in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media) ((MediaTransformer) cVar2).transform(it.next());
                        if (media2 != null) {
                            arrayList.add(media2);
                        }
                    }
                }
                List list = arrayList;
                if (arrayList == null) {
                    list = EmptyList.f87280a;
                }
                c cVar3 = (c) cVar;
                Overlay overlay2 = tileMediaSection.getOverlay();
                if (overlay2 == null) {
                    overlay2 = new Overlay(null, null, null, 7, null);
                }
                return new TileMediaSectionV1(list, (EntityTileOverlay) cVar3.transform(overlay2));
        }
    }

    public /* synthetic */ c(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, int i2) {
        this.f29630a = i2;
        this.b = cVar;
        this.f29631c = cVar2;
    }

    public c(FontTransformer fontTransformer, in.swiggy.android.tejas.commons.transformers.c cVar) {
        this.f29630a = 3;
        cVar.getClass();
        this.b = fontTransformer;
        this.f29631c = cVar;
    }
}
