package in.swiggy.android.discovery.utils.cache;

import android.net.Uri;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.GiftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1", f = "GiftingDiscoveryCacheManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class GiftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f43078a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f43079c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1(kotlin.coroutines.d dVar, h hVar, in.swiggy.koordinates.core.e eVar) {
        super(2, dVar);
        this.b = hVar;
        this.f43079c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        GiftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1 giftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1 = new GiftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1(dVar, this.b, this.f43079c);
        giftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1.f43078a = obj;
        return giftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingDiscoveryCacheManager$earlyFetchHomeResponse$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        String strT;
        Object failure;
        List<String> listPathSegments;
        h hVar = this.b;
        Lazy lazy = hVar.f43151i;
        d0 d0Var = (d0) this.f43078a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        try {
            HashMap mapR3 = h.R3(hVar, (String) lazy.getF87262a());
            String str = (String) lazy.getF87262a();
            str.getClass();
            if (x.x(str, "swiggy://", false)) {
                strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
            } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (x.x(str, "toing://", false)) {
                strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
            }
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
            if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                try {
                    int length = str.length();
                    int iQ = StringsKt.Q(str, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                        }
                        str.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrl != null) {
                httpUrl.getHost();
            }
            if (httpUrl != null) {
                httpUrl.query();
            }
            if (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null) {
                a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrl != null) {
                httpUrl.encodedPath();
            }
            String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("tags") : null;
            Object obj2 = "";
            String str2 = strQueryParameter == null ? "" : strQueryParameter;
            Map mapC = p0.c();
            HashMap map = new HashMap();
            String string = UUID.randomUUID().toString();
            boolean z = in.swiggy.android.vegmode.e.b.f87960a.getValue() == VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM;
            String str3 = (String) lazy.getF87262a();
            try {
                kotlin.k kVar = Result.b;
                failure = Uri.parse(str3).getQueryParameter("businessLine");
                if (failure == null) {
                    failure = "";
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (!(failure instanceof Result.Failure)) {
                obj2 = failure;
            }
            in.swiggy.android.tejas.feature.restaurant.model.d dVar = new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, mapC, map, null, false, string, str2, null, null, null, null, null, null, Boolean.valueOf(z), (String) obj2, mapR3, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -16229304, 15);
            w.e("DISCOVERY_CACHING", "gifting api call triggered: " + System.currentTimeMillis());
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.s("preload");
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.m(kotlinx.coroutines.n.e(d0Var, null, null, new GiftingDiscoveryCacheManager$earlyFetchHomeResponse$1$1(hVar, this.f43079c, dVar, null), 3));
        } catch (Exception e2) {
            if (d0Var.getClass().isAnonymousClass()) {
                name = d0Var.getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = d0Var.getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, new Throwable(String.valueOf(e2.getMessage())));
            StringBuilder sbO = androidx.compose.ui.unit.a.o(System.currentTimeMillis(), "gifting api call failed:", e2.getMessage(), ", ");
            sbO.append("}");
            w.e("DISCOVERY_CACHING", sbO.toString());
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.a();
        }
        return Unit.f87273a;
    }
}
