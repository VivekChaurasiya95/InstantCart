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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0014\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010$\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lin/swiggy/android/feature/featureFlags/impl/LockOptimisedFeatureFlags;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "Landroid/content/Context;", LogCategory.CONTEXT, "Lin/swiggy/android/feature/featureFlags/c;", "defaultFlags", "Lin/swiggy/android/commoninterfaces/d;", "buildConfigDataProvider", "<init>", "(Landroid/content/Context;Lin/swiggy/android/feature/featureFlags/c;Lin/swiggy/android/commoninterfaces/d;)V", "", PayU3DS2Constants.KEY, "getValue", "(Ljava/lang/String;)Ljava/lang/String;", "value", "", "setValue", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "map", "setValues", "(Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "init", "()V", "Lin/swiggy/android/feature/featureFlags/c;", "Lin/swiggy/android/commoninterfaces/d;", "getBuildConfigDataProvider", "()Lin/swiggy/android/commoninterfaces/d;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlagStorage;", "flagStorage", "Lin/swiggy/android/commons/featureFlags/IFeatureFlagStorage;", "", "inMemoryFlags", "Ljava/util/Map;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "flagPreferences", "Landroid/content/SharedPreferences;", "Companion", "in/swiggy/android/feature/featureFlags/impl/c", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LockOptimisedFeatureFlags implements IFeatureFlags {
    public static final int $stable = 8;

    @NotNull
    public static final c Companion = new c();

    @NotNull
    private static final String FEATURE_FLAG_PREFS = "feature_flag_prefs";

    @NotNull
    private final d buildConfigDataProvider;

    @NotNull
    private final in.swiggy.android.feature.featureFlags.c defaultFlags;
    private final SharedPreferences flagPreferences;

    @NotNull
    private final IFeatureFlagStorage flagStorage;

    @NotNull
    private Map<String, String> inMemoryFlags;

    public LockOptimisedFeatureFlags(@NotNull Context context, @NotNull in.swiggy.android.feature.featureFlags.c cVar, @NotNull d dVar) {
        context.getClass();
        cVar.getClass();
        dVar.getClass();
        this.defaultFlags = cVar;
        this.buildConfigDataProvider = dVar;
        this.inMemoryFlags = new LinkedHashMap();
        SharedPreferences sharedPreferences = context.getSharedPreferences(FEATURE_FLAG_PREFS, 0);
        this.flagPreferences = sharedPreferences;
        Map<String, ?> all = sharedPreferences.getAll();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Map<String, String> map = this.inMemoryFlags;
            String strValueOf = value instanceof String ? (String) value : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(value);
            }
            map.put(key, strValueOf);
        }
        SharedPreferences sharedPreferences2 = this.flagPreferences;
        sharedPreferences2.getClass();
        this.flagStorage = new SharedPrefFeatureFlags(sharedPreferences2, this.buildConfigDataProvider);
    }

    @NotNull
    public final d getBuildConfigDataProvider() {
        return this.buildConfigDataProvider;
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlags
    public String getValue(@NotNull String key) {
        key.getClass();
        f fVar = in.swiggy.android.feature.featureFlags.b.f48705a;
        fVar.getClass();
        if (!((Map) fVar.f24608a).containsKey(key)) {
            f fVar2 = in.swiggy.android.feature.featureFlags.d.f48706a;
            fVar2.getClass();
            if (!((Map) fVar2.f24608a).containsKey(key)) {
                f fVar3 = e.f48707a;
                fVar3.getClass();
                if (!((Map) fVar3.f24608a).containsKey(key)) {
                    f fVar4 = in.swiggy.android.feature.featureFlags.a.f48704a;
                    fVar4.getClass();
                    if (!((Map) fVar4.f24608a).containsKey(key) && !in.swiggy.android.feature.featureFlags.v2.c.a(key)) {
                        return this.defaultFlags.a();
                    }
                }
            }
        }
        String strB = this.defaultFlags.b(key);
        String str = this.inMemoryFlags.get(key);
        if (str != null) {
            return str;
        }
        String value = this.flagStorage.getValue(key, strB);
        if (value == null) {
            return strB;
        }
        this.inMemoryFlags.put(key, value);
        return value;
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlags
    public void init() {
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlags
    public Object setValue(@NotNull String str, @NotNull String str2, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        this.flagStorage.setValue(str, str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.inMemoryFlags);
        String value = this.flagStorage.getValue(str, str2);
        if (value != null) {
            str2 = value;
        }
        linkedHashMap.put(str, str2);
        this.inMemoryFlags = linkedHashMap;
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.commons.featureFlags.IFeatureFlags
    public Object setValues(@NotNull Map<String, String> map, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        this.flagStorage.setValues(map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ?> all = this.flagPreferences.getAll();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            String strValueOf = value instanceof String ? (String) value : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(value);
            }
            linkedHashMap.put(key, strValueOf);
        }
        this.inMemoryFlags = linkedHashMap;
        return Unit.f87273a;
    }
}
