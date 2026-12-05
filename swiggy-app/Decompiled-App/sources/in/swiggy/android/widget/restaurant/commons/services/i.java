package in.swiggy.android.widget.restaurant.commons.services;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import io.reactivex.j;
import io.reactivex.s;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class i {
    public static boolean n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.b f77242a;
    public final in.swiggy.android.tejas.feature.menu.explicitsignals.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f77243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.apputils.models.d f77244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f77245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.subjects.c f77246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.disposables.a f77247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f77248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f77249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.subjects.b f77250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f77251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f77252l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f77253m;

    public i(in.swiggy.android.tejas.feature.menu.b bVar, in.swiggy.android.tejas.feature.menu.explicitsignals.c cVar, in.swiggy.android.repositories.interfaces.a aVar, final SharedPreferences sharedPreferences) {
        aVar.getClass();
        sharedPreferences.getClass();
        this.f77242a = bVar;
        this.b = cVar;
        this.f77243c = aVar;
        h1 h1VarD = in.swiggy.android.commons.utils.f.d();
        this.f77245e = n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().R0()));
        io.reactivex.subjects.c cVar2 = new io.reactivex.subjects.c();
        this.f77246f = cVar2;
        io.reactivex.android.schedulers.e eVarA = io.reactivex.android.schedulers.b.a();
        s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
        this.f77247g = aVar2;
        j jVarObserveOn = cVar2.subscribeOn(sVar).observeOn(eVarA);
        final int i2 = 1;
        final g gVar = new g(this, i2);
        final int i3 = 0;
        io.reactivex.functions.b bVar2 = new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.restaurant.commons.services.f
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i3;
                Function1 function1 = gVar;
                switch (i4) {
                    case 0:
                        ((g) function1).invoke(obj);
                        break;
                    default:
                        ((in.swiggy.android.widget.page.section.navigator.compose.factory.a) function1).invoke(obj);
                        break;
                }
            }
        };
        final in.swiggy.android.widget.page.section.navigator.compose.factory.a aVar3 = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(21);
        aVar2.b(jVarObserveOn.subscribe(bVar2, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.restaurant.commons.services.f
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i2;
                Function1 function1 = aVar3;
                switch (i4) {
                    case 0:
                        ((g) function1).invoke(obj);
                        break;
                    default:
                        ((in.swiggy.android.widget.page.section.navigator.compose.factory.a) function1).invoke(obj);
                        break;
                }
            }
        }));
        this.f77248h = new g(this, i3);
        this.f77249i = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.widget.restaurant.commons.services.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                Object objB2;
                Object failure2;
                int i4 = i3;
                boolean z = true;
                boolean zBooleanValue = false;
                SharedPreferences sharedPreferences2 = sharedPreferences;
                switch (i4) {
                    case 0:
                        try {
                            String string = sharedPreferences2.getString("android_explicit_signals", "{\"hiddenCard\":{\"title\":\"We have hidden {{RX}}\",\"subtitle\":\"You can unhide it from your Account section. Tell us more about your decision and help us recommend you better\"},\"feedbackReceived\":{\"title\":\"Feedback Received\",\"subtitle\":\"Thank you! This will help us personalise your recommendations better!\"},\"tooltipInfo\":{\"duration\":4,\"frequency\":3,\"title\":\"Tap to see more options for this restaurant\"}}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    k kVar = Result.b;
                                    if (new JSONObject(string).length() <= 0) {
                                        z = false;
                                    }
                                    failure = Boolean.valueOf(z);
                                } catch (Throwable th) {
                                    k kVar2 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new SaveRestaurantService$explicitSignalConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"hiddenCard\":{\"title\":\"We have hidden {{RX}}\",\"subtitle\":\"You can unhide it from your Account section. Tell us more about your decision and help us recommend you better\"},\"feedbackReceived\":{\"title\":\"Feedback Received\",\"subtitle\":\"Thank you! This will help us personalise your recommendations better!\"},\"tooltipInfo\":{\"duration\":4,\"frequency\":3,\"title\":\"Tap to see more options for this restaurant\"}}", new SaveRestaurantService$explicitSignalConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.apputils.models.a) objB;
                        } catch (Exception unused) {
                            return null;
                        }
                    default:
                        try {
                            String string2 = sharedPreferences2.getString("android_in_session_smlt", "{\"collectionId\":\"82976\",\"tooltipText\":\"You can now discover similar\\nrestaurants easily\"}");
                            if (string2 != null && !StringsKt.T(string2)) {
                                try {
                                    k kVar3 = Result.b;
                                    if (new JSONObject(string2).length() <= 0) {
                                        z = false;
                                    }
                                    failure2 = Boolean.valueOf(z);
                                } catch (Throwable th2) {
                                    k kVar4 = Result.b;
                                    failure2 = new Result.Failure(th2);
                                }
                                if (Result.a(failure2) != null) {
                                    failure2 = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure2).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT3 = m.t();
                                cVarT3.getClass();
                                objB2 = cVarT3.b(string2, new SaveRestaurantService$inSessionConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT4 = m.t();
                                cVarT4.getClass();
                                objB2 = cVarT4.b("{\"collectionId\":\"82976\",\"tooltipText\":\"You can now discover similar\\nrestaurants easily\"}", new SaveRestaurantService$inSessionConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.apputils.models.b) objB2;
                        } catch (Exception unused2) {
                            return null;
                        }
                }
            }
        });
        this.f77250j = new io.reactivex.subjects.b();
        this.f77251k = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f77252l = "0";
        this.f77253m = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.widget.restaurant.commons.services.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                Object objB2;
                Object failure2;
                int i4 = i2;
                boolean z = true;
                boolean zBooleanValue = false;
                SharedPreferences sharedPreferences2 = sharedPreferences;
                switch (i4) {
                    case 0:
                        try {
                            String string = sharedPreferences2.getString("android_explicit_signals", "{\"hiddenCard\":{\"title\":\"We have hidden {{RX}}\",\"subtitle\":\"You can unhide it from your Account section. Tell us more about your decision and help us recommend you better\"},\"feedbackReceived\":{\"title\":\"Feedback Received\",\"subtitle\":\"Thank you! This will help us personalise your recommendations better!\"},\"tooltipInfo\":{\"duration\":4,\"frequency\":3,\"title\":\"Tap to see more options for this restaurant\"}}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    k kVar = Result.b;
                                    if (new JSONObject(string).length() <= 0) {
                                        z = false;
                                    }
                                    failure = Boolean.valueOf(z);
                                } catch (Throwable th) {
                                    k kVar2 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new SaveRestaurantService$explicitSignalConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"hiddenCard\":{\"title\":\"We have hidden {{RX}}\",\"subtitle\":\"You can unhide it from your Account section. Tell us more about your decision and help us recommend you better\"},\"feedbackReceived\":{\"title\":\"Feedback Received\",\"subtitle\":\"Thank you! This will help us personalise your recommendations better!\"},\"tooltipInfo\":{\"duration\":4,\"frequency\":3,\"title\":\"Tap to see more options for this restaurant\"}}", new SaveRestaurantService$explicitSignalConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.apputils.models.a) objB;
                        } catch (Exception unused) {
                            return null;
                        }
                    default:
                        try {
                            String string2 = sharedPreferences2.getString("android_in_session_smlt", "{\"collectionId\":\"82976\",\"tooltipText\":\"You can now discover similar\\nrestaurants easily\"}");
                            if (string2 != null && !StringsKt.T(string2)) {
                                try {
                                    k kVar3 = Result.b;
                                    if (new JSONObject(string2).length() <= 0) {
                                        z = false;
                                    }
                                    failure2 = Boolean.valueOf(z);
                                } catch (Throwable th2) {
                                    k kVar4 = Result.b;
                                    failure2 = new Result.Failure(th2);
                                }
                                if (Result.a(failure2) != null) {
                                    failure2 = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure2).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT3 = m.t();
                                cVarT3.getClass();
                                objB2 = cVarT3.b(string2, new SaveRestaurantService$inSessionConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT4 = m.t();
                                cVarT4.getClass();
                                objB2 = cVarT4.b("{\"collectionId\":\"82976\",\"tooltipText\":\"You can now discover similar\\nrestaurants easily\"}", new SaveRestaurantService$inSessionConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (in.swiggy.android.apputils.models.b) objB2;
                        } catch (Exception unused2) {
                            return null;
                        }
                }
            }
        });
    }

    public final in.swiggy.android.apputils.models.a a() {
        return (in.swiggy.android.apputils.models.a) this.f77249i.getF87262a();
    }

    public final in.swiggy.android.apputils.models.b b() {
        return (in.swiggy.android.apputils.models.b) this.f77253m.getF87262a();
    }

    public final void c() {
        io.reactivex.subjects.b bVar = this.f77250j;
        Object objA = bVar.a();
        in.swiggy.android.repositories.interfaces.a aVar = this.f77243c;
        if (objA == null || Intrinsics.e(bVar.a(), Boolean.valueOf(!((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()))) {
            bVar.onNext(Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()));
        }
    }
}
