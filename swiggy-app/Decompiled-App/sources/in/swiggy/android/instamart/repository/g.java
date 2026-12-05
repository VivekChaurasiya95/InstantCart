package in.swiggy.android.instamart.repository;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart.models.h f54076a;
    public final LinkedHashSet b = new LinkedHashSet();

    public final in.swiggy.android.instamart.models.h a() {
        in.swiggy.android.instamart.models.h hVar = this.f54076a;
        if (hVar != null) {
            return hVar;
        }
        in.swiggy.android.instamart.models.h hVar2 = new in.swiggy.android.instamart.models.h();
        this.f54076a = hVar2;
        return hVar2;
    }
}
