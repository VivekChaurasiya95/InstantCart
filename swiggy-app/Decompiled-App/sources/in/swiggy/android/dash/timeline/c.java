package in.swiggy.android.dash.timeline;

import android.content.SharedPreferences;
import androidx.camera.core.impl.i0;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newrelic.agent.android.NewRelic;
import in.swiggy.android.analytics.newrelic.m;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.dash.l;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.tejas.feature.timeline.model.ErrorResponseData;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.operators.flowable.n0;
import io.reactivex.internal.operators.flowable.w;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.s;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField f40947a;
    public final ObservableInt b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f40948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f40949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f40950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f40951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f40952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f40953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f40954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f40955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f40956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f40957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f40958m;
    public String n;
    public final String o;
    public final String p;
    public final io.reactivex.disposables.a q;
    public LambdaSubscriber r;
    public final in.swiggy.android.tejas.feature.timeline.b s;
    public final in.swiggy.android.tejas.network.providers.d t;
    public final SharedPreferences u;
    public final in.swiggy.android.repositories.interfaces.a v;
    public Long w;
    public long x;
    public final in.swiggy.android.analytics.interfaces.a y;

    public c(String str, String str2, String str3, in.swiggy.android.tejas.feature.orderdetails.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, io.reactivex.disposables.a aVar2, in.swiggy.android.tejas.feature.timeline.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.android.tejas.network.providers.d dVar2, in.swiggy.android.analytics.interfaces.a aVar4) {
        str2.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        aVar3.getClass();
        dVar2.getClass();
        aVar4.getClass();
        this.f40947a = new ObservableField();
        this.b = new ObservableInt(8);
        this.f40948c = new ObservableInt(8);
        this.f40949d = new ObservableInt(8);
        this.f40950e = new ObservableField();
        this.f40951f = new ObservableField();
        this.f40955j = new ObservableField();
        this.f40956k = new ObservableField();
        ObservableField observableField = new ObservableField();
        this.f40957l = observableField;
        this.w = 0L;
        this.x = -1L;
        this.n = str;
        this.f40958m = kVar;
        this.q = aVar2;
        this.s = bVar;
        this.u = sharedPreferences;
        this.v = aVar3;
        this.t = dVar2;
        this.o = str2;
        this.p = str3;
        this.y = aVar4;
        observableField.f(kVar.getString(l.view_details));
        j(aVar, str);
        i();
    }

    public static String c(String str) {
        return Intrinsics.e(str, OrderInfo.ORDER_TYPE_PUDO) ? "go-track" : "store-track";
    }

    public static void k(int i2, final c cVar, Function0 function0) {
        String str;
        final Function0 aVar = (i2 & 2) != 0 ? new in.swiggy.android.composer.feature.referral.ui.pop.a(25) : function0;
        in.swiggy.android.mvvm.services.k kVar = cVar.f40958m;
        SharedPreferences sharedPreferences = cVar.u;
        in.swiggy.android.tejas.feature.timeline.b bVar = cVar.s;
        String str2 = cVar.o;
        in.swiggy.android.tejas.network.providers.d dVar = cVar.t;
        final int i3 = 0;
        io.reactivex.functions.b bVar2 = new io.reactivex.functions.b() { // from class: in.swiggy.android.dash.timeline.b
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                TimelineResponseData timelineResponseData;
                int i4 = i3;
                c cVar2 = cVar;
                Function0 function1 = aVar;
                switch (i4) {
                    case 0:
                        in.swiggy.android.tejas.commons.api.models.a aVar2 = (in.swiggy.android.tejas.commons.api.models.a) obj;
                        function1.invoke();
                        if (aVar2 != null && (timelineResponseData = (TimelineResponseData) aVar2.getData()) != null) {
                            int i5 = cVar2.f40952g;
                            in.swiggy.android.mvvm.services.k kVar2 = cVar2.f40958m;
                            if (i5 == 0 && m.a() && cVar2.x != -1) {
                                HashMap map = new HashMap();
                                map.put("time_in_millis", Long.valueOf(System.currentTimeMillis() - cVar2.x));
                                NewRelic.recordCustomEvent("swiggy_page_load", kVar2.d(l.firebase_screen_load_trace, ""), map);
                            }
                            cVar2.w = timelineResponseData.getUpdatedAt();
                            ErrorResponseData errorResponse = timelineResponseData.getErrorResponse();
                            if (errorResponse != null) {
                                String str3 = cVar2.o;
                                in.swiggy.android.analytics.interfaces.a aVar3 = cVar2.y;
                                String type = errorResponse.getType();
                                if (Intrinsics.e(type, ErrorResponseData.TIMELINE_ERROR_TYPE_LINK_EXPIRED)) {
                                    cVar2.f(errorResponse.getTitle(), errorResponse.getDescription(), kVar2.getString(n.action_button_go_to_home), new a(cVar2, 6));
                                    if (Intrinsics.e(str3, "GUEST")) {
                                        aVar3.a(aVar3.t("go-guest-timeline", "share_link_expired", cVar2.n, 9999));
                                    }
                                } else if (Intrinsics.e(type, ErrorResponseData.TIMELINE_ERROR_TYPE_USER_LIMIT)) {
                                    cVar2.f(errorResponse.getTitle(), errorResponse.getDescription(), kVar2.getString(n.action_button_retry), new a(cVar2, 7));
                                    if (Intrinsics.e(str3, "GUEST")) {
                                        aVar3.a(aVar3.t("go-guest-timeline", "share_link_user_limit", cVar2.n, 9999));
                                    }
                                }
                                cVar2.a();
                            } else {
                                cVar2.f40952g++;
                                cVar2.d(timelineResponseData);
                            }
                        }
                        if ((aVar2 != null ? (TimelineResponseData) aVar2.getData() : null) == null) {
                            int i6 = cVar2.f40952g;
                            in.swiggy.android.mvvm.services.k kVar3 = cVar2.f40958m;
                            if (i6 == 0) {
                                int i7 = cVar2.f40953h;
                                if (i7 < 6) {
                                    cVar2.f40953h = i7 + 1;
                                    com.bumptech.glide.f.n(2500L, new a(cVar2, 2));
                                } else {
                                    cVar2.f(kVar3.getString(n.misc_error_title), kVar3.getString(n.something_not_right_message), kVar3.getString(n.action_button_retry), new a(cVar2, 1));
                                    cVar2.a();
                                }
                            }
                        }
                        if (cVar2.f40952g > 0) {
                            ObservableInt observableInt = cVar2.f40949d;
                            if (observableInt.b != 0) {
                                cVar2.b.f(8);
                                cVar2.f40948c.f(8);
                                observableInt.f(0);
                            }
                        }
                        break;
                    default:
                        Throwable th = (Throwable) obj;
                        function1.invoke();
                        int i8 = cVar2.f40952g;
                        in.swiggy.android.analytics.interfaces.a aVar4 = cVar2.y;
                        in.swiggy.android.mvvm.services.k kVar4 = cVar2.f40958m;
                        if (i8 == 0) {
                            int i9 = cVar2.f40953h;
                            if (i9 < 6) {
                                cVar2.f40953h = i9 + 1;
                                com.bumptech.glide.f.n(2500L, new a(cVar2, 5));
                            } else if (th instanceof NetworkConnectionException) {
                                cVar2.f(kVar4.getString(n.connection_error_title), kVar4.getString(n.network_not_available_message), kVar4.getString(n.action_button_retry), new a(cVar2, 3));
                                if (Intrinsics.e(cVar2.o, "GUEST")) {
                                    aVar4.a(aVar4.t("go-guest-timeline", "share_link_network_error", cVar2.n, 9999));
                                }
                                cVar2.a();
                            } else {
                                cVar2.f(kVar4.getString(n.misc_error_title), kVar4.getString(n.something_not_right_message), kVar4.getString(n.action_button_retry), new a(cVar2, 4));
                                cVar2.a();
                            }
                        }
                        FirebaseCrashlytics.getInstance().recordException(th);
                        break;
                }
            }
        };
        final int i4 = 1;
        io.reactivex.functions.b bVar3 = new io.reactivex.functions.b() { // from class: in.swiggy.android.dash.timeline.b
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                TimelineResponseData timelineResponseData;
                int i5 = i4;
                c cVar2 = cVar;
                Function0 function1 = aVar;
                switch (i5) {
                    case 0:
                        in.swiggy.android.tejas.commons.api.models.a aVar2 = (in.swiggy.android.tejas.commons.api.models.a) obj;
                        function1.invoke();
                        if (aVar2 != null && (timelineResponseData = (TimelineResponseData) aVar2.getData()) != null) {
                            int i6 = cVar2.f40952g;
                            in.swiggy.android.mvvm.services.k kVar2 = cVar2.f40958m;
                            if (i6 == 0 && m.a() && cVar2.x != -1) {
                                HashMap map = new HashMap();
                                map.put("time_in_millis", Long.valueOf(System.currentTimeMillis() - cVar2.x));
                                NewRelic.recordCustomEvent("swiggy_page_load", kVar2.d(l.firebase_screen_load_trace, ""), map);
                            }
                            cVar2.w = timelineResponseData.getUpdatedAt();
                            ErrorResponseData errorResponse = timelineResponseData.getErrorResponse();
                            if (errorResponse != null) {
                                String str3 = cVar2.o;
                                in.swiggy.android.analytics.interfaces.a aVar3 = cVar2.y;
                                String type = errorResponse.getType();
                                if (Intrinsics.e(type, ErrorResponseData.TIMELINE_ERROR_TYPE_LINK_EXPIRED)) {
                                    cVar2.f(errorResponse.getTitle(), errorResponse.getDescription(), kVar2.getString(n.action_button_go_to_home), new a(cVar2, 6));
                                    if (Intrinsics.e(str3, "GUEST")) {
                                        aVar3.a(aVar3.t("go-guest-timeline", "share_link_expired", cVar2.n, 9999));
                                    }
                                } else if (Intrinsics.e(type, ErrorResponseData.TIMELINE_ERROR_TYPE_USER_LIMIT)) {
                                    cVar2.f(errorResponse.getTitle(), errorResponse.getDescription(), kVar2.getString(n.action_button_retry), new a(cVar2, 7));
                                    if (Intrinsics.e(str3, "GUEST")) {
                                        aVar3.a(aVar3.t("go-guest-timeline", "share_link_user_limit", cVar2.n, 9999));
                                    }
                                }
                                cVar2.a();
                            } else {
                                cVar2.f40952g++;
                                cVar2.d(timelineResponseData);
                            }
                        }
                        if ((aVar2 != null ? (TimelineResponseData) aVar2.getData() : null) == null) {
                            int i7 = cVar2.f40952g;
                            in.swiggy.android.mvvm.services.k kVar3 = cVar2.f40958m;
                            if (i7 == 0) {
                                int i8 = cVar2.f40953h;
                                if (i8 < 6) {
                                    cVar2.f40953h = i8 + 1;
                                    com.bumptech.glide.f.n(2500L, new a(cVar2, 2));
                                } else {
                                    cVar2.f(kVar3.getString(n.misc_error_title), kVar3.getString(n.something_not_right_message), kVar3.getString(n.action_button_retry), new a(cVar2, 1));
                                    cVar2.a();
                                }
                            }
                        }
                        if (cVar2.f40952g > 0) {
                            ObservableInt observableInt = cVar2.f40949d;
                            if (observableInt.b != 0) {
                                cVar2.b.f(8);
                                cVar2.f40948c.f(8);
                                observableInt.f(0);
                            }
                        }
                        break;
                    default:
                        Throwable th = (Throwable) obj;
                        function1.invoke();
                        int i9 = cVar2.f40952g;
                        in.swiggy.android.analytics.interfaces.a aVar4 = cVar2.y;
                        in.swiggy.android.mvvm.services.k kVar4 = cVar2.f40958m;
                        if (i9 == 0) {
                            int i10 = cVar2.f40953h;
                            if (i10 < 6) {
                                cVar2.f40953h = i10 + 1;
                                com.bumptech.glide.f.n(2500L, new a(cVar2, 5));
                            } else if (th instanceof NetworkConnectionException) {
                                cVar2.f(kVar4.getString(n.connection_error_title), kVar4.getString(n.network_not_available_message), kVar4.getString(n.action_button_retry), new a(cVar2, 3));
                                if (Intrinsics.e(cVar2.o, "GUEST")) {
                                    aVar4.a(aVar4.t("go-guest-timeline", "share_link_network_error", cVar2.n, 9999));
                                }
                                cVar2.a();
                            } else {
                                cVar2.f(kVar4.getString(n.misc_error_title), kVar4.getString(n.something_not_right_message), kVar4.getString(n.action_button_retry), new a(cVar2, 4));
                                cVar2.a();
                            }
                        }
                        FirebaseCrashlytics.getInstance().recordException(th);
                        break;
                }
            }
        };
        in.swiggy.android.accounts.viewmodel.i iVar = new in.swiggy.android.accounts.viewmodel.i(1);
        dVar.getClass();
        in.swiggy.android.tejas.network.providers.b bVar4 = new in.swiggy.android.tejas.network.providers.b(dVar, bVar2, bVar3, iVar);
        boolean zE = Intrinsics.e(str2, "GUEST");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (zE && (str = cVar.p) != null) {
            a0 a0VarI = bVar.c(cVar.w, str2, str).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
            long jU = com.facebook.appevents.j.U(5L, sharedPreferences.getString("dash_timeline_polling_interval_in_seconds", "15")) - 1;
            s sVar = io.reactivex.schedulers.f.b;
            io.reactivex.internal.functions.d.b(timeUnit, "timeUnit is null");
            io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
            new n0(a0VarI, jU, sVar).n(bVar4);
            return;
        }
        String str3 = cVar.n;
        if (str3 == null) {
            cVar.f(kVar.getString(n.misc_error_title), kVar.getString(n.something_not_right_message), kVar.getString(n.action_button_retry), new a(cVar, 0));
            return;
        }
        a0 a0VarI2 = bVar.d(str3, cVar.w).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
        long jU2 = com.facebook.appevents.j.U(5L, sharedPreferences.getString("dash_timeline_polling_interval_in_seconds", "15")) - 1;
        s sVar2 = io.reactivex.schedulers.f.b;
        io.reactivex.internal.functions.d.b(timeUnit, "timeUnit is null");
        io.reactivex.internal.functions.d.b(sVar2, "scheduler is null");
        new n0(a0VarI2, jU2, sVar2).n(bVar4);
    }

    public final void a() {
        LambdaSubscriber lambdaSubscriber = this.r;
        if (lambdaSubscriber == null || lambdaSubscriber.isDisposed()) {
            lambdaSubscriber = null;
        }
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
    }

    public void b() {
    }

    public void d(TimelineResponseData timelineResponseData) {
        if (Intrinsics.e(this.o, "GUEST") && this.f40952g == 1) {
            String str = this.n;
            in.swiggy.android.analytics.interfaces.a aVar = this.y;
            aVar.a(aVar.t("go-guest-timeline", "share_link_open", str, 9999));
        }
    }

    public void e(DashOrderDetails dashOrderDetails) {
        dashOrderDetails.getClass();
        int type = dashOrderDetails.getType();
        String orderId = dashOrderDetails.getOrderId();
        orderId.getClass();
        in.swiggy.android.mvvm.services.k kVar = this.f40958m;
        ObservableField observableField = this.f40947a;
        if (type == 2) {
            observableField.f(kVar.d(n.request_number, orderId));
        } else {
            observableField.f(kVar.d(n.order_number, orderId));
        }
    }

    public void f(String str, String str2, String str3, Function0 function0) {
        this.f40950e.f(str);
        this.f40951f.f(str2);
        this.f40956k.f(str3);
        this.f40955j.f(function0);
    }

    public void g() {
    }

    public final void h(String str, String str2) {
        boolean zE = Intrinsics.e(str, OrderInfo.ORDER_TYPE_DASH_CUSTOM);
        in.swiggy.android.mvvm.services.k kVar = this.f40958m;
        ObservableField observableField = this.f40947a;
        if (zE) {
            observableField.f(kVar.d(n.request_number, str2));
        } else {
            observableField.f(kVar.d(n.order_number, str2));
        }
    }

    public final void i() {
        g();
        a();
        long jU = com.facebook.appevents.j.U(5L, this.u.getString("dash_timeline_polling_interval_in_seconds", "15"));
        int i2 = io.reactivex.d.f86431a;
        w wVarG = io.reactivex.d.g(0L, jU, TimeUnit.SECONDS, io.reactivex.schedulers.f.b);
        s sVar = io.reactivex.schedulers.f.f86927c;
        int i3 = 24;
        io.reactivex.disposables.b bVarL = wVarG.p(sVar).i(sVar).l(new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.commonsui.ui.arch.c(this, i3), 23), new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.dagger.generated.c(4), i3));
        this.r = (LambdaSubscriber) bVarL;
        this.q.b(bVarL);
    }

    public final void j(in.swiggy.android.tejas.feature.orderdetails.a aVar, String str) {
        if (str != null) {
            g();
            a0 a0VarI = new io.reactivex.internal.operators.single.e(aVar.b(str)).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
            in.swiggy.android.commonsui.utils.dls.f fVar = new in.swiggy.android.commonsui.utils.dls.f(this, 25);
            i0 i0Var = new i0(8, this, aVar, str);
            in.swiggy.android.accounts.viewmodel.i iVar = new in.swiggy.android.accounts.viewmodel.i(1);
            in.swiggy.android.tejas.network.providers.d dVar = this.t;
            dVar.getClass();
            in.swiggy.android.tejas.network.providers.b bVar = new in.swiggy.android.tejas.network.providers.b(dVar, fVar, i0Var, iVar);
            a0VarI.a(bVar);
            this.q.b(bVar);
        }
    }

    public void l() {
        if (this.f40952g > 0) {
            a();
        }
        if (Intrinsics.e(this.o, "GUEST")) {
            String str = this.n;
            in.swiggy.android.analytics.interfaces.a aVar = this.y;
            aVar.a(aVar.t("go-guest-timeline", "share_link_inactive", str, 9999));
        }
    }

    public void m() {
        this.x = System.currentTimeMillis();
        if (this.f40952g > 0) {
            i();
            this.f40952g = 0;
            this.w = 0L;
        }
        if (Intrinsics.e(this.o, "GUEST")) {
            String str = this.n;
            in.swiggy.android.analytics.interfaces.a aVar = this.y;
            aVar.a(aVar.t("go-guest-timeline", "share_link_active", str, 9999));
        }
    }
}
