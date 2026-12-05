package in.swiggy.android.feature.home.grid.nativemn;

import android.text.Html;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.o;
import in.swiggy.android.mxn.h;
import in.swiggy.android.mxn.j;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.listing.habitforming.models.HabitMilestoneInfo;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends o {
    public final Lazy A3;
    public final Lazy B3;
    public final ObservableBoolean C3;
    public final ObservableBoolean D3;
    public final ObservableBoolean E3;
    public final a F3;
    public final in.swiggy.android.dodigitalmenu.ui.bottomsheet.b G3;
    public final IFeatureFlags y3;
    public final Lazy z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v10, types: [in.swiggy.android.feature.home.grid.nativemn.a] */
    public b(GridEntity gridEntity, e eVar, final AnalyticsData analyticsData, k kVar, in.swiggy.android.repositories.interfaces.a aVar, d dVar, in.swiggy.android.analytics.interfaces.a aVar2, c cVar, IFeatureFlags iFeatureFlags, in.swiggy.android.differentialapps.b bVar, dagger.b bVar2, dagger.b bVar3, in.swiggy.android.listingkit.interfaces.k kVar2, p pVar, io.reactivex.internal.disposables.a aVar3, WidgetVariant widgetVariant, BusinessLine businessLine, Function0 function0, HashMap map, in.swiggy.android.viewmodelfactoryutils.b bVar4) {
        super(gridEntity, eVar, analyticsData, kVar, dVar, aVar2, cVar, iFeatureFlags, bVar, bVar2, bVar3, kVar2, pVar, aVar3, widgetVariant, businessLine, function0, map, bVar4, null, 1048576);
        gridEntity.getClass();
        eVar.getClass();
        analyticsData.getClass();
        kVar.getClass();
        aVar.getClass();
        dVar.getClass();
        aVar2.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        kVar2.getClass();
        pVar.getClass();
        aVar3.getClass();
        businessLine.getClass();
        this.y3 = iFeatureFlags;
        this.z3 = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.b(5, this, cVar, bVar));
        this.A3 = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.b(6, this, cVar, kVar));
        this.B3 = LazyKt.lazy(new v(this, kVar, aVar2, cVar, aVar, 7));
        this.C3 = new ObservableBoolean(false);
        this.D3 = new ObservableBoolean(false);
        this.E3 = new ObservableBoolean(false);
        this.F3 = new in.swiggy.android.mvvm.recyclerview.adapter.d() { // from class: in.swiggy.android.feature.home.grid.nativemn.a
            @Override // in.swiggy.android.mvvm.recyclerview.adapter.d
            public final void a(int i2, Object obj) {
                in.swiggy.android.widget.commons.d dVar2 = (in.swiggy.android.widget.commons.d) obj;
                if (dVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.k) {
                    ((in.swiggy.android.mxn.grid.viewmodels.k) dVar2).M0();
                }
                if (dVar2 instanceof in.swiggy.android.mxn.feature.home.offer.d) {
                    ((in.swiggy.android.mxn.feature.home.offer.d) dVar2).M0(analyticsData);
                    this.s1();
                }
            }
        };
        this.G3 = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 28);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0 A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:46:0x00da, B:48:0x00e0, B:52:0x00e8, B:54:0x00ee, B:56:0x00f4), top: B:161:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee A[Catch: Exception -> 0x00e5, TryCatch #0 {Exception -> 0x00e5, blocks: (B:46:0x00da, B:48:0x00e0, B:52:0x00e8, B:54:0x00ee, B:56:0x00f4), top: B:161:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    @Override // in.swiggy.android.mxn.grid.nativemxn.o, in.swiggy.android.mxn.grid.basevm.d, in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() throws JSONException {
        SwiggyOneInfo swiggyOneInfoB;
        String exclusiveOfferMessage;
        String strP;
        String exclusiveOfferMessage2;
        Integer badgeType;
        in.swiggy.android.tejas.feature.menu.offer.model.b bVarA;
        Callout callout;
        String icon;
        Callout callout2;
        String description;
        Callout callout3;
        String heading;
        Callout callout4;
        String icon2;
        super.init();
        if (this.i3) {
            return;
        }
        in.swiggy.android.apputils.relevance.interfaces.b bVar = this.m3;
        boolean z = true;
        if (bVar != null) {
            this.i3 = true;
            if (this.t2 == GridLayoutOrientation.LINEAR) {
                q1(bVar);
            } else {
                p1(bVar);
            }
        }
        this.i3 = true;
        ((in.swiggy.android.mxn.menu.d) this.z3.getF87262a()).a();
        in.swiggy.android.mxn.feature.home.offer.e eVar = (in.swiggy.android.mxn.feature.home.offer.e) this.A3.getF87262a();
        k kVar = eVar.f58994c;
        ObservableBoolean observableBoolean = eVar.f58995d;
        CardGrid cardGrid = eVar.f58993a;
        if (cardGrid.getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) {
            GridWidgetItem widgetItem = cardGrid.getWidgetItem();
            widgetItem.getClass();
            in.swiggy.android.tejas.feature.menu.offer.model.a aVar = (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem;
            HashMap mapE = p0.e(new Pair("bannerId", cardGrid.getId()));
            if (aVar.a() == null) {
                observableBoolean.f(false);
            } else {
                HabitMilestoneInfo habitMilestoneInfoA = aVar.a();
                if (habitMilestoneInfoA != null) {
                    Callout callout5 = habitMilestoneInfoA.getCallout();
                    String description2 = callout5 != null ? callout5.getDescription() : null;
                    if (description2 == null || description2.length() == 0) {
                        Callout callout6 = habitMilestoneInfoA.getCallout();
                        String heading2 = callout6 != null ? callout6.getHeading() : null;
                        if (heading2 == null || heading2.length() == 0) {
                            observableBoolean.f(false);
                        } else {
                            observableBoolean.f(true);
                            callout = habitMilestoneInfoA.getCallout();
                            if (callout != null) {
                                icon = callout.getIcon();
                            } else {
                                icon = null;
                            }
                            if (icon != null && icon.length() != 0) {
                                ObservableField observableField = eVar.f58997f;
                                c cVar = eVar.b;
                                int iN = kVar.n(g.dimen_36dp);
                                int iN2 = kVar.n(g.dimen_36dp);
                                callout4 = habitMilestoneInfoA.getCallout();
                                if (callout4 != null) {
                                    icon2 = callout4.getIcon();
                                } else {
                                    icon2 = null;
                                }
                                observableField.f(c.f(cVar, iN, iN2, icon2, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
                            }
                            try {
                                callout2 = habitMilestoneInfoA.getCallout();
                                if (callout2 != null) {
                                    description = callout2.getDescription();
                                } else {
                                    description = null;
                                }
                                callout3 = habitMilestoneInfoA.getCallout();
                                if (callout3 != null) {
                                    heading = callout3.getHeading();
                                } else {
                                    heading = null;
                                }
                                eVar.f58996e.f(Html.fromHtml(description + ": <b>" + heading + "</b>"));
                            } catch (Exception e2) {
                                w.e("HabitMilestoneInfoViewModel", e2.toString());
                            }
                        }
                    } else {
                        observableBoolean.f(true);
                        callout = habitMilestoneInfoA.getCallout();
                        if (callout != null) {
                            icon = callout.getIcon();
                        } else {
                            icon = null;
                        }
                        if (icon != null) {
                            ObservableField observableField2 = eVar.f58997f;
                            c cVar2 = eVar.b;
                            int iN3 = kVar.n(g.dimen_36dp);
                            int iN4 = kVar.n(g.dimen_36dp);
                            callout4 = habitMilestoneInfoA.getCallout();
                            if (callout4 != null) {
                                icon2 = callout4.getIcon();
                            } else {
                                icon2 = null;
                            }
                            observableField2.f(c.f(cVar2, iN3, iN4, icon2, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
                        }
                        callout2 = habitMilestoneInfoA.getCallout();
                        if (callout2 != null) {
                            description = callout2.getDescription();
                        } else {
                            description = null;
                        }
                        callout3 = habitMilestoneInfoA.getCallout();
                        if (callout3 != null) {
                            heading = callout3.getHeading();
                        } else {
                            heading = null;
                        }
                        eVar.f58996e.f(Html.fromHtml(description + ": <b>" + heading + "</b>"));
                    }
                }
            }
        }
        CardGrid cardGrid2 = this.G;
        GridWidgetItem widgetItem2 = cardGrid2.getWidgetItem();
        in.swiggy.android.tejas.feature.menu.offer.model.a aVar2 = widgetItem2 instanceof in.swiggy.android.tejas.feature.menu.offer.model.a ? (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem2 : null;
        if (aVar2 != null && (swiggyOneInfoB = aVar2.b()) != null && (exclusiveOfferMessage = swiggyOneInfoB.getExclusiveOfferMessage()) != null && exclusiveOfferMessage.length() != 0) {
            in.swiggy.android.mxn.feature.home.offer.g gVar = (in.swiggy.android.mxn.feature.home.offer.g) this.B3.getF87262a();
            ObservableField observableField3 = gVar.f59004h;
            k kVar2 = gVar.b;
            ObservableBoolean observableBoolean2 = gVar.f59003g;
            CardGrid cardGrid3 = gVar.f58998a;
            if (cardGrid3.getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) {
                GridWidgetItem widgetItem3 = cardGrid3.getWidgetItem();
                in.swiggy.android.tejas.feature.menu.offer.model.a aVar3 = widgetItem3 instanceof in.swiggy.android.tejas.feature.menu.offer.model.a ? (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem3 : null;
                if ((aVar3 != null ? aVar3.b() : null) == null || aVar3.getInfo().isEmpty()) {
                    observableBoolean2.f(false);
                } else {
                    Object obj = aVar3.getInfo().get(0);
                    in.swiggy.android.tejas.feature.menu.offer.model.c cVar3 = obj instanceof in.swiggy.android.tejas.feature.menu.offer.model.c ? (in.swiggy.android.tejas.feature.menu.offer.model.c) obj : null;
                    String str = "";
                    if (cVar3 == null || (bVarA = cVar3.a()) == null || (strP = bVarA.p()) == null) {
                        strP = "";
                    }
                    gVar.n = strP;
                    SwiggyOneInfo swiggyOneInfoB2 = aVar3.b();
                    if (swiggyOneInfoB2 != null) {
                        observableBoolean2.f(true);
                        gVar.f59001e = swiggyOneInfoB2;
                        Integer badgeType2 = swiggyOneInfoB2.getBadgeType();
                        if (badgeType2 != null) {
                            gVar.f59007k = badgeType2.intValue() == 2 ? in.swiggy.android.composer.c.ic_onelite_logo_menu : in.swiggy.android.composer.c.ic_one_logo_menu;
                        }
                        gVar.f59006j.f(kVar2.f(j.one_menu_bg));
                        gVar.f59005i.f(kVar2.a(h.swiggy_one_logo_text_color));
                        SwiggyOneInfo swiggyOneInfo = gVar.f59001e;
                        if (swiggyOneInfo == null) {
                            exclusiveOfferMessage2 = "";
                        } else {
                            exclusiveOfferMessage2 = swiggyOneInfo.getExclusiveOfferMessage();
                            if (exclusiveOfferMessage2 == null) {
                                exclusiveOfferMessage2 = "";
                            }
                            if (StringsKt.T(exclusiveOfferMessage2)) {
                                exclusiveOfferMessage2 = "";
                            }
                        }
                        Locale locale = Locale.getDefault();
                        locale.getClass();
                        observableField3.f(x.j(exclusiveOfferMessage2, locale));
                        int i2 = gVar.f59007k;
                        String str2 = (String) observableField3.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        gVar.f59002f = new in.swiggy.android.composer.feature.menustuboneoffer.a(str2, i2);
                        in.swiggy.android.analytics.interfaces.a aVar4 = gVar.f58999c;
                        String str3 = gVar.f59009m;
                        String str4 = gVar.n;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("userSuperState", ((f) gVar.f59000d).N());
                        SwiggyOneInfo swiggyOneInfo2 = gVar.f59001e;
                        jSONObject.put("planType", (swiggyOneInfo2 == null || (badgeType = swiggyOneInfo2.getBadgeType()) == null || badgeType.intValue() != 2) ? "one" : "one-lite");
                        SwiggyOneInfo swiggyOneInfo3 = gVar.f59001e;
                        if (swiggyOneInfo3 != null) {
                            String exclusiveOfferMessage3 = swiggyOneInfo3.getExclusiveOfferMessage();
                            if (exclusiveOfferMessage3 == null) {
                                exclusiveOfferMessage3 = "";
                            }
                            if (!StringsKt.T(exclusiveOfferMessage3)) {
                                str = exclusiveOfferMessage3;
                            }
                        }
                        gVar.f58999c.a(aVar4.q("menu", str3, str4, "-", a1.o(jSONObject, jSONObject, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str)));
                    }
                }
            }
        }
        GridWidgetItem widgetItem4 = cardGrid2.getWidgetItem();
        in.swiggy.android.tejas.feature.menu.offer.model.a aVar5 = widgetItem4 instanceof in.swiggy.android.tejas.feature.menu.offer.model.a ? (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem4 : null;
        HabitMilestoneInfo habitMilestoneInfoA2 = aVar5 != null ? aVar5.a() : null;
        ObservableBoolean observableBoolean3 = this.E3;
        if (habitMilestoneInfoA2 != null) {
            observableBoolean3.f(true);
        } else {
            observableBoolean3.f(false);
        }
        if (cardGrid2.getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) {
            this.C3.f(cardGrid2.getWidgetItem().getItemsCount() > 1);
            if (cardGrid2.getWidgetItem().getItemsCount() > 1) {
                this.f59355f.getClass();
            } else {
                z = false;
            }
            this.D3.f(z);
        }
        in.swiggy.android.mxn.grid.helpers.a aVar6 = this.X2;
        if (aVar6 != null) {
            aVar6.d(100.0f);
        }
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.o
    public final in.swiggy.android.mvvm.recyclerview.adapter.d l1() {
        return this.F3;
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.o
    public final Function0 m1() {
        return this.G3;
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        in.swiggy.android.mxn.grid.helpers.a aVar = this.X2;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void s1() {
        ObservableBoolean observableBoolean = this.v3;
        observableBoolean.f(false);
        observableBoolean.b();
        in.swiggy.android.mxn.grid.helpers.a aVar = this.X2;
        if (aVar != null) {
            aVar.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }
}
