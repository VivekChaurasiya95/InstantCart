package coil.map;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import androidx.work.impl.model.p;
import coil.request.n;
import coil.util.h;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13290a;

    public /* synthetic */ a(int i2) {
        this.f13290a = i2;
    }

    public final Object a(Object obj, n nVar) throws PackageManager.NameNotFoundException {
        String authority;
        switch (this.f13290a) {
            case 0:
                Uri uri = (Uri) obj;
                if (h.d(uri)) {
                    return null;
                }
                String scheme = uri.getScheme();
                if (scheme != null && !scheme.equals("file")) {
                    return null;
                }
                String path = uri.getPath();
                if (!StringsKt.h0(path != null ? path : "", IOUtils.DIR_SEPARATOR_UNIX) || ((String) CollectionsKt.firstOrNull(uri.getPathSegments())) == null) {
                    return null;
                }
                String path2 = uri.getPath();
                path2.getClass();
                return new File(path2);
            case 1:
                return ((HttpUrl) obj).getUrl();
            case 2:
                int iIntValue = ((Number) obj).intValue();
                Context context = nVar.f13364a;
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) == null) {
                        return null;
                    }
                    Uri uri2 = Uri.parse("android.resource://" + ((Object) context.getPackageName()) + IOUtils.DIR_SEPARATOR_UNIX + iIntValue);
                    uri2.getClass();
                    return uri2;
                } catch (Resources.NotFoundException unused) {
                    return null;
                }
            case 3:
                Uri uri3 = (Uri) obj;
                if (!Intrinsics.e(uri3.getScheme(), "android.resource") || (authority = uri3.getAuthority()) == null || StringsKt.T(authority) || uri3.getPathSegments().size() != 2) {
                    return null;
                }
                String authority2 = uri3.getAuthority();
                String str = authority2 != null ? authority2 : "";
                Resources resourcesForApplication = nVar.f13364a.getPackageManager().getResourcesForApplication(str);
                List<String> pathSegments = uri3.getPathSegments();
                int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), str);
                if (identifier == 0) {
                    p.g(Intrinsics.i(uri3, "Invalid android.resource URI: "));
                    return null;
                }
                Uri uri4 = Uri.parse("android.resource://" + str + IOUtils.DIR_SEPARATOR_UNIX + identifier);
                uri4.getClass();
                return uri4;
            default:
                Uri uri5 = Uri.parse((String) obj);
                uri5.getClass();
                return uri5;
        }
    }
}
