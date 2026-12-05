package defpackage;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import androidx.camera.core.imagecapture.k;
import androidx.compose.animation.c0;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.p;
import androidx.compose.material.g0;
import androidx.compose.material.r0;
import androidx.compose.material.x4;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.bureau.devicefingerprint.models.devicedataholder.BApplicationInfo;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.facebook.appevents.internal.e;
import com.facebook.internal.x;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.address.formV2.AddressFormActivityV2;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.apputils.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.model.b;
import in.swiggy.android.compose.screen.host.r5;
import in.swiggy.android.compose.screen.host.s0;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compact.item.compose.h;
import in.swiggy.android.widget.deal.and.offer.compose.r;
import in.swiggy.android.widget.dish.compose.t;
import in.swiggy.android.widget.grid.compose.y;
import in.swiggy.android.widget.instamart.item.kit.helpers.i;
import in.swiggy.android.widget.list.label.di.a;
import in.swiggy.android.widget.stacked.widget.compose.v;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88788a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f88789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f88790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f88791e;

    public final class LPT9 extends Lambda implements Function0<List<? extends PackageInfo>> {
        public final /* synthetic */ l1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT9(l1 l1Var) {
            super(0);
            this.b = l1Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            l1 l1Var = this.b;
            EmptyList emptyList = EmptyList.f87280a;
            try {
                List<PackageInfo> installedPackages = l1Var.b.getInstalledPackages(128);
                Deobfuscator$devicefingerprint$Release.getString(-49544298354051L);
                installedPackages.getClass();
                return installedPackages;
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
                return emptyList;
            }
        }
    }

    public final class a0b1c2 extends Lambda implements Function1<PackageInfo, Boolean> {
        public static final a0b1c2 b = new a0b1c2(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            PackageInfo packageInfo = (PackageInfo) obj;
            Deobfuscator$devicefingerprint$Release.getString(-14707818616195L);
            packageInfo.getClass();
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            String str = applicationInfo.sourceDir;
            Deobfuscator$devicefingerprint$Release.getString(-14724998485379L);
            str.getClass();
            return Boolean.valueOf(StringsKt.K(str, Deobfuscator$devicefingerprint$Release.getString(-14802307896707L), false) || (applicationInfo.flags & 129) != 0);
        }
    }

    public final class key extends Lambda implements Function0<List<? extends BApplicationInfo>> {
        public final /* synthetic */ l1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public key(l1 l1Var) {
            super(0);
            this.b = l1Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            l1 l1Var = this.b;
            EmptyList emptyList = EmptyList.f87280a;
            try {
                List list = (List) l1Var.f88773d.getF87262a();
                a0b1c2 a0b1c2Var = l1Var.f88774e;
                ArrayList<PackageInfo> arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((Boolean) a0b1c2Var.invoke(obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                for (PackageInfo packageInfo : arrayList) {
                    arrayList2.add(new BApplicationInfo(packageInfo.packageName, packageInfo.firstInstallTime));
                }
                return arrayList2;
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
                return emptyList;
            }
        }
    }

    public /* synthetic */ o(String str, String str2, int i2, String str3, boolean z) {
        this.f88788a = 19;
        this.f88789c = str;
        this.f88790d = str2;
        this.f88791e = str3;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1;
        Function2 function2;
        Function0 function0;
        i0 i0Var;
        b bVar;
        boolean z;
        String str;
        float f2;
        q qVar;
        n nVar;
        boolean z2;
        long jN;
        Map<String, String> mapC;
        Integer position;
        String context;
        String value;
        String screenName;
        int i2 = this.f88788a;
        int iIntValue = 9999;
        boolean z3 = this.b;
        Object obj3 = this.f88791e;
        Object obj4 = this.f88790d;
        Object obj5 = this.f88789c;
        switch (i2) {
            case 0:
                h1 h1Var = (h1) obj5;
                a2 a2Var = (a2) obj4;
                f fVar = (f) obj3;
                m mVar = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    j.a(g0.f5606a.a(Float.valueOf(a0.e(((a0) h1Var.getValue()).f7017a))), g.d(655368313, new q(a2Var, z3, fVar, 0), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 1:
                l lVar = (l) obj5;
                r0 r0Var = (r0) obj4;
                z0 z0Var = (z0) obj3;
                m mVar2 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar2;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    x4.f6075a.a(this.b, false, lVar, r0Var, z0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, 12582912, 96);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                a.e((androidx.navigationevent.compose.f) obj5, this.b, (Function0) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 3:
                BusinessLine businessLine = (BusinessLine) obj5;
                AddressFormActivityV2 addressFormActivityV2 = (AddressFormActivityV2) obj4;
                ThemeType themeType = (ThemeType) obj3;
                m mVar3 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i3 = AddressFormActivityV2.G;
                i0 i0Var4 = (i0) mVar3;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.commons.utils.a aVar = addressFormActivityV2.f27801k;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    e.e(c.g(businessLine, ((d) aVar).a(), themeType, z3), g.d(95555264, new androidx.compose.foundation.contextmenu.f(10, themeType, addressFormActivityV2), i0Var4), i0Var4, 48);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.e(this.b, (in.swiggy.address.ui.addAddress.b) obj5, (Function0) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 5:
                BusinessLine businessLine2 = (BusinessLine) obj5;
                SearchLocationActivityV3 searchLocationActivityV3 = (SearchLocationActivityV3) obj4;
                ThemeType themeType2 = (ThemeType) obj3;
                m mVar4 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                int i4 = SearchLocationActivityV3.B;
                i0 i0Var5 = (i0) mVar4;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    in.swiggy.android.commons.utils.a aVar2 = searchLocationActivityV3.f29821m;
                    if (aVar2 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    e.e(c.g(businessLine2, ((d) aVar2).a(), themeType2, z3), g.d(384299290, new in.swiggy.android.activities.b(2, themeType2, searchLocationActivityV3), i0Var5), i0Var5, 48);
                    searchLocationActivityV3.D0(i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.atlas.tower.c.a((in.swiggy.android.atlas.tower.b) obj5, this.b, (Bitmap) obj4, (Function1) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 7:
                AnalyticsData analyticsData = (AnalyticsData) obj5;
                ArrayList arrayList = (ArrayList) obj4;
                k kVar = (k) obj3;
                Function2 function3 = (Function2) obj;
                Function0 function4 = (Function0) obj2;
                function3.getClass();
                function4.getClass();
                if (((Boolean) function4.invoke()).booleanValue()) {
                    if (z3) {
                        if (((Boolean) function4.invoke()).booleanValue()) {
                            e.P((SharedPreferences) kVar.b, "search_facet_tool_tip_shown", Boolean.TRUE);
                        }
                        if (analyticsData != null) {
                            Integer position2 = analyticsData.getPosition();
                            kVar.E(analyticsData, position2 != null ? position2.intValue() : 9999, false);
                        }
                    } else {
                        k.z(analyticsData, kVar, (in.swiggy.android.tejas.feature.listing.facets.model.d) CollectionsKt.U(arrayList), 1, true, function3, function4);
                    }
                }
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                r5.c((in.swiggy.android.contextualtriggerkit.models.a) obj5, this.b, (Function0) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                s0.k((List) obj5, this.b, (Function1) obj4, (q) obj3, (m) obj, j.t(3073));
                return Unit.f87273a;
            case 10:
                q qVar2 = (q) obj5;
                b bVar2 = (b) obj4;
                String str2 = bVar2.f35283a;
                ArrayList arrayList2 = (ArrayList) obj3;
                m mVar5 = (m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                i0 i0Var6 = (i0) mVar5;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    q qVarO = androidx.compose.foundation.layout.k.o(n2.e(qVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var6, 48);
                    int iHashCode = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var6.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var6, qVarO);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function5);
                    } else {
                        i0Var6.w0();
                    }
                    Function2 function6 = androidx.compose.ui.node.f.f7797g;
                    j.r(i0Var6, a0VarA, function6);
                    Function2 function7 = androidx.compose.ui.node.f.f7796f;
                    j.r(i0Var6, kVarM, function7);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function8 = androidx.compose.ui.node.f.f7800j;
                    j.r(i0Var6, numValueOf, function8);
                    Function1 function9 = androidx.compose.ui.node.f.f7801k;
                    j.q(i0Var6, function9);
                    Function2 function10 = androidx.compose.ui.node.f.f7794d;
                    j.r(i0Var6, qVarD, function10);
                    n nVar2 = n.b;
                    boolean z4 = this.b;
                    if (!z4 || str2.length() <= 0) {
                        function1 = function9;
                        function2 = function8;
                        function0 = function5;
                        i0Var = i0Var6;
                        i0Var.j0(-1689695372);
                    } else {
                        i0Var6.j0(-1683993356);
                        String str3 = bVar2.f35283a;
                        TextStyleV2 textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
                        TextColor textColor = TextColor.TEXT_COLOR_BUTTON_TERTIARY;
                        long j2 = a0.b;
                        q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7);
                        a0 a0Var = new a0(j2);
                        function2 = function8;
                        function1 = function9;
                        function0 = function5;
                        x.g(str3, textStyleV2, textColor, qVarO2, 1, null, 2, false, null, false, null, a0Var, null, i0Var6, 1600944, 48, 6048);
                        i0Var = i0Var6;
                    }
                    i0Var.s(false);
                    String str4 = bVar2.b;
                    if (str4.length() > 0) {
                        i0Var.j0(-1683282774);
                        Function1 function11 = function1;
                        qVar = qVar2;
                        f2 = 16.0f;
                        str = str4;
                        q qVarE = n2.e(androidx.compose.foundation.layout.k.o(qVar, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 4.0f, 2), 1.0f);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 54);
                        int iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                        q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        j.r(i0Var, i2VarA, function6);
                        j.r(i0Var, kVarM2, function7);
                        androidx.activity.a.u(iHashCode2, i0Var, function2, i0Var, function11);
                        j.r(i0Var, qVarD2, function10);
                        i0 i0Var7 = i0Var;
                        nVar = nVar2;
                        p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.landing.collection.a.ic_confetti, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var7, 440, 120);
                        String upperCase = str.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                        TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                        TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                        bVar = bVar2;
                        String str5 = bVar.f35284c;
                        Set set = y.f71787a;
                        str5.getClass();
                        if (!new Regex("^#([A-Fa-f0-9]{3}|[A-Fa-f0-9]{4}|[A-Fa-f0-9]{6}|[A-Fa-f0-9]{8})$").f(str5)) {
                            str5 = null;
                        }
                        a0 a0Var2 = str5 != null ? new a0(in.swiggy.android.listingkit.e.O(str5)) : null;
                        if (a0Var2 == null) {
                            i0Var7.j0(-1611659386);
                            jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var7, in.swiggy.android.commonsui.ui.f.swiggy_one);
                            i0Var7.s(false);
                        } else {
                            i0Var7.j0(-1611664191);
                            i0Var7.s(false);
                            jN = a0Var2.f7017a;
                        }
                        x.g(upperCase, textStyleV3, textColor2, qVarM, 0, null, 0, false, null, false, null, new a0(jN), null, i0Var7, 3504, 0, 6128);
                        z = false;
                        p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.landing.collection.a.ic_confetti, i0Var7, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var7, 440, 120);
                        i0Var = i0Var7;
                        i0Var.s(true);
                    } else {
                        bVar = bVar2;
                        z = false;
                        str = str4;
                        f2 = 16.0f;
                        qVar = qVar2;
                        nVar = nVar2;
                        i0Var.j0(-1689695372);
                    }
                    i0Var.s(z);
                    i0 i0Var8 = i0Var;
                    androidx.compose.animation.o.f(z4, null, c0.d(null, 15), c0.n(null, 15), null, g.d(1674045542, new androidx.compose.foundation.pager.q(qVar, (str2.length() <= 0 && str.length() <= 0) ? 20.0f : 12.0f, arrayList2), i0Var), i0Var8, 1600518, 18);
                    String str6 = bVar.f35286e;
                    String str7 = bVar.f35287f;
                    q qVarK = z2.k(androidx.compose.foundation.layout.k.n(nVar, f2, 8.0f, f2, 24.0f));
                    boolean zI = i0Var8.i(bVar);
                    Object objU = i0Var8.U();
                    if (zI || objU == androidx.compose.runtime.l.f6605a) {
                        z2 = true;
                        objU = new in.swiggy.android.compose.screen.host.composable.d(bVar, 1);
                        i0Var8.t0(objU);
                    } else {
                        z2 = true;
                    }
                    in.swiggy.android.commons.utils.c.n(str6, str7, qVarK, (Function0) objU, i0Var8, 0);
                    i0Var8.s(z2);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.dls.icon.compose.b bVar3 = (in.swiggy.android.dls.icon.compose.b) obj5;
                in.swiggy.android.dls.icon.compose.b bVar4 = (in.swiggy.android.dls.icon.compose.b) obj4;
                String str8 = (String) obj3;
                m mVar6 = (m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                i0 i0Var9 = (i0) mVar6;
                if (i0Var9.Z(1 & iIntValue7, (iIntValue7 & 3) != 2)) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a((z3 || bVar4 == null) ? bVar3 : bVar4, str8, null, null, false, i0Var9, 0, 28);
                } else {
                    i0Var9.c0();
                }
                return Unit.f87273a;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.G((a1) obj5, this.b, (Function1) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 13:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.e((in.swiggy.android.dls.compose.filterchip.dropdown.b) obj5, this.b, (q) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.dosplitbill.presentation.ui.components.c.b((Contact) obj5, this.b, (Function0) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 15:
                in.swiggy.android.listingkit.interfaces.a aVar3 = (in.swiggy.android.listingkit.interfaces.a) obj5;
                AnalyticsData analyticsData2 = (AnalyticsData) obj4;
                Function1 function12 = (Function1) obj3;
                String str9 = (String) obj2;
                ((String) obj).getClass();
                str9.getClass();
                String str10 = (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) ? "-" : screenName;
                String str11 = (analyticsData2 == null || (value = analyticsData2.getValue()) == null) ? "-" : value;
                String str12 = (analyticsData2 == null || (context = analyticsData2.getContext()) == null) ? "-" : context;
                if (analyticsData2 != null && (position = analyticsData2.getPosition()) != null) {
                    iIntValue = position.intValue();
                }
                int i5 = iIntValue;
                if (analyticsData2 == null || (mapC = analyticsData2.getExtraData()) == null) {
                    mapC = p0.c();
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar3.k().s(str10, str9, str11, i5, str12, mapC);
                cVarS.getClass();
                in.swiggy.android.analytics.gtm.c cVarG1 = aVar3.G1(cVarS);
                if (aVar3.N0()) {
                    if (z3) {
                        aVar3.k().b(aVar3.Y1(cVarG1));
                    } else {
                        aVar3.k().r(aVar3.Y1(cVarG1));
                    }
                }
                function12.invoke(cVarG1);
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                h.k((String) obj5, this.b, (TextStyleV2) obj4, (TextColor) obj3, (m) obj, j.t(28033));
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                r.e((in.swiggy.android.widget.deal.and.offer.compose.kit.l) obj5, this.b, (w) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 18:
                String str13 = (String) obj5;
                Integer num = (Integer) obj4;
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar5 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj3;
                m mVar7 = (m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                i0 i0Var10 = (i0) mVar7;
                if (i0Var10.Z(1 & iIntValue8, (iIntValue8 & 3) != 2)) {
                    in.swiggy.android.widget.discovery.facets.compose.q.a(str13, this.b, num, bVar5.r, bVar5.w, i0Var10, 0);
                } else {
                    i0Var10.c0();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                t.d((String) obj5, (String) obj4, (String) obj3, this.b, (m) obj, j.t(1));
                return Unit.f87273a;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.p.h((String) obj5, (String) obj4, this.b, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 21:
                i iVar = (i) obj5;
                String str14 = (String) obj4;
                EventType eventType = (EventType) obj3;
                String str15 = (String) obj;
                String str16 = (String) obj2;
                str15.getClass();
                str16.getClass();
                String str17 = z3 ? "Add" : "Remove";
                in.swiggy.android.analytics.interfaces.a aVar4 = iVar.f74406f;
                HashMap mapE = p0.e(new Pair("spinId", str16), new Pair("bl", "IM"));
                if (eventType == EventType.IMPRESSION) {
                    mapE.put("actionType", str17);
                }
                in.swiggy.android.analytics.gtm.c cVarV = aVar4.v(9999, str15, str14, "-", mapE);
                int i6 = in.swiggy.android.widget.instamart.item.kit.helpers.h.f74401a[eventType.ordinal()];
                if (i6 == 1) {
                    aVar4.a(cVarV);
                } else {
                    if (i6 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    aVar4.d(cVarV);
                }
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                v.u((in.swiggy.android.widget.stacked.widget.compose.kit.p) obj5, (BusinessLine) obj4, this.b, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, boolean z, Object obj3, int i2, int i3) {
        this.f88788a = i3;
        this.f88789c = obj;
        this.f88790d = obj2;
        this.b = z;
        this.f88791e = obj3;
    }

    public /* synthetic */ o(Object obj, Object obj2, boolean z, kotlin.f fVar, int i2) {
        this.f88788a = i2;
        this.f88789c = obj;
        this.f88790d = obj2;
        this.b = z;
        this.f88791e = fVar;
    }

    public /* synthetic */ o(Object obj, boolean z, Object obj2, Object obj3, int i2) {
        this.f88788a = i2;
        this.f88789c = obj;
        this.b = z;
        this.f88790d = obj2;
        this.f88791e = obj3;
    }

    public /* synthetic */ o(Object obj, boolean z, Object obj2, Object obj3, int i2, int i3) {
        this.f88788a = i3;
        this.f88789c = obj;
        this.b = z;
        this.f88790d = obj2;
        this.f88791e = obj3;
    }

    public /* synthetic */ o(BusinessLine businessLine, DaggerAppCompatActivity daggerAppCompatActivity, ThemeType themeType, boolean z, int i2) {
        this.f88788a = i2;
        this.f88789c = businessLine;
        this.f88790d = daggerAppCompatActivity;
        this.f88791e = themeType;
        this.b = z;
    }

    public /* synthetic */ o(boolean z, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1, int i2) {
        this.f88788a = 4;
        this.b = z;
        this.f88789c = bVar;
        this.f88790d = function0;
        this.f88791e = function1;
    }

    public /* synthetic */ o(boolean z, Object obj, Object obj2, Object obj3, int i2) {
        this.f88788a = i2;
        this.b = z;
        this.f88789c = obj;
        this.f88790d = obj2;
        this.f88791e = obj3;
    }
}
