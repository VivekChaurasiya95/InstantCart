package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.w;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f983a = new d((c) new e());
    public static final Set b = Collections.singleton(w.f1945d);

    @Override // androidx.camera.camera2.internal.compat.params.c
    public final Set a(w wVar) {
        in.swiggy.android.feature.logout.a.j(w.f1945d.equals(wVar), "DynamicRange is not supported: " + wVar);
        return b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.c
    public final Set b() {
        return b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.c
    public final DynamicRangeProfiles unwrap() {
        return null;
    }
}
