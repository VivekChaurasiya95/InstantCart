package in.swiggy.android.feature.featureFlags.v2.usecase;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.featureFlags.v2.d;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f48738a;
    public final in.swiggy.android.feature.featureFlags.v2.validation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.d f48739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f48740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f48741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f48742f;

    public a(d dVar, in.swiggy.android.feature.featureFlags.v2.validation.a aVar, in.swiggy.android.commoninterfaces.d dVar2) {
        dVar.getClass();
        dVar2.getClass();
        this.f48738a = dVar;
        this.b = aVar;
        this.f48739c = dVar2;
        this.f48742f = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 1));
    }

    public final List a(ConfigSource configSource) {
        configSource.getClass();
        if (!((Boolean) this.f48742f.getF87262a()).booleanValue()) {
            return null;
        }
        List listB = this.f48738a.b(configSource);
        d("getAppConfigList for " + configSource, listB);
        return listB;
    }

    public final List b(ConfigSource configSource) {
        configSource.getClass();
        List listA = this.f48738a.a(configSource);
        d("getXpConfigList for " + configSource, listA);
        return listA;
    }

    public final LinkedHashMap c(HashMap map, ConfigSource configSource) {
        configSource.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (((Boolean) this.f48742f.getF87262a()).booleanValue()) {
            List<String> listA = a(configSource);
            this.b.a(configSource.name(), map);
            if (map != null) {
                d("processAppConfigList response for " + configSource, map.keySet());
                linkedHashMap.putAll(map);
            }
            if (listA != null) {
                for (String str : listA) {
                    if (!linkedHashMap.containsKey(str) && in.swiggy.android.feature.featureFlags.v2.c.a(str)) {
                        linkedHashMap.put(str, in.swiggy.android.feature.featureFlags.v2.c.b(str));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final void d(String str, Collection collection) {
        in.swiggy.android.commons.utils.a aVar = this.f48741e;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (((in.swiggy.android.dependencyconfig.d) aVar).f()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collection) {
                String str2 = (String) obj;
                for (int i2 = 0; i2 < str2.length(); i2++) {
                    if (Character.isUpperCase(str2.charAt(i2))) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f48739c.getClass();
            IllegalStateException illegalStateException = new IllegalStateException(l.q("CRITICAL: Uppercase characters detected in app config keys in ", str, ". Build Type: release. Invalid keys: ", CollectionsKt.b0(arrayList, ", ", null, null, null, 62), ". All app config keys must be lowercase with underscores only."));
            w.l("AppConfigProcessorUseCase", illegalStateException);
            throw illegalStateException;
        }
    }
}
