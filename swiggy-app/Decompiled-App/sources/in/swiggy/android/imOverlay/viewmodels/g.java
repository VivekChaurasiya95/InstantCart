package in.swiggy.android.imOverlay.viewmodels;

import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.android.exoplayer2.r;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.mxn.grid.viewmodels.a0;
import in.swiggy.android.tejas.commons.error.m;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.y0;
import in.swiggy.dls.im.componentkit.items.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.widget.instamart.item.kit.g {
    public String A;
    public z A0;
    public String B;
    public q0 C;
    public io.reactivex.disposables.a D;
    public Variation E;
    public u1 F;
    public final ObservableBoolean G;
    public final ObservableBoolean H;
    public final ObservableBoolean I;
    public final ObservableBoolean J;
    public final ObservableBoolean K;
    public final ObservableField L;
    public final ObservableField M;
    public final ObservableField N;
    public final ObservableBoolean O;
    public final ObservableArrayList P;
    public final ObservableBoolean Q;
    public final ObservableField R;
    public final ObservableInt S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;
    public final ObservableField X;
    public final in.swiggy.android.dls.titleBar.delegate.f Y;
    public final j0 Z;
    public final j0 c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f52717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f52718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f52719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f52720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f52721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f52722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f52723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f52724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f52725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f52726m;
    public dagger.a n;
    public dagger.a o;
    public dagger.a p;
    public String p0;
    public dagger.a q;
    public dagger.a r;
    public dagger.a s;
    public dagger.a t;
    public dagger.a u;
    public dagger.a v;
    public HashMap w;
    public ArrayList x;
    public String y;
    public IMProductWithAnalytics z;

    public g(j jVar, i iVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        jVar.getClass();
        iVar.getClass();
        cVar.getClass();
        this.f52717d = jVar;
        this.f52718e = iVar;
        this.f52719f = cVar;
        this.y = "SLASHED_DEAL";
        this.G = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(true);
        this.J = new ObservableBoolean(false);
        this.K = new ObservableBoolean(false);
        this.L = new ObservableField("");
        this.M = new ObservableField("");
        this.N = new ObservableField("");
        this.O = new ObservableBoolean(false);
        this.P = new ObservableArrayList();
        this.Q = new ObservableBoolean(false);
        this.R = new ObservableField(new in.swiggy.dls.im.componentkit.items.productRating.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.dlsutils.e.c(null, "color_positive"), in.swiggy.android.dlsutils.e.c(null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(null, "text_color_high_emphasis"), new in.swiggy.dls.im.componentkit.items.productRating.a(EmptyList.f87280a, GradientDrawable.Orientation.LEFT_RIGHT), Integer.valueOf(in.swiggy.dls.im.componentkit.c.im_ck_stars), TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, null, null, 15362));
        this.S = new ObservableInt(8);
        this.T = LazyKt.lazy(new d(this, 2));
        this.U = LazyKt.lazy(new d(this, 4));
        int i2 = 5;
        this.V = LazyKt.lazy(new d(this, i2));
        this.W = LazyKt.lazy(new d(this, 6));
        this.X = new ObservableField(U3(this.E));
        this.Y = new in.swiggy.android.dls.titleBar.delegate.f(this, i2);
        j0 j0VarB = k.b(1, 0, null, 6);
        this.Z = j0VarB;
        this.c0 = j0VarB;
        new MutableLiveData();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object R3(g gVar, l lVar, boolean z, boolean z2, ContinuationImpl continuationImpl) {
        MiniOverlayViewModel$handleSuccessResponse$1 miniOverlayViewModel$handleSuccessResponse$1;
        List listF;
        Object next;
        List items;
        gVar.getClass();
        if (continuationImpl instanceof MiniOverlayViewModel$handleSuccessResponse$1) {
            miniOverlayViewModel$handleSuccessResponse$1 = (MiniOverlayViewModel$handleSuccessResponse$1) continuationImpl;
            int i2 = miniOverlayViewModel$handleSuccessResponse$1.f52704d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                miniOverlayViewModel$handleSuccessResponse$1.f52704d = i2 - Integer.MIN_VALUE;
            } else {
                miniOverlayViewModel$handleSuccessResponse$1 = new MiniOverlayViewModel$handleSuccessResponse$1(gVar, continuationImpl);
            }
        } else {
            miniOverlayViewModel$handleSuccessResponse$1 = new MiniOverlayViewModel$handleSuccessResponse$1(gVar, continuationImpl);
        }
        Object obj = miniOverlayViewModel$handleSuccessResponse$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = miniOverlayViewModel$handleSuccessResponse$1.f52704d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.W(0, lVar.i());
            Object data = listingCardEntity != null ? listingCardEntity.getData() : null;
            CardGrid cardGrid = data instanceof CardGrid ? (CardGrid) data : null;
            GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
            IMProductWithAnalytics iMProductWithAnalytics = (aVar == null || (items = aVar.getItems()) == null) ? null : (IMProductWithAnalytics) CollectionsKt.W(0, items);
            if (iMProductWithAnalytics != null) {
                gVar.Y3(iMProductWithAnalytics);
            }
            gVar.b4();
            boolean z3 = z || z2;
            dagger.a aVar2 = gVar.f52724k;
            if (aVar2 == null) {
                Intrinsics.l("instamartNativeCart");
                throw null;
            }
            if ((((y) aVar2.get()).G() == null || z3) && (listF = lVar.f()) != null && !listF.isEmpty()) {
                Iterator it = listF.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.im.configs.i));
                in.swiggy.android.tejas.im.configs.i iVar = next instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next : null;
                dagger.a aVar3 = gVar.s;
                if (aVar3 == null) {
                    Intrinsics.l("instamartPageUseCase");
                    throw null;
                }
                in.swiggy.android.imCart.utils.b bVar = (in.swiggy.android.imCart.utils.b) aVar3.get();
                dagger.a aVar4 = gVar.r;
                if (aVar4 == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                bVar.b(iVar, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar4.get())).f85010f.getValue(), "item-description-instamart");
                dagger.a aVar5 = gVar.s;
                if (aVar5 == null) {
                    Intrinsics.l("instamartPageUseCase");
                    throw null;
                }
                ((in.swiggy.android.imCart.utils.b) aVar5.get()).c(iVar != null ? iVar.j() : null);
            }
            j0 j0Var = gVar.Z;
            in.swiggy.android.commons.utils.l lVar2 = new in.swiggy.android.commons.utils.l(in.swiggy.android.imOverlay.action.a.f52517a);
            miniOverlayViewModel$handleSuccessResponse$1.f52702a = lVar;
            miniOverlayViewModel$handleSuccessResponse$1.f52704d = 1;
            if (j0Var.emit(lVar2, miniOverlayViewModel$handleSuccessResponse$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lVar = miniOverlayViewModel$handleSuccessResponse$1.f52702a;
            kotlin.l.b(obj);
        }
        if (lVar.i().isEmpty()) {
            n.w(ViewModelKt.getViewModelScope(gVar), null, null, new MiniOverlayViewModel$handleErrorResponse$1(gVar, new m(), new Integer(-2), null), 3);
        }
        return Unit.f87273a;
    }

    public static void Z3(g gVar, int i2) {
        boolean z = (i2 & 1) == 0;
        boolean z2 = (i2 & 2) == 0;
        u1 u1Var = gVar.F;
        if (u1Var != null) {
            u1Var.e(null);
        }
        gVar.F = n.w(ViewModelKt.getViewModelScope(gVar), null, null, new MiniOverlayViewModel$makeAPICall$1(z, z2, gVar, null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        dagger.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l("instamartPageUseCase");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        ((in.swiggy.android.imCart.utils.b) obj).a("item-description-instamart", false, new d(this, 0));
    }

    public final void S3() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new MiniOverlayViewModel$dismiss$1(this, null), 3);
    }

    public final HashMap T3(HashMap map) {
        if (map == null) {
            return null;
        }
        Set setU = x.U(new String[]{"requestId", "bl", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, "storeId", "secondaryStoreId"});
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (setU.contains(str)) {
                map2.put(str, str2);
            }
        }
        Object obj = X3().get();
        obj.getClass();
        StoreType storeType = StoreType.PRIMARY;
        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(storeType);
        if (strF == null) {
            strF = W3(storeType);
        }
        map2.put("storeId", strF);
        in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) X3().get();
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVar.f(storeType2);
        if (strF2 == null) {
            strF2 = W3(storeType2);
        }
        map2.put("secondaryStoreId", strF2);
        if (map2.isEmpty()) {
            return null;
        }
        return map2;
    }

    public final a0 U3(Variation variation) {
        List<MediaItem> mediaItems;
        return new a0(new GridScrollDotIndicator("#0050FF", "#66686E", 8.0f, 8.0f, 6.0f, 5, 8.0f, false, null, null, 768, null), this.f52719f, (variation == null || (mediaItems = variation.getMediaItems()) == null) ? 0 : mediaItems.size(), true, true);
    }

    public final dagger.a V3() {
        dagger.a aVar = this.f52723j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final String W3(StoreType storeType) {
        String str;
        String str2;
        dagger.a aVar = this.f52724k;
        if (aVar == null) {
            Intrinsics.l("instamartNativeCart");
            throw null;
        }
        e0 cart = ((y) aVar.get()).getCart();
        if (!(cart instanceof c0)) {
            return "";
        }
        if (storeType == StoreType.PRIMARY) {
            in.swiggy.android.instamart_base.store.l lVar = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(((c0) cart).f52017a.f52260a);
            return (lVar == null || (str2 = lVar.f54244a) == null) ? "" : str2;
        }
        in.swiggy.android.instamart_base.store.l lVar2 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.W(1, ((c0) cart).f52017a.f52260a);
        return (lVar2 == null || (str = lVar2.f54244a) == null) ? "" : str;
    }

    public final dagger.a X3() {
        dagger.a aVar = this.p;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public final void Y3(IMProductWithAnalytics iMProductWithAnalytics) {
        y0 y0VarT;
        Object next;
        String displayName;
        InstamartProduct item;
        InstamartProduct item2;
        List<Variation> variations;
        Variation variation;
        VariantSla sla;
        if (this.z == null) {
            this.z = iMProductWithAnalytics;
        }
        Iterator<T> it = iMProductWithAnalytics.getItem().getVariations().iterator();
        do {
            y0VarT = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Variation) next).getSpinId(), this.B));
        Variation variation2 = (Variation) next;
        if (variation2 == null) {
            variation2 = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        }
        this.E = variation2;
        if (variation2 != null) {
            this.X.f(U3(variation2));
            IMProductWithAnalytics iMProductWithAnalytics2 = this.z;
            if (iMProductWithAnalytics2 != null && (item2 = iMProductWithAnalytics2.getItem()) != null && (variations = item2.getVariations()) != null && (variation = (Variation) CollectionsKt.firstOrNull(variations)) != null && (sla = variation.getSla()) != null && !StringsKt.T(sla.getValue()) && !StringsKt.T(sla.getUnit())) {
                String strM = w.m(sla.getValue(), " ", sla.getUnit());
                String backgroundColor = sla.getBackgroundColor();
                String textColor = sla.getTextColor();
                String icon = sla.getIcon();
                in.swiggy.android.instamart_base.store.i iVar = new in.swiggy.android.instamart_base.store.i(strM, backgroundColor, textColor, true, icon == null ? "" : icon);
                dagger.a aVar = this.f52722i;
                if (aVar == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value = ((IFeatureFlags) aVar.get()).getValue("sold_out_text");
                if (value == null) {
                    value = "Sold Out!";
                }
                String str = value;
                dagger.a aVar2 = this.f52722i;
                if (aVar2 == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                String value2 = ((IFeatureFlags) obj).getValue("unavailable_sla_text");
                if (value2 == null) {
                    value2 = "Currently unavailable";
                }
                y0VarT = in.swiggy.android.widgetlist.menufooter.di.a.T(iVar, true, str, value2, this.f52717d, this.f52718e, BusinessLine.Instamart);
            }
            ObservableBoolean observableBoolean = this.J;
            if (y0VarT == null) {
                observableBoolean.f(false);
            } else {
                String str2 = y0VarT.f84200a;
                in.swiggy.android.dls.imageloading.e eVar = y0VarT.f84202d;
                observableBoolean.f(true);
                this.K.f(!StringsKt.T(eVar.f45173a));
                boolean zT = StringsKt.T(eVar.f45173a);
                ObservableField observableField = this.L;
                if (zT) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    observableField.f(str2);
                } else {
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String upperCase = str2.toUpperCase(locale);
                    upperCase.getClass();
                    observableField.f(upperCase);
                }
            }
            IMProductWithAnalytics iMProductWithAnalytics3 = this.z;
            if (iMProductWithAnalytics3 == null || (item = iMProductWithAnalytics3.getItem()) == null || (displayName = item.getDisplayName()) == null) {
                displayName = "";
            }
            this.M.f(displayName);
            String shortDescription = variation2.getShortDescription();
            String str3 = shortDescription != null ? shortDescription : "";
            this.N.f(str3);
            this.O.f(!StringsKt.T(str3));
            Variation variation3 = this.E;
            if (variation3 == null) {
                return;
            }
            InstamartProductRating instamartProductRating = variation3.getInstamartProductRating();
            ObservableInt observableInt = this.S;
            if (instamartProductRating == null) {
                observableInt.f(8);
            } else {
                this.R.f(com.google.android.play.core.splitinstall.l.s(variation3, true));
                observableInt.f(0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0171  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:125:0x0206  */
    /* JADX WARN: Code duplicated, block: B:129:0x0225  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9  */
    public final void a4(int i2) {
        Object obj;
        Object failure;
        Throwable thA;
        Object obj2;
        HashMap map;
        ArrayList arrayList;
        Variation variation;
        in.swiggy.android.analytics.gtm.c cVarS;
        InstamartProductRating instamartProductRating;
        String itemRating;
        String str;
        String itemId;
        Object obj3;
        Object obj4;
        IMProductWithAnalytics iMProductWithAnalytics;
        AnalyticsData analyticsData;
        SlotInfo slotInfo;
        InstamartProduct item;
        InstamartProduct item2;
        try {
            kotlin.k kVar = Result.b;
            Object obj5 = X3().get();
            obj5.getClass();
            in.swiggy.android.instamart.repository.k kVar2 = (in.swiggy.android.instamart.repository.k) obj5;
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVar2.f(storeType);
            if (strF == null) {
                strF = W3(storeType);
            }
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVar2.f(storeType2);
            if (strF2 == null) {
                strF2 = W3(storeType2);
            }
            IMProductWithAnalytics iMProductWithAnalytics2 = this.z;
            boolean z = (iMProductWithAnalytics2 == null || (item2 = iMProductWithAnalytics2.getItem()) == null || !item2.isAvailable()) ? false : true;
            IMProductWithAnalytics iMProductWithAnalytics3 = this.z;
            boolean z2 = (iMProductWithAnalytics3 == null || (item = iMProductWithAnalytics3.getItem()) == null || !item.getInStock()) ? false : true;
            if (StringsKt.T(strF)) {
                str = RestaurantSla.NOT_SERVICEABLE;
            } else {
                dagger.a aVar = this.f52721h;
                if (aVar == null) {
                    Intrinsics.l("storeSlaProvider");
                    throw null;
                }
                if (((in.swiggy.android.instamart.provider.a) aVar.get()).a(strF)) {
                    str = "SERVICEABLE";
                } else {
                    str = RestaurantSla.NOT_SERVICEABLE;
                }
            }
            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
            Variation variation2 = this.E;
            if (variation2 == null || (itemId = variation2.getItemId()) == null) {
                itemId = "";
            }
            Pair pair = new Pair("itemId", itemId);
            Pair pair2 = new Pair("storeId", strF);
            obj = null;
            try {
                Pair pair3 = new Pair("secondaryStoreId", strF2);
                String strG = kVar2.g(strF);
                if (strG == null) {
                    strG = "";
                }
                Pair pair4 = new Pair("storeIDflag", strG);
                if (StringsKt.T(strF)) {
                    obj3 = "CLOSE";
                } else {
                    dagger.a aVar2 = this.f52721h;
                    if (aVar2 == null) {
                        Intrinsics.l("storeSlaProvider");
                        throw null;
                    }
                    if (((in.swiggy.android.instamart.provider.a) aVar2.get()).a(strF)) {
                        obj3 = "OPEN";
                    } else {
                        obj3 = "CLOSE";
                    }
                }
                Pair pair5 = new Pair("primary_store_status", obj3);
                if (StringsKt.T(strF2)) {
                    obj4 = "CLOSE";
                } else {
                    dagger.a aVar3 = this.f52721h;
                    if (aVar3 == null) {
                        Intrinsics.l("storeSlaProvider");
                        throw null;
                    }
                    if (((in.swiggy.android.instamart.provider.a) aVar3.get()).a(strF2)) {
                        obj4 = "OPEN";
                    } else {
                        obj4 = "CLOSE";
                    }
                }
                Pair pair6 = new Pair("secondary_store_status", obj4);
                Variation variation3 = this.E;
                Pair pair7 = new Pair("slot_availability", String.valueOf((variation3 == null || (slotInfo = variation3.getSlotInfo()) == null || !slotInfo.isAvailable()) ? false : true));
                try {
                    Pair pair8 = new Pair("item_availability", String.valueOf(z));
                    Pair pair9 = new Pair("availability_flag", String.valueOf(z && z2));
                    Pair pair10 = new Pair("user_location_status", str);
                    String context = this.p0;
                    if (context == null) {
                        iMProductWithAnalytics = this.z;
                        if (iMProductWithAnalytics != null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null) {
                            context = null;
                        } else {
                            context = analyticsData.getContext();
                        }
                        if (context == null) {
                            context = "";
                        }
                    } else {
                        if (StringsKt.T(context)) {
                            context = null;
                        }
                        if (context == null) {
                            iMProductWithAnalytics = this.z;
                            if (iMProductWithAnalytics != null) {
                                context = null;
                            } else {
                                context = null;
                            }
                            if (context == null) {
                                context = "";
                            }
                        }
                    }
                    failure = dVarA.c(p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, new Pair("deep_link", context)));
                } catch (Throwable th) {
                    th = th;
                    kotlin.k kVar3 = Result.b;
                    failure = new Result.Failure(th);
                }
            } catch (Throwable th2) {
                th = th2;
                kotlin.k kVar4 = Result.b;
                failure = new Result.Failure(th);
                thA = Result.a(failure);
                if (thA == null) {
                    obj2 = failure;
                } else {
                    in.swiggy.android.commons.utils.w.g(thA.getMessage());
                    obj2 = obj;
                }
                String str2 = (String) obj2;
                map = new HashMap();
                arrayList = this.x;
                if (arrayList != null) {
                    x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                }
                map.put("bl", "IM");
                map.put("itemType", this.y);
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i2 + 1));
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, "1");
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, "1");
                variation = this.E;
                if (variation != null) {
                    itemRating = instamartProductRating.getItemRating();
                    if (itemRating == null) {
                        itemRating = "";
                    }
                    map.put("itemRating", itemRating);
                    String itemRatingCount = instamartProductRating.getItemRatingCount();
                    map.put("itemRatingCount", itemRatingCount != null ? itemRatingCount : "");
                }
                cVarS = ((in.swiggy.android.analytics.interfaces.a) V3().get()).s("item-description-instamart", "impression-image", "-", 9999, str2, map);
                if (cVarS != null) {
                    ((in.swiggy.android.analytics.interfaces.a) V3().get()).a(cVarS);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
        }
        thA = Result.a(failure);
        if (thA == null) {
            obj2 = failure;
        } else {
            in.swiggy.android.commons.utils.w.g(thA.getMessage());
            obj2 = obj;
        }
        String str3 = (String) obj2;
        map = new HashMap();
        arrayList = this.x;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        map.put("bl", "IM");
        map.put("itemType", this.y);
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i2 + 1));
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, "1");
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, "1");
        variation = this.E;
        if (variation != null && (instamartProductRating = variation.getInstamartProductRating()) != null) {
            itemRating = instamartProductRating.getItemRating();
            if (itemRating == null) {
                itemRating = "";
            }
            map.put("itemRating", itemRating);
            String itemRatingCount2 = instamartProductRating.getItemRatingCount();
            map.put("itemRatingCount", itemRatingCount2 != null ? itemRatingCount2 : "");
        }
        cVarS = ((in.swiggy.android.analytics.interfaces.a) V3().get()).s("item-description-instamart", "impression-image", "-", 9999, str3, map);
        if (cVarS != null) {
            ((in.swiggy.android.analytics.interfaces.a) V3().get()).a(cVarS);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final void b0(boolean z) {
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final z b1() {
        return this.A0;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0181 A[PHI: r1
  0x0181: PHI (r1v15 java.lang.String) = (r1v14 java.lang.String), (r1v22 java.lang.String) binds: [B:76:0x018f, B:69:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b4() {
        String itemId;
        String str;
        AnalyticsData analyticsData;
        String impressionObjectName;
        String str2;
        AnalyticsData analyticsData2;
        AnalyticsData analyticsData3;
        AnalyticsData analyticsData4;
        String context;
        InstamartProduct item;
        InstamartProduct item2;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item3;
        AnalyticsData analyticsData5;
        Map<String, String> extraData;
        Variation variation = this.E;
        if (variation == null || (itemId = variation.getItemId()) == null) {
            itemId = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("itemId", itemId);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) V3().get();
        Object obj = X3().get();
        obj.getClass();
        StoreType storeType = StoreType.PRIMARY;
        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(storeType);
        if (strF == null) {
            strF = W3(storeType);
        }
        Pair pair = new Pair("storeId", strF);
        in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) X3().get();
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVar.f(storeType2);
        if (strF2 == null) {
            strF2 = W3(storeType2);
        }
        Pair pair2 = new Pair("secondaryStoreId", strF2);
        Pair pair3 = new Pair("bl", "IM");
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        ArrayList arrayList = this.x;
        aVar2.getClass();
        ((in.swiggy.android.analytics.interfaces.a) V3().get()).p(aVar.s("item-description-instamart", "screen-view", "-", 9999, str, p0.g(pair, pair2, pair3, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)), new Pair("fullScreen", String.valueOf(true)), new Pair("itemType", this.y))));
        a4(0);
        EventType eventType = EventType.IMPRESSION;
        IMProductWithAnalytics iMProductWithAnalytics2 = this.z;
        String context2 = null;
        if ((iMProductWithAnalytics2 != null ? iMProductWithAnalytics2.getAnalyticsData() : null) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IMProductWithAnalytics iMProductWithAnalytics3 = this.z;
            if (iMProductWithAnalytics3 != null && (analyticsData5 = iMProductWithAnalytics3.getAnalyticsData()) != null && (extraData = analyticsData5.getExtraData()) != null) {
                linkedHashMap.putAll(extraData);
            }
            in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, this.w, BusinessLine.Instamart, 1, 1, 1, 1, new d(this, 7));
            IMProductWithAnalytics iMProductWithAnalytics4 = this.z;
            linkedHashMap.put("oos-flag", String.valueOf(iMProductWithAnalytics4 == null || (item2 = iMProductWithAnalytics4.getItem()) == null || !item2.isAvailable() || (iMProductWithAnalytics = this.z) == null || (item3 = iMProductWithAnalytics.getItem()) == null || !item3.getInStock()));
            IMProductWithAnalytics iMProductWithAnalytics5 = this.z;
            if (iMProductWithAnalytics5 != null && (item = iMProductWithAnalytics5.getItem()) != null) {
                com.google.android.play.core.splitinstall.l.h(linkedHashMap, item);
            }
            int[] iArr = f.f52716a;
            int i2 = iArr[eventType.ordinal()];
            IMProductWithAnalytics iMProductWithAnalytics6 = this.z;
            String objName = "-";
            if (i2 != 1) {
                if (i2 != 2) {
                    objName = (iMProductWithAnalytics6 == null || (analyticsData4 = iMProductWithAnalytics6.getAnalyticsData()) == null || (context = analyticsData4.getContext()) == null || !StringsKt.K(context, "adTrackingId", false) || eventType == EventType.CLICK_DEC) ? eventType.getObjName() : androidx.camera.camera2.internal.l.o(eventType.getObjName(), "-ad");
                } else if (iMProductWithAnalytics6 != null && (analyticsData3 = iMProductWithAnalytics6.getAnalyticsData()) != null && (impressionObjectName = analyticsData3.getClickObjectName()) != null) {
                    str2 = impressionObjectName;
                }
                str2 = objName;
            } else if (iMProductWithAnalytics6 == null || (analyticsData = iMProductWithAnalytics6.getAnalyticsData()) == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                str2 = objName;
            } else {
                str2 = impressionObjectName;
            }
            linkedHashMap.put("itemType", this.y);
            in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) V3().get();
            IMProductWithAnalytics iMProductWithAnalytics7 = this.z;
            if (iMProductWithAnalytics7 != null && (analyticsData2 = iMProductWithAnalytics7.getAnalyticsData()) != null) {
                context2 = analyticsData2.getContext();
            }
            in.swiggy.android.analytics.gtm.c cVarS = aVar3.s("item-description-instamart", str2, "-", 0, context2, linkedHashMap);
            if (iArr[eventType.ordinal()] == 1) {
                ((in.swiggy.android.analytics.interfaces.a) V3().get()).a(cVarS);
            } else {
                ((in.swiggy.android.analytics.interfaces.a) V3().get()).d(cVarS);
            }
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final in.swiggy.android.commonsui.exoplayerpool.c k3() {
        dagger.a aVar = this.f52725l;
        if (aVar == null) {
            Intrinsics.l("exoPlayerProvider");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (in.swiggy.android.commonsui.exoplayerpool.c) obj;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        io.reactivex.disposables.a aVar = this.D;
        if (aVar != null) {
            aVar.dispose();
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.W.getF87262a()).a();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void onPlayerAvailable(r rVar) {
        q0 q0Var = this.C;
        if (q0Var != null) {
            q0Var.onPlayerAvailable(rVar);
        }
        if (this.C == null) {
            releasePlayer();
        }
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void releasePlayer() {
        q0 q0Var = this.C;
        if (q0Var != null) {
            q0Var.releasePlayer();
        }
        V1();
    }
}
