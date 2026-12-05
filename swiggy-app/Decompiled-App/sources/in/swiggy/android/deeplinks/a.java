package in.swiggy.android.deeplinks;

import android.net.Uri;
import com.bumptech.glide.d;
import com.facebook.appevents.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplink.interfaces.b;
import in.swiggy.android.discovery.datamanager.c;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.utils.e;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f41430a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f41431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f41432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f41433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IFeatureFlags f41434f;

    public a(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        this.f41430a = aVar;
        this.b = aVar2;
        this.f41431c = aVar3;
        this.f41432d = aVar4;
        this.f41433e = aVar5;
    }

    public static String a(boolean z, Uri uri) {
        String host;
        Uri uriA = e.a(e.a(Uri.parse("swiggy://discovery"), "screen_type", "collection"), "layout_type", VoucherItemKt.DINEOUT);
        if (z && (host = uri.getHost()) != null) {
            uriA = e.a(uriA, "sourceHost", host);
        }
        List<String> pathSegments = uri.getPathSegments();
        pathSegments.getClass();
        String str = (String) CollectionsKt.W(0, pathSegments);
        String queryParameter = uri.getQueryParameter("tags");
        if (queryParameter == null) {
            queryParameter = "";
        }
        Uri uriA2 = e.a(e.a(uriA, "collection_id", str), "tags", queryParameter);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str2 : queryParameterNames) {
            if (!z || !Intrinsics.e(str2, "sourceHost")) {
                uriA2 = e.a(uriA2, str2, uri.getQueryParameter(str2));
            }
        }
        String string = uriA2.toString();
        string.getClass();
        return string;
    }

    public static String d(Uri uri, String str) {
        Uri uriA = e.a(e.a(e.a(e.a(Uri.parse("swiggy://discovery"), "screen_type", "landing"), "layout_type", VoucherItemKt.DINEOUT), "has_its_own_bottom_bar", "true"), "activity_controlled_bottom_bar", "true");
        boolean zO = j.O(uri.getQueryParameter("disableLiteMode"), false);
        if (zO) {
            in.swiggy.android.mndutils.litemode.a.f57155a.c();
        }
        if (zO) {
            str = "true";
        }
        if (str != null) {
            uriA = e.a(uriA, "reload_home", str);
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str2 : queryParameterNames) {
            uriA = e.a(uriA, str2, uri.getQueryParameter(str2));
        }
        String string = uriA.toString();
        string.getClass();
        return string;
    }

    public final IFeatureFlags b() {
        IFeatureFlags iFeatureFlags = this.f41434f;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    public final String c(Uri uri) {
        String str;
        Uri uri2 = Uri.parse("swiggy://discovery");
        boolean zR = ((c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) this.f41430a.get())).r();
        String host = uri.getHost();
        if (host == null) {
            str = "";
        } else {
            int iHashCode = host.hashCode();
            if (iHashCode != -1311006409) {
                if (iHashCode == 1003590725 && host.equals("events_home")) {
                    if (in.swiggy.android.commons.utils.c.G(b(), zR, d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f41433e.get())).a()))) {
                        String string = uri.toString();
                        string.getClass();
                        return string;
                    }
                    str = "landing";
                } else {
                    str = "";
                }
            } else if (host.equals("collectionevents")) {
                str = "collection";
            } else {
                str = "";
            }
        }
        Uri uriA = e.a(e.a(uri2, "screen_type", str), "layout_type", "EVENTS");
        List<String> pathSegments = uri.getPathSegments();
        pathSegments.getClass();
        Uri uriA2 = e.a(uriA, "collection_id", (String) CollectionsKt.W(0, pathSegments));
        String queryParameter = uri.getQueryParameter("tags");
        Uri uriA3 = e.a(uriA2, "tags", queryParameter != null ? queryParameter : "");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str2 : queryParameterNames) {
            uriA3 = e.a(uriA3, str2, uri.getQueryParameter(str2));
        }
        String string2 = uriA3.toString();
        string2.getClass();
        return string2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String e(String str) {
        String host;
        str.getClass();
        if (d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f41433e.get())).a())) {
            ((in.swiggy.android.feature.dineoutShell.a) this.f41431c.get()).getClass();
            str = in.swiggy.android.feature.dineoutShell.a.a(str);
        }
        try {
            Uri uri = Uri.parse(str);
            if (!uri.isOpaque()) {
                boolean zF = f(str);
                dagger.a aVar = this.b;
                if (zF) {
                    ((in.swiggy.android.instamart.deeplink.a) aVar.get()).getClass();
                    return in.swiggy.android.instamart.deeplink.a.h(str);
                }
                if (((in.swiggy.android.instamart.deeplink.a) aVar.get()).d(str)) {
                    return ((in.swiggy.android.instamart.deeplink.a) aVar.get()).g(str);
                }
                String string = uri.toString();
                string.getClass();
                if (StringsKt.K(string, "swiggy://discovery", false) && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.GIFTING.getValue())) {
                    String string2 = e.a(Uri.parse(str), "has_its_own_bottom_bar", "true").toString();
                    string2.getClass();
                    return string2;
                }
                String queryParameter = uri.getQueryParameter("reloadHome");
                if (!str.equals("https://www.swiggy.com/swiggy-dineout") && !str.equals("https://www.swiggy.com/swiggy-diners")) {
                    ((in.swiggy.android.differentialapps.b) this.f41432d.get()).getClass();
                    if (Intrinsics.e(uri.getScheme(), "swiggydiners") && (host = uri.getHost()) != null) {
                        switch (host.hashCode()) {
                            case -1393132403:
                                if (!host.equals("voucherhome")) {
                                    break;
                                }
                                return a(true, uri);
                            case -1311006409:
                                if (host.equals("collectionevents")) {
                                    return c(uri);
                                }
                                break;
                            case 3208415:
                                if (host.equals("home")) {
                                    return d(uri, queryParameter);
                                }
                                break;
                            case 936212515:
                                if (!host.equals("collectionvouchers")) {
                                    break;
                                }
                                return a(true, uri);
                            case 947729892:
                                if (host.equals("collectiondetails")) {
                                    return a(false, uri);
                                }
                                break;
                            case 1003590725:
                                if (host.equals("events_home")) {
                                    return c(uri);
                                }
                                break;
                            case 1747047276:
                                if (!host.equals("couponshome")) {
                                    break;
                                }
                                return a(true, uri);
                            case 1818685425:
                                if (!host.equals("dinecashstorehome")) {
                                    break;
                                }
                                return a(true, uri);
                            default:
                                break;
                        }
                    }
                }
                return d(uri, queryParameter);
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public final boolean f(String str) {
        String path;
        String strX0;
        dagger.a aVar = this.f41430a;
        dagger.a aVar2 = this.b;
        ((in.swiggy.android.instamart.deeplink.a) aVar2.get()).getClass();
        if (!in.swiggy.android.instamart.deeplink.a.e(str)) {
            return false;
        }
        boolean zO = j.O(b().getValue("seo_pdp_kill_switch"), false);
        boolean zO2 = j.O(b().getValue("im_legacy_pdp_link_enabled"), true);
        boolean zC = androidx.compose.ui.unit.a.C("[^?]*stores/instamart/p/.+", str);
        boolean zC2 = androidx.compose.ui.unit.a.C("[^?]*/instamart/item/.+", str);
        boolean zC3 = androidx.compose.ui.unit.a.C("[^?]*instamart\\.in/p/.+", str);
        boolean zC4 = androidx.compose.ui.unit.a.C("[^?]*instamart\\.in/item/.+", str);
        boolean z = zO && zC;
        boolean z2 = zO2 && zC2;
        boolean z3 = zO && (zC3 || zC4);
        if (z || z2 || z3) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            if (host != null) {
                String lowerCase = host.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                boolean z4 = lowerCase.equals("instamart.in") || lowerCase.equals("www.instamart.in");
                String path2 = uri.getPath();
                boolean z5 = path2 == null || path2.length() == 0 || Intrinsics.e(uri.getPath(), RemoteSettings.FORWARD_SLASH_STRING);
                if (z4 && z5 && ((c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).y()) {
                    return false;
                }
            }
        } catch (Exception unused) {
        }
        if (((in.swiggy.android.instamart.deeplink.a) aVar2.get()).c(str)) {
            return false;
        }
        try {
            Uri uri2 = Uri.parse(str);
            String host2 = uri2.getHost();
            if (host2 != null) {
                String lowerCase2 = host2.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if ((lowerCase2.equals("www.swiggy.com") || lowerCase2.equals("swiggy.com")) && (path = uri2.getPath()) != null && (strX0 = StringsKt.x0(path, IOUtils.DIR_SEPARATOR_UNIX)) != null && strX0.equals("/instamart") && ((c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).y()) {
                    return false;
                }
            }
        } catch (Exception unused2) {
        }
        return true;
    }
}
