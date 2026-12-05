package in.swiggy.android.menu.header;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a {
    public static final SimpleDateFormat T;
    public long A;
    public LambdaSubscriber B;
    public long C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableBoolean G;
    public final ObservableBoolean H;
    public final ObservableInt I;
    public final ObservableField J;
    public final ObservableBoolean K;
    public final ObservableInt L;
    public final int M;
    public final ObservableField N;
    public final ObservableBoolean O;
    public long P;
    public boolean Q;
    public boolean R;
    public boolean S;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f55900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f55901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f55902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f55903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f55904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f55905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SharedPreferences f55906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f55907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f55908m;
    public final String n;
    public final in.swiggy.android.commons.utils.contextservice.c o;
    public in.swiggy.matchhours_kit.state.f p;
    public final IFeatureFlags q;
    public final in.swiggy.android.commonsui.utils.dls.j r;
    public final ObservableBoolean s;
    public final in.swiggy.android.menupage.viewmodel.l t;
    public final in.swiggy.matchhours.viewmodel.b u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final ObservableBoolean x;
    public LambdaSubscriber y;
    public boolean z;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT, Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
        T = simpleDateFormat;
    }

    public j(String str, Long l2, String str2, String str3, io.reactivex.internal.disposables.a aVar, in.swiggy.android.menu.impl.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.repositories.interfaces.b bVar, String str4, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.matchhours_kit.state.f fVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.j jVar, ObservableBoolean observableBoolean, in.swiggy.android.menupage.viewmodel.l lVar, in.swiggy.matchhours.viewmodel.b bVar2) {
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar;
        Long lC;
        str.getClass();
        str2.getClass();
        str3.getClass();
        jVar.getClass();
        observableBoolean.getClass();
        bVar2.getClass();
        this.f55899d = str;
        this.f55900e = l2;
        this.f55901f = str2;
        this.f55902g = str3;
        this.f55903h = aVar;
        this.f55904i = aVar2;
        this.f55905j = aVar3;
        this.f55906k = sharedPreferences;
        this.f55907l = kVar;
        this.f55908m = bVar;
        this.n = str4;
        this.o = cVar;
        this.p = fVar;
        this.q = iFeatureFlags;
        this.r = jVar;
        this.s = observableBoolean;
        this.t = lVar;
        this.u = bVar2;
        this.v = new MutableLiveData(new ArrayList());
        in.swiggy.matchhours_kit.data.a aVarQ = in.swiggy.android.accounts.utils.b.q(this.p);
        this.w = new MutableLiveData(Long.valueOf(((aVarQ == null || (eVar = aVarQ.b) == null || (lC = eVar.c()) == null) ? 2L : lC.longValue()) * 1000));
        this.x = new ObservableBoolean(false);
        this.D = new ObservableField("");
        this.E = new ObservableField("");
        this.F = new ObservableField("");
        this.G = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableInt(-1);
        this.J = new ObservableField();
        this.K = new ObservableBoolean(false);
        this.L = new ObservableInt(in.swiggy.android.menu.d.ic_warning_info_filled);
        this.M = Color.parseColor("#00000000");
        this.N = new ObservableField("");
        this.O = new ObservableBoolean(false);
        this.P = 3L;
    }

    public final void R3(long j2) {
        long j3 = (j2 % 3600) / 60;
        long j4 = j2 % 60;
        long j5 = this.P;
        ObservableBoolean observableBoolean = this.K;
        if (j3 == j5 && j4 == 0) {
            this.L.f(in.swiggy.android.menu.d.ic_error_info_filed);
            observableBoolean.f(true);
        } else {
            observableBoolean.f(false);
        }
        this.D.f(j3 + "m " + j4 + "s");
    }

    public final void S3(long j2) {
        String str;
        if (j2 == 0) {
            str = (j2 + 1) + " min";
        } else {
            str = (j2 + 1) + " mins";
        }
        this.E.f(this.f55907l.d(com.facebook.appevents.f.b ? in.swiggy.android.menu.h.menu_header_closing_timer_irctc : in.swiggy.android.menu.h.menu_header_closing_timer, str));
    }

    public final void T3() {
        if (this.R) {
            return;
        }
        this.R = true;
        int i2 = io.reactivex.d.f86431a;
        io.reactivex.disposables.b bVarK = new io.reactivex.internal.operators.flowable.f0(io.reactivex.d.q(1L, TimeUnit.SECONDS, io.reactivex.schedulers.f.b).i(io.reactivex.android.schedulers.b.a())).k(new i(0, new h(this, 0)));
        this.B = (LambdaSubscriber) bVarK;
        this.f55903h.b(bVarK);
    }

    public final void U3() {
        String str;
        String strA;
        in.swiggy.matchhours_kit.data.a aVarA;
        IplFloatyWidget.FloatyType floatyType;
        int i2 = (int) this.C;
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("outlet_closes_in_seconds", i2);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("DishUtils", e2);
            str = "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, this.n);
        in.swiggy.matchhours_kit.state.f fVar = this.p;
        if (fVar == null || (aVarA = fVar.a()) == null || (floatyType = aVarA.f85354l) == null || (strA = in.swiggy.matchhours.utils.b.a(floatyType)) == null) {
            strA = "-";
        }
        linkedHashMap.put("type", strA);
        this.f55905j.a(this.f55905j.s("menu", "impression-restaurant-closing-timer", this.f55899d, 9999, str, linkedHashMap));
    }

    public final void V3(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            int iQ = com.google.android.play.core.appupdate.b.Q(28.0f, ((in.swiggy.android.commons.utils.contextservice.b) this.o).f31949a);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            if (str == null) {
                str = "#FF1B1E24";
            }
            gradientDrawable.setColor(Color.parseColor(str));
            gradientDrawable.setCornerRadius(iQ);
            this.J.f(gradientDrawable);
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            in.swiggy.android.commons.utils.w.l("MenuClosingTimerViewModel", thA);
        }
    }

    public final void W3(in.swiggy.matchhours_kit.state.f fVar) {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuClosingTimerViewModel$updateDataAccordingToMatchState$1(fVar, this, null), 3);
    }

    public final void X3(in.swiggy.matchhours_kit.state.f fVar) {
        in.swiggy.matchhours.state.a aVar;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar;
        String str;
        in.swiggy.matchhours.state.a aVar2;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar2;
        boolean z = fVar instanceof in.swiggy.matchhours_kit.state.d;
        boolean z2 = true;
        in.swiggy.matchhours.viewmodel.b bVar = this.u;
        MutableLiveData mutableLiveData = this.v;
        ObservableInt observableInt = this.I;
        ObservableBoolean observableBoolean = this.x;
        if (z) {
            in.swiggy.matchhours_kit.data.a aVarQ = in.swiggy.android.accounts.utils.b.q(this.p);
            mutableLiveData.setValue((aVarQ == null || (eVar2 = aVarQ.b) == null) ? null : eVar2.h());
            if (Intrinsics.e(((in.swiggy.matchhours_kit.state.d) fVar).f85359c.f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_FOOD_DEALS.INSTANCE) && (aVar2 = bVar.s) != null && ((in.swiggy.matchhours.state.b) aVar2).f85146g) {
                z2 = false;
            }
            observableBoolean.f(z2);
            observableInt.f(-2);
            init();
        } else if (fVar instanceof in.swiggy.matchhours_kit.state.a) {
            in.swiggy.matchhours_kit.data.a aVarQ2 = in.swiggy.android.accounts.utils.b.q(this.p);
            mutableLiveData.setValue((aVarQ2 == null || (eVar = aVarQ2.b) == null) ? null : eVar.e());
            if (Intrinsics.e(((in.swiggy.matchhours_kit.state.a) fVar).f85356c.f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_FOOD_DEALS.INSTANCE) && (aVar = bVar.s) != null && ((in.swiggy.matchhours.state.b) aVar).f85146g) {
                z2 = false;
            }
            observableBoolean.f(z2);
            observableInt.f(-2);
            init();
        } else {
            this.G.f(false);
            observableBoolean.f(false);
            observableInt.f(-1);
        }
        in.swiggy.matchhours_kit.data.a aVarQ3 = in.swiggy.android.accounts.utils.b.q(this.p);
        V3(aVarQ3 != null ? aVarQ3.f85348f : null);
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.r, false, null, null, false, false, 511);
        in.swiggy.matchhours_kit.data.a aVarQ4 = in.swiggy.android.accounts.utils.b.q(this.p);
        if (aVarQ4 == null || (str = aVarQ4.f85349g) == null) {
            str = "";
        }
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) this.o;
        this.N.f(aVarB.b(com.google.android.play.core.appupdate.b.Q(24.0f, bVar2.f31949a), com.google.android.play.core.appupdate.b.Q(24.0f, bVar2.f31949a), str));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        long time;
        long j2;
        Long l2;
        long time2;
        Long l3;
        boolean z = this.Q;
        String str = "";
        IFeatureFlags iFeatureFlags = this.q;
        SimpleDateFormat simpleDateFormat = T;
        ObservableBoolean observableBoolean = this.x;
        if (!z) {
            this.Q = true;
            observableBoolean.f(false);
            this.N.f("");
            V3("#FF1B1E24");
            try {
                time2 = simpleDateFormat.parse(this.f55901f).getTime() / 1000;
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.h("MenuClosingTimerViewModel", e2.getMessage());
                time2 = Long.MAX_VALUE;
            }
            in.swiggy.matchhours_kit.state.f fVar = this.p;
            if (fVar == null) {
                in.swiggy.matchhours_kit.data.a aVarQ = in.swiggy.android.accounts.utils.b.q(fVar);
                if (aVarQ != null) {
                    l3 = aVarQ.f85347e;
                } else {
                    l3 = null;
                }
            } else if (fVar instanceof in.swiggy.matchhours_kit.state.d) {
                l3 = ((in.swiggy.matchhours_kit.state.d) fVar).f85359c.f85347e;
            } else if (fVar instanceof in.swiggy.matchhours_kit.state.c) {
                l3 = ((in.swiggy.matchhours_kit.state.c) fVar).f85358c.f85347e;
            } else if (fVar instanceof in.swiggy.matchhours_kit.state.a) {
                l3 = ((in.swiggy.matchhours_kit.state.a) fVar).f85356c.f85347e;
            } else {
                in.swiggy.matchhours_kit.data.a aVarQ2 = in.swiggy.android.accounts.utils.b.q(fVar);
                if (aVarQ2 != null) {
                    l3 = aVarQ2.f85347e;
                } else {
                    l3 = null;
                }
            }
            if (l3 != null && l3.longValue() < time2) {
                iFeatureFlags.getClass();
                if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                    String value = iFeatureFlags.getValue("android_ipl_2025_config");
                    try {
                        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                        if (value == null) {
                            value = "";
                        }
                        aVar.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar.b(value, in.swiggy.matchhours.utils.f.Companion.serializer());
                    } catch (Exception unused) {
                        in.swiggy.android.discovery.viewmodels.l.b = null;
                    }
                }
                in.swiggy.matchhours.utils.f fVar2 = in.swiggy.android.discovery.viewmodels.l.b;
                if (fVar2 != null ? fVar2.b : false) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuClosingTimerViewModel$preSetupData$1(this, null), 3);
                    in.swiggy.matchhours_kit.data.a aVarQ3 = in.swiggy.android.accounts.utils.b.q(this.p);
                    this.f55901f = String.valueOf(aVarQ3 != null ? aVarQ3.f85347e : null);
                }
            }
        }
        boolean z2 = com.facebook.appevents.f.b;
        in.swiggy.android.mvvm.services.k kVar = this.f55907l;
        this.F.f(z2 ? kVar.getString(in.swiggy.android.menu.h.menu_fragment_closing_timer_irctc) : kVar.getString(in.swiggy.android.menu.h.menu_fragment_closing_timer));
        boolean z3 = observableBoolean.b;
        ObservableBoolean observableBoolean2 = this.G;
        if (z3) {
            observableBoolean2.f(true);
        }
        String string = this.f55906k.getString("menu_closing_warning_time", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        this.P = string != null ? com.facebook.appevents.j.U(-1L, string) : com.facebook.appevents.j.U(-1L, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        try {
            Long l4 = this.f55900e;
            long jLongValue = l4 != null ? l4.longValue() : System.currentTimeMillis() / 1000;
            if (observableBoolean.b || this.S) {
                jLongValue = System.currentTimeMillis() / 1000;
            }
            if (observableBoolean.b) {
                in.swiggy.matchhours_kit.data.a aVarQ4 = in.swiggy.android.accounts.utils.b.q(this.p);
                time = (aVarQ4 == null || (l2 = aVarQ4.f85347e) == null) ? Long.MAX_VALUE : l2.longValue();
            } else {
                Date date = simpleDateFormat.parse(this.f55901f);
                time = (date != null ? date.getTime() : 0L) / 1000;
            }
            iFeatureFlags.getClass();
            if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                String value2 = iFeatureFlags.getValue("android_ipl_2025_config");
                try {
                    kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
                    if (value2 != null) {
                        str = value2;
                    }
                    aVar2.getClass();
                    in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar2.b(str, in.swiggy.matchhours.utils.f.Companion.serializer());
                } catch (Exception unused2) {
                    in.swiggy.android.discovery.viewmodels.l.b = null;
                }
            }
            in.swiggy.matchhours.utils.f fVar3 = in.swiggy.android.discovery.viewmodels.l.b;
            if (!(fVar3 != null ? fVar3.b : false)) {
                observableBoolean.f(false);
                this.I.f(-1);
            }
            int iG = in.swiggy.android.accounts.utils.b.G(this.f55908m);
            Date date2 = simpleDateFormat.parse(this.f55902g);
            long time3 = (date2 != null ? date2.getTime() : 0L) / 1000;
            if (time3 > jLongValue) {
                long j3 = time3 - jLongValue;
                j2 = 60;
                if (j3 <= iG) {
                    S3((j3 % 3600) / 60);
                    this.H.f(true);
                    in.swiggy.android.dish.dishviewmodels.h0.g0(this, this.f55903h, j3, new h(this, 1));
                }
            } else {
                j2 = 60;
            }
            if ((time <= jLongValue || time - jLongValue > iG) && !observableBoolean.b) {
                return;
            }
            long j4 = time - jLongValue;
            this.C = j4;
            R3(j4);
            observableBoolean2.f(true);
            T3();
            U3();
            if ((this.C % 3600) / j2 < this.P) {
                this.L.f(in.swiggy.android.menu.d.ic_error_info_filed);
            }
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.h("MenuClosingTimerViewModel", "Error is time parsing " + e3.getMessage());
        }
    }
}
