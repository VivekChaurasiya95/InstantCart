package in.swiggy.android.services.appdebuglogs;

import androidx.camera.camera2.internal.f2;
import com.facebook.appevents.j;
import defpackage.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.schedulers.f;
import io.reactivex.t;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dataplatform.b f64331a;
    public final f2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f64332c;

    public a(in.swiggy.android.tejas.feature.dataplatform.b bVar, f2 f2Var, IFeatureFlags iFeatureFlags) {
        bVar.getClass();
        iFeatureFlags.getClass();
        this.f64331a = bVar;
        this.b = f2Var;
        this.f64332c = iFeatureFlags;
    }

    public static void b(int i2, String str, boolean z) {
        if (z) {
            w.e("AppDebugLogsApi", "AppDebugLogs sent successfully for " + str);
        } else {
            w.h("AppDebugLogsApi", "AppDebugLogs failed for " + str + ": HTTP " + i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, LinkedHashMap linkedHashMap, ContinuationImpl continuationImpl) {
        AppDebugLogsApi$fire$1 appDebugLogsApi$fire$1;
        if (continuationImpl instanceof AppDebugLogsApi$fire$1) {
            appDebugLogsApi$fire$1 = (AppDebugLogsApi$fire$1) continuationImpl;
            int i2 = appDebugLogsApi$fire$1.f64327d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appDebugLogsApi$fire$1.f64327d = i2 - Integer.MIN_VALUE;
            } else {
                appDebugLogsApi$fire$1 = new AppDebugLogsApi$fire$1(this, continuationImpl);
            }
        } else {
            appDebugLogsApi$fire$1 = new AppDebugLogsApi$fire$1(this, continuationImpl);
        }
        Object obj = appDebugLogsApi$fire$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appDebugLogsApi$fire$1.f64327d;
        try {
            if (i3 == 0) {
                l.b(obj);
                in.swiggy.android.tejas.feature.dataplatform.model.a aVarF = this.b.F(str, str2, linkedHashMap);
                appDebugLogsApi$fire$1.f64325a = str;
                appDebugLogsApi$fire$1.f64327d = 1;
                if (c(str, aVarF, appDebugLogsApi$fire$1) == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = appDebugLogsApi$fire$1.f64325a;
                l.b(obj);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.i("AppDebugLogsApi", "AppDebugLogs send error for " + str, e3);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, in.swiggy.android.tejas.feature.dataplatform.model.a aVar, ContinuationImpl continuationImpl) {
        AppDebugLogsApi$send$1 appDebugLogsApi$send$1;
        if (continuationImpl instanceof AppDebugLogsApi$send$1) {
            appDebugLogsApi$send$1 = (AppDebugLogsApi$send$1) continuationImpl;
            int i2 = appDebugLogsApi$send$1.f64330d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appDebugLogsApi$send$1.f64330d = i2 - Integer.MIN_VALUE;
            } else {
                appDebugLogsApi$send$1 = new AppDebugLogsApi$send$1(this, continuationImpl);
            }
        } else {
            appDebugLogsApi$send$1 = new AppDebugLogsApi$send$1(this, continuationImpl);
        }
        Object objJ = appDebugLogsApi$send$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appDebugLogsApi$send$1.f64330d;
        try {
            if (i3 == 0) {
                l.b(objJ);
                t tVarA = this.f64331a.a(z.c(new in.swiggy.android.tejas.feature.dataplatform.model.a(aVar.getHeader(), aVar.getEvent())));
                if (j.O(this.f64332c.getValue("android_menu_load_time_fix"), j.O("true", false))) {
                    tVarA.e(f.f86927c).c(new ConsumerSingleObserver(new in.swiggy.android.searchpagecommons.l(new in.swiggy.android.header_widget.c(this, str), 2), new in.swiggy.android.searchpagecommons.l(new in.swiggy.android.header_widget.c(str, 12), 3)));
                } else {
                    appDebugLogsApi$send$1.f64328a = str;
                    appDebugLogsApi$send$1.f64330d = 1;
                    objJ = com.google.common.util.concurrent.c.j(tVarA, appDebugLogsApi$send$1);
                    if (objJ == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            }
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = appDebugLogsApi$send$1.f64328a;
            l.b(objJ);
            Response response = (Response) objJ;
            b(response.code(), str, response.isSuccessful());
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.i("AppDebugLogsApi", "AppDebugLogs send error for " + str, e3);
        }
        return Unit.f87273a;
    }
}
