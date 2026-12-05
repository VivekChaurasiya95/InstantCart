package androidx.constraintlayout.core.motion.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.datepicker.MaterialCalendar;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.dagger.j1;
import in.swiggy.android.dagger.k0;
import in.swiggy.android.dagger.r2;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.mapMarker.LatLngCorrectionMarkerState;
import in.swiggy.android.feature.print.viewmodels.b0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.print.data.t;
import in.swiggy.android.tejas.print.data.z;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.u;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.s;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9029a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f9034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f9035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f9036i;

    public f(Context context) {
        this.f9029a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.facebook.appevents.cloudbridge.c.U(context, com.google.android.material.b.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), com.google.android.material.l.MaterialCalendar);
        this.b = com.google.android.material.datepicker.c.a(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendar_dayStyle, 0));
        this.f9035h = com.google.android.material.datepicker.c.a(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendar_dayInvalidStyle, 0));
        this.f9030c = com.google.android.material.datepicker.c.a(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendar_daySelectedStyle, 0));
        this.f9031d = com.google.android.material.datepicker.c.a(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListM = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, com.google.android.material.l.MaterialCalendar_rangeFillColor);
        this.f9032e = com.google.android.material.datepicker.c.a(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendar_yearStyle, 0));
        this.f9033f = com.google.android.material.datepicker.c.a(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendar_yearSelectedStyle, 0));
        this.f9034g = com.google.android.material.datepicker.c.a(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.f9036i = paint;
        paint.setColor(colorStateListM.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }

    public static String a(long j2) {
        if (j2 <= 0) {
            return "0";
        }
        double d2 = j2;
        int iLog10 = (int) (Math.log10(d2) / Math.log10(1024.0d));
        return w.m(new DecimalFormat("#,##0.#").format(d2 / Math.pow(1024.0d, iLog10)), " ", new String[]{"B", "KB", "MB", "GB", "TB"}[iLog10]);
    }

    public static /* synthetic */ u r(f fVar, String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, int i2) {
        boolean z = (i2 & 8) == 0;
        if ((i2 & 16) != 0) {
            bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
        }
        return fVar.p(str, null, null, z, bucketKey$BucketKeyValue);
    }

    public static /* synthetic */ s s(f fVar, String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, int i2) {
        boolean z = (i2 & 8) == 0;
        if ((i2 & 16) != 0) {
            bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
        }
        return fVar.q(str, null, null, z, bucketKey$BucketKeyValue);
    }

    public float b(int i2) {
        switch (this.f9029a) {
            case 10:
                return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.b)).N(((in.swiggy.android.mvvm.services.k) this.f9030c).n(i2));
            default:
                return ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.b)).N(((in.swiggy.android.mvvm.services.k) this.f9030c).n(i2));
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        switch (this.f9029a) {
            case 7:
                in.swiggy.android.foodcartcommons.services.b bVar = (in.swiggy.android.foodcartcommons.services.b) this.f9036i;
                bVar.R("click-max-cart-reached", (String) this.b, false);
                MenuItem menuItem = (MenuItem) this.f9030c;
                Restaurant restaurant = (Restaurant) this.f9031d;
                MenuComboItem menuComboItem = (MenuComboItem) this.f9032e;
                String str = (String) this.f9033f;
                MroCartEntry mroCartEntry = (MroCartEntry) this.f9034g;
                bVar.f51321m = false;
                in.swiggy.android.constants.f.f39056d.clear();
                ICartServiceProvider iCartServiceProvider = bVar.f51316h;
                if (iCartServiceProvider != null) {
                    iCartServiceProvider.clearFoodCart(new CartServiceProviderContext(mroCartEntry.getContext().getRestaurantId(), mroCartEntry.getContext().getScope()));
                }
                bVar.f51315g.b();
                if (menuItem != null) {
                    bVar.A(menuItem, restaurant, str, null);
                } else if (menuComboItem != null) {
                    bVar.d(menuComboItem, restaurant, str);
                }
                break;
            default:
                in.swiggy.android.mvvm.services.g gVar = (in.swiggy.android.mvvm.services.g) this.b;
                MenuItem menuItem2 = (MenuItem) this.f9030c;
                Restaurant restaurant2 = (Restaurant) this.f9031d;
                MenuComboItem menuComboItem2 = (MenuComboItem) this.f9032e;
                String str2 = (String) this.f9033f;
                e0 e0Var = (e0) this.f9034g;
                ThemeType themeType = (ThemeType) this.f9035h;
                List list = (List) this.f9036i;
                gVar.r = false;
                in.swiggy.android.constants.f.f39056d.clear();
                in.swiggy.android.instamart_widgets.di.b.q(gVar.f57933i, list);
                gVar.f57932h.b();
                if (menuItem2 != null) {
                    gVar.S(menuItem2, restaurant2, str2, themeType, e0Var);
                } else if (menuComboItem2 != null) {
                    gVar.d(menuComboItem2, restaurant2, str2);
                }
                break;
        }
    }

    public MutableLiveData d() {
        return (MutableLiveData) this.f9031d;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        switch (this.f9029a) {
            case 7:
                in.swiggy.android.foodcartcommons.services.b bVar = (in.swiggy.android.foodcartcommons.services.b) this.f9036i;
                bVar.R("click-max-cart-reached", (String) this.f9035h, false);
                bVar.f51321m = false;
                break;
            default:
                ((in.swiggy.android.mvvm.services.g) this.b).r = false;
                break;
        }
    }

    public MutableLiveData f() {
        return (MutableLiveData) this.f9035h;
    }

    public MutableLiveData g() {
        return (MutableLiveData) this.f9036i;
    }

    public in.swiggy.android.mvvm.base.a h(t tVar, int i2) {
        tVar.getClass();
        if (!(tVar instanceof in.swiggy.android.feature.print.model.a)) {
            if (!(tVar instanceof in.swiggy.android.feature.print.model.j)) {
                if (!(tVar instanceof z)) {
                    return null;
                }
                b0 b0Var = new b0((z) tVar, BusinessLine.Instamart);
                dagger.b bVar = (dagger.b) this.f9034g;
                if (bVar != null) {
                    bVar.injectMembers(b0Var);
                    return b0Var;
                }
                Intrinsics.l("selectorOptionViewmodelMembersInjector");
                throw null;
            }
            in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) this.f9030c;
            in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) this.b;
            y yVar = (y) this.f9032e;
            in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) this.f9033f;
            SharedPreferences sharedPreferences = (SharedPreferences) this.f9031d;
            yVar.getClass();
            sharedPreferences.getClass();
            in.swiggy.android.feature.print.viewmodels.h hVar = new in.swiggy.android.feature.print.viewmodels.h((in.swiggy.android.feature.print.model.j) tVar, kVar, cVar, yVar, new in.swiggy.android.imCart.listeners.j(yVar, kVar2, sharedPreferences), i2);
            dagger.b bVar2 = (dagger.b) this.f9036i;
            if (bVar2 != null) {
                bVar2.injectMembers(hVar);
                return hVar;
            }
            Intrinsics.l("docPreviewItemViewModelMemberInjector");
            throw null;
        }
        final in.swiggy.android.feature.print.viewmodels.d dVar = new in.swiggy.android.feature.print.viewmodels.d((in.swiggy.android.feature.print.model.a) tVar, this, (in.swiggy.android.mvvm.services.k) this.f9030c, i2);
        dagger.b bVar3 = (dagger.b) this.f9035h;
        if (bVar3 == null) {
            Intrinsics.l("configurationOptionViewModelMembersInjector");
            throw null;
        }
        bVar3.injectMembers(dVar);
        in.swiggy.android.feature.print.model.a aVar = dVar.f49785d;
        in.swiggy.android.widget.instamart.grid.di.a aVar2 = aVar.f49730c;
        final int i3 = 0;
        final int i4 = 1;
        if (aVar2 instanceof in.swiggy.android.feature.print.viewmodels.i) {
            final in.swiggy.android.feature.print.viewmodels.i iVar = (in.swiggy.android.feature.print.viewmodels.i) aVar2;
            int iA = iVar.f49811a.a();
            in.swiggy.android.dls.addbutton.u uVar = in.swiggy.android.dls.addbutton.u.f43985c;
            BusinessLine businessLine = BusinessLine.Instamart;
            in.swiggy.android.commons.utils.a aVar3 = dVar.f49791j;
            if (aVar3 == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            Function0 function0 = null;
            String str = null;
            Integer num = null;
            ItemEmphasis itemEmphasis = null;
            in.swiggy.android.dls.addbutton.a aVar4 = null;
            AddItemButtonV2Variant addItemButtonV2Variant = null;
            dVar.p.f(new in.swiggy.android.dls.addbutton.g(uVar, new Function0() { // from class: in.swiggy.android.feature.print.viewmodels.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    in.swiggy.android.feature.print.model.i gVar;
                    int i5 = i3;
                    i iVar2 = iVar;
                    d dVar2 = dVar;
                    switch (i5) {
                        case 0:
                            int iB = iVar2.f49811a.b();
                            ObservableInt observableInt = dVar2.q;
                            int i6 = observableInt.b;
                            if (i6 < iB) {
                                observableInt.f(i6 + 1);
                            }
                            in.swiggy.android.feature.print.model.c cVar2 = new in.swiggy.android.feature.print.model.c(observableInt.b);
                            dVar2.S3(cVar2);
                            q qVar = dVar2.x;
                            if (qVar != null) {
                                qVar.x1(dVar2.f49785d.f49732e.a(), cVar2);
                            }
                            break;
                        default:
                            int iC = iVar2.f49811a.c();
                            in.swiggy.android.feature.print.model.a aVar5 = dVar2.f49785d;
                            ObservableInt observableInt2 = dVar2.q;
                            int i7 = observableInt2.b;
                            if (i7 > iC) {
                                observableInt2.f(i7 - 1);
                                gVar = new in.swiggy.android.feature.print.model.c(observableInt2.b);
                            } else {
                                gVar = new in.swiggy.android.feature.print.model.g(aVar5.f49732e.a());
                            }
                            dVar2.S3(gVar);
                            q qVar2 = dVar2.x;
                            if (qVar2 != null) {
                                qVar2.x1(aVar5.f49732e.a(), gVar);
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0() { // from class: in.swiggy.android.feature.print.viewmodels.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    in.swiggy.android.feature.print.model.i gVar;
                    int i5 = i4;
                    i iVar2 = iVar;
                    d dVar2 = dVar;
                    switch (i5) {
                        case 0:
                            int iB = iVar2.f49811a.b();
                            ObservableInt observableInt = dVar2.q;
                            int i6 = observableInt.b;
                            if (i6 < iB) {
                                observableInt.f(i6 + 1);
                            }
                            in.swiggy.android.feature.print.model.c cVar2 = new in.swiggy.android.feature.print.model.c(observableInt.b);
                            dVar2.S3(cVar2);
                            q qVar = dVar2.x;
                            if (qVar != null) {
                                qVar.x1(dVar2.f49785d.f49732e.a(), cVar2);
                            }
                            break;
                        default:
                            int iC = iVar2.f49811a.c();
                            in.swiggy.android.feature.print.model.a aVar5 = dVar2.f49785d;
                            ObservableInt observableInt2 = dVar2.q;
                            int i7 = observableInt2.b;
                            if (i7 > iC) {
                                observableInt2.f(i7 - 1);
                                gVar = new in.swiggy.android.feature.print.model.c(observableInt2.b);
                            } else {
                                gVar = new in.swiggy.android.feature.print.model.g(aVar5.f49732e.a());
                            }
                            dVar2.S3(gVar);
                            q qVar2 = dVar2.x;
                            if (qVar2 != null) {
                                qVar2.x1(aVar5.f49732e.a(), gVar);
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }, function0, str, iA, num, itemEmphasis, aVar4, addItemButtonV2Variant, in.swiggy.android.apputils.c.k(12, ((in.swiggy.android.dependencyconfig.d) aVar3).a(), businessLine), null, null, null, null, null, null, 260032));
        } else if (aVar2 instanceof in.swiggy.android.feature.print.viewmodels.j) {
            List list = ((in.swiggy.android.feature.print.viewmodels.j) aVar2).f49812a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                int i5 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVarH = dVar.f49786e.h((z) obj, i3);
                aVarH.getClass();
                b0 b0Var2 = (b0) aVarH;
                b0Var2.f49780m = new in.swiggy.android.feature.print.viewmodels.c(dVar);
                arrayList.add(b0Var2);
                i3 = i5;
            }
            ObservableArrayList observableArrayList = dVar.s;
            observableArrayList.clear();
            observableArrayList.addAll(arrayList);
        }
        in.swiggy.android.widget.instamart.grid.di.a aVar5 = aVar.f49730c;
        boolean z = aVar5 instanceof in.swiggy.android.feature.print.viewmodels.i;
        ObservableBoolean observableBoolean = dVar.u;
        ObservableField observableField = dVar.t;
        if (z) {
            observableField.f(Integer.valueOf(in.swiggy.android.print.t.layout_add_btn_v2));
            observableBoolean.f(true);
            dVar.q.f(((in.swiggy.android.feature.print.viewmodels.i) aVar5).f49811a.a());
            return dVar;
        }
        if (aVar5 instanceof in.swiggy.android.feature.print.viewmodels.l) {
            observableField.f(Integer.valueOf(in.swiggy.android.print.t.layout_toggle_btn));
            observableBoolean.f(true);
            dVar.R3(((in.swiggy.android.feature.print.viewmodels.l) aVar5).f49814a.a());
            return dVar;
        }
        if (aVar5 instanceof in.swiggy.android.feature.print.viewmodels.j) {
            dVar.v.f(Integer.valueOf(in.swiggy.android.print.t.layout_configuration_items_list_container));
            dVar.w.f(true);
            dVar.r.f(((in.swiggy.android.feature.print.viewmodels.j) aVar5).f49812a.size());
        }
        return dVar;
    }

    public MutableLiveData i() {
        return (MutableLiveData) this.b;
    }

    public MutableLiveData j() {
        return (MutableLiveData) this.f9030c;
    }

    public MutableLiveData k() {
        return (MutableLiveData) this.f9033f;
    }

    public MutableLiveData l() {
        return (MutableLiveData) this.f9032e;
    }

    public MutableLiveData m() {
        return (MutableLiveData) this.f9034g;
    }

    public ImageTooltipConfig n(ToolTipType toolTipType) {
        toolTipType.getClass();
        if (in.swiggy.android.instamart_tooltip_kit.w.f54457a[toolTipType.ordinal()] != 1) {
            return null;
        }
        return new ImageTooltipConfig(((Number) ((Lazy) this.f9035h).getF87262a()).floatValue(), ((Number) ((Lazy) this.f9036i).getF87262a()).floatValue(), (String) ((Lazy) this.f9034g).getF87262a(), true, null, new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, 4048);
    }

    public void o(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe((LifecycleOwner) this.f9030c, new in.swiggy.android.commons.utils.m(new in.swiggy.android.dinersone.ui.scenes.a(this, 14)));
    }

    public u p(String str, Integer num, Integer num2, boolean z, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        int iN = ((in.swiggy.android.mvvm.services.k) this.f9030c).n(in.swiggy.android.dls.h.spacing_small);
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) this.f9035h, false, num, num2, z, false, 497);
        return new u(new in.swiggy.android.widget.horizontal.menu.item.compose.kit.h(str, new in.swiggy.android.dls.imageloading.a(aVarB, in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) this.f9034g, bucketKey$BucketKeyValue, null, 2)), null, null), aVarB.b(iN, 0, str), iN);
    }

    public s q(String str, Integer num, Integer num2, boolean z, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        int iN = ((in.swiggy.android.mvvm.services.k) this.f9030c).n(in.swiggy.android.dls.h.spacing_small);
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) this.f9035h, false, num, num2, z, false, 497);
        return new s(new in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.h(str, new in.swiggy.android.dls.imageloading.a(aVarB, in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) this.f9034g, bucketKey$BucketKeyValue, null, 2)), null, null), aVarB.b(iN, 0, str), iN);
    }

    public f(int i2) {
        this.f9029a = i2;
        switch (i2) {
            case 4:
                Boolean bool = Boolean.FALSE;
                this.b = new MutableLiveData(bool);
                this.f9030c = new MutableLiveData(bool);
                this.f9031d = new MutableLiveData(bool);
                this.f9032e = new MutableLiveData(bool);
                this.f9033f = new MutableLiveData(bool);
                this.f9034g = new MutableLiveData(LatLngCorrectionMarkerState.EXPANDED);
                this.f9035h = new MutableLiveData(bool);
                this.f9036i = new MutableLiveData(null);
                break;
        }
    }

    public f(String str, Resources resources, in.swiggy.android.commonsui.utils.dls.j jVar) {
        this.f9029a = 8;
        resources.getClass();
        jVar.getClass();
        this.b = str;
        this.f9030c = resources;
        this.f9031d = jVar;
        final int i2 = 0;
        this.f9032e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.v
            public final /* synthetic */ androidx.constraintlayout.core.motion.utils.f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                androidx.constraintlayout.core.motion.utils.f fVar = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    case 1:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = (in.swiggy.android.commonsui.utils.dls.j) fVar.f9031d;
                        Lazy lazy = (Lazy) fVar.f9032e;
                        Integer numValueOf = Integer.valueOf(((Number) lazy.getF87262a()).intValue());
                        Lazy lazy2 = (Lazy) fVar.f9033f;
                        return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, numValueOf, Integer.valueOf(((Number) lazy2.getF87262a()).intValue()), true, true, 481).b(((Number) lazy2.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), (String) fVar.b);
                    case 3:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    default:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                }
            }
        });
        final int i3 = 1;
        this.f9033f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.v
            public final /* synthetic */ androidx.constraintlayout.core.motion.utils.f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                androidx.constraintlayout.core.motion.utils.f fVar = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    case 1:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = (in.swiggy.android.commonsui.utils.dls.j) fVar.f9031d;
                        Lazy lazy = (Lazy) fVar.f9032e;
                        Integer numValueOf = Integer.valueOf(((Number) lazy.getF87262a()).intValue());
                        Lazy lazy2 = (Lazy) fVar.f9033f;
                        return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, numValueOf, Integer.valueOf(((Number) lazy2.getF87262a()).intValue()), true, true, 481).b(((Number) lazy2.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), (String) fVar.b);
                    case 3:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    default:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                }
            }
        });
        final int i4 = 2;
        this.f9034g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.v
            public final /* synthetic */ androidx.constraintlayout.core.motion.utils.f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                androidx.constraintlayout.core.motion.utils.f fVar = this.b;
                switch (i5) {
                    case 0:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    case 1:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = (in.swiggy.android.commonsui.utils.dls.j) fVar.f9031d;
                        Lazy lazy = (Lazy) fVar.f9032e;
                        Integer numValueOf = Integer.valueOf(((Number) lazy.getF87262a()).intValue());
                        Lazy lazy2 = (Lazy) fVar.f9033f;
                        return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, numValueOf, Integer.valueOf(((Number) lazy2.getF87262a()).intValue()), true, true, 481).b(((Number) lazy2.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), (String) fVar.b);
                    case 3:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    default:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                }
            }
        });
        final int i5 = 3;
        this.f9035h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.v
            public final /* synthetic */ androidx.constraintlayout.core.motion.utils.f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                androidx.constraintlayout.core.motion.utils.f fVar = this.b;
                switch (i6) {
                    case 0:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    case 1:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = (in.swiggy.android.commonsui.utils.dls.j) fVar.f9031d;
                        Lazy lazy = (Lazy) fVar.f9032e;
                        Integer numValueOf = Integer.valueOf(((Number) lazy.getF87262a()).intValue());
                        Lazy lazy2 = (Lazy) fVar.f9033f;
                        return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, numValueOf, Integer.valueOf(((Number) lazy2.getF87262a()).intValue()), true, true, 481).b(((Number) lazy2.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), (String) fVar.b);
                    case 3:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    default:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                }
            }
        });
        final int i6 = 4;
        this.f9036i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_tooltip_kit.v
            public final /* synthetic */ androidx.constraintlayout.core.motion.utils.f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                androidx.constraintlayout.core.motion.utils.f fVar = this.b;
                switch (i7) {
                    case 0:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    case 1:
                        return Integer.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = (in.swiggy.android.commonsui.utils.dls.j) fVar.f9031d;
                        Lazy lazy = (Lazy) fVar.f9032e;
                        Integer numValueOf = Integer.valueOf(((Number) lazy.getF87262a()).intValue());
                        Lazy lazy2 = (Lazy) fVar.f9033f;
                        return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, numValueOf, Integer.valueOf(((Number) lazy2.getF87262a()).intValue()), true, true, 481).b(((Number) lazy2.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), (String) fVar.b);
                    case 3:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_325dp));
                    default:
                        return Float.valueOf(((Resources) fVar.f9030c).getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_120dp));
                }
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(LifecycleOwner lifecycleOwner, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.cartkit.interfaces.a aVar, Function1 function1) {
        this(null, lifecycleOwner, kVar, aVar, function1, null, null, null, null);
        this.f9029a = 3;
    }

    public f(in.swiggy.android.dish.impl.c cVar, LifecycleOwner lifecycleOwner, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.cartkit.interfaces.a aVar, Function1 function1, Function1 function2, Function0 function0, in.swiggy.android.menu.impl.a aVar2, Function1 function3) {
        this.f9029a = 3;
        lifecycleOwner.getClass();
        kVar.getClass();
        aVar.getClass();
        this.b = cVar;
        this.f9030c = lifecycleOwner;
        this.f9031d = kVar;
        this.f9032e = aVar;
        this.f9033f = function1;
        this.f9034g = function2;
        this.f9035h = function0;
        this.f9036i = function3;
    }

    public f(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, y yVar, in.swiggy.android.listingkit.interfaces.k kVar2) {
        this.f9029a = 6;
        cVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        yVar.getClass();
        kVar2.getClass();
        this.b = cVar;
        this.f9030c = kVar;
        this.f9031d = sharedPreferences;
        this.f9032e = yVar;
        this.f9033f = kVar2;
    }

    public f(in.swiggy.android.commons.utils.contextservice.c cVar, Context context, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.analytics.newrelic.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commoninterfaces.d dVar) {
        this.f9029a = 5;
        cVar.getClass();
        context.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        dVar.getClass();
        this.b = cVar;
        this.f9030c = context;
        this.f9031d = sharedPreferences;
        this.f9032e = aVar;
        this.f9033f = aVar2;
        this.f9034g = bVar;
        this.f9035h = iFeatureFlags;
        this.f9036i = dVar;
    }

    public f(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.repositories.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.dochatbot.databinding.b bVar2) {
        this.f9029a = 11;
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        this.b = cVar;
        this.f9030c = kVar;
        this.f9031d = bVar;
        this.f9032e = aVar;
        this.f9033f = iFeatureFlags;
        this.f9034g = iVar;
        this.f9035h = jVar;
        this.f9036i = bVar2;
    }

    public f(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.imshoppinglist.databinding.f fVar) {
        this.f9029a = 10;
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        this.b = cVar;
        this.f9030c = kVar;
        this.f9031d = bVar;
        this.f9032e = sharedPreferences;
        this.f9033f = iFeatureFlags;
        this.f9034g = iVar;
        this.f9035h = jVar;
        this.f9036i = fVar;
    }

    public f(w1 w1Var, j1 j1Var, GiftCardOrdersRoute giftCardOrdersRoute, ComposeHostRoute composeHostRoute) {
        this.f9029a = 2;
        this.f9031d = w1Var;
        this.b = giftCardOrdersRoute;
        this.f9030c = composeHostRoute;
        this.f9032e = dagger.internal.b.b(new r2(w1Var, j1Var, this, 1));
        this.f9033f = dagger.internal.b.b(new r2(w1Var, j1Var, this, 2));
        this.f9034g = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.f9035h = new r2(w1Var, j1Var, this, 0);
        this.f9036i = dagger.internal.b.b(new r2(w1Var, j1Var, this, 3));
    }

    public f(in.swiggy.android.foodcartcommons.services.b bVar, String str, MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, String str2, MroCartEntry mroCartEntry, String str3) {
        this.f9029a = 7;
        this.f9036i = bVar;
        this.b = str;
        this.f9030c = menuItem;
        this.f9031d = restaurant;
        this.f9032e = menuComboItem;
        this.f9033f = str2;
        this.f9034g = mroCartEntry;
        this.f9035h = str3;
    }

    public f(in.swiggy.android.mvvm.services.g gVar, MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, String str, e0 e0Var, ThemeType themeType, List list) {
        this.f9029a = 9;
        this.b = gVar;
        this.f9030c = menuItem;
        this.f9031d = restaurant;
        this.f9032e = menuComboItem;
        this.f9033f = str;
        this.f9034g = e0Var;
        this.f9035h = themeType;
        this.f9036i = list;
    }
}
