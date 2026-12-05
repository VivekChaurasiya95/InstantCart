package in.swiggy.kmm.asseturlbuilder.assettransformers;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/kmm/asseturlbuilder/assettransformers/AssetProvider;", "", "(Ljava/lang/String;I)V", "CLOUDINARY", "asseturlbuilder_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum AssetProvider {
    CLOUDINARY;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
