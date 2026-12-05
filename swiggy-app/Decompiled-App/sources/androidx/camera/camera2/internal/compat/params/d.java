package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import androidx.camera.core.w;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f982a;

    public d(Object obj) {
        this.f982a = (DynamicRangeProfiles) obj;
    }

    public static d c(androidx.camera.camera2.internal.compat.l lVar) {
        DynamicRangeProfiles dynamicRangeProfiles;
        int i2 = Build.VERSION.SDK_INT;
        d dVar = null;
        if (i2 >= 33 && (dynamicRangeProfiles = (DynamicRangeProfiles) lVar.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES)) != null) {
            in.swiggy.android.feature.logout.a.o(i2 >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
            dVar = new d((c) new d(dynamicRangeProfiles));
        }
        return dVar == null ? e.f983a : dVar;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long l2 = (Long) it.next();
            long jLongValue = l2.longValue();
            w wVar = (w) b.f981a.get(l2);
            in.swiggy.android.feature.logout.a.n(wVar, "Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue);
            hashSet.add(wVar);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // androidx.camera.camera2.internal.compat.params.c
    public Set a(w wVar) {
        Object obj = this.f982a;
        Long lA = b.a(wVar, (DynamicRangeProfiles) obj);
        in.swiggy.android.feature.logout.a.j(lA != null, "DynamicRange is not supported: " + wVar);
        return d(((DynamicRangeProfiles) obj).getProfileCaptureRequestConstraints(lA.longValue()));
    }

    @Override // androidx.camera.camera2.internal.compat.params.c
    public Set b() {
        return d(((DynamicRangeProfiles) this.f982a).getSupportedProfiles());
    }

    @Override // androidx.camera.camera2.internal.compat.params.c
    public DynamicRangeProfiles unwrap() {
        return (DynamicRangeProfiles) this.f982a;
    }

    public d(c cVar) {
        this.f982a = cVar;
    }
}
