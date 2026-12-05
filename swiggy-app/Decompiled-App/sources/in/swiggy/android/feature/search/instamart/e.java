package in.swiggy.android.feature.search.instamart;

import android.content.SharedPreferences;
import in.swiggy.android.fragmentservices.impl.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50391a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f50391a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50391a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                SharedPreferences sharedPreferences = fVar.f50395e;
                if (sharedPreferences != null) {
                    String string = sharedPreferences.getString("android_im_modular_search_url", "https://stores.swiggy.com/instamart/search?custom_back=true&globalSearch=true");
                    return string == null ? "" : string;
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            case 1:
                in.swiggy.android.base.services.uicomponent.a aVar = ((l) fVar.f50392a).f51574e;
                if (aVar instanceof in.swiggy.android.searchpagecommons.modular.a) {
                    return (in.swiggy.android.searchpagecommons.modular.a) aVar;
                }
                return null;
            default:
                return Boolean.valueOf(fVar.d());
        }
    }
}
