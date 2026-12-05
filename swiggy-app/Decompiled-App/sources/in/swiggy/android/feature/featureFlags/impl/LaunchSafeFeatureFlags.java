package in.swiggy.android.feature.featureFlags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.camera.camera2.internal.l;
import com.facebook.appevents.j;
import com.moengage.core.internal.lifecycle.k;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import in.juspay.hyper.constants.LogCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J \u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u001a\u001a\u00020\f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0018H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR#\u0010$\u001a\n \u001f*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R#\u0010'\u001a\n \u001f*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#¨\u0006*"}, d2 = {"Lin/swiggy/android/feature/featureFlags/impl/LaunchSafeFeatureFlags;", "Lin/swiggy/android/feature/featureFlags/impl/DefaultFeatureFlags;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/feature/featureFlags/c;", "defaultFlags", "Lin/swiggy/android/commoninterfaces/d;", "buildConfigDataProvider", "<init>", "(Landroid/content/Context;Landroid/content/SharedPreferences;Lin/swiggy/android/feature/featureFlags/c;Lin/swiggy/android/commoninterfaces/d;)V", "", "logNewHomeLaunch", "()V", "", PayU3DS2Constants.KEY, "handleCrashDetection", "(Ljava/lang/String;)Ljava/lang/String;", "initInternal", "getValue", "value", "setValue", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "map", "setValues", "(Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "queueSize", "I", "kotlin.jvm.PlatformType", "flagUpdateStorage$delegate", "Lkotlin/Lazy;", "getFlagUpdateStorage", "()Landroid/content/SharedPreferences;", "flagUpdateStorage", "appLaunchStorage$delegate", "getAppLaunchStorage", "appLaunchStorage", "Companion", "in/swiggy/android/feature/featureFlags/impl/b", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LaunchSafeFeatureFlags extends DefaultFeatureFlags {
    public static final int $stable = 8;

    @NotNull
    private static final String APP_LAUNCH_PREFIX = "app_launch_";

    @NotNull
    private static final String APP_LAUNCH_TIMES = "app_launch_times";

    @NotNull
    public static final b Companion = new b();

    @NotNull
    private static final String FLAG_UPDATE_TIME = "feature_flag_updates";

    @NotNull
    public static final String PRE_LAUNCH_CRASH_QUEUE_SIZE = "pre_launch_crash_queue";

    @NotNull
    public static final String PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT = "3";

    /* JADX INFO: renamed from: appLaunchStorage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy appLaunchStorage;

    /* JADX INFO: renamed from: flagUpdateStorage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flagUpdateStorage;
    private int queueSize;

    /* JADX INFO: renamed from: in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags$setValues$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags", f = "LaunchSafeFeatureFlags.kt", l = {PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE}, m = "setValues", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AnonymousClass1 extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map f48708a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48710d;

        public AnonymousClass1(d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.f48710d |= Integer.MIN_VALUE;
            return LaunchSafeFeatureFlags.this.setValues(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchSafeFeatureFlags(@NotNull Context context, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.feature.featureFlags.c cVar, @NotNull in.swiggy.android.commoninterfaces.d dVar) {
        super(sharedPreferences, context, cVar, dVar);
        context.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        dVar.getClass();
        this.queueSize = j.S(3, PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        this.flagUpdateStorage = LazyKt.lazy(new k(context, 2));
        this.appLaunchStorage = LazyKt.lazy(new k(context, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences appLaunchStorage_delegate$lambda$0(Context context) {
        return context.getSharedPreferences(APP_LAUNCH_TIMES, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences flagUpdateStorage_delegate$lambda$0(Context context) {
        return context.getSharedPreferences(FLAG_UPDATE_TIME, 0);
    }

    private final SharedPreferences getAppLaunchStorage() {
        return (SharedPreferences) this.appLaunchStorage.getF87262a();
    }

    private final SharedPreferences getFlagUpdateStorage() {
        return (SharedPreferences) this.flagUpdateStorage.getF87262a();
    }

    private final String handleCrashDetection(String key) {
        return getDefaultFlags().b(key);
    }

    private final void logNewHomeLaunch() {
        this.queueSize = j.S(this.queueSize, getValueInternal(PRE_LAUNCH_CRASH_QUEUE_SIZE));
        ArrayList arrayList = new ArrayList();
        int i2 = this.queueSize - 1;
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(Long.valueOf(getAppLaunchStorage().getLong(l.i(i3, APP_LAUNCH_PREFIX), -1L)));
        }
        arrayList.add(0, Long.valueOf(System.currentTimeMillis()));
        SharedPreferences appLaunchStorage = getAppLaunchStorage();
        appLaunchStorage.getClass();
        SharedPreferences.Editor editorEdit = appLaunchStorage.edit();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            editorEdit.putLong(l.i(i4, APP_LAUNCH_PREFIX), ((Number) arrayList.get(i4)).longValue());
        }
        editorEdit.apply();
    }

    @Override // in.swiggy.android.feature.featureFlags.impl.DefaultFeatureFlags, in.swiggy.android.commons.featureFlags.IFeatureFlags
    public String getValue(@NotNull String key) {
        key.getClass();
        if (isRegisteredKey(key)) {
            return getAppLaunchStorage().getLong(l.i(this.queueSize + (-1), APP_LAUNCH_PREFIX), -1L) > getFlagUpdateStorage().getLong(key, 0L) ? handleCrashDetection(key) : getValueInternal(key);
        }
        return getDefaultFlags().a();
    }

    @Override // in.swiggy.android.feature.featureFlags.impl.DefaultFeatureFlags
    public void initInternal() {
        logNewHomeLaunch();
    }

    @Override // in.swiggy.android.feature.featureFlags.impl.DefaultFeatureFlags, in.swiggy.android.commons.featureFlags.IFeatureFlags
    public Object setValue(@NotNull String str, @NotNull String str2, @NotNull d<? super Unit> dVar) {
        setValueInternal(str, str2);
        getFlagUpdateStorage().edit().putLong(str, System.currentTimeMillis()).apply();
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // in.swiggy.android.feature.featureFlags.impl.DefaultFeatureFlags, in.swiggy.android.commons.featureFlags.IFeatureFlags
    public Object setValues(@NotNull Map<String, String> map, @NotNull d<? super Unit> dVar) {
        AnonymousClass1 anonymousClass1;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i2 = anonymousClass1.f48710d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.f48710d = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(dVar);
        }
        Object obj = anonymousClass1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = anonymousClass1.f48710d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            anonymousClass1.f48708a = map;
            anonymousClass1.f48710d = 1;
            if (super.setValues(map, anonymousClass1) == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = anonymousClass1.f48708a;
            kotlin.l.b(obj);
        }
        SharedPreferences flagUpdateStorage = getFlagUpdateStorage();
        flagUpdateStorage.getClass();
        SharedPreferences.Editor editorEdit = flagUpdateStorage.edit();
        Iterator<T> it = map.keySet().iterator();
        while (it.hasNext()) {
            editorEdit.putLong((String) it.next(), System.currentTimeMillis());
        }
        editorEdit.apply();
        return Unit.f87273a;
    }
}
