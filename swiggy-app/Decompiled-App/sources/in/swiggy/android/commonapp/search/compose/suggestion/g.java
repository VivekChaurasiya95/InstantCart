package in.swiggy.android.commonapp.search.compose.suggestion;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f31775a;
    public final in.swiggy.android.searchcommons.emoji.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f31776c;

    public g(IFeatureFlags iFeatureFlags, in.swiggy.android.searchcommons.emoji.a aVar) {
        iFeatureFlags.getClass();
        this.f31775a = iFeatureFlags;
        this.b = aVar;
        this.f31776c = LazyKt.lazy(new e(this, 1));
    }

    public final boolean a(String str) {
        int length;
        str.getClass();
        in.swiggy.android.searchcommons.emoji.a aVar = this.b;
        if (aVar != null) {
            str.getClass();
            length = aVar.a(str, false).length();
        } else {
            length = str.length();
        }
        return length >= ((Number) this.f31776c.getF87262a()).intValue();
    }
}
