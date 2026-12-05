package androidx.savedstate;

import android.os.Bundle;
import com.facebook.internal.x;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f11926a = new LinkedHashSet();

    public b(f fVar) {
        fVar.c("androidx.savedstate.Restarter", this);
    }

    public final void a(String str) {
        this.f11926a.add(str);
    }

    @Override // androidx.savedstate.e
    public final Bundle saveState() {
        p0.c();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        x.w0(bundleG, "classes_to_restore", CollectionsKt.E0(this.f11926a));
        return bundleG;
    }
}
