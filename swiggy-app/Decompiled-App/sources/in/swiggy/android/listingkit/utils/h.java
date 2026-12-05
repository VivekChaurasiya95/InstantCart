package in.swiggy.android.listingkit.utils;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f55480a;

    public h(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f55480a = bVar;
    }

    public static String c(String str) {
        if (str == null || StringsKt.T(str) || str.equals("null")) {
            return null;
        }
        return str;
    }

    public final void a(BusinessLine businessLine, String str, String str2, String str3, InstamartAssetExtensionReporter$AssetType instamartAssetExtensionReporter$AssetType, String str4) {
        String strC;
        businessLine.getClass();
        instamartAssetExtensionReporter$AssetType.getClass();
        if (businessLine == BusinessLine.Instamart && (strC = c(str3)) != null) {
            String strN0 = StringsKt.n0(StringsKt.n0(strC, '?'), '#');
            String strK0 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, strN0, strN0), "");
            Locale locale = Locale.ROOT;
            locale.getClass();
            String lowerCase = strK0.toLowerCase(locale);
            lowerCase.getClass();
            if (lowerCase.length() <= 0 || instamartAssetExtensionReporter$AssetType.getSupportedExtensions$listing_kit().contains(lowerCase)) {
                return;
            }
            try {
                kotlin.k kVar = Result.b;
                in.swiggy.android.analytics.newrelic.b bVar = this.f55480a;
                MapBuilder mapBuilder = new MapBuilder();
                String strC2 = c(str);
                String str5 = "-";
                if (strC2 == null) {
                    strC2 = "-";
                }
                mapBuilder.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strC2);
                String strC3 = c(str2);
                if (strC3 != null) {
                    str5 = strC3;
                }
                mapBuilder.put("banner_id", str5);
                mapBuilder.put("asset_id", strC);
                mapBuilder.put("asset_type", instamartAssetExtensionReporter$AssetType.name());
                String strC4 = c(str4);
                if (strC4 != null) {
                    mapBuilder.put("slot", strC4);
                }
                bVar.h("instamart_widget_asset_extension_invalid", mapBuilder.b());
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
    }

    public final void b(BusinessLine businessLine, String str, Iterable iterable, String str2) {
        businessLine.getClass();
        iterable.getClass();
        try {
            kotlin.k kVar = Result.b;
            HashSet hashSet = new HashSet();
            ArrayList<g> arrayList = new ArrayList();
            for (Object obj : iterable) {
                g gVar = (g) obj;
                String str3 = gVar.f55477a;
                InstamartAssetExtensionReporter$AssetType instamartAssetExtensionReporter$AssetType = gVar.b;
                String str4 = gVar.f55478c;
                if (str4 == null) {
                    str4 = str2;
                }
                if (hashSet.add(a0.j(str3, instamartAssetExtensionReporter$AssetType, str4, gVar.f55479d))) {
                    arrayList.add(obj);
                }
            }
            for (g gVar2 : arrayList) {
                String str5 = gVar2.f55478c;
                h hVar = this;
                BusinessLine businessLine2 = businessLine;
                String str6 = str;
                hVar.a(businessLine2, str6, str5 == null ? str2 : str5, gVar2.f55477a, gVar2.b, gVar2.f55479d);
                this = hVar;
                businessLine = businessLine2;
                str = str6;
            }
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            new Result.Failure(th);
        }
    }
}
