package in.swiggy.android.listingkit.utils;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"in/swiggy/android/listingkit/utils/InstamartAssetExtensionReporter$AssetType", "", "Lin/swiggy/android/listingkit/utils/InstamartAssetExtensionReporter$AssetType;", "", "", "supportedExtensions", "<init>", "(Ljava/lang/String;ILjava/util/Set;)V", "Ljava/util/Set;", "getSupportedExtensions$listing_kit", "()Ljava/util/Set;", "IMAGE", "LOTTIE", "VIDEO", "listing-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum InstamartAssetExtensionReporter$AssetType {
    IMAGE(x.U(new String[]{"jpeg", "jpg", "png", "avif", "webp", "svg"})),
    LOTTIE(x.U(new String[]{"lottie", "json"})),
    VIDEO(x.U(new String[]{"mp4", "webm", "m3u8"}));

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final Set<String> supportedExtensions;

    InstamartAssetExtensionReporter$AssetType(Set set) {
        this.supportedExtensions = set;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final Set<String> getSupportedExtensions$listing_kit() {
        return this.supportedExtensions;
    }
}
