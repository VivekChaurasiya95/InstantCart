package in.swiggy.android.pageconfigs;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.gms.measurement.internal.v;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mxn.grid.nativemxn.i;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.h;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61587a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f61588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f61589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r1 f61590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f61591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f61593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f61594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f61595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f61596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f61597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f61598m;
    public final boolean n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public final Handler q;
    public final Lazy r;
    public h s;
    public String t;
    public final b u;
    public final ObservableField v;

    public d(Function1 function1, Function1 function2, r1 r1Var, Function0 function0, Function1 function3, float f2, int i2, int i3, TextStyleV2 textStyleV2, Integer num, boolean z, int i4) {
        int i5 = 1;
        boolean z2 = (i4 & 1) == 0;
        boolean z3 = (i4 & 2) == 0;
        Function1 function4 = (i4 & 4) != 0 ? null : function1;
        Function1 function5 = (i4 & 8) != 0 ? null : function2;
        r1 r1Var2 = (i4 & 16) != 0 ? null : r1Var;
        Function0 function6 = (i4 & 32) != 0 ? null : function0;
        boolean z4 = (i4 & 64) == 0;
        Function1 function7 = (i4 & 128) == 0 ? function3 : null;
        float f3 = (i4 & 256) != 0 ? 0.875f : f2;
        int i6 = (i4 & 512) != 0 ? 0 : i2;
        int i7 = (i4 & 1024) != 0 ? 0 : i3;
        TextStyleV2 textStyleV3 = (i4 & Barcode.FORMAT_PDF417) != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : textStyleV2;
        Integer numValueOf = (i4 & 4096) != 0 ? Integer.valueOf(e.dls_ck_dimen_54dp) : num;
        textStyleV3.getClass();
        this.f61587a = z2;
        this.b = z3;
        this.f61588c = function4;
        this.f61589d = function5;
        this.f61590e = r1Var2;
        this.f61591f = function6;
        this.f61592g = z4;
        this.f61593h = function7;
        this.f61594i = f3;
        this.f61595j = i6;
        this.f61596k = i7;
        this.f61597l = textStyleV3;
        this.f61598m = numValueOf;
        this.n = z;
        this.o = new ObservableBoolean(false);
        this.p = new ObservableBoolean(false);
        this.q = new Handler(Looper.getMainLooper());
        Lazy lazy = LazyKt.lazy(new i(28));
        this.r = lazy;
        this.t = "null";
        this.u = new b(this, i5);
        this.v = new ObservableField(new in.swiggy.dls.componentkit.vegmode.a(VegModeToggleState.NONE, MenuItem.VEG, new b(this, 2), ((Number) lazy.getF87262a()).intValue(), z2, z3, f3, i6, textStyleV3, i7, numValueOf, !z4));
    }

    public final AnalyticsData a() {
        String str;
        String id;
        Function0 function0 = this.f61591f;
        if (function0 == null || (str = (String) function0.invoke()) == null) {
            str = "-";
        }
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, this.t);
        h hVar = this.s;
        if (hVar == null || (id = hVar.getId()) == null) {
            id = "null";
        }
        return in.swiggy.android.nux.fragments.b.z(str, p0.i(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, id), new Pair("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name())), this.s, null);
    }

    public final void b(List list) {
        HomeConfig homeConfig;
        VegModeToggleState vegModeToggleState;
        Object next;
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((HomeConfig) next) instanceof h));
            homeConfig = (HomeConfig) next;
        } else {
            homeConfig = null;
        }
        h hVar = homeConfig instanceof h ? (h) homeConfig : null;
        if (hVar != null) {
            this.s = hVar;
            q0 q0Var = in.swiggy.android.vegmode.e.f68133a;
            in.swiggy.android.vegmode.e.c(hVar.d());
            int i2 = c.f61586a[hVar.d().ordinal()];
            if (i2 != 1) {
                vegModeToggleState = i2 != 2 ? VegModeToggleState.NONE : VegModeToggleState.VEG;
            } else {
                vegModeToggleState = VegModeToggleState.PURE_VEG;
            }
            this.v.f(new in.swiggy.dls.componentkit.vegmode.a(vegModeToggleState, hVar.getTitle(), new b(this, 0), ((Number) this.r.getF87262a()).intValue(), this.f61587a, this.b, this.f61594i, this.f61595j, this.f61597l, this.f61596k, this.f61598m, !this.f61592g));
        }
    }

    public final void c(VegModeToggleState vegModeToggleState) {
        if (this.f61592g) {
            VegModeToggleState vegModeToggleState2 = VegModeToggleState.VEG;
            Function1 function1 = this.f61593h;
            if (vegModeToggleState != vegModeToggleState2) {
                f(vegModeToggleState2);
                q0 q0Var = in.swiggy.android.vegmode.e.f68133a;
                in.swiggy.android.vegmode.e.c(VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM);
                if (function1 != null) {
                    function1.invoke(vegModeToggleState2);
                    return;
                }
                return;
            }
            VegModeToggleState vegModeToggleState3 = VegModeToggleState.NONE;
            f(vegModeToggleState3);
            q0 q0Var2 = in.swiggy.android.vegmode.e.f68133a;
            in.swiggy.android.vegmode.e.c(VegModeSelectType.VEG_MODE_TYPE_NONE);
            if (function1 != null) {
                function1.invoke(vegModeToggleState3);
                return;
            }
            return;
        }
        h hVar = this.s;
        if (hVar != null) {
            AnalyticsData analyticsDataA = a();
            r1 r1Var = this.f61590e;
            if (r1Var != null) {
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) r1Var.f4069c;
                String screenName = analyticsDataA.getScreenName();
                String clickObjectName = analyticsDataA.getClickObjectName();
                if (clickObjectName == null) {
                    clickObjectName = "-";
                }
                String value = analyticsDataA.getValue();
                if (value == null) {
                    value = "-";
                }
                Integer position = analyticsDataA.getPosition();
                int iIntValue = position != null ? position.intValue() : 9999;
                String context = analyticsDataA.getContext();
                if (context == null) {
                    context = "-";
                }
                Map<String, String> extraData = analyticsDataA.getExtraData();
                if (extraData == null) {
                    extraData = p0.c();
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, clickObjectName, value, iIntValue, context, extraData);
                if (r1Var.b) {
                    v vVar = (v) r1Var.f4071e;
                    cVarS.getClass();
                    HighPriorityMetaData highPriorityMetaData = (HighPriorityMetaData) r1Var.f4070d;
                    vVar.getClass();
                    aVar.b(v.n(cVarS, highPriorityMetaData, null));
                }
                aVar.d(cVarS);
            }
            if (vegModeToggleState != VegModeToggleState.VEG && vegModeToggleState != VegModeToggleState.PURE_VEG) {
                Function1 function2 = this.f61588c;
                if (function2 != null) {
                    function2.invoke(hVar);
                    return;
                }
                return;
            }
            f(VegModeToggleState.NONE);
            Function1 function3 = this.f61589d;
            if (function3 != null) {
                function3.invoke(hVar);
            }
        }
    }

    public final void d() {
        this.o.f(false);
        this.p.f(false);
        this.s = null;
        this.q.removeCallbacksAndMessages(null);
    }

    public final void e() {
        if (this.s != null) {
            ObservableBoolean observableBoolean = this.o;
            if (observableBoolean.b) {
                return;
            }
            observableBoolean.f(true);
        }
    }

    public final void f(VegModeToggleState vegModeToggleState) {
        in.swiggy.dls.componentkit.vegmode.a aVar;
        vegModeToggleState.getClass();
        ObservableField observableField = this.v;
        in.swiggy.dls.componentkit.vegmode.a aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField.b;
        if (aVar2 != null) {
            String str = aVar2.b;
            Function1 function1 = aVar2.f82254c;
            int i2 = aVar2.f82255d;
            boolean z = aVar2.f82256e;
            boolean z2 = aVar2.f82257f;
            float f2 = aVar2.f82258g;
            int i3 = aVar2.f82259h;
            TextStyleV2 textStyleV2 = aVar2.f82260i;
            int i4 = aVar2.f82261j;
            Integer num = aVar2.f82262k;
            boolean z3 = aVar2.f82263l;
            str.getClass();
            textStyleV2.getClass();
            aVar = new in.swiggy.dls.componentkit.vegmode.a(vegModeToggleState, str, function1, i2, z, z2, f2, i3, textStyleV2, i4, num, z3);
        } else {
            aVar = null;
        }
        observableField.f(aVar);
    }
}
