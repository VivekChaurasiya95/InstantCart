package in.swiggy.android.pagination.viewmodels;

import android.graphics.drawable.Drawable;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.dls.q;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.landingkit.viewmodels.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61625a;
    public final Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f61626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f61627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f61628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61629f;

    public e(final in.swiggy.android.commons.utils.contextservice.c cVar, int i2, k kVar, String str, Integer num, final dagger.a aVar, IFeatureFlags iFeatureFlags, int i3, BusinessLine businessLine) {
        in.swiggy.android.pagination.models.c cVar2;
        String str2;
        String str3;
        cVar.getClass();
        aVar.getClass();
        businessLine.getClass();
        this.f61625a = i2;
        this.b = kVar.f(num != null ? num.intValue() : in.swiggy.android.pagination.e.ic_listing_footer);
        this.f61626c = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(kVar, 5));
        final int i4 = 0;
        this.f61627d = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.pagination.viewmodels.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar;
                dagger.a aVar2 = aVar;
                switch (i5) {
                    case 0:
                        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a();
                        appTypeA.getClass();
                        cVar3.getClass();
                        return Integer.valueOf(c.f61622a[appTypeA.ordinal()] == 1 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar3).b.d() : 0);
                    default:
                        AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a();
                        appTypeA2.getClass();
                        cVar3.getClass();
                        return Integer.valueOf(c.f61622a[appTypeA2.ordinal()] == 1 ? (int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar3).b.d()) * 1.05d) : 0);
                }
            }
        });
        final int i5 = 1;
        this.f61628e = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.pagination.viewmodels.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar;
                dagger.a aVar2 = aVar;
                switch (i6) {
                    case 0:
                        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a();
                        appTypeA.getClass();
                        cVar3.getClass();
                        return Integer.valueOf(c.f61622a[appTypeA.ordinal()] == 1 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar3).b.d() : 0);
                    default:
                        AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get())).a();
                        appTypeA2.getClass();
                        cVar3.getClass();
                        return Integer.valueOf(c.f61622a[appTypeA2.ordinal()] == 1 ? (int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar3).b.d()) * 1.05d) : 0);
                }
            }
        });
        String str4 = null;
        if (i3 != 0) {
            try {
                String value = iFeatureFlags.getValue("android_footer_urls");
                value = value == null ? "{\"gourmet_dark\": \"Live%20it%20up/dark%203.png\", \"dineout\": \"dineout/new_home/do_live_it_up3.png\"}" : value;
                try {
                    r rVar = t.f32023a;
                    rVar.getClass();
                    cVar2 = (in.swiggy.android.pagination.models.c) rVar.b(value, in.swiggy.android.pagination.models.c.Companion.serializer());
                } catch (Exception unused) {
                    cVar2 = new in.swiggy.android.pagination.models.c();
                }
                if (businessLine == BusinessLine.Dineout) {
                    str2 = cVar2.b;
                } else {
                    str2 = i3 == q.Theme_Swiggy_Storefront_Gourmet_Dark ? cVar2.f61618a : null;
                }
                if (str2 != null && !StringsKt.T(str2)) {
                    str4 = str2;
                }
            } catch (Exception unused2) {
            }
        }
        BusinessLine businessLine2 = BusinessLine.Dineout;
        BusinessLine businessLine3 = (businessLine != businessLine2 || str4 == null) ? BusinessLine.Food : businessLine2;
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a();
        appTypeA.getClass();
        int[] iArr = c.f61622a;
        int iD = iArr[appTypeA.ordinal()] == 1 ? (int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d()) * 1.05d) : 0;
        int iD2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
        if (str4 == null) {
            AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a();
            appTypeA2.getClass();
            str3 = iArr[appTypeA2.ordinal()] == 1 ? "Toing/home%20pageft.png?updatedAt=1768297847353" : str;
        } else {
            str3 = str4;
        }
        this.f61629f = in.swiggy.android.commons.utils.contextservice.c.l(cVar, iD, iD2, str3, businessLine3, 48);
    }
}
