package in.swiggy.android.feature.search;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import androidx.compose.material.b2;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50470a;
    public final /* synthetic */ v b;

    public /* synthetic */ o(v vVar, int i2) {
        this.f50470a = i2;
        this.b = vVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws CloneNotSupportedException {
        boolean z;
        boolean z2;
        List<MarketPlace> marketPlaces;
        MarketPlace marketplace;
        int i2 = this.f50470a;
        v vVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.repositories.explore.a aVar = (in.swiggy.android.repositories.explore.a) obj;
                aVar.getClass();
                String str = aVar.f62787a;
                if (!((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) vVar.F.get())).C()) {
                    z = true;
                } else if (vVar.s5()) {
                    z = vVar.z;
                } else if (StringsKt.T(str)) {
                    z = true;
                } else {
                    String str2 = aVar.b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (v.q5(str2)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (!z) {
                    return Unit.f87273a;
                }
                Map map = aVar.u;
                if ((StringsKt.T(str) && (map == null || map.isEmpty())) ? false : true) {
                    vVar.c5().Z2 = aVar.t;
                    MarketPlace marketPlace = aVar.s;
                    if (marketPlace != null) {
                        marketPlaces = kotlin.collections.z.c(marketPlace);
                    } else {
                        dagger.a aVar2 = vVar.T1;
                        if (aVar2 == null) {
                            Intrinsics.l("dynamicBottomBarHelper");
                            throw null;
                        }
                        if (((in.swiggy.android.apputils.bottombar.d) aVar2.get()).g()) {
                            String value = ((IFeatureFlags) vVar.G4().get()).getValue("remove_im_marketplace_from_home_srp");
                            marketPlaces = value != null && com.facebook.appevents.j.O(value, true) ? kotlin.collections.a0.j(MarketPlaces.FOOD.getMarketplace(), MarketPlaces.GENIE.getMarketplace(), MarketPlaces.DINEOUT.getMarketplace()) : SearchEntryPoint.FOOD.getMarketPlaces();
                        } else {
                            marketPlaces = SearchEntryPoint.FOOD.getMarketPlaces();
                        }
                    }
                    e0 e0VarC5 = vVar.c5();
                    String str3 = aVar.f62789d;
                    String str4 = aVar.f62791f;
                    boolean z3 = aVar.f62792g;
                    String str5 = aVar.f62794i;
                    String str6 = aVar.f62795j;
                    String str7 = aVar.f62796k;
                    String str8 = aVar.q;
                    Map map2 = aVar.r;
                    String str9 = aVar.f62797l;
                    String str10 = aVar.o;
                    String str11 = aVar.p;
                    List<MarketPlace> list = marketPlaces;
                    Map map3 = aVar.u;
                    String str12 = aVar.v;
                    boolean z4 = aVar.f62788c;
                    ArrayList arrayList = aVar.w;
                    boolean z5 = aVar.x;
                    boolean z6 = aVar.y;
                    list.getClass();
                    String str13 = (str7 == null || str7.length() == 0) ? "DEEPLINK" : str7;
                    boolean zE = Intrinsics.e(str7, "VOICE_SEARCH");
                    boolean z7 = zE && (zE && e0VarC5.e0());
                    boolean z8 = z6 && !zE;
                    in.swiggy.android.searchpagecommons.o oVarL = e0VarC5.L();
                    String str14 = str6 == null ? "" : str6;
                    oVarL.getClass();
                    oVarL.L = str14;
                    e0VarC5.O2.R3();
                    in.swiggy.android.searchpagecommons.o oVarL2 = e0VarC5.L();
                    oVarL2.s = false;
                    oVarL2.V.f(str);
                    e0VarC5.L().T.f(false);
                    in.swiggy.android.searchpagecommons.o oVarL3 = e0VarC5.L();
                    oVarL3.X.f(false);
                    oVarL3.T.f(false);
                    if (z7) {
                        e0VarC5.k0(str, str6 == null ? "" : str6, SRPSourceScreen.VOICE_SEARCH);
                        z2 = true;
                    } else {
                        BusinessLineType businessLineType = e0VarC5.y1;
                        List<MarketPlace> listC = (!e0VarC5.f50244l.b || businessLineType == null) ? list : kotlin.collections.z.c(com.google.android.play.core.splitinstall.o.S(businessLineType).getMarketplace());
                        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(e0VarC5.q2);
                        if (str9 == null || str9.length() == 0 || o0VarY == null) {
                            String str15 = str9;
                            String str16 = str6 == null ? "" : str6;
                            if (str15 == null) {
                                str15 = "";
                            }
                            z2 = true;
                            e0.b(e0VarC5, str, str15, str16, str13, str3, str4, z3, str5, str8, map2, str10, str11, listC, map3, str12, z4, arrayList, z5, z8, 16);
                        } else {
                            e0VarC5.R2.x2 = str;
                            o0VarY.L3 = Boolean.valueOf(z4);
                            o0VarY.U = z5;
                            ((in.swiggy.android.searchcommons.g) o0VarY.K.b).clear();
                            o0VarY.n.K0();
                            o0VarY.o.K0();
                            in.swiggy.android.tejas.feature.listing.navigation.model.a aVar3 = e0VarC5.t2.f63981m;
                            if (aVar3 == null || (marketplace = aVar3.d()) == null) {
                                marketplace = MarketPlaces.FOOD.getMarketplace();
                            }
                            List listC2 = kotlin.collections.z.c(marketplace);
                            e0VarC5.y0(str13);
                            o0VarY.n3 = str6 == null ? "" : str6;
                            o0VarY.z3 = str13;
                            z2 = true;
                            o0VarY.E3 = true;
                            o0VarY.N4().g();
                            o0.j5(o0VarY, str, str9, listC2, str3, map2, str4, z3, str8, str5, null, null, false, map3, str12, false, null, null, Boolean.valueOf(z8), null, false, null, 64986120);
                        }
                    }
                    vVar.Z3().f62836e.onNext(new in.swiggy.android.repositories.explore.a("", null, false, null, false, null, false, null, null, null, null, null, false, false, null, null, null, null, null, false, null, null, null, false, false, 134217720));
                } else {
                    z2 = true;
                    if (aVar.f62790e) {
                        vVar.c5().b0(null);
                    }
                }
                if (aVar.f62798m) {
                    vVar.y3.f(z2);
                    ((in.swiggy.android.fragmentservices.impl.l) vVar.D).P(false, vVar.c5().u3);
                    o0 o0VarY2 = in.swiggy.android.widget.list.label.di.a.y(vVar.c5().q2);
                    if (o0VarY2 != null) {
                        o0VarY2.t4();
                    }
                }
                if (aVar.n) {
                    e0 e0VarC6 = vVar.c5();
                    com.google.android.gms.dynamic.d dVar = e0VarC6.h3;
                    in.swiggy.android.accounts.components.ui.header.c cVar = new in.swiggy.android.accounts.components.ui.header.c(e0VarC6, 22);
                    io.reactivex.disposables.b bVar = (io.reactivex.disposables.b) dVar.b;
                    if (bVar != null && !bVar.isDisposed()) {
                        bVar.dispose();
                    }
                    e0VarC6.g3.f(z2);
                    dVar.b = io.reactivex.j.timer(4000L, TimeUnit.MILLISECONDS).subscribeOn(io.reactivex.schedulers.f.f86927c).observeOn(io.reactivex.android.schedulers.b.a()).subscribe(new com.google.firebase.crashlytics.internal.concurrency.b(new b2(3, cVar), 28));
                }
                return Unit.f87273a;
            case 1:
                ((in.swiggy.matchhours.utils.g) obj).getClass();
                Object obj2 = vVar.G4().get();
                obj2.getClass();
                String value2 = ((IFeatureFlags) obj2).getValue("android_ipl_search_floaty_enabled");
                return Boolean.valueOf(value2 != null ? Boolean.parseBoolean(value2) : false);
            case 2:
                vVar.G2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.g0(((Boolean) obj).booleanValue())));
                return Unit.f87273a;
            case 3:
                in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) obj;
                e0 e0VarC7 = vVar.c5();
                eVar.getClass();
                e0VarC7.d3 = e0VarC7.c3;
                e0VarC7.c3 = eVar;
                return Unit.f87273a;
            case 4:
                Object obj3 = vVar.w4().get();
                obj3.getClass();
                in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj3, "deeplink", (String) obj, null, 4);
                return Unit.f87273a;
            case 5:
                if (((Boolean) obj).booleanValue()) {
                    vVar.w5();
                }
                return Unit.f87273a;
            case 6:
                Lazy lazy = vVar.W2;
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == -999) {
                    ObservableField observableField = (ObservableField) lazy.getF87262a();
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vVar.q4(in.swiggy.android.dls.f.colorBackgroundTertiary), vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary)});
                    gradientDrawable.setGradientType(0);
                    observableField.f(gradientDrawable);
                } else {
                    int iQ4 = vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary);
                    if (in.swiggy.android.menu.header.s.w(vVar.k5()) && num != null && num.intValue() == -1 && iQ4 != -1) {
                        return Unit.f87273a;
                    }
                    if (num != null && num.intValue() == iQ4) {
                        ObservableField observableField2 = (ObservableField) lazy.getF87262a();
                        num.getClass();
                        observableField2.f(new ColorDrawable(num.intValue()));
                    } else {
                        in.swiggy.android.feature.search.instamart.f fVar = vVar.V;
                        if (com.facebook.appevents.j.C(fVar != null ? Boolean.valueOf(fVar.e(vVar.P2)) : null)) {
                            ObservableField observableField3 = (ObservableField) lazy.getF87262a();
                            num.getClass();
                            observableField3.f(new ColorDrawable(num.intValue()));
                        }
                    }
                }
                return Unit.f87273a;
            case 7:
                Object obj4 = vVar.w4().get();
                obj4.getClass();
                in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj4, "deeplink", (String) obj, null, 4);
                return Unit.f87273a;
            default:
                ((in.swiggy.android.feature.explicitSignals.helpers.d) vVar.x3.getF87262a()).c();
                return Unit.f87273a;
        }
    }
}
