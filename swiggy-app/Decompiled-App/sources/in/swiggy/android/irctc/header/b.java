package in.swiggy.android.irctc.header;

import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dash.timeline.list.viewModel.l;
import in.swiggy.android.discovery.viewmodels.n;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.irctc.model.f;
import in.swiggy.android.tejas.feature.irctc.model.h;
import in.swiggy.android.tejas.utils.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {
    public final ObservableField A;
    public final ArrayList B;
    public final ObservableBoolean C;
    public final ObservableBoolean D;
    public final ObservableBoolean E;
    public final ObservableBoolean F;
    public final ObservableField G;
    public final ObservableField H;
    public final ObservableBoolean I;
    public final ObservableField J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableBoolean M;
    public final List N;
    public final ArrayList O;
    public Function1 P;
    public String Q;
    public final ObservableInt R;
    public final l S;
    public final ObservableInt T;
    public final Lazy U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.irctc.model.d f55291a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f55292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f55293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f55294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f55295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.discovery.usecases.e f55296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.b f55297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f55298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IFeatureFlags f55299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.a f55300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MediatorLiveData f55301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f55302m;
    public final ObservableField n;
    public final in.swiggy.android.tejas.feature.irctc.model.c o;
    public final LinkedHashMap p;
    public final Lazy q;
    public final MutableLiveData r;
    public final ObservableField s;
    public in.swiggy.android.dls.span.e t;
    public in.swiggy.android.dls.span.e u;
    public final ObservableBoolean v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    public b(in.swiggy.android.tejas.feature.irctc.model.d dVar) {
        dVar.getClass();
        this.f55291a = dVar;
        this.f55302m = new ObservableField();
        this.n = new ObservableField();
        in.swiggy.android.tejas.feature.irctc.model.c cVarA = dVar.a();
        this.o = cVarA;
        HashMap mapE = p0.e(new Pair("id", cVarA.getId()), new Pair("widgetId", dVar.getWidgetId()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapE.entrySet()) {
            if (!StringsKt.T((String) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.p = linkedHashMap;
        this.q = LazyKt.lazy(new a(this, 1));
        this.r = new MutableLiveData(p0.c());
        this.s = new ObservableField("");
        this.t = new in.swiggy.android.dls.span.e("");
        this.u = new in.swiggy.android.dls.span.e("");
        this.v = new ObservableBoolean(false);
        this.w = new ObservableField("");
        this.x = new ObservableField("");
        this.y = new ObservableField("");
        this.z = new ObservableField("");
        this.A = new ObservableField("");
        this.B = new ArrayList();
        this.C = new ObservableBoolean(false);
        this.D = new ObservableBoolean(false);
        this.E = new ObservableBoolean(true);
        this.F = new ObservableBoolean(Intrinsics.e(this.o.getViewType(), "v2"));
        this.G = new ObservableField("");
        this.H = new ObservableField("");
        this.I = new ObservableBoolean(false);
        this.J = new ObservableField("");
        this.K = new ObservableField();
        this.L = new ObservableField();
        this.M = new ObservableBoolean(false);
        this.N = this.o.getStationList();
        this.O = new ArrayList();
        this.P = new r1(12);
        this.Q = "";
        this.R = new ObservableInt(-1);
        this.S = new l(this, 4);
        this.T = new ObservableInt();
        this.U = LazyKt.lazy(new a(this, 0));
    }

    public static String d(h hVar) throws JSONException {
        JSONObject jSONObject = new JSONObject("{}");
        jSONObject.put("station_name", hVar.getStationName());
        jSONObject.put("arrival_time", hVar.getArrivalTimeStamp());
        String favouriteBadge = hVar.getFavouriteBadge();
        if (favouriteBadge == null) {
            favouriteBadge = "";
        }
        return a1.o(jSONObject, jSONObject, "favourite_badge", favouriteBadge);
    }

    public final n a() {
        return (n) this.U.getF87262a();
    }

    public final in.swiggy.android.analytics.interfaces.a b() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f55294e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final String c() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        Intrinsics.l("screenName");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0289 A[PHI: r1
  0x0289: PHI (r1v11 java.lang.String) = (r1v10 java.lang.String), (r1v42 java.lang.String) binds: [B:137:0x026f, B:142:0x0284] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x0365  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        String subtitle;
        LinkedHashMap linkedHashMap;
        int i2;
        CTA cta;
        String link;
        Throwable th;
        String str;
        String str2;
        in.swiggy.android.tejas.feature.irctc.model.c cVar;
        Object next;
        String stationName;
        Object next2;
        String stationId;
        boolean z;
        String string;
        SearchBarItem searchBarItem;
        in.swiggy.android.tejas.feature.irctc.model.a address;
        String title;
        in.swiggy.android.tejas.feature.irctc.model.a address2;
        String subtitle2;
        List irctcMetaInfoDataList;
        in.swiggy.android.tejas.feature.irctc.model.e eVar;
        String title2;
        List irctcMetaInfoDataList2;
        f irctcMetaInfoHeader;
        String topImageId;
        f irctcMetaInfoHeader2;
        f irctcMetaInfoHeader3;
        f irctcMetaInfoHeader4;
        String title3;
        CTA cta2;
        IFeatureFlags iFeatureFlags = this.f55299j;
        String str3 = "featureFlags";
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("irctc_header_background_image_url");
        if (value == null) {
            value = "https://instamart-media-assets.swiggy.com/food-on-train/station-menu-header-bg.png?updatedAt=1788428494897";
        }
        this.K.f(value);
        IFeatureFlags iFeatureFlags2 = this.f55299j;
        if (iFeatureFlags2 == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value2 = iFeatureFlags2.getValue("irctc_header_food_image_url");
        if (value2 == null) {
            value2 = "https://instamart-media-assets.swiggy.com/food-on-train/general-meal-image.png?updatedAt=1788428585051";
        }
        this.L.f(value2);
        in.swiggy.android.tejas.feature.irctc.model.c cVar2 = this.o;
        in.swiggy.android.tejas.feature.irctc.model.a address3 = cVar2.getAddress();
        String title4 = address3 != null ? address3.getTitle() : null;
        ObservableField observableField = this.s;
        observableField.f(title4);
        in.swiggy.android.tejas.feature.irctc.model.a address4 = cVar2.getAddress();
        String str4 = "";
        if (address4 == null || (subtitle = address4.getSubtitle()) == null) {
            subtitle = "";
        }
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = g.c(g.INSTANCE, subtitle, "<b>", "</b>");
        this.t = new in.swiggy.android.dls.span.e("");
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : arrayListC) {
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                this.t.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                this.t.g(TextStyle.BODY3_REGULAR);
                this.t.b(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE);
            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                this.t.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                this.t.g(TextStyle.BODY3_BOLD);
                this.t.b(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE);
            }
        }
        in.swiggy.android.tejas.feature.irctc.model.b headerCta = cVar2.getHeaderCta();
        if (headerCta != null && (cta2 = headerCta.getCta()) != null) {
            cta2.getLink();
        }
        in.swiggy.android.tejas.feature.irctc.model.b headerCta2 = cVar2.getHeaderCta();
        String title5 = headerCta2 != null ? headerCta2.getTitle() : null;
        LinkedHashMap linkedHashMap2 = this.p;
        boolean z2 = false;
        ObservableBoolean observableBoolean = this.v;
        if (title5 == null || title5.length() == 0) {
            observableBoolean.f(false);
            k kVar = this.f55292c;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
            in.swiggy.android.tejas.feature.irctc.model.b headerCta3 = cVar2.getHeaderCta();
            String str5 = (headerCta3 == null || (cta = headerCta3.getCta()) == null || (link = cta.getLink()) == null) ? "" : link;
            in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f55293d;
            if (cVar3 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            linkedHashMap = linkedHashMap2;
            i2 = 1;
            this.w.f(in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN, iN, str5, null, linkedHashMap, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        } else {
            observableBoolean.f(true);
            in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e("");
            this.u = eVar2;
            in.swiggy.android.tejas.feature.irctc.model.b headerCta4 = cVar2.getHeaderCta();
            if (headerCta4 == null || (title3 = headerCta4.getTitle()) == null) {
                title3 = "";
            }
            eVar2.i(title3);
            this.u.j();
            this.u.g(TextStyle.BUTTON4);
            this.u.b(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
            linkedHashMap = linkedHashMap2;
            i2 = 1;
        }
        ArrayList arrayList = this.B;
        arrayList.clear();
        in.swiggy.android.tejas.feature.irctc.model.g irctcOrderMetainfo = cVar2.getIrctcOrderMetainfo();
        this.A.f((irctcOrderMetainfo == null || (irctcMetaInfoHeader4 = irctcOrderMetainfo.getIrctcMetaInfoHeader()) == null) ? null : irctcMetaInfoHeader4.getTitle());
        in.swiggy.android.tejas.feature.irctc.model.g irctcOrderMetainfo2 = cVar2.getIrctcOrderMetainfo();
        this.x.f((irctcOrderMetainfo2 == null || (irctcMetaInfoHeader3 = irctcOrderMetainfo2.getIrctcMetaInfoHeader()) == null) ? null : irctcMetaInfoHeader3.getTitle());
        in.swiggy.android.tejas.feature.irctc.model.g irctcOrderMetainfo3 = cVar2.getIrctcOrderMetainfo();
        this.y.f((irctcOrderMetainfo3 == null || (irctcMetaInfoHeader2 = irctcOrderMetainfo3.getIrctcMetaInfoHeader()) == null) ? null : irctcMetaInfoHeader2.getTopText());
        k kVar2 = this.f55292c;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iN2 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_44dp);
        k kVar3 = this.f55292c;
        if (kVar3 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iN3 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
        in.swiggy.android.tejas.feature.irctc.model.g irctcOrderMetainfo4 = cVar2.getIrctcOrderMetainfo();
        String str6 = (irctcOrderMetainfo4 == null || (irctcMetaInfoHeader = irctcOrderMetainfo4.getIrctcMetaInfoHeader()) == null || (topImageId = irctcMetaInfoHeader.getTopImageId()) == null) ? "" : topImageId;
        in.swiggy.android.commons.utils.contextservice.c cVar4 = this.f55293d;
        if (cVar4 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.z.f(in.swiggy.android.commons.utils.contextservice.c.f(cVar4, iN3, iN2, str6, null, linkedHashMap, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        in.swiggy.android.tejas.feature.irctc.model.g irctcOrderMetainfo5 = cVar2.getIrctcOrderMetainfo();
        ObservableBoolean observableBoolean2 = this.F;
        if (irctcOrderMetainfo5 != null && (irctcMetaInfoDataList2 = irctcOrderMetainfo5.getIrctcMetaInfoDataList()) != null) {
            int i3 = 0;
            for (Object obj : irctcMetaInfoDataList2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.feature.irctc.model.e eVar3 = (in.swiggy.android.tejas.feature.irctc.model.e) obj;
                boolean z3 = observableBoolean2.b;
                d dVar = new d(eVar3, z3, (z3 && i3 == i2) ? i2 : 0);
                dagger.b bVar = this.f55295f;
                if (bVar == null) {
                    Intrinsics.l("irctcMetaViewModelMemberInjector");
                    throw null;
                }
                bVar.injectMembers(dVar);
                arrayList.add(dVar);
                i3 = i4;
            }
        }
        boolean z4 = observableBoolean2.b;
        ObservableField observableField2 = this.G;
        ObservableField observableField3 = this.H;
        List list = this.N;
        ObservableField observableField4 = this.J;
        if (z4) {
            String str7 = (String) observableField.b;
            if (str7 == null) {
                str7 = "";
            }
            in.swiggy.android.tejas.feature.irctc.model.a address5 = cVar2.getAddress();
            String subtitle3 = address5 != null ? address5.getSubtitle() : null;
            if (subtitle3 == null) {
                subtitle3 = "";
            }
            String string2 = StringsKt.u0(subtitle3).toString();
            th = null;
            List listSplit$default = StringsKt__StringsKt.split$default(string2, new String[]{CLConstants.SALT_DELIMETER}, false, 2, 2, null);
            boolean zK = StringsKt.K(string2, CLConstants.SALT_DELIMETER, false);
            String str8 = (String) CollectionsKt.firstOrNull(listSplit$default);
            String string3 = str8 != null ? StringsKt.u0(str8).toString() : null;
            if (string3 == null) {
                string3 = "";
            }
            if (zK) {
                String str9 = (String) CollectionsKt.W(i2, listSplit$default);
                string2 = str9 != null ? StringsKt.u0(str9).toString() : null;
                if (string2 == null) {
                    str = "";
                } else {
                    str = string2;
                }
            } else {
                str = string2;
            }
            String str10 = zK ? string3 : null;
            if (str10 == null) {
                str10 = "";
            }
            observableField3.f(str10);
            this.I.f((!zK || StringsKt.T(string3)) ? 0 : i2);
            observableField2.f(str7);
            ArrayList arrayList2 = this.O;
            arrayList2.clear();
            List list2 = list;
            ArrayList arrayList3 = new ArrayList(b0.q(list2, 10));
            int i5 = 0;
            for (Object obj2 : list2) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    a0.p();
                    throw null;
                }
                h hVar2 = (h) obj2;
                String stationId2 = hVar2.getStationId();
                String stationName2 = hVar2.getStationName();
                String arrivalTimeStamp = hVar2.getArrivalTimeStamp();
                boolean isSelected = hVar2.getIsSelected();
                String favouriteBadge = hVar2.getFavouriteBadge();
                ArrayList arrayList4 = arrayList3;
                arrayList4.add(new e(stationId2, i5, stationName2, arrivalTimeStamp, isSelected, favouriteBadge == null ? "" : favouriteBadge, new IrctcHeaderViewModel$setV2Data$2$1(1, this, b.class, "onStationSelected", "onStationSelected(Lin/swiggy/android/irctc/header/IrctcStationViewModel;)V", 0)));
                arrayList3 = arrayList4;
                i2 = i2;
                i5 = i6;
                list2 = list2;
                cVar2 = cVar2;
                str3 = str3;
                z2 = false;
            }
            str2 = str3;
            cVar = cVar2;
            int i7 = i2;
            arrayList2.addAll(arrayList3);
            Iterator it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((h) next).getIsSelected());
            h hVar3 = (h) next;
            if (hVar3 == null || (stationName = hVar3.getStationName()) == null) {
                stationName = str;
            } else {
                if (StringsKt.T(stationName)) {
                    stationName = null;
                }
                if (stationName == null) {
                    stationName = str;
                }
            }
            observableField4.f(stationName);
            if (hVar3 != null && (stationId = hVar3.getStationId()) != null) {
                this.Q = stationId;
            }
            Iterator it2 = list.iterator();
            int i8 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i8 = -1;
                    break;
                } else if (((h) it2.next()).getIsSelected()) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i8 > 0) {
                i8--;
            }
            this.R.f(i8);
            z = i7;
            if (!StringsKt.T(this.Q)) {
                String str11 = this.Q;
                str11.getClass();
                z = i7;
                if (!StringsKt.T(str11)) {
                    this.Q = str11;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        if (obj3 instanceof e) {
                            arrayList5.add(obj3);
                        }
                    }
                    Iterator it3 = arrayList5.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                    } while (!Intrinsics.e(((e) next2).f55322a, str11));
                    e eVar4 = (e) next2;
                    z = i7;
                    if (eVar4 != null) {
                        ArrayList<e> arrayList6 = new ArrayList();
                        for (Object obj4 : arrayList2) {
                            if (obj4 instanceof e) {
                                arrayList6.add(obj4);
                            }
                        }
                        for (e eVar5 : arrayList6) {
                            eVar5.f55327g.f(Intrinsics.e(eVar5.f55322a, str11));
                        }
                        String str12 = (String) eVar4.f55324d.b;
                        if (str12 == null) {
                            str12 = "";
                        }
                        observableField4.f(str12);
                        z = i7;
                    }
                }
            }
        } else {
            str2 = "featureFlags";
            th = null;
            cVar = cVar2;
            z = i2;
        }
        this.T.f(com.facebook.appevents.internal.e.Q(cVar.getBackgroundColor(), in.swiggy.android.dls.g.slate75));
        JSONObject jSONObject = new JSONObject("{}");
        try {
            if (!observableBoolean2.b ? (address = cVar.getAddress()) == null || (title = address.getTitle()) == null : (title = (String) observableField4.b) == null) {
                title = "";
            }
            jSONObject.put("delivery_station", title);
            if (!observableBoolean2.b ? (address2 = cVar.getAddress()) == null || (subtitle2 = address2.getSubtitle()) == null : (subtitle2 = (String) observableField3.b) == null) {
                subtitle2 = "";
            }
            jSONObject.put("seat_details", subtitle2);
            if (observableBoolean2.b) {
                String str13 = (String) observableField2.b;
                if (str13 == null) {
                    str13 = "";
                }
                jSONObject.put("train_name", str13);
            }
            in.swiggy.android.tejas.feature.irctc.model.g irctcOrderMetainfo6 = cVar.getIrctcOrderMetainfo();
            if (irctcOrderMetainfo6 != null && (irctcMetaInfoDataList = irctcOrderMetainfo6.getIrctcMetaInfoDataList()) != null && (eVar = (in.swiggy.android.tejas.feature.irctc.model.e) CollectionsKt.firstOrNull(irctcMetaInfoDataList)) != null && (title2 = eVar.getTitle()) != null) {
                str4 = title2;
            }
            jSONObject.put("order_by", str4);
            string = JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            string = JSONObjectInstrumentation.toString(jSONObject);
        }
        String str14 = string;
        str14.getClass();
        b().a(b().f(9999, c(), observableBoolean2.b ? "irctc_header_widget_v2" : "irctc_header_widget", "-", str14));
        this.C.f(z);
        IFeatureFlags iFeatureFlags3 = this.f55299j;
        if (iFeatureFlags3 == null) {
            Intrinsics.l(str2);
            throw th;
        }
        String value3 = iFeatureFlags3.getValue("android_irctc_search_enable");
        if (value3 == null) {
            value3 = "true";
        }
        boolean zO = j.O(value3, false);
        ObservableBoolean observableBoolean3 = this.D;
        observableBoolean3.f(zO);
        dagger.b bVar2 = this.f55297h;
        if (bVar2 == null) {
            Intrinsics.l("discoverySearchVmMembersInjector");
            throw th;
        }
        bVar2.injectMembers(a());
        if (observableBoolean3.b) {
            n nVarA = a();
            String strC = c();
            nVarA.getClass();
            nVarA.E = strC;
            a().F.f(z);
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3 = this.f55298i;
            if (bVar3 == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw th;
            }
            Pair pairL = ((in.swiggy.android.discovery.datamanager.c) bVar3).l();
            this.n.f(pairL != null ? (SearchBarItem) pairL.f87263a : th);
            a().i4((pairL == null || (searchBarItem = (SearchBarItem) pairL.f87263a) == null) ? th : searchBarItem.getHeight());
            a().g4();
            observableBoolean3.b();
        }
        if (observableBoolean2.b && list.isEmpty()) {
            b().a(b().f(9999, c(), "impression-fot-error", "station-api-failed", "-"));
        }
    }
}
