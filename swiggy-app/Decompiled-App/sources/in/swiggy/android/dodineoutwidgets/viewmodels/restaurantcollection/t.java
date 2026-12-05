package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BrandLogo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutBookingSlotsData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Offer;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends in.swiggy.android.widget.commons.d implements in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.listingkit.interfaces.p {
    public final String A;
    public final boolean B;
    public final TextColor C;
    public final boolean D;
    public final TextColor E;
    public final List F;
    public final DoTextInfoV2 G;
    public final boolean H;
    public final DoTextInfoV2 I;
    public final String J;
    public final boolean K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;
    public final in.swiggy.android.dodineoutwidgets.models.bookingslots.i P;
    public final ExoPlayerCustomVideoModel Q;
    public final in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c R;
    public final ArrayList S;
    public final boolean T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutRestaurantSmallTileData f47002a;
    public final in.swiggy.android.commonsui.utils.dls.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f47003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f47004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f47005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f47006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget_item_dinersone_restaurant_kit.d f47007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f47008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f47009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f47010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.reactivex.disposables.a f47011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f47012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f47013m;
    public final Function1 n;
    public final Function1 o;
    public boolean p;
    public final ObservableField q;
    public final ObservableBoolean r;
    public final int s;
    public final int t;
    public final CornerRadius u;
    public final int v;
    public final int w;
    public final boolean x;
    public final String y;
    public final DoTextInfoV2 z;

    /* JADX WARN: Code duplicated, block: B:122:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ef A[EDGE_INSN: B:85:0x01ef->B:86:0x01f0 BREAK  A[LOOP:0: B:80:0x01d9->B:181:?]] */
    public t(DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, Function1 function1, Function0 function0, ObservableBoolean observableBoolean, in.swiggy.android.widget_item_dinersone_restaurant_kit.d dVar, in.swiggy.android.dls.imageloading.e eVar, List list, List list2, io.reactivex.disposables.a aVar, Function0 function2, Function0 function3, Function1 function4, Function1 function5, int i2, int i3) {
        boolean z;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        in.swiggy.android.dls.imageloading.e eVarI0;
        in.swiggy.android.dls.imageloading.e eVar2;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.dls.imageloading.g gVar;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2;
        String str;
        dineoutRestaurantSmallTileData.getClass();
        businessLine.getClass();
        cVar.getClass();
        function0.getClass();
        observableBoolean.getClass();
        list.getClass();
        list2.getClass();
        this.f47002a = dineoutRestaurantSmallTileData;
        this.b = jVar;
        this.f47003c = iVar;
        this.f47004d = function1;
        this.f47005e = function0;
        this.f47006f = observableBoolean;
        this.f47007g = dVar;
        this.f47008h = eVar;
        this.f47009i = list;
        this.f47010j = list2;
        this.f47011k = aVar;
        this.f47012l = function2;
        this.f47013m = function3;
        this.n = function4;
        this.o = function5;
        this.q = new ObservableField();
        final int i4 = 0;
        this.r = new ObservableBoolean(false);
        Media mediaM0 = M0();
        if (mediaM0 == null && (mediaM0 = K0()) == null) {
            mediaM0 = (Media) CollectionsKt.firstOrNull(dineoutRestaurantSmallTileData.getMediaFiles());
        }
        in.swiggy.android.listingkit.utils.c cVar2 = new in.swiggy.android.listingkit.utils.c(cVar, mediaM0 != null ? mediaM0.getWidth() : null, mediaM0 != null ? mediaM0.getHeight() : null, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
        int iD = cVar2.d();
        Integer numValueOf = iD <= 0 ? null : Integer.valueOf(iD);
        this.s = numValueOf != null ? numValueOf.intValue() : i2;
        int iC = cVar2.c();
        Integer numValueOf2 = iC <= 0 ? null : Integer.valueOf(iC);
        this.t = numValueOf2 != null ? numValueOf2.intValue() : i3;
        this.u = mediaM0 != null ? mediaM0.getCornerRadius() : null;
        BrandLogo brandLogo = dineoutRestaurantSmallTileData.getBrandLogo();
        Dimension width = brandLogo != null ? brandLogo.getWidth() : null;
        BrandLogo brandLogo2 = dineoutRestaurantSmallTileData.getBrandLogo();
        in.swiggy.android.listingkit.utils.c cVar3 = new in.swiggy.android.listingkit.utils.c(cVar, width, brandLogo2 != null ? brandLogo2.getHeight() : null, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
        this.v = cVar3.d();
        this.w = cVar3.c();
        final int i5 = 1;
        boolean z2 = dineoutRestaurantSmallTileData.getBrandLogo() != null;
        this.x = z2;
        TextInfoV2 title = dineoutRestaurantSmallTileData.getTitle();
        String title2 = title != null ? title.getTitle() : null;
        this.y = title2 == null ? "" : title2;
        this.z = g0.c(dineoutRestaurantSmallTileData.getTitle());
        this.A = dineoutRestaurantSmallTileData.getRating();
        this.B = !StringsKt.T(dineoutRestaurantSmallTileData.getRating());
        this.C = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
        this.D = dineoutRestaurantSmallTileData.getPromoted();
        TextInfoV2 title3 = dineoutRestaurantSmallTileData.getTitle();
        this.E = in.swiggy.android.dlsutils.e.c(title3 != null ? title3.getColor() : null, "text_color_high_emphasis");
        List<TextInfoV2> secondaryInfo = dineoutRestaurantSmallTileData.getSecondaryInfo();
        this.F = secondaryInfo;
        List<TextInfoV2> secondaryInfo2 = dineoutRestaurantSmallTileData.getSecondaryInfo();
        this.G = g0.c(secondaryInfo2 != null ? (TextInfoV2) CollectionsKt.firstOrNull(secondaryInfo2) : null);
        List<TextInfoV2> list3 = secondaryInfo;
        if (list3 != null) {
            list3.isEmpty();
        }
        this.H = !list2.isEmpty();
        Offer offer = (Offer) CollectionsKt.firstOrNull(dineoutRestaurantSmallTileData.getOffers());
        this.I = g0.c(offer != null ? offer.getText() : null);
        BrandLogo brandLogo3 = dineoutRestaurantSmallTileData.getBrandLogo();
        String tint = brandLogo3 != null ? brandLogo3.getTint() : null;
        this.J = tint == null ? "" : tint;
        if (z2) {
            z = false;
            break;
        }
        List list4 = list;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it = list4.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!((in.swiggy.android.dodineoutwidgets.models.b) it.next()).f46613a.isEmpty()) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.K = z;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.s
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i4;
                t tVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = tVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = tVar.b;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Dineout, null, null, false, false, 942);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = tVar.f47003c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = tVar.f47003c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        Function0 function6 = tVar.f47013m;
                        if (function6 != null) {
                            function6.invoke();
                        }
                        tVar.f47004d.invoke(tVar.f47002a);
                        return Unit.f87273a;
                }
            }
        });
        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.s
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                t tVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = tVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = tVar.b;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Dineout, null, null, false, false, 942);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = tVar.f47003c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = tVar.f47003c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        Function0 function6 = tVar.f47013m;
                        if (function6 != null) {
                            function6.invoke();
                        }
                        tVar.f47004d.invoke(tVar.f47002a);
                        return Unit.f87273a;
                }
            }
        });
        final int i6 = 2;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.s
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                t tVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = tVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = tVar.b;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Dineout, null, null, false, false, 942);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = tVar.f47003c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = tVar.f47003c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        Function0 function6 = tVar.f47013m;
                        if (function6 != null) {
                            function6.invoke();
                        }
                        tVar.f47004d.invoke(tVar.f47002a);
                        return Unit.f87273a;
                }
            }
        });
        final int i7 = 3;
        this.O = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.s
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                t tVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = tVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = tVar.b;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Dineout, null, null, false, false, 942);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = tVar.f47003c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = tVar.f47003c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        Function0 function6 = tVar.f47013m;
                        if (function6 != null) {
                            function6.invoke();
                        }
                        tVar.f47004d.invoke(tVar.f47002a);
                        return Unit.f87273a;
                }
            }
        });
        DineoutBookingSlotsData slots = this.f47002a.getSlots();
        this.P = slots != null ? in.swiggy.android.dodineoutwidgets.models.bookingslots.k.d(slots, this.n, this.o) : null;
        Media mediaM1 = M0();
        if (mediaM1 != null) {
            String url = mediaM1.getUrl();
            if (url == null) {
                exoPlayerCustomVideoModel2 = null;
            } else {
                String str2 = !StringsKt.T(url) ? url : null;
                if (str2 == null) {
                    exoPlayerCustomVideoModel2 = null;
                } else {
                    VideoCard videoCardInfo = mediaM1.getVideoCardInfo();
                    boolean mute = videoCardInfo != null ? videoCardInfo.getMute() : true;
                    Media placeholder = mediaM1.getPlaceholder();
                    if (placeholder == null || (thumbnail = placeholder.getUrl()) == null) {
                        VideoCard videoCardInfo2 = mediaM1.getVideoCardInfo();
                        if (videoCardInfo2 != null) {
                            String thumbnail = videoCardInfo2.getThumbnail();
                            str = thumbnail;
                        } else {
                            str = null;
                        }
                    } else {
                        str = thumbnail;
                    }
                    float f2 = mute ? 0.0f : 1.0f;
                    VideoCard videoCardInfo3 = mediaM1.getVideoCardInfo();
                    exoPlayerCustomVideoModel2 = new ExoPlayerCustomVideoModel(str2, str, true, videoCardInfo3 != null ? videoCardInfo3.getAutoPlay() : false, true, true, 0L, false, f2, null, mute, false, false, false, 4, BusinessLine.Dineout, 10944, null);
                }
            }
            exoPlayerCustomVideoModel = exoPlayerCustomVideoModel2;
        } else {
            exoPlayerCustomVideoModel = null;
        }
        this.Q = exoPlayerCustomVideoModel;
        Media mediaK0 = K0();
        if (mediaK0 != null && (url = mediaK0.getUrl()) != null) {
            String url2 = StringsKt.T(url2) ? null : url2;
            eVarI0 = (url2 == null || (eVarI0 = I0(url2)) == null) ? (in.swiggy.android.dls.imageloading.e) CollectionsKt.firstOrNull(F0()) : eVarI0;
        }
        List listF0 = F0();
        List listK = listF0.isEmpty() ? a0.k(eVarI0) : listF0;
        ObservableField observableField = this.q;
        CornerRadius cornerRadius = this.u;
        Float fValueOf = cornerRadius != null ? Float.valueOf(cornerRadius.getTopLeft()) : null;
        ObservableBoolean observableBoolean2 = this.r;
        int i8 = this.s;
        Integer numValueOf3 = i8 <= 0 ? null : Integer.valueOf(i8);
        int i9 = this.t;
        final int i10 = 4;
        this.R = new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c(listK, exoPlayerCustomVideoModel, observableField, null, numValueOf3, i9 <= 0 ? null : Integer.valueOf(i9), null, false, new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.s
            public final /* synthetic */ t b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                t tVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = tVar.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, BusinessLine.Dineout, null, null, false, false, 958);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = tVar.b;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Dineout, null, null, false, false, 942);
                        }
                        return null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = tVar.f47003c;
                        if (iVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                        }
                        return null;
                    case 3:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = tVar.f47003c;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                        }
                        return null;
                    default:
                        Function0 function6 = tVar.f47013m;
                        if (function6 != null) {
                            function6.invoke();
                        }
                        tVar.f47004d.invoke(tVar.f47002a);
                        return Unit.f87273a;
                }
            }
        }, fValueOf, observableBoolean2, 4096);
        List<DineoutRestaurantSmallTileData.DescriptionRow> description = this.f47002a.getDescription();
        ArrayList arrayList = new ArrayList(b0.q(description, 10));
        for (DineoutRestaurantSmallTileData.DescriptionRow descriptionRow : description) {
            String iconId = descriptionRow.getIconId();
            iconId = StringsKt.T(iconId) ? null : iconId;
            if (iconId == null || (hVar = (in.swiggy.android.dls.imageloading.h) this.M.getF87262a()) == null || (gVar = (in.swiggy.android.dls.imageloading.g) this.N.getF87262a()) == null) {
                eVar2 = null;
            } else {
                try {
                    if (StringsKt.K(iconId, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        iconId = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(iconId, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                    }
                } catch (Exception unused) {
                }
                eVar2 = new in.swiggy.android.dls.imageloading.e(iconId, hVar, gVar);
            }
            arrayList.add(new in.swiggy.android.dodineoutwidgets.models.bigtile.c(eVar2, null, descriptionRow.getIconWidth(), descriptionRow.getIconHeight(), g0.c(descriptionRow.getText())));
        }
        this.S = arrayList;
        this.T = !arrayList.isEmpty();
    }

    public final List F0() {
        String url;
        in.swiggy.android.dls.imageloading.e eVarI0;
        in.swiggy.android.dls.imageloading.g gVar;
        Media mediaK0 = K0();
        in.swiggy.android.dls.imageloading.e eVar = null;
        if (mediaK0 == null || (url = mediaK0.getUrl()) == null || StringsKt.T(url)) {
            url = null;
        }
        if (url == null || (eVarI0 = I0(url)) == null) {
            in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) this.L.getF87262a();
            if (hVar != null && (gVar = (in.swiggy.android.dls.imageloading.g) this.O.getF87262a()) != null) {
                eVar = new in.swiggy.android.dls.imageloading.e("", hVar, gVar);
            }
            eVarI0 = eVar;
        }
        return a0.k(eVarI0);
    }

    public final in.swiggy.android.dls.imageloading.e I0(String str) {
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) this.L.getF87262a();
        if (hVar == null || (gVar = (in.swiggy.android.dls.imageloading.g) this.N.getF87262a()) == null) {
            return null;
        }
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.dls.imageloading.e(str, hVar, gVar);
    }

    public final Media K0() {
        Object obj;
        Object next;
        DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData = this.f47002a;
        Iterator<T> it = dineoutRestaurantSmallTileData.getMediaFiles().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!x.q(((Media) next).getType(), "IMAGE", true));
        Media media = (Media) next;
        if (media != null) {
            return media;
        }
        for (Object obj2 : dineoutRestaurantSmallTileData.getMediaFiles()) {
            if (!x.q(((Media) obj2).getType(), "VIDEO", true)) {
                obj = obj2;
                break;
            }
        }
        return (Media) obj;
    }

    public final Media M0() {
        Object next;
        Iterator<T> it = this.f47002a.getMediaFiles().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (x.q(((Media) next).getType(), "VIDEO", true)) {
                return (Media) next;
            }
        }
        next = null;
        return (Media) next;
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants = i2 == 100 ? LifeCycleVideoViewConstants.ON_APPEARED : LifeCycleVideoViewConstants.ON_DISAPPEARED;
        ObservableField observableField = this.q;
        observableField.f(lifeCycleVideoViewConstants);
        boolean z = i2 == 100;
        ObservableBoolean observableBoolean = this.r;
        observableBoolean.f(z);
        observableField.b();
        observableBoolean.b();
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.widget_item_dinersone_restaurant_kit.d dVar = this.f47007g;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.p) {
            return;
        }
        this.p = true;
        Function0 function0 = this.f47012l;
        if (function0 != null) {
            function0.invoke();
        }
        in.swiggy.android.dodineoutwidgets.models.bookingslots.i iVar = this.P;
        if (iVar != null) {
            in.swiggy.android.dodineoutwidgets.models.bookingslots.k.a(iVar, 2);
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        io.reactivex.disposables.a aVar = this.f47011k;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        String videoId;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.Q;
        return (exoPlayerCustomVideoModel == null || (videoId = exoPlayerCustomVideoModel.getVideoId()) == null || videoId.length() <= 0) ? false : true;
    }
}
