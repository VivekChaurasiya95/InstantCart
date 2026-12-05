package in.swiggy.android.discovery.services;

import android.net.Uri;
import java.util.HashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f42426a;
    public final /* synthetic */ HashMap b;

    public /* synthetic */ t(y yVar, HashMap map) {
        this.f42426a = yVar;
        this.b = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object failure;
        String string;
        String str = (String) obj;
        str.getClass();
        if (str.length() > 0) {
            if (StringsKt.T(str)) {
                string = "swiggy://stores/instamart/loader";
            } else {
                try {
                    kotlin.k kVar = Result.b;
                    failure = Uri.decode(str);
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Object obj2 = str;
                if (!(failure instanceof Result.Failure)) {
                    obj2 = failure;
                }
                string = new Uri.Builder().scheme("swiggy").authority("stores").path("/instamart/loader").appendQueryParameter("redirect_url", (String) obj2).build().toString();
                string.getClass();
            }
            Uri uri = Uri.parse(string);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.getClass();
            in.swiggy.android.feature.home.bookinghud.f.k(builderBuildUpon, uri, "addToBackStack", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            String string2 = builderBuildUpon.build().toString();
            string2.getClass();
            a aVar = this.f42426a.f42432a.g1;
            if (aVar == null) {
                Intrinsics.l("clickNavigatorService");
                throw null;
            }
            aVar.c(string2, kotlin.collections.a0.e(this.b), null);
        }
        return Unit.f87273a;
    }
}
