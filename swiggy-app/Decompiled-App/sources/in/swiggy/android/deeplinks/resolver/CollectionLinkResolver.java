package in.swiggy.android.deeplinks.resolver;

import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.deeplinks.resolver.interfaces.ICollectionLinkResolver;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/CollectionLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ICollectionLinkResolver;", "<init>", "()V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Lin/swiggy/android/commons/utils/g0;", "uri", "isWebCollection", "(Lin/swiggy/android/commons/utils/g0;)Z", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionLinkResolver implements ICollectionLinkResolver {
    public static final int $stable = 0;

    public final boolean isWebCollection(@NotNull g0 uri) {
        uri.getClass();
        ArrayList arrayList = uri.f31973d;
        String string = StringsKt.u0((String) arrayList.get(0)).toString();
        return (androidx.transition.h.N(string) && Intrinsics.e(string, in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d.COLLECTION_PAGE_XP_KEY)) && (arrayList.size() > 1 && androidx.transition.h.N(StringsKt.u0((String) arrayList.get(1)).toString()));
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString == null) {
            return false;
        }
        g0 g0Var = new g0(deepLinkString);
        String str = g0Var.f31972c;
        if (com.bumptech.glide.d.a0(str)) {
            return false;
        }
        if (Intrinsics.e(str, CTAData.TYPE_FAVORITES) || Intrinsics.e(str, CTAData.TYPE_HIDDEN)) {
            return true;
        }
        HttpUrl httpUrl = g0Var.b;
        return ((Intrinsics.e(str, "collection") || Intrinsics.e(str, "collectionV2")) && androidx.transition.h.N(httpUrl != null ? httpUrl.queryParameter("collection_id") : null)) || isWebCollection(g0Var);
    }
}
