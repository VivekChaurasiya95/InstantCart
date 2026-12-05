package in.swiggy.android.dodineoutwidgets.viewmodels.bigtile;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.c;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dodineoutwidgets.models.bookingslots.i;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.interfaces.p;
import in.swiggy.android.listingkit.interfaces.u;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutBookingSlotsData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.widget_item_dinersone_restaurant_kit.d;
import in.swiggy.android.widget_item_dinersone_restaurant_kit.f;
import in.swiggy.android.widget_item_dinersone_restaurant_kit.g;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements p, u, in.swiggy.android.listingkit.interfaces.a, f, g {
    public final r1 A;
    public final Lazy B;
    public final c C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final String J;
    public final i K;
    public final List L;
    public final boolean M;
    public final DoTextInfoV2 N;
    public final ArrayList O;
    public final in.swiggy.android.dodineoutwidgets.models.bigtile.a P;
    public final ArrayList Q;
    public final ExoPlayerCustomVideoModel R;
    public final Float S;
    public final in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c T;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DineoutRestaurantBigTileEntity f46690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f46692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f46693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f46694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f46695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.viewModels.services.c f46697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.a f46698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f46699m;
    public final int n;
    public final d0 o;
    public final DineoutRestaurantBigTileData p;
    public final AnalyticsData q;
    public final ObservableField r;
    public final ObservableBoolean s;
    public boolean t;
    public final ObservableFloat u;
    public final ObservableFloat v;
    public final ObservableBoolean w;
    public final io.reactivex.disposables.a x;
    public final ObservableField y;
    public final ObservableField z;

    /* JADX WARN: Code duplicated, block: B:101:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:153:0x04d8  */
    /* JADX WARN: Multi-variable type inference failed */
    public b(DineoutRestaurantBigTileEntity dineoutRestaurantBigTileEntity, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar2, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.web.intentChooser.a aVar3, String str, int i2, d0 d0Var) {
        final b bVar;
        i iVarD;
        float f2;
        in.swiggy.android.dodineoutwidgets.models.bigtile.a aVar4;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        char c2;
        Object next;
        Float fValueOf;
        e eVar;
        String url;
        String str2;
        e eVar2;
        e eVar3;
        dineoutRestaurantBigTileEntity.getClass();
        cVar.getClass();
        kVar.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        kVar2.getClass();
        str.getClass();
        this.f46690d = dineoutRestaurantBigTileEntity;
        this.f46691e = cVar;
        this.f46692f = kVar;
        this.f46693g = jVar;
        this.f46694h = iVar;
        this.f46695i = aVar;
        this.f46696j = aVar2;
        this.f46697k = cVar2;
        this.f46698l = aVar3;
        this.f46699m = str;
        this.n = i2;
        this.o = d0Var;
        DineoutRestaurantBigTileData data = dineoutRestaurantBigTileEntity.getData();
        this.p = data;
        this.q = dineoutRestaurantBigTileEntity.getAnalyticsData();
        this.r = new ObservableField();
        final int i3 = 0;
        this.s = new ObservableBoolean(false);
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.u = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.v = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ObservableBoolean observableBoolean = new ObservableBoolean(data.isFavourite());
        this.w = observableBoolean;
        this.x = new io.reactivex.disposables.a();
        ObservableField observableField = new ObservableField("");
        this.y = observableField;
        ObservableField observableField2 = new ObservableField("");
        this.z = observableField2;
        this.A = new r1(observableField, observableField2, kVar2);
        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        });
        final int i4 = 3;
        final int i5 = 4;
        final int i6 = 5;
        this.C = new c(observableBoolean.b, new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i4;
                b bVar2 = this.b;
                switch (i7) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        }, new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i5;
                b bVar2 = this.b;
                switch (i7) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        }, new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                b bVar2 = this.b;
                switch (i7) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        });
        final int i7 = 6;
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                b bVar2 = this.b;
                switch (i8) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        });
        final int i8 = 7;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                b bVar2 = this.b;
                switch (i9) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        });
        final int i9 = 8;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                b bVar2 = this.b;
                switch (i10) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        });
        final int i10 = 9;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                b bVar2 = this.b;
                switch (i11) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        });
        final int i11 = 10;
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                b bVar2 = this.b;
                switch (i12) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        });
        final int i12 = 1;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                b bVar2 = this.b;
                switch (i13) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str3 = (String) bVar2.y.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str3, str4 != null ? str4 : "");
                    case 5:
                        String str5 = (String) bVar2.y.b;
                        return str5 == null ? "" : str5;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        });
        data.getTitle();
        String rating = data.getRating();
        this.J = rating;
        DineoutBookingSlotsData slots = data.getSlots();
        if (slots != null) {
            bVar = this;
            iVarD = in.swiggy.android.dodineoutwidgets.models.bookingslots.k.d(slots, new DineoutRestaurantBigTileViewModel$bookingSlotsUI$1(1, this, b.class, "onBookingSlotCtaClick", "onBookingSlotCtaClick(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", 0), new DineoutRestaurantBigTileViewModel$bookingSlotsUI$2(1, this, b.class, "onBookingSlotCtaImpression", "onBookingSlotCtaImpression(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", 0));
        } else {
            bVar = this;
            iVarD = null;
        }
        bVar.K = iVarD;
        bVar.L = data.getSecondaryInfo();
        bVar.M = !StringsKt.T(rating);
        bVar.N = g0.c(data.getTitle());
        List<DineoutRestaurantBigTileData.Tag> tags = data.getTags();
        ArrayList arrayList = new ArrayList(b0.q(tags, 10));
        for (DineoutRestaurantBigTileData.Tag tag : tags) {
            String logo = tag.getLogo();
            logo = StringsKt.T(logo) ? null : logo;
            if (logo != null) {
                try {
                    if (StringsKt.K(logo, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        logo = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(logo, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                    }
                } catch (Exception unused) {
                }
                eVar3 = new e(logo, (h) bVar.D.getF87262a(), (in.swiggy.android.dls.imageloading.g) bVar.G.getF87262a());
            } else {
                eVar3 = null;
            }
            arrayList.add(new in.swiggy.android.dodineoutwidgets.models.c(tag.getTitle(), eVar3, tag.getBackgroundColor(), tag.getCornerRadius(), tag.getBorderColor(), tag.getBorderWidth()));
        }
        bVar.O = arrayList;
        List<DineoutRestaurantBigTileData.Offer> offers = bVar.p.getOffers();
        offers = offers.isEmpty() ? null : offers;
        if (offers != null) {
            List<DineoutRestaurantBigTileData.Offer> list = offers;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            for (DineoutRestaurantBigTileData.Offer offer : list) {
                String logo2 = offer.getLogo();
                logo2 = StringsKt.T(logo2) ? null : logo2;
                e eVarR3 = logo2 != null ? bVar.R3(logo2) : null;
                String icon = offer.getIcon();
                float f4 = f3;
                String str3 = !StringsKt.T(icon) ? icon : null;
                arrayList2.add(new in.swiggy.android.dodineoutwidgets.models.bigtile.b(eVarR3, str3 != null ? bVar.R3(str3) : null, g0.c(offer.getText()), offer.getShowSeparator()));
                f3 = f4;
            }
            f2 = f3;
            aVar4 = new in.swiggy.android.dodineoutwidgets.models.bigtile.a(arrayList2, ((DineoutRestaurantBigTileData.Offer) CollectionsKt.U(offers)).getBackgroundColor(), ((DineoutRestaurantBigTileData.Offer) CollectionsKt.U(offers)).getCornerRadius());
        } else {
            f2 = 0.0f;
            aVar4 = null;
        }
        bVar.P = aVar4;
        List<DineoutRestaurantBigTileData.DescriptionRow> description = bVar.p.getDescription();
        ArrayList arrayList3 = new ArrayList(b0.q(description, 10));
        for (DineoutRestaurantBigTileData.DescriptionRow descriptionRow : description) {
            String iconId = descriptionRow.getIconId();
            iconId = StringsKt.T(iconId) ? null : iconId;
            if (iconId != null) {
                try {
                    if (StringsKt.K(iconId, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        iconId = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(iconId, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                    }
                } catch (Exception unused2) {
                }
                eVar2 = new e(iconId, (h) bVar.E.getF87262a(), (in.swiggy.android.dls.imageloading.g) bVar.G.getF87262a());
            } else {
                eVar2 = null;
            }
            DoTextInfoV2 doTextInfoV2C = g0.c(descriptionRow.getText());
            Integer numValueOf = Integer.valueOf(in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder);
            if (eVar2 != null || !doTextInfoV2C.f79603d) {
                numValueOf = null;
            }
            arrayList3.add(new in.swiggy.android.dodineoutwidgets.models.bigtile.c(eVar2, numValueOf, descriptionRow.getIconWidth(), descriptionRow.getIconHeight(), doTextInfoV2C));
        }
        bVar.Q = arrayList3;
        Media mediaS3 = bVar.S3();
        if (mediaS3 == null || (url = mediaS3.getUrl()) == null) {
            exoPlayerCustomVideoModel = null;
        } else {
            String str4 = !StringsKt.T(url) ? url : null;
            if (str4 == null) {
                exoPlayerCustomVideoModel = null;
            } else {
                VideoCard videoCardInfo = mediaS3.getVideoCardInfo();
                boolean mute = videoCardInfo != null ? videoCardInfo.getMute() : true;
                Media placeholder = mediaS3.getPlaceholder();
                if (placeholder == null || (thumbnail = placeholder.getUrl()) == null) {
                    VideoCard videoCardInfo2 = mediaS3.getVideoCardInfo();
                    if (videoCardInfo2 != null) {
                        String thumbnail = videoCardInfo2.getThumbnail();
                        str2 = thumbnail;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = thumbnail;
                }
                float f5 = mute ? f2 : 1.0f;
                VideoCard videoCardInfo3 = mediaS3.getVideoCardInfo();
                exoPlayerCustomVideoModel = new ExoPlayerCustomVideoModel(str4, str2, true, videoCardInfo3 != null ? videoCardInfo3.getAutoPlay() : false, true, true, 0L, false, f5, null, mute, false, false, false, 4, BusinessLine.Dineout, 10944, null);
            }
        }
        bVar.R = exoPlayerCustomVideoModel;
        Media[] mediaArr = new Media[3];
        mediaArr[0] = bVar.S3();
        DineoutRestaurantBigTileData dineoutRestaurantBigTileData = bVar.p;
        Iterator<T> it = dineoutRestaurantBigTileData.getMediaFiles().iterator();
        do {
            if (!it.hasNext()) {
                c2 = 1;
                next = null;
                break;
            } else {
                next = it.next();
                c2 = 1;
            }
        } while (x.q(((Media) next).getType(), "VIDEO", true));
        mediaArr[c2] = next;
        final int i13 = 2;
        mediaArr[2] = CollectionsKt.firstOrNull(dineoutRestaurantBigTileData.getMediaFiles());
        Iterator it2 = kotlin.collections.x.v(mediaArr).iterator();
        do {
            if (!it2.hasNext()) {
                fValueOf = null;
                break;
            }
            Media media = (Media) it2.next();
            Dimension width = media.getWidth();
            Float fValueOf2 = width != null ? Float.valueOf(width.getValue()) : null;
            Dimension height = media.getHeight();
            Float fValueOf3 = height != null ? Float.valueOf(height.getValue()) : null;
            fValueOf = (fValueOf2 == null || fValueOf3 == null || fValueOf2.floatValue() <= f2 || fValueOf3.floatValue() <= f2) ? null : Float.valueOf(fValueOf2.floatValue() / fValueOf3.floatValue());
        } while (fValueOf == null);
        bVar.S = fValueOf;
        List<Media> mediaFiles = bVar.p.getMediaFiles();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : mediaFiles) {
            if (x.q(((Media) obj).getType(), "IMAGE", true)) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            String url2 = ((Media) it3.next()).getUrl();
            if (url2 == null) {
                eVar = null;
            } else {
                url2 = StringsKt.T(url2) ? null : url2;
                if (url2 != null) {
                    try {
                        if (StringsKt.K(url2, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                            url2 = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(url2, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                        }
                    } catch (Exception unused3) {
                    }
                    eVar = new e(url2, (h) bVar.D.getF87262a(), (in.swiggy.android.dls.imageloading.g) bVar.H.getF87262a());
                } else {
                    eVar = null;
                }
            }
            if (eVar != null) {
                arrayList5.add(eVar);
            }
        }
        List listC = arrayList5.isEmpty() ? z.c(new e("", (h) bVar.D.getF87262a(), (in.swiggy.android.dls.imageloading.g) bVar.I.getF87262a())) : arrayList5;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel2 = bVar.R;
        ObservableField observableField3 = bVar.r;
        Float f6 = bVar.S;
        c cVar3 = bVar.C;
        boolean promoted = bVar.p.getPromoted();
        Function0 function0 = new Function0(bVar) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.a
            public final /* synthetic */ b b;

            {
                this.b = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                b bVar2 = this.b;
                switch (i14) {
                    case 0:
                        return new d(bVar2.w, bVar2.p.getId(), bVar2.f46697k, bVar2.f46695i, bVar2.f46696j, bVar2.f46692f, bVar2.x, bVar2.A);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = bVar2.f46694h;
                        d0 d0Var2 = bVar2.o;
                        return in.swiggy.android.commonsui.utils.dls.i.c(iVar2, (d0Var2 == null || !d0Var2.i()) ? in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder : in.swiggy.android.dodineoutwidgets.c.dineout_big_rx_tile_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 2:
                        bVar2.onClick();
                        return Unit.f87273a;
                    case 3:
                        ((d) bVar2.B.getF87262a()).b();
                        return Unit.f87273a;
                    case 4:
                        String str5 = (String) bVar2.y.b;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = (String) bVar2.z.b;
                        return new in.swiggy.android.dls.a(str5, str6 != null ? str6 : "");
                    case 5:
                        String str7 = (String) bVar2.y.b;
                        return str7 == null ? "" : str7;
                    case 6:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 958);
                    case 7:
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, false, false, 942);
                    case 8:
                        d0 d0Var3 = bVar2.o;
                        boolean z = d0Var3 != null && d0Var3.i();
                        return j.a(bVar2.f46693g, BusinessLine.Dineout, null, null, z, z && d0Var3 != null && d0Var3.h(), 190);
                    case 9:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(bVar2.f46694h, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                }
            }
        };
        CornerRadius mediaCardCornerRadius = bVar.p.getMediaCardCornerRadius();
        bVar.T = new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c(listC, exoPlayerCustomVideoModel2, observableField3, f6, null, null, cVar3, promoted, function0, mediaCardCornerRadius != null ? Float.valueOf(mediaCardCornerRadius.getTopLeft()) : null, bVar.s, 4144);
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        if (z) {
            a();
        } else {
            c();
        }
    }

    public final e R3(String str) {
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new e(str, (h) this.F.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.G.getF87262a());
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant_kit.f
    public final void S2(LifeCycleVideoViewConstants lifeCycleVideoViewConstants) {
        lifeCycleVideoViewConstants.getClass();
        this.r.f(lifeCycleVideoViewConstants);
    }

    public final Media S3() {
        Object next;
        Iterator<T> it = this.p.getMediaFiles().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (x.q(((Media) next).getType(), "VIDEO", true)) {
                return (Media) next;
            }
        }
        next = null;
        return (Media) next;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        ObservableBoolean observableBoolean = this.s;
        observableBoolean.f(true);
        observableBoolean.b();
        n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        ObservableBoolean observableBoolean = this.s;
        observableBoolean.f(false);
        observableBoolean.b();
    }

    @Override // in.swiggy.android.widget_item_dinersone_restaurant_kit.f
    public final void c2(int i2, int i3) {
        int i4 = i2 > 0 ? 24 : 0;
        int i5 = i3 > 0 ? 24 : 0;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f46691e;
        int iQ = com.google.android.play.core.appupdate.b.Q(i4, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        int iQ2 = com.google.android.play.core.appupdate.b.Q(i5, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.u.f(iQ);
        this.v.f(iQ2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        this.r.f(i2 == 100 ? LifeCycleVideoViewConstants.ON_APPEARED : LifeCycleVideoViewConstants.ON_DISAPPEARED);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ((d) this.B.getF87262a()).a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f46696j;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String id;
        Integer position;
        String screenName;
        if (this.t) {
            return;
        }
        this.t = true;
        in.swiggy.android.web.intentChooser.a aVar = this.f46698l;
        aVar.getClass();
        DineoutRestaurantBigTileEntity dineoutRestaurantBigTileEntity = this.f46690d;
        dineoutRestaurantBigTileEntity.getClass();
        String str = this.f46699m;
        str.getClass();
        AnalyticsData analyticsData = dineoutRestaurantBigTileEntity.getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.b;
        String str2 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? str : screenName;
        String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
        if (analyticsData == null || (id = analyticsData.getValue()) == null) {
            id = dineoutRestaurantBigTileEntity.getData().getId();
        }
        ((in.swiggy.android.analytics.interfaces.a) aVar.b).a(aVar2.s(str2, impressionObjectName, id, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? this.n : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null));
        i iVar = this.K;
        if (iVar != null) {
            in.swiggy.android.dodineoutwidgets.models.bookingslots.k.a(iVar, 4);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        String id;
        Integer position;
        String screenName;
        in.swiggy.android.web.intentChooser.a aVar = this.f46698l;
        aVar.getClass();
        DineoutRestaurantBigTileEntity dineoutRestaurantBigTileEntity = this.f46690d;
        dineoutRestaurantBigTileEntity.getClass();
        String str = this.f46699m;
        str.getClass();
        AnalyticsData analyticsData = dineoutRestaurantBigTileEntity.getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.b;
        String str2 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? str : screenName;
        String clickObjectName = analyticsData != null ? analyticsData.getClickObjectName() : null;
        if (analyticsData == null || (id = analyticsData.getValue()) == null) {
            id = dineoutRestaurantBigTileEntity.getData().getId();
        }
        ((in.swiggy.android.analytics.interfaces.a) aVar.b).d(aVar2.s(str2, clickObjectName, id, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? this.n : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null));
        CTA cta = this.p.getCta();
        if (cta == null) {
            return;
        }
        String type = cta.getType();
        if (StringsKt.T(type)) {
            type = "deeplink";
        }
        k.v(this.f46692f, type, cta.getLink(), null, 4);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.x.e();
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        String videoId;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.R;
        return (exoPlayerCustomVideoModel == null || (videoId = exoPlayerCustomVideoModel.getVideoId()) == null || videoId.length() <= 0) ? false : true;
    }
}
