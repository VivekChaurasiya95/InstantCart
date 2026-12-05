package in.swiggy.address.requestAddress.ui;

import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mvvm.viewmodels.o;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListState;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListType;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityShortInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.FavouriteData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ShareData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.k;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.MastHeadEntityType;
import in.swiggy.dls.do_component_kit.dineout.datamodel.CtaState;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28433a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28434c;

    public g(in.swiggy.android.fragments.scenesOnboarding.d dVar, in.swiggy.android.tejas.f fVar, ApiSource apiSource) {
        this.f28433a = 5;
        this.b = dVar;
        this.f28434c = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:369:0x07e7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [in.swiggy.android.dodineoutwidgets.viewmodels.e, in.swiggy.android.doeventdetail.viewmodels.b] */
    /* JADX WARN: Type inference failed for: r11v4, types: [in.swiggy.android.apputils.d0] */
    /* JADX WARN: Type inference failed for: r13v3, types: [androidx.databinding.ObservableBoolean, androidx.databinding.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r29v2, types: [in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v46, types: [androidx.databinding.ObservableField] */
    /* JADX WARN: Type inference failed for: r3v17, types: [androidx.databinding.ObservableBoolean, androidx.databinding.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20, types: [androidx.databinding.ObservableField] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [in.swiggy.android.searchutils.SearchEntryPoint, java.util.HashMap] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        HashMap map;
        IScrollAnchor iScrollAnchor;
        String scrollAnchorId;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar;
        String shareUrl;
        LocationInfo locationInfo;
        String title;
        String title2;
        String strOptString;
        ShareData shareData;
        LocationInfo locationInfo2;
        String strB0;
        ?? r8;
        in.swiggy.android.dodineoutwidgets.viewmodels.f fVar;
        in.swiggy.dls.do_component_kit.dineout.datamodel.b bVar;
        String title3;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        int i2;
        ListingCardEntity listingCardEntity;
        IScrollAnchor iScrollAnchor2;
        String scrollAnchorId2;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar2;
        String shareUrl2;
        MastHeadEntityType mastHeadEntityType;
        FavouriteData favouriteData;
        ShareData shareData2;
        LocationInfo locationInfo3;
        LocationInfo locationInfo4;
        in.swiggy.android.dodineoutwidgets.viewmodels.f fVar2;
        int i3 = this.f28433a;
        String str = "viewModelFactory";
        String str2 = "dineoutRdpFooterViewModel";
        String str3 = "widgetRegistry";
        Throwable th = null;
        boolean z = true;
        Object obj = this.f28434c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj2, Haptic.Weak);
                ((in.swiggy.address.requestAddress.actionHandler.a) obj).n();
                return Unit.f87273a;
            case 1:
                in.swiggy.address.v5.actionHandler.a aVar3 = (in.swiggy.address.v5.actionHandler.a) obj2;
                if (aVar3 != null) {
                    String str4 = ((in.swiggy.address.ui.map.data.c) obj).f28924a;
                    str4.getClass();
                    aVar3.f28941a.b4(str4, false);
                }
                return Unit.f87273a;
            case 2:
                ((Function1) obj2).invoke(((ThemeMap) obj).f34605a);
                return Unit.f87273a;
            case 3:
                ?? r0 = (in.swiggy.android.doeventdetail.viewmodels.b) obj2;
                String str5 = r0.z;
                ObservableBoolean observableBoolean = r0.X1;
                observableBoolean.f(false);
                observableBoolean.b();
                in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) ((in.swiggy.android.tejas.f) obj);
                ObservableField observableField = r0.W;
                hVar.getClass();
                r0.C1 = "";
                r0.T1 = "";
                r0.U1 = "";
                r0.V1 = "";
                l lVar = (l) hVar.c();
                ObservableArrayList observableArrayList = r0.Q;
                observableArrayList.clear();
                r0.t.clear();
                ObservableBoolean observableBoolean2 = r0.A0;
                observableBoolean2.f(true);
                observableBoolean2.b();
                HashMap mapE = p0.e(new Pair("eventId", r0.C0));
                Iterator it = lVar.i().iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i4++;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    ?? r29 = (ListingCardEntity) next;
                    dagger.a aVar4 = r0.D;
                    if (aVar4 == null) {
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    }
                    Object obj3 = aVar4.get();
                    obj3.getClass();
                    BusinessLine businessLine = BusinessLine.Events;
                    ObservableArrayList observableArrayList2 = observableArrayList;
                    Object objB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj3, i4, r29, observableArrayList2, null, businessLine, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    ObservableArrayList observableArrayList3 = observableArrayList2;
                    if (objB == null) {
                        dagger.a aVar5 = r0.N;
                        if (aVar5 == null) {
                            Intrinsics.l(str3);
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        map = mapE;
                        objB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj4, i4, r29, map, null, null, null, 56);
                    } else {
                        map = mapE;
                    }
                    int i5 = i4;
                    if (objB != null) {
                        observableArrayList3.add(objB);
                        r0.b4(i5, r29);
                        observableBoolean2.f(true);
                        observableBoolean2.b();
                    }
                    if (objB instanceof in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) {
                        r0.X = i5;
                        observableField.f(objB);
                        ((in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) objB).B = new in.swiggy.android.doeventdetail.viewmodels.a(r0, 1);
                    }
                    if (r29 instanceof CtaListEntity) {
                        CtaListEntity ctaListEntity = (CtaListEntity) r29;
                        CTA cta = ctaListEntity.getData().getCta().get(0);
                        r0.y1 = cta != null ? cta.getSubText() : null;
                        TextInfo text = ctaListEntity.getData().getText();
                        if (text != null) {
                            String title4 = text.getTitle();
                            if (title4 == null || StringsKt.T(title4)) {
                                title4 = null;
                            }
                            String subtitle = text.getSubtitle();
                            if (subtitle == null || StringsKt.T(subtitle)) {
                                subtitle = null;
                            }
                            strB0 = CollectionsKt.b0(x.v(new String[]{title4, subtitle}), " ", null, null, null, 62);
                        } else {
                            strB0 = null;
                        }
                        if (strB0 == null) {
                            strB0 = "";
                        }
                        r0.V1 = strB0;
                        NudgeData nudges = ctaListEntity.getData().getNudges();
                        if (nudges != null) {
                            r8 = 0;
                            fVar = new in.swiggy.android.dodineoutwidgets.viewmodels.f(nudges, str5, (BusinessLine) (0 == true ? 1 : 0), 12);
                            dagger.b bVar2 = r0.I;
                            if (bVar2 == null) {
                                Intrinsics.l("nudgeCallOutViewModelMembersInjector");
                                throw null;
                            }
                            bVar2.injectMembers(fVar);
                            fVar.n();
                        } else {
                            r8 = 0;
                            fVar = null;
                        }
                        if (ctaListEntity.getData().getCtaListType() == CtaListType.CTA_LIST_TYPE_V2) {
                            in.swiggy.android.dodineoutwidgets.viewmodels.footer.e eVar = r0.H;
                            if (eVar == null) {
                                ?? r18 = r8;
                                Intrinsics.l("dineoutRdpFooterViewModelV2");
                                throw r18;
                            }
                            String str6 = r0.C0;
                            ?? r11 = r0.O;
                            if (r11 == 0) {
                                Intrinsics.l("themeManager");
                                throw null;
                            }
                            boolean zW = s.w(r11.e(businessLine, r8, str5));
                            str6.getClass();
                            str5.getClass();
                            eVar.o = ctaListEntity;
                            List<CTA> cta2 = ctaListEntity.getData().getCta();
                            eVar.f46784k = str6;
                            eVar.f46785l = str5;
                            eVar.f46786m = zW;
                            eVar.p = r8;
                            eVar.f46783j.f(true);
                            eVar.n = (CTA) CollectionsKt.W(0, cta2);
                            ObservableField observableField2 = eVar.q;
                            CtaListData data = ctaListEntity.getData();
                            k kVarF0 = fVar != null ? fVar.F0() : null;
                            TextInfo text2 = data.getText();
                            if (text2 != null) {
                                String title5 = text2.getTitle();
                                String subtitle2 = text2.getSubtitle();
                                TextColor textColorC = in.swiggy.android.dlsutils.e.c(text2.getTitleColor(), "text_color_high_emphasis");
                                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(text2.getSubtitleColor(), "text_color_high_emphasis");
                                LabelFont titleFont = text2.getTitleFont();
                                TextStyleV2 textStyleV2L0 = (titleFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleFont, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1);
                                LabelFont titleFont2 = text2.getTitleFont();
                                bVar = new in.swiggy.dls.do_component_kit.dineout.datamodel.b(title5, subtitle2, textColorC, textColorC2, textStyleV2L0, (titleFont2 == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleFont2, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0));
                            } else {
                                bVar = null;
                            }
                            DoTextInfoV2 doTextInfoV2C = g0.c(data.getSubText());
                            CTA cta3 = eVar.n;
                            String text3 = cta3 != null ? cta3.getText() : null;
                            String str7 = text3 == null ? "" : text3;
                            in.swiggy.android.dodineoutwidgets.viewmodels.footer.c cVar = new in.swiggy.android.dodineoutwidgets.viewmodels.footer.c(eVar, 1);
                            CTA cta4 = eVar.n;
                            boolean zE = Intrinsics.e(cta4 != null ? cta4.getType() : null, "disabled");
                            CtaListState ctaListState = data.getCtaListState();
                            int i6 = ctaListState == null ? -1 : in.swiggy.android.dodineoutwidgets.viewmodels.footer.d.f46776a[ctaListState.ordinal()];
                            CtaState ctaState = i6 != 1 ? i6 != 2 ? CtaState.CTA_INVALID : CtaState.CTA_ENABLED : CtaState.CTA_DISABLED;
                            CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_TERTIARY;
                            TextInfoV2 description = data.getDescription();
                            TextInfo text4 = data.getText();
                            if (text4 == null || (title3 = text4.getTitle()) == null || title3.length() <= 0) {
                                description = null;
                            }
                            DoTextInfoV2 doTextInfoV2C2 = g0.c(description);
                            TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(description != null ? description.getColor() : null, "color_positive");
                            TextStyleV2 textStyleV2 = doTextInfoV2C2.f79602c;
                            if (textStyleV2 == null) {
                                textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                            }
                            observableField2.f(new in.swiggy.dls.do_component_kit.dineout.datamodel.a(bVar, doTextInfoV2C, str7, cVar, zE, ctaState, cardThemeColor, kVarF0, DoTextInfoV2.a(doTextInfoV2C2, null, textColorC3, textStyleV2, 9)));
                            eVar.f46780g.P(ctaListEntity.getData().getAnalyticsData(), eVar.n, str6, str5);
                        } else {
                            in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar3 = r0.G;
                            if (bVar3 == null) {
                                Intrinsics.l(str2);
                                throw null;
                            }
                            in.swiggy.android.dodineoutwidgets.viewmodels.footer.b.S3(bVar3, ctaListEntity, r0.C0, r0.z, null, null, null, 120);
                        }
                    } else {
                        observableBoolean2 = observableBoolean2;
                        observableArrayList3 = observableArrayList3;
                    }
                    if (r29 instanceof EntityInfoWithMastheadEntity) {
                        r0.c0 = i5;
                        ?? r3 = r0.R;
                        EntityInfoWithMastheadEntity entityInfoWithMastheadEntity = (EntityInfoWithMastheadEntity) r29;
                        EntityShortInfoData info = entityInfoWithMastheadEntity.getData().getInfo();
                        r3.f(info != null ? info.getEntityName() : null);
                        ObservableField observableField3 = r0.S;
                        EntityShortInfoData info2 = entityInfoWithMastheadEntity.getData().getInfo();
                        observableField3.f((info2 == null || (locationInfo2 = info2.getLocationInfo()) == null) ? null : locationInfo2.getFormattedAddress());
                        ObservableField observableField4 = r0.p0;
                        EntityShortInfoData info3 = entityInfoWithMastheadEntity.getData().getInfo();
                        if (info3 == null || (shareData = info3.getShareData()) == null || (shareUrl = shareData.getShareUrl()) == null) {
                            shareUrl = "";
                        }
                        observableField4.f(shareUrl);
                        EntityShortInfoData info4 = entityInfoWithMastheadEntity.getData().getInfo();
                        r0.x1 = info4 != null ? info4.getEntityName() : null;
                        EntityShortInfoData info5 = entityInfoWithMastheadEntity.getData().getInfo();
                        r0.A1 = info5 != null ? info5.getTimingsInfo() : null;
                        EntityShortInfoData info6 = entityInfoWithMastheadEntity.getData().getInfo();
                        if (info6 != null && (locationInfo = info6.getLocationInfo()) != null) {
                            TextInfoV2 text5 = locationInfo.getText();
                            if (text5 == null || (title = text5.getTitle()) == null) {
                                title = "";
                            }
                            r0.T1 = title;
                            TextInfoV2 subText = locationInfo.getSubText();
                            if (subText == null || (title2 = subText.getTitle()) == null) {
                                title2 = "";
                            }
                            r0.U1 = title2;
                            AnalyticsData analytics = locationInfo.getAnalytics();
                            String context = analytics != null ? analytics.getContext() : null;
                            if (context == null) {
                                strOptString = "";
                            } else {
                                if (StringsKt.T(context)) {
                                    context = null;
                                }
                                if (context == null) {
                                    strOptString = "";
                                } else {
                                    try {
                                        strOptString = new JSONObject(context).optString("venue_id", "");
                                        strOptString.getClass();
                                    } catch (Exception unused) {
                                        strOptString = "";
                                    }
                                }
                            }
                            r0.C1 = strOptString;
                        }
                    }
                    if ((r29 instanceof IScrollAnchor) && (scrollAnchorId = (iScrollAnchor = (IScrollAnchor) r29).getScrollAnchorId()) != null && scrollAnchorId.length() != 0 && (aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) observableField.b) != null) {
                        aVar.K0(i5, iScrollAnchor);
                    }
                    if (objB instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g) {
                        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g gVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g) objB;
                        ?? r4 = r0.T;
                        r4.getClass();
                        gVar.C = r4;
                        m mVar = new m(12, (Object) r4, gVar);
                        gVar.D = mVar;
                        r4.z(mVar);
                    }
                    it = it;
                    str2 = str2;
                    str3 = str3;
                    observableBoolean2 = observableBoolean2;
                    observableArrayList = observableArrayList3;
                    mapE = map;
                    break;
                }
                String str8 = str2;
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar6 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) observableField.b;
                if (aVar6 != null) {
                    aVar6.T0();
                }
                r0.A.f47060f.f(com.google.android.play.core.appupdate.b.Q(157.0f, ((in.swiggy.android.commons.utils.contextservice.b) r0.T3()).f31949a));
                Pair pair = new Pair("userid", ((in.swiggy.android.repositories.saveablecontexts.f) r0.f4()).t());
                String strB = ((in.swiggy.android.repositories.saveablecontexts.f) r0.f4()).B();
                if (strB == null) {
                    strB = "";
                }
                Pair pair2 = new Pair("user_name", strB);
                Pair pair3 = new Pair("event_id", r0.C0);
                String str9 = r0.x1;
                if (str9 == null) {
                    str9 = "";
                }
                Pair pair4 = new Pair("event_name", str9);
                Pair pair5 = new Pair(EntityTileTextContainer.AREA, r0.U1);
                String strC4 = r0.c4();
                if (strC4 == null) {
                    strC4 = "";
                }
                HashMap mapE2 = p0.e(pair, pair2, pair3, pair4, pair5, new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, strC4), new Pair("earliest_event_show_date", r0.d4()), new Pair("venue_id", r0.C1), new Pair("venue_name", r0.T1), new Pair("event_price", r0.V1));
                in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar4 = r0.G;
                if (bVar4 == null) {
                    Intrinsics.l(str8);
                    throw null;
                }
                bVar4.y = mapE2;
                in.swiggy.android.dodineoutwidgets.viewmodels.footer.e eVar2 = r0.H;
                if (eVar2 == null) {
                    Intrinsics.l("dineoutRdpFooterViewModelV2");
                    throw null;
                }
                eVar2.p = mapE2;
                Pair pair6 = new Pair("userid", ((in.swiggy.android.repositories.saveablecontexts.f) r0.f4()).t());
                String strB2 = ((in.swiggy.android.repositories.saveablecontexts.f) r0.f4()).B();
                if (strB2 == null) {
                    strB2 = "";
                }
                Pair pair7 = new Pair("user_name", strB2);
                Pair pair8 = new Pair("event_id", r0.C0);
                String str10 = r0.x1;
                if (str10 == null) {
                    str10 = "";
                }
                Pair pair9 = new Pair("event_name", str10);
                Pair pair10 = new Pair(EntityTileTextContainer.AREA, r0.U1);
                String strC5 = r0.c4();
                if (strC5 == null) {
                    strC5 = "";
                }
                HashMap mapE3 = p0.e(pair6, pair7, pair8, pair9, pair10, new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, strC5), new Pair("earliest_event_show_date", r0.d4()), new Pair("venue_id", r0.C1), new Pair("venue_name", r0.T1), new Pair("event_price", r0.V1));
                in.swiggy.android.analytics.impl.a aVar7 = r0.K;
                if (aVar7 != null) {
                    aVar7.k("s_EDP_view", mapE3);
                    return Unit.f87273a;
                }
                Intrinsics.l("swiggyEventLogger");
                throw null;
            case 4:
                in.swiggy.android.dorestaurantdetail.viewmodels.c cVar2 = (in.swiggy.android.dorestaurantdetail.viewmodels.c) obj2;
                String str11 = cVar2.z;
                in.swiggy.android.tejas.h hVar2 = (in.swiggy.android.tejas.h) ((in.swiggy.android.tejas.f) obj);
                ?? r13 = cVar2.V;
                ObservableField observableField5 = cVar2.A1;
                hVar2.getClass();
                l lVar2 = (l) hVar2.c();
                ObservableArrayList observableArrayList4 = cVar2.Z1;
                observableArrayList4.clear();
                cVar2.t.clear();
                ObservableBoolean observableBoolean3 = cVar2.g2;
                observableBoolean3.f(true);
                observableBoolean3.b();
                int i7 = 0;
                for (Object obj5 : lVar2.i()) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        Throwable th2 = th;
                        a0.p();
                        throw th2;
                    }
                    ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj5;
                    dagger.a aVar8 = cVar2.N;
                    if (aVar8 == null) {
                        Intrinsics.l(str);
                        throw null;
                    }
                    Object obj6 = aVar8.get();
                    obj6.getClass();
                    ObservableArrayList observableArrayList5 = observableArrayList4;
                    Object objB2 = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj6, i7, listingCardEntity2, observableArrayList5, null, BusinessLine.Dineout, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    observableArrayList4 = observableArrayList5;
                    if (objB2 == null) {
                        dagger.a aVar9 = cVar2.H;
                        if (aVar9 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw th;
                        }
                        Object obj7 = aVar9.get();
                        obj7.getClass();
                        int i9 = i7;
                        objB2 = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj7, i9, listingCardEntity2, null, null, null, null, 60);
                        i2 = i9;
                        listingCardEntity = listingCardEntity2;
                    } else {
                        i2 = i7;
                        listingCardEntity = listingCardEntity2;
                    }
                    if (objB2 != null) {
                        if (objB2 instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) {
                            cVar2.y1.f(objB2);
                            ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) objB2).init();
                        } else {
                            observableArrayList4.add(objB2);
                        }
                        cVar2.b4(i2, listingCardEntity);
                        observableBoolean3.f(z);
                        observableBoolean3.b();
                    }
                    if (objB2 instanceof in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) {
                        cVar2.C1 = i2;
                        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar10 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) objB2;
                        aVar10.f46859h = z;
                        aVar10.f46864m = null;
                        observableField5.f(objB2);
                        aVar10.B = new in.swiggy.android.dorestaurantdetail.viewmodels.b(cVar2, 1);
                    }
                    if (listingCardEntity instanceof CtaListEntity) {
                        CtaListEntity ctaListEntity2 = (CtaListEntity) listingCardEntity;
                        NudgeData nudges2 = ctaListEntity2.getData().getNudges();
                        if (nudges2 != null) {
                            in.swiggy.android.dodineoutwidgets.viewmodels.f fVar3 = new in.swiggy.android.dodineoutwidgets.viewmodels.f(nudges2, str11, (BusinessLine) null, 12);
                            cVar2.C.injectMembers(fVar3);
                            fVar3.n();
                            fVar2 = fVar3;
                        } else {
                            fVar2 = null;
                        }
                        in.swiggy.android.dodineoutwidgets.viewmodels.footer.b bVar5 = cVar2.U;
                        if (bVar5 == null) {
                            Intrinsics.l("dineoutRdpFooterViewModel");
                            throw null;
                        }
                        in.swiggy.android.dodineoutwidgets.viewmodels.footer.b.S3(bVar5, ctaListEntity2, cVar2.c0, cVar2.z, fVar2, cVar2.c1, cVar2.e1, 16);
                    } else {
                        str = str;
                    }
                    if (listingCardEntity instanceof EntityInfoWithMastheadEntity) {
                        cVar2.p1 = i2;
                        ?? r2 = cVar2.V1;
                        EntityInfoWithMastheadEntity entityInfoWithMastheadEntity2 = (EntityInfoWithMastheadEntity) listingCardEntity;
                        EntityShortInfoData info7 = entityInfoWithMastheadEntity2.getData().getInfo();
                        r2.f(info7 != null ? info7.getEntityName() : null);
                        ObservableField observableField6 = cVar2.W1;
                        EntityShortInfoData info8 = entityInfoWithMastheadEntity2.getData().getInfo();
                        observableField6.f((info8 == null || (locationInfo4 = info8.getLocationInfo()) == null) ? null : locationInfo4.getFormattedAddress());
                        EntityShortInfoData info9 = entityInfoWithMastheadEntity2.getData().getInfo();
                        String entityName = info9 != null ? info9.getEntityName() : null;
                        if (entityName == null) {
                            entityName = "";
                        }
                        cVar2.c1 = entityName;
                        EntityShortInfoData info10 = entityInfoWithMastheadEntity2.getData().getInfo();
                        String formattedAddress = (info10 == null || (locationInfo3 = info10.getLocationInfo()) == null) ? null : locationInfo3.getFormattedAddress();
                        if (formattedAddress == null) {
                            formattedAddress = "";
                        }
                        cVar2.e1 = formattedAddress;
                        ObservableField observableField7 = cVar2.g1;
                        EntityShortInfoData info11 = entityInfoWithMastheadEntity2.getData().getInfo();
                        if (info11 == null || (shareData2 = info11.getShareData()) == null || (shareUrl2 = shareData2.getShareUrl()) == null) {
                            shareUrl2 = "";
                        }
                        observableField7.f(shareUrl2);
                        ObservableBoolean observableBoolean4 = cVar2.X1;
                        EntityShortInfoData info12 = entityInfoWithMastheadEntity2.getData().getInfo();
                        observableBoolean4.f((info12 == null || (favouriteData = info12.getFavouriteData()) == null) ? false : favouriteData.isFavourite());
                        EntityShortInfoData info13 = entityInfoWithMastheadEntity2.getData().getInfo();
                        if (info13 != null) {
                            int mastHeadEntityType2 = info13.getMastHeadEntityType();
                            if (mastHeadEntityType2 == 2) {
                                mastHeadEntityType = MastHeadEntityType.ENTITY_TYPE_EVENT;
                            } else if (mastHeadEntityType2 == 4) {
                                mastHeadEntityType = MastHeadEntityType.ENTITY_TYPE_EVENT_V2;
                            } else if (mastHeadEntityType2 != 5) {
                                mastHeadEntityType = mastHeadEntityType2 != 6 ? MastHeadEntityType.ENTITY_TYPE_RESTAURANT : MastHeadEntityType.ENTITY_TYPE_RESTAURANT_VOUCHER;
                            } else {
                                mastHeadEntityType = MastHeadEntityType.ENTITY_TYPE_EVENT_V3;
                            }
                        } else {
                            mastHeadEntityType = null;
                        }
                        if (mastHeadEntityType == MastHeadEntityType.ENTITY_TYPE_RESTAURANT_VOUCHER) {
                            cVar2.Y1.f(false);
                        }
                    }
                    if (objB2 instanceof in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) {
                        r13.getClass();
                        r13.z(new m(8, (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) objB2, (Object) r13));
                    }
                    if ((listingCardEntity instanceof IScrollAnchor) && (scrollAnchorId2 = (iScrollAnchor2 = (IScrollAnchor) listingCardEntity).getScrollAnchorId()) != null && scrollAnchorId2.length() != 0 && (aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) observableField5.b) != null) {
                        aVar2.K0(i2, iScrollAnchor2);
                    }
                    if (objB2 instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l) {
                        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l lVar3 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l) objB2;
                        r13.getClass();
                        lVar3.C = r13;
                        m mVar2 = new m(12, (Object) r13, lVar3);
                        lVar3.D = mVar2;
                        r13.z(mVar2);
                    }
                    observableBoolean3 = observableBoolean3;
                    str = str;
                    i7 = i8;
                    th = null;
                    z = true;
                }
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar11 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) observableField5.b;
                if (aVar11 != null) {
                    aVar11.T0();
                }
                cVar2.e4().a(cVar2.e4().f(0, cVar2.z, "restaurant_view", "restaurant-details-view", JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("restaurantid", cVar2.c0), new Pair("isLoggedIn", Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) cVar2.g4()).T())), new Pair("one_status", Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) cVar2.g4()).X().booleanValue() && ((in.swiggy.android.repositories.saveablecontexts.f) cVar2.g4()).P().booleanValue())))))));
                if (!cVar2.A0 && !StringsKt.T(cVar2.c0)) {
                    boolean zE2 = Intrinsics.e(str11, "DO-SS-RDP");
                    in.swiggy.android.analytics.impl.a aVar12 = cVar2.L;
                    if (zE2) {
                        if (aVar12 == null) {
                            Intrinsics.l("mSwiggyEventLogger");
                            throw null;
                        }
                        String str12 = cVar2.c0;
                        try {
                            if (aVar12.a().f29959f.b()) {
                                in.swiggy.android.analytics.appsflyer.b bVarA = aVar12.a();
                                bVarA.getClass();
                                if (str12 != null && !str12.isEmpty()) {
                                    HashMap map2 = new HashMap();
                                    map2.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str12);
                                    bVarA.a("Dineout_StealDeals_RDPView", map2);
                                }
                            }
                        } catch (Throwable th3) {
                            in.swiggy.android.analytics.impl.a.i(th3);
                        }
                    } else {
                        if (aVar12 == null) {
                            Intrinsics.l("mSwiggyEventLogger");
                            throw null;
                        }
                        String str13 = cVar2.c0;
                        try {
                            if (aVar12.a().f29959f.b()) {
                                in.swiggy.android.analytics.appsflyer.b bVarA2 = aVar12.a();
                                bVarA2.getClass();
                                if (str13 != null && !str13.isEmpty()) {
                                    HashMap map3 = new HashMap();
                                    map3.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str13);
                                    bVarA2.a("do_restaurant_view", map3);
                                }
                            }
                        } catch (Throwable th4) {
                            in.swiggy.android.analytics.impl.a.i(th4);
                        }
                    }
                    cVar2.A0 = true;
                    HashMap mapE4 = p0.e(new Pair("rid", cVar2.c0), new Pair("Rx Name", cVar2.c1), new Pair("Rx Area & City", cVar2.e1));
                    in.swiggy.android.analytics.impl.a aVar13 = cVar2.L;
                    if (aVar13 == null) {
                        Intrinsics.l("mSwiggyEventLogger");
                        throw null;
                    }
                    aVar13.k("Dineout_RDP_page_view", mapE4);
                    break;
                }
                cVar2.A.f47060f.f(com.google.android.play.core.appupdate.b.Q(157.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar2.T3()).f31949a));
                return Unit.f87273a;
            case 5:
                ((in.swiggy.android.fragments.scenesOnboarding.d) obj2).Y3((in.swiggy.android.tejas.h) ((in.swiggy.android.tejas.f) obj));
                return Unit.f87273a;
            case 6:
                ((in.swiggy.android.imshoppinglist.shoppingListV2.search.j) obj2).X3((String) obj);
                return Unit.f87273a;
            case 7:
                dagger.a aVar14 = ((o) obj2).f58182g;
                if (aVar14 == null) {
                    Intrinsics.l("pageSkeletonDataManager");
                    throw null;
                }
                in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) obj;
                in.swiggy.android.discovery.datamanager.c cVar3 = (in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar14.get());
                cVar3.getClass();
                eVar3.getClass();
                cVar3.x = eVar3;
                return Unit.f87273a;
            default:
                ((y) obj2).f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.f(((in.swiggy.android.widget.rdg.compose.kit.h) obj).k()));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g(int i2, Object obj, Object obj2) {
        this.f28433a = i2;
        this.b = obj;
        this.f28434c = obj2;
    }
}
