package in.swiggy.android.feature.featureFlags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.moengage.core.internal.utils.f;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commoninterfaces.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlagStorage;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.featureFlags.e;
import in.swiggy.android.feature.featureFlags.storage.impl.SharedPrefFeatureFlags;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0004¢\u0006\u0004\b\u0013\u0010\u0012J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0004¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0015H\u0014¢\u0006\u0004\b \u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lin/swiggy/android/feature/featureFlags/impl/DefaultFeatureFlags;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/Context;", LogCategory.CONTEXT, "Lin/swiggy/android/feature/featureFlags/c;", "defaultFlags", "Lin/swiggy/android/commoninterfaces/d;", "buildConfigDataProvider", "<init>", "(Landroid/content/SharedPreferences;Landroid/content/Context;Lin/swiggy/android/feature/featureFlags/c;Lin/swiggy/android/commoninterfaces/d;)V", "", PayU3DS2Constants.KEY, "", "isRegisteredKey", "(Ljava/lang/String;)Z", "getValue", "(Ljava/lang/String;)Ljava/lang/String;", "getValueInternal", "value", "", "setValue", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "setValueInternal", "(Ljava/lang/String;Ljava/lang/String;)V", "", "map", "setValues", "(Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "init", "()V", "initInternal", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lin/swiggy/android/feature/featureFlags/c;", "getDefaultFlags", "()Lin/swiggy/android/feature/featureFlags/c;", "Lin/swiggy/android/commoninterfaces/d;", "getBuildConfigDataProvider", "()Lin/swiggy/android/commoninterfaces/d;", "initialized", "Z", "Lin/swiggy/android/commons/featureFlags/IFeatureFlagStorage;", "flagStorage", "Lin/swiggy/android/commons/featureFlags/IFeatureFlagStorage;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class DefaultFeatureFlags implements IFeatureFlags {
    public static final int $stable = 8;

    @NotNull
    private final d buildConfigDataProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final in.swiggy.android.feature.featureFlags.c defaultFlags;

    @NotNull
    private final IFeatureFlagStorage flagStorage;
    private boolean initialized;

    public DefaultFeatureFlags(@NotNull SharedPreferences sharedPreferences, @NotNull Context context, @NotNull in.swiggy.android.feature.featureFlags.c cVar, @NotNull d dVar) {
        sharedPreferences.getClass();
        context.getClass();
        cVar.getClass();
        dVar.getClass();
        this.context = context;
        this.defaultFlags = cVar;
        this.buildConfigDataProvider = dVar;
        this.flagStorage = new SharedPrefFeatureFlags(sharedPreferences, dVar);
    }

    public static /* synthetic */ Object setValue$suspendImpl(DefaultFeatureFlags defaultFeatureFlags, String str, String str2, kotlin.coroutines.d<? super Unit> dVar) {
        defaultFeatureFlags.setValueInternal(str, str2);
        return Unit.f87273a;
    }

    public static /* synthetic */ Object setValues$suspendImpl(DefaultFeatureFlags defaultFeatureFlags, Map<String, String> map, kotlin.coroutines.d<? super Unit> dVar) {
        defaultFeatureFlags.flagStorage.setValues(map);
        return Unit.f87273a;
    }

    @NotNull
    public final d getBuildConfigDataProvider() {
        return this.buildConfigDataProvider;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final in.swiggy.android.feature.featureFlags.c getDefaultFlags() {
        return this.defaultFlags;
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlags
    public String getValue(@NotNull String key) {
        key.getClass();
        return !isRegisteredKey(key) ? this.defaultFlags.a() : getValueInternal(key);
    }

    @NotNull
    public final String getValueInternal(@NotNull String key) {
        key.getClass();
        String strB = this.defaultFlags.b(key);
        String value = this.flagStorage.getValue(key, strB);
        return value == null ? strB : value;
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlags
    public void init() {
        if (this.initialized) {
            return;
        }
        initInternal();
        this.initialized = true;
    }

    public void initInternal() {
    }

    public final boolean isRegisteredKey(@NotNull String key) {
        key.getClass();
        f fVar = in.swiggy.android.feature.featureFlags.b.f48705a;
        fVar.getClass();
        if (((Map) fVar.f24608a).containsKey(key)) {
            return true;
        }
        f fVar2 = in.swiggy.android.feature.featureFlags.d.f48706a;
        fVar2.getClass();
        if (((Map) fVar2.f24608a).containsKey(key)) {
            return true;
        }
        f fVar3 = e.f48707a;
        fVar3.getClass();
        if (((Map) fVar3.f24608a).containsKey(key)) {
            return true;
        }
        f fVar4 = in.swiggy.android.feature.featureFlags.a.f48704a;
        fVar4.getClass();
        return ((Map) fVar4.f24608a).containsKey(key) || in.swiggy.android.feature.featureFlags.v2.c.a(key);
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlags
    public Object setValue(@NotNull String str, @NotNull String str2, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        return setValue$suspendImpl(this, str, str2, dVar);
    }

    public final void setValueInternal(@NotNull String key, @NotNull String value) {
        key.getClass();
        value.getClass();
        this.flagStorage.setValue(key, value);
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlags
    public Object setValues(@NotNull Map<String, String> map, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        return setValues$suspendImpl(this, map, dVar);
    }
}
