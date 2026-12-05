package in.swiggy.android.feature.header.location;

import androidx.fragment.app.Fragment;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.commonapp_kit.feature.header.location.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f48931a;
    public in.swiggy.android.navigation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f48932c;

    public b(Fragment fragment) {
        fragment.getClass();
        this.f48931a = fragment;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.header.location.a
    public final void b(boolean z, BusinessLine businessLine) {
        businessLine.getClass();
        if (this.b == null) {
            Intrinsics.l("navigation");
            throw null;
        }
        dagger.a aVar = this.f48932c;
        if (aVar == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        Fragment fragment = this.f48931a;
        fragment.getClass();
        if (fragment.getF30397e() != null) {
            in.swiggy.android.utils.c.s(fragment, 145, false, false, businessLine, 64);
        }
    }
}
