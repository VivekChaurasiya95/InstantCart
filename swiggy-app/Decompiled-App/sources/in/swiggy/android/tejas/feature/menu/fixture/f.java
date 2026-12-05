package in.swiggy.android.tejas.feature.menu.fixture;

import androidx.camera.camera2.internal.l;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.payload.AbstractFileStore;
import in.swiggy.android.tejas.feature.menu.IMenuListingAPI;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.tejas.feature.menu.search.PostableSearchRequest;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements IMenuListingAPI {

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;
    private volatile b crossSellFixture;

    @NotNull
    private final d fixtureSource;

    @NotNull
    private final Lazy realApi$delegate;

    @NotNull
    private final Retrofit retrofit;

    public f(Retrofit retrofit, d dVar, in.swiggy.android.commons.utils.a aVar) {
        retrofit.getClass();
        aVar.getClass();
        this.retrofit = retrofit;
        this.fixtureSource = dVar;
        this.appBuildDetails = aVar;
        this.realApi$delegate = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 13));
    }

    public static IMenuListingAPI a(f fVar) {
        return (IMenuListingAPI) fVar.retrofit.create(IMenuListingAPI.class);
    }

    public final IMenuListingAPI b() {
        Object f87262a = this.realApi$delegate.getF87262a();
        f87262a.getClass();
        return (IMenuListingAPI) f87262a;
    }

    @Override // in.swiggy.android.tejas.feature.menu.IMenuListingAPI
    public final Object getCrossSellItems(String str, double d2, double d3, String str2, Object obj, kotlin.coroutines.d dVar) {
        b bVar = this.crossSellFixture;
        if (!((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).f() || bVar == null) {
            return b().getCrossSellItems(str, d2, d3, str2, obj, dVar);
        }
        Response responseSuccess = Response.success(this.fixtureSource.a(bVar));
        responseSuccess.getClass();
        return responseSuccess;
    }

    @Override // in.swiggy.android.tejas.feature.menu.IMenuListingAPI
    public final Object getCrossSellJsonItems(String str, double d2, double d3, String str2, Object obj, kotlin.coroutines.d dVar) {
        b bVar = this.crossSellFixture;
        if (!((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).f() || bVar == null) {
            return b().getCrossSellJsonItems(str, d2, d3, str2, obj, dVar);
        }
        Response responseSuccess = Response.success(this.fixtureSource.a(bVar));
        responseSuccess.getClass();
        return responseSuccess;
    }

    @Override // in.swiggy.android.tejas.feature.menu.IMenuListingAPI
    public final Object getDynamicMenuListing(String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, boolean z2, Map map, kotlin.coroutines.d dVar) {
        return b().getDynamicMenuListing(str, z, d2, d3, str2, postableMenuRequest, z2, map, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    @Override // in.swiggy.android.tejas.feature.menu.IMenuListingAPI
    public final Object getMenuListing(String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, Map map, kotlin.coroutines.d dVar) {
        String string;
        b bVar;
        String string2;
        String string3;
        b.Companion.getClass();
        map.getClass();
        String str3 = (String) map.get(b.HEADER_FIXTURE_FILE);
        b bVar2 = null;
        if (str3 == null || (string = StringsKt.u0(str3).toString()) == null || StringsKt.T(string)) {
            string = null;
        }
        if (string != null) {
            a.a(string);
            bVar = new b(string);
        } else {
            String str4 = (String) map.get(b.HEADER_FIXTURE_ID);
            if (str4 == null || (string2 = StringsKt.u0(str4).toString()) == null) {
                bVar = null;
            } else {
                if (StringsKt.T(string2)) {
                    string2 = null;
                }
                if (string2 != null) {
                    String strM = com.airbnb.lottie.compose.a.m("[^A-Za-z0-9_.-]", string2, "_");
                    if (StringsKt.T(strM) || StringsKt.K(strM, "..", false)) {
                        kotlinx.io.a.q("Unsafe menu comparison fixture id: ".concat(string2));
                        return null;
                    }
                    bVar = new b(l.q("menu-comparison/", strM, RemoteSettings.FORWARD_SLASH_STRING, strM, AbstractFileStore.FILE_SUFFIX));
                } else {
                    bVar = null;
                }
            }
        }
        String str5 = (String) map.get(b.HEADER_CROSS_SELL_FIXTURE_FILE);
        if (str5 != null && (string3 = StringsKt.u0(str5).toString()) != null) {
            if (StringsKt.T(string3)) {
                string3 = null;
            }
            if (string3 != null) {
                a.a(string3);
                bVar2 = new b(string3);
            }
        }
        this.crossSellFixture = bVar2;
        if (!((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).f() || bVar == null) {
            return b().getMenuListing(str, z, d2, d3, str2, postableMenuRequest, map, dVar);
        }
        Response responseSuccess = Response.success(this.fixtureSource.a(bVar));
        responseSuccess.getClass();
        return responseSuccess;
    }

    @Override // in.swiggy.android.tejas.feature.menu.IMenuListingAPI
    public final Object getResolveMenuListing(String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, kotlin.coroutines.d dVar) {
        return b().getResolveMenuListing(str, z, d2, d3, str2, postableMenuRequest, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.menu.IMenuListingAPI
    public final Object getSearchJsonListing(PostableSearchRequest postableSearchRequest, double d2, double d3, String str, kotlin.coroutines.d dVar) {
        return b().getSearchJsonListing(postableSearchRequest, d2, d3, str, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.menu.IMenuListingAPI
    public final Object getSearchListing(PostableSearchRequest postableSearchRequest, double d2, double d3, String str, kotlin.coroutines.d dVar) {
        return b().getSearchListing(postableSearchRequest, d2, d3, str, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.menu.IMenuListingAPI
    public final Object getStaticMenuListing(String str, boolean z, double d2, double d3, String str2, Map map, kotlin.coroutines.d dVar) {
        return b().getStaticMenuListing(str, z, d2, d3, str2, map, dVar);
    }
}
