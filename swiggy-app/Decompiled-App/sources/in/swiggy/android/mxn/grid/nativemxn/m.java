package in.swiggy.android.mxn.grid.nativemxn;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.CustomIntentBottomSheetFragment;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.MediaCardDetailsDataModel;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ImageWidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragment;
import in.swiggy.android.web.intentChooser.CustomIntentChooserBottomSheetFragmentV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements in.swiggy.android.mvvm.recyclerview.adapter.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59474a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ m(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f59474a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:75:0x0198  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [in.swiggy.android.listingkit.analytics.c, in.swiggy.android.listingkit.interfaces.c] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Map] */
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
    @Override // in.swiggy.android.mvvm.recyclerview.adapter.d
    public final void a(int i2, Object obj) {
        String link;
        String pixelClickUrl;
        String str;
        ArrayList arrayListX;
        String str2;
        int i3 = this.f59474a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i3) {
            case 0:
                o oVar = (o) aVar;
                in.swiggy.android.widget.commons.d dVar = (in.swiggy.android.widget.commons.d) obj;
                if (dVar instanceof in.swiggy.android.mxn.grid.viewmodels.k) {
                    ((in.swiggy.android.mxn.grid.viewmodels.k) dVar).M0();
                }
                if (dVar instanceof in.swiggy.android.mxn.feature.home.offer.d) {
                    ((in.swiggy.android.mxn.feature.home.offer.d) dVar).M0(oVar.f3);
                    return;
                }
                return;
            case 1:
                u uVar = (u) aVar;
                AnalyticsData analyticsData = uVar.f3;
                ObservableInt observableInt = uVar.j4;
                in.swiggy.android.widget.commons.d dVar2 = (in.swiggy.android.widget.commons.d) obj;
                if (dVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.n) {
                    observableInt.f(i2);
                    observableInt.b();
                    in.swiggy.android.mxn.grid.viewmodels.n nVar = (in.swiggy.android.mxn.grid.viewmodels.n) dVar2;
                    GridImageItem gridImageItem = nVar.f59648k;
                    String str3 = nVar.C0;
                    ImageWidgetType imageWidgetType = nVar.i2;
                    BusinessLine businessLine = nVar.w;
                    analyticsData.getClass();
                    Map<String, String> extraData = (Map) nVar.e2.getF87262a();
                    if (extraData == null) {
                        extraData = analyticsData.getExtraData();
                    }
                    LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : null;
                    if (linkedHashMap != null) {
                        linkedHashMap.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(nVar.f59650m + 1))));
                    }
                    if (linkedHashMap != null) {
                        Map map = nVar.B;
                        int i4 = nVar.n;
                        int i5 = nVar.h2;
                        int i6 = nVar.g2;
                        GridItemOrdering gridItemOrdering = nVar.C;
                        if (gridItemOrdering == null) {
                            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
                        }
                        GridItemOrdering gridItemOrdering2 = gridItemOrdering;
                        Function0 function0 = nVar.j2;
                        businessLine.getClass();
                        gridItemOrdering2.getClass();
                        in.swiggy.android.dovoucher.di.a.C(linkedHashMap, map, businessLine, i4, i5, i6, gridItemOrdering2, function0);
                    }
                    String link2 = gridImageItem.getAction().getLink();
                    if (link2 == null || StringsKt.T(link2)) {
                        analyticsData = analyticsData;
                    } else {
                        ObservableInt observableInt2 = nVar.w2;
                        if (observableInt2.b != 0) {
                            ImageWidgetType imageWidgetType2 = ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION;
                            if (imageWidgetType == imageWidgetType2) {
                                observableInt2.f(0);
                                str = CTAData.TYPE_REFRESH;
                            } else {
                                str = "deeplink";
                            }
                            kotlin.jvm.functions.d dVar3 = nVar.v;
                            String link3 = gridImageItem.getAction().getLink();
                            businessLine.getClass();
                            if (businessLine != BusinessLine.Instamart || linkedHashMap == null) {
                                arrayListX = null;
                            } else {
                                HashMap map2 = new HashMap();
                                map2.putAll(linkedHashMap);
                                if (str3 != null) {
                                    map2.put("screenName", str3);
                                }
                                arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map2);
                                map2.remove("storeId");
                                arrayListX.add(map2);
                            }
                            dVar3.invoke(str, link3, null, arrayListX);
                            if (imageWidgetType == imageWidgetType2) {
                                nVar.k2.invoke(Integer.valueOf(i2));
                            }
                        } else {
                            analyticsData = analyticsData;
                        }
                    }
                    String str4 = nVar.A;
                    if (str4 != null && linkedHashMap != null) {
                        linkedHashMap.putAll(o0.b(new Pair("order_id", str4)));
                    }
                    ThirdPartyAdsTracker thirdPartyAdsTracker = gridImageItem.getThirdPartyAdsTracker();
                    if (thirdPartyAdsTracker != null && (pixelClickUrl = thirdPartyAdsTracker.getPixelClickUrl()) != null) {
                        in.swiggy.android.mxn_common.helpers.d dVar4 = nVar.p1;
                        if (dVar4 == null) {
                            Intrinsics.l("thirdPartyAdsTrackerManager");
                            throw null;
                        }
                        dVar4.b(pixelClickUrl, gridImageItem.getId(), str3);
                    }
                    link = null;
                    nVar.Z0(linkedHashMap);
                    in.swiggy.android.listingkit.interfaces.c.d0(nVar, nVar.f2, null, linkedHashMap, 6);
                    in.swiggy.android.listingkit.handlers.a aVar2 = uVar.I3;
                    if (aVar2 != null) {
                        aVar2.Q0(new in.swiggy.android.tejas.feature.home.model.i(gridImageItem));
                    }
                } else {
                    analyticsData = analyticsData;
                    link = null;
                    if (dVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.k) {
                        ((in.swiggy.android.mxn.grid.viewmodels.k) dVar2).M0();
                    } else if (dVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.a) {
                        in.swiggy.android.mxn.grid.viewmodels.a aVar3 = (in.swiggy.android.mxn.grid.viewmodels.a) dVar2;
                        if (aVar3.p.b) {
                            in.swiggy.android.mxn.grid.viewmodels.d dVar5 = (in.swiggy.android.mxn.grid.viewmodels.d) aVar3.r.b;
                            if (dVar5 != null) {
                                dVar5.M0();
                            }
                        } else {
                            in.swiggy.android.mxn.grid.viewmodels.k kVar = (in.swiggy.android.mxn.grid.viewmodels.k) aVar3.q.b;
                            if (kVar != null) {
                                kVar.M0();
                            }
                        }
                    }
                }
                if (dVar2 instanceof in.swiggy.android.mxn.feature.home.offer.d) {
                    ((in.swiggy.android.mxn.feature.home.offer.d) dVar2).M0(analyticsData);
                }
                if (dVar2 instanceof in.swiggy.android.mxn.feature.dynamicwidget.e) {
                    ((in.swiggy.android.mxn.feature.dynamicwidget.e) dVar2).R0();
                }
                if (dVar2 instanceof in.swiggy.android.widget.item.meals.c) {
                    ((in.swiggy.android.widget.item.meals.c) dVar2).F0();
                }
                if (dVar2 instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n) {
                    ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n) dVar2).d1();
                }
                if (dVar2 instanceof in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.b) {
                    in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.b bVar = (in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.b) dVar2;
                    ?? r0 = bVar.w;
                    MediaCardDetailsDataModel mediaCardDetailsDataModel = bVar.f58635a;
                    AnalyticsData analyticsData2 = mediaCardDetailsDataModel.getAnalyticsData();
                    r0.Z0(analyticsData2 != null ? analyticsData2.getExtraData() : link);
                    in.swiggy.android.mvvm.viewmodels.address.e eVar = bVar.f58638e;
                    CTA cta = mediaCardDetailsDataModel.getCta();
                    String type = cta != null ? cta.getType() : link;
                    CTA cta2 = mediaCardDetailsDataModel.getCta();
                    if (cta2 != null) {
                        link = cta2.getLink();
                    }
                    eVar.invoke(type, link);
                    return;
                }
                return;
            case 2:
                in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.c cVar = (in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.c) aVar;
                Intent intent = ((in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.d) obj).f65845d;
                if (intent != null) {
                    CustomIntentBottomSheetFragment customIntentBottomSheetFragment = (CustomIntentBottomSheetFragment) cVar.b.b;
                    customIntentBottomSheetFragment.dismiss();
                    customIntentBottomSheetFragment.startActivity(intent);
                    return;
                }
                return;
            case 3:
                Intent intent2 = ((in.swiggy.android.web.intentChooser.e) obj).f68573c;
                in.swiggy.android.web.intentChooser.a aVar4 = ((in.swiggy.android.web.intentChooser.c) aVar).b;
                try {
                    ((in.swiggy.android.web.k) aVar4.f68555c).startActivityForResult(intent2, 2);
                    break;
                } catch (ActivityNotFoundException unused) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.web.intentChooser.a.class.getSimpleName(), new Throwable("Unable to Open Camera"));
                }
                ((CustomIntentChooserBottomSheetFragment) aVar4.b).dismiss();
                return;
            default:
                in.swiggy.android.web.intentChooser.d dVar6 = (in.swiggy.android.web.intentChooser.d) aVar;
                in.swiggy.android.web.intentChooser.e eVar2 = (in.swiggy.android.web.intentChooser.e) obj;
                String str5 = eVar2.f68572a;
                in.swiggy.android.web.intentChooser.b bVar2 = dVar6.b;
                HashMap mapD0 = ((in.swiggy.android.web.k) bVar2.f68557c).d0();
                Object obj2 = mapD0 != null ? mapD0.get("conversation_id") : null;
                String str6 = obj2 instanceof String ? (String) obj2 : null;
                if (str6 == null) {
                    str2 = str5;
                } else {
                    String str7 = !StringsKt.T(str6) ? str6 : null;
                    if (str7 == null) {
                        str2 = str5;
                    } else {
                        str2 = str7;
                    }
                }
                dVar6.f68567f.d(dVar6.f68567f.v(i2, "Chat-Screen", "click-media-select", str2, dVar6.a(str5, str6)));
                try {
                    ((in.swiggy.android.web.k) bVar2.f68557c).startActivityForResult(eVar2.f68573c, 2);
                    break;
                } catch (ActivityNotFoundException unused2) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.web.intentChooser.b.class.getSimpleName(), new Throwable("Unable to Open Camera"));
                }
                ((CustomIntentChooserBottomSheetFragmentV2) bVar2.b).dismiss();
                return;
        }
    }
}
