package in.swiggy.android.nux.feature.home.helpers;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.egregiouscart.d;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f60592a = new a();

    /* JADX WARN: Code duplicated, block: B:37:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, ContinuationImpl continuationImpl) {
        IdHelper$getFirebaseId$1 idHelper$getFirebaseId$1;
        String name;
        FirebaseAnalytics firebaseAnalytics;
        String str;
        String str2;
        if (continuationImpl instanceof IdHelper$getFirebaseId$1) {
            idHelper$getFirebaseId$1 = (IdHelper$getFirebaseId$1) continuationImpl;
            int i2 = idHelper$getFirebaseId$1.f60591e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                idHelper$getFirebaseId$1.f60591e = i2 - Integer.MIN_VALUE;
            } else {
                idHelper$getFirebaseId$1 = new IdHelper$getFirebaseId$1(this, continuationImpl);
            }
        } else {
            idHelper$getFirebaseId$1 = new IdHelper$getFirebaseId$1(this, continuationImpl);
        }
        Object objB = idHelper$getFirebaseId$1.f60589c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = idHelper$getFirebaseId$1.f60591e;
        try {
            if (i3 == 0) {
                l.b(objB);
                firebaseAnalytics = FirebaseAnalytics.getInstance(context);
                firebaseAnalytics.getClass();
                Task<String> appInstanceId = firebaseAnalytics.getAppInstanceId();
                appInstanceId.getClass();
                idHelper$getFirebaseId$1.f60588a = firebaseAnalytics;
                idHelper$getFirebaseId$1.f60591e = 1;
                objB = s.b(appInstanceId, idHelper$getFirebaseId$1);
                if (objB == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                firebaseAnalytics = idHelper$getFirebaseId$1.f60588a;
                l.b(objB);
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = idHelper$getFirebaseId$1.b;
                l.b(objB);
            }
            str2 = (String) objB;
            if (str2 == null) {
                return str;
            }
            return str2;
            String str3 = (String) objB;
            if (str3 == null || str3.length() == 0) {
                FirebaseAnalytics.ConsentType consentType = FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE;
                FirebaseAnalytics.ConsentStatus consentStatus = FirebaseAnalytics.ConsentStatus.GRANTED;
                firebaseAnalytics.setConsent(d.i(new Pair(consentType, consentStatus), new Pair(FirebaseAnalytics.ConsentType.AD_STORAGE, consentStatus)));
            }
            Task<String> appInstanceId2 = firebaseAnalytics.getAppInstanceId();
            appInstanceId2.getClass();
            idHelper$getFirebaseId$1.f60588a = null;
            idHelper$getFirebaseId$1.b = str3;
            idHelper$getFirebaseId$1.f60591e = 2;
            Object objB2 = s.b(appInstanceId2, idHelper$getFirebaseId$1);
            if (objB2 != coroutineSingletons) {
                str = str3;
                objB = objB2;
                str2 = (String) objB;
                if (str2 == null) {
                    return str;
                }
                return str2;
            }
            return coroutineSingletons;
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.getLocalizedMessage());
            return null;
        }
    }
}
