package in.swiggy.android.searchresults;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchcommons.tabs.n f63956a;
    public final SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IFeatureFlags f63957c;

    public c(in.swiggy.android.searchcommons.tabs.n nVar, SearchEntryPoint searchEntryPoint) {
        nVar.getClass();
        this.f63956a = nVar;
        this.b = searchEntryPoint;
    }

    public final boolean a() {
        return this.b == SearchEntryPoint.INSTAMART && (this.f63956a.F instanceof in.swiggy.android.searchcommons.tabs.g) && b();
    }

    public final boolean b() {
        IFeatureFlags iFeatureFlags = this.f63957c;
        if (iFeatureFlags != null) {
            return com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_im_search_browsable"), com.facebook.appevents.j.O("true", false));
        }
        Intrinsics.l("featureFlags");
        throw null;
    }
}
