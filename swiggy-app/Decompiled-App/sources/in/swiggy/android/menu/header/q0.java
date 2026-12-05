package in.swiggy.android.menu.header;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.CommsStyling;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f55982a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f55983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f55984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f55985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f55986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f55987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f55988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f55989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f55990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f55991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f55992l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f55993m;
    public boolean n;
    public final ObservableField o;
    public final int p;
    public final Drawable q;
    public final ObservableField r;
    public final ObservableField s;
    public final ObservableField t;
    public final boolean u;
    public final androidx.camera.view.n v;

    /* JADX WARN: Code duplicated, block: B:102:0x025d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0262  */
    /* JADX WARN: Code duplicated, block: B:105:0x0266  */
    /* JADX WARN: Code duplicated, block: B:106:0x026b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0275  */
    /* JADX WARN: Code duplicated, block: B:112:0x0279  */
    /* JADX WARN: Code duplicated, block: B:118:0x0286  */
    /* JADX WARN: Code duplicated, block: B:119:0x0289  */
    /* JADX WARN: Code duplicated, block: B:124:0x029f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:30:0x0109  */
    /* JADX WARN: Code duplicated, block: B:36:0x011a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0121  */
    /* JADX WARN: Code duplicated, block: B:40:0x012c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0145  */
    /* JADX WARN: Code duplicated, block: B:44:0x0158  */
    /* JADX WARN: Code duplicated, block: B:47:0x0172  */
    /* JADX WARN: Code duplicated, block: B:51:0x0185  */
    /* JADX WARN: Code duplicated, block: B:53:0x018b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0198  */
    /* JADX WARN: Code duplicated, block: B:57:0x019e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0223  */
    /* JADX WARN: Code duplicated, block: B:92:0x0229  */
    /* JADX WARN: Code duplicated, block: B:99:0x024f  */
    public q0(Restaurant restaurant, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar, Map map) {
        ObservableField observableField;
        boolean z;
        SwiggyOneInfo swiggyOneInfo;
        boolean z2;
        String str;
        Object obj;
        Boolean bool;
        SwiggyOneInfo swiggyOneInfo2;
        String exclusiveOfferMessage;
        SwiggyOneInfo swiggyOneInfo3;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer badgeType;
        String offerBackgroundImage;
        SwiggyOneInfo swiggyOneInfo4;
        String logo;
        String freeDeliveryTextColor;
        String offerTextColor;
        SwiggyOneLogo logoCtx;
        String nonSwiggyOneFreedelMessage;
        SwiggyOneInfo swiggyOneInfo5;
        Integer badgeType2;
        Drawable drawableF;
        Integer badgeType3;
        restaurant.getClass();
        map.getClass();
        this.f55982a = kVar;
        this.b = kotlin.jvm.internal.q.a(q0.class).f();
        ObservableField observableField2 = new ObservableField("https://media-assets.swiggy.com/swiggy/raw/upload/InstamartAssets/Swiggy%20One/One_animation_badge.json");
        this.f55983c = observableField2;
        ObservableField observableField3 = new ObservableField("");
        this.f55984d = observableField3;
        ObservableInt observableInt = new ObservableInt(0);
        this.f55985e = observableInt;
        Boolean bool2 = Boolean.FALSE;
        ObservableField observableField4 = new ObservableField(bool2);
        this.f55986f = observableField4;
        ObservableField observableField5 = new ObservableField(bool2);
        this.f55987g = observableField5;
        ObservableField observableField6 = new ObservableField();
        this.f55988h = observableField6;
        ObservableField observableField7 = new ObservableField();
        this.f55989i = observableField7;
        this.f55990j = kVar.f(in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w);
        this.f55991k = LazyKt.lazy(new a(this, 3));
        this.f55992l = "impression-one-benefit-badge";
        this.f55993m = new ObservableField(bool2);
        this.o = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.p = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        ObservableField observableField8 = new ObservableField();
        this.r = observableField8;
        ObservableField observableField9 = new ObservableField();
        this.s = observableField9;
        ObservableField observableField10 = new ObservableField(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        this.t = observableField10;
        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
        String str6 = null;
        CommsStyling commsStyling = orderabilityCommunication != null ? orderabilityCommunication.getCommsStyling() : null;
        SwiggyOneInfo swiggyOneInfo6 = restaurant.swiggyOneInfo;
        if (swiggyOneInfo6 != null) {
            Integer badgeType4 = swiggyOneInfo6.getBadgeType();
            observableField = observableField10;
            z = badgeType4 != null && badgeType4.intValue() == 4;
            this.u = z;
            swiggyOneInfo = restaurant.swiggyOneInfo;
            if (swiggyOneInfo != null || (badgeType3 = swiggyOneInfo.getBadgeType()) == null) {
                z2 = z;
            } else {
                int iIntValue = badgeType3.intValue();
                z2 = z;
                if (iIntValue == 1) {
                    observableField4.f(Boolean.TRUE);
                } else if (iIntValue != 3) {
                    observableField4.f(bool2);
                    observableField5.f(bool2);
                } else {
                    observableField5.f(Boolean.TRUE);
                }
            }
            if (Intrinsics.e(observableField4.b, bool2)) {
                swiggyOneInfo5 = restaurant.swiggyOneInfo;
                if (swiggyOneInfo5 != null && (badgeType2 = swiggyOneInfo5.getBadgeType()) != null) {
                    if (badgeType2.intValue() == 2) {
                        drawableF = kVar.f(in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo);
                    } else {
                        drawableF = kVar.f(in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w);
                    }
                    this.f55990j = drawableF;
                }
                str = "impression-one-benefit-badge";
            } else {
                observableField2.f(sharedPreferences.getString("now_on_one_lottie_url", "https://media-assets.swiggy.com/swiggy/raw/upload/InstamartAssets/Swiggy%20One/One_animation_badge.json"));
                str = "impression-now-on-one-badge";
            }
            this.f55992l = str;
            obj = observableField5.b;
            bool = Boolean.TRUE;
            if (Intrinsics.e(obj, bool)) {
                observableField7.f(kVar.f(in.swiggy.android.menu.d.ic_offer_packs_gradient));
                observableField6.f(kVar.f(in.swiggy.android.menu.d.ic_offer_packs_divider_background));
            } else {
                observableField7.f(kVar.f(in.swiggy.android.menu.d.ic_one_bg_gradient));
                observableField6.f(kVar.f(in.swiggy.android.menucommons.c.ic_listing_gradient));
            }
            if (Intrinsics.e(observableField5.b, bool)) {
                observableInt.f(kVar.a(in.swiggy.android.menu.b.free_delivery_offer_packs_text_color));
                SwiggyOneInfo swiggyOneInfo7 = restaurant.swiggyOneInfo;
                observableField3.f((swiggyOneInfo7 != null || (nonSwiggyOneFreedelMessage = swiggyOneInfo7.getNonSwiggyOneFreedelMessage()) == null) ? "" : nonSwiggyOneFreedelMessage);
            } else {
                observableInt.f(kVar.a(in.swiggy.android.menu.b.swiggy_one_logo_text_color));
                swiggyOneInfo2 = restaurant.swiggyOneInfo;
                if (swiggyOneInfo2 == null) {
                    exclusiveOfferMessage = "";
                } else {
                    exclusiveOfferMessage = swiggyOneInfo2.getExclusiveOfferMessage();
                    exclusiveOfferMessage = exclusiveOfferMessage == null ? "" : exclusiveOfferMessage;
                    String freeDelMessage = swiggyOneInfo2.getFreeDelMessage();
                    freeDelMessage = freeDelMessage == null ? "" : freeDelMessage;
                    if (!com.google.android.play.core.appupdate.b.v0(exclusiveOfferMessage) && com.google.android.play.core.appupdate.b.v0(freeDelMessage)) {
                        exclusiveOfferMessage = defpackage.w.m(exclusiveOfferMessage, " + ", freeDelMessage);
                    } else if (com.google.android.play.core.appupdate.b.v0(exclusiveOfferMessage) || freeDelMessage.length() != 0) {
                        if (exclusiveOfferMessage.length() == 0 || !com.google.android.play.core.appupdate.b.v0(freeDelMessage)) {
                            exclusiveOfferMessage = "";
                        } else {
                            exclusiveOfferMessage = freeDelMessage;
                        }
                    }
                }
                Locale locale = Locale.getDefault();
                locale.getClass();
                observableField3.f(kotlin.text.x.j(exclusiveOfferMessage, locale));
            }
            swiggyOneInfo3 = restaurant.swiggyOneInfo;
            if (swiggyOneInfo3 != null && (badgeType = swiggyOneInfo3.getBadgeType()) != null && badgeType.intValue() == 4) {
                int i2 = in.swiggy.android.commonsui.ui.h.red_placeholder;
                Integer num = com.bumptech.glide.d.f14991h;
                this.q = kVar.f(num != null ? num.intValue() : i2);
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_32dp);
                int i3 = (int) (((double) iD) / 6.07d);
                if (commsStyling != null) {
                    offerBackgroundImage = commsStyling.getOfferBackgroundImage();
                } else {
                    offerBackgroundImage = null;
                }
                observableField8.f(in.swiggy.android.commons.utils.contextservice.c.g(cVar, i3, iD, offerBackgroundImage, false));
                int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_34dp);
                int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_58dp);
                swiggyOneInfo4 = restaurant.swiggyOneInfo;
                if (swiggyOneInfo4 != null || (logoCtx = swiggyOneInfo4.getLogoCtx()) == null) {
                    logo = null;
                } else {
                    logo = logoCtx.getLogo();
                }
                observableField9.f(in.swiggy.android.commons.utils.contextservice.c.g(cVar, iN, iN2, logo, false));
                if (commsStyling != null) {
                    freeDeliveryTextColor = commsStyling.getFreeDeliveryTextColor();
                } else {
                    freeDeliveryTextColor = null;
                }
                if (commsStyling != null) {
                    offerTextColor = commsStyling.getOfferTextColor();
                } else {
                    offerTextColor = null;
                }
                freeDeliveryTextColor = (freeDeliveryTextColor != null || freeDeliveryTextColor.length() == 0) ? null : freeDeliveryTextColor;
                if (freeDeliveryTextColor == null) {
                    if (offerTextColor != null && offerTextColor.length() != 0) {
                        str6 = offerTextColor;
                    }
                    if (str6 == null) {
                        freeDeliveryTextColor = "#F1593B";
                    } else {
                        freeDeliveryTextColor = str6;
                    }
                }
                observableField.f(in.swiggy.android.dlsutils.e.c(freeDeliveryTextColor, "text_color_high_emphasis"));
            }
            if (!Intrinsics.e(observableField5.b, bool)) {
                if (z2) {
                    this.f55992l = "impression-blck-benefit-badge";
                }
                String str7 = this.f55992l;
                str2 = restaurant.mId;
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                str4 = (String) observableField3.b;
                if (str4 == null) {
                    str5 = "";
                } else {
                    str5 = str4;
                }
                aVar.a(aVar.i("menu", str7, str3, "-", str5, map));
            }
            this.v = new androidx.camera.view.n(this, 19);
        }
        observableField = observableField10;
        this.u = z;
        swiggyOneInfo = restaurant.swiggyOneInfo;
        if (swiggyOneInfo != null) {
            z2 = z;
        } else {
            z2 = z;
        }
        if (Intrinsics.e(observableField4.b, bool2)) {
            swiggyOneInfo5 = restaurant.swiggyOneInfo;
            if (swiggyOneInfo5 != null) {
                if (badgeType2.intValue() == 2) {
                    drawableF = kVar.f(in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo);
                } else {
                    drawableF = kVar.f(in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w);
                }
                this.f55990j = drawableF;
            }
            str = "impression-one-benefit-badge";
        } else {
            observableField2.f(sharedPreferences.getString("now_on_one_lottie_url", "https://media-assets.swiggy.com/swiggy/raw/upload/InstamartAssets/Swiggy%20One/One_animation_badge.json"));
            str = "impression-now-on-one-badge";
        }
        this.f55992l = str;
        obj = observableField5.b;
        bool = Boolean.TRUE;
        if (Intrinsics.e(obj, bool)) {
            observableField7.f(kVar.f(in.swiggy.android.menu.d.ic_offer_packs_gradient));
            observableField6.f(kVar.f(in.swiggy.android.menu.d.ic_offer_packs_divider_background));
        } else {
            observableField7.f(kVar.f(in.swiggy.android.menu.d.ic_one_bg_gradient));
            observableField6.f(kVar.f(in.swiggy.android.menucommons.c.ic_listing_gradient));
        }
        if (Intrinsics.e(observableField5.b, bool)) {
            observableInt.f(kVar.a(in.swiggy.android.menu.b.free_delivery_offer_packs_text_color));
            SwiggyOneInfo swiggyOneInfo8 = restaurant.swiggyOneInfo;
            observableField3.f((swiggyOneInfo8 != null || (nonSwiggyOneFreedelMessage = swiggyOneInfo8.getNonSwiggyOneFreedelMessage()) == null) ? "" : nonSwiggyOneFreedelMessage);
        } else {
            observableInt.f(kVar.a(in.swiggy.android.menu.b.swiggy_one_logo_text_color));
            swiggyOneInfo2 = restaurant.swiggyOneInfo;
            if (swiggyOneInfo2 == null) {
                exclusiveOfferMessage = "";
            } else {
                exclusiveOfferMessage = swiggyOneInfo2.getExclusiveOfferMessage();
                if (exclusiveOfferMessage == null) {
                }
                String freeDelMessage2 = swiggyOneInfo2.getFreeDelMessage();
                if (freeDelMessage2 == null) {
                }
                if (!com.google.android.play.core.appupdate.b.v0(exclusiveOfferMessage)) {
                    if (com.google.android.play.core.appupdate.b.v0(exclusiveOfferMessage)) {
                        if (exclusiveOfferMessage.length() == 0) {
                            exclusiveOfferMessage = "";
                        } else {
                            exclusiveOfferMessage = "";
                        }
                    } else if (exclusiveOfferMessage.length() == 0) {
                        exclusiveOfferMessage = "";
                    } else {
                        exclusiveOfferMessage = "";
                    }
                } else if (com.google.android.play.core.appupdate.b.v0(exclusiveOfferMessage)) {
                    if (exclusiveOfferMessage.length() == 0) {
                        exclusiveOfferMessage = "";
                    } else {
                        exclusiveOfferMessage = "";
                    }
                } else if (exclusiveOfferMessage.length() == 0) {
                    exclusiveOfferMessage = "";
                } else {
                    exclusiveOfferMessage = "";
                }
            }
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            observableField3.f(kotlin.text.x.j(exclusiveOfferMessage, locale2));
        }
        swiggyOneInfo3 = restaurant.swiggyOneInfo;
        if (swiggyOneInfo3 != null) {
            int i4 = in.swiggy.android.commonsui.ui.h.red_placeholder;
            Integer num2 = com.bumptech.glide.d.f14991h;
            this.q = kVar.f(num2 != null ? num2.intValue() : i4);
            int iD2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_32dp);
            int i5 = (int) (((double) iD2) / 6.07d);
            if (commsStyling != null) {
                offerBackgroundImage = commsStyling.getOfferBackgroundImage();
            } else {
                offerBackgroundImage = null;
            }
            observableField8.f(in.swiggy.android.commons.utils.contextservice.c.g(cVar, i5, iD2, offerBackgroundImage, false));
            int iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_34dp);
            int iN4 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_58dp);
            swiggyOneInfo4 = restaurant.swiggyOneInfo;
            if (swiggyOneInfo4 != null) {
                logo = null;
            } else {
                logo = null;
            }
            observableField9.f(in.swiggy.android.commons.utils.contextservice.c.g(cVar, iN3, iN4, logo, false));
            if (commsStyling != null) {
                freeDeliveryTextColor = commsStyling.getFreeDeliveryTextColor();
            } else {
                freeDeliveryTextColor = null;
            }
            if (commsStyling != null) {
                offerTextColor = commsStyling.getOfferTextColor();
            } else {
                offerTextColor = null;
            }
            if (freeDeliveryTextColor != null) {
            }
            if (freeDeliveryTextColor == null) {
                if (offerTextColor != null) {
                    str6 = offerTextColor;
                }
                if (str6 == null) {
                    freeDeliveryTextColor = "#F1593B";
                } else {
                    freeDeliveryTextColor = str6;
                }
            }
            observableField.f(in.swiggy.android.dlsutils.e.c(freeDeliveryTextColor, "text_color_high_emphasis"));
        }
        if (!Intrinsics.e(observableField5.b, bool)) {
            if (z2) {
                this.f55992l = "impression-blck-benefit-badge";
            }
            String str8 = this.f55992l;
            str2 = restaurant.mId;
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
            str4 = (String) observableField3.b;
            if (str4 == null) {
                str5 = "";
            } else {
                str5 = str4;
            }
            aVar.a(aVar.i("menu", str8, str3, "-", str5, map));
        }
        this.v = new androidx.camera.view.n(this, 19);
    }
}
