package in.swiggy.android.tejas.commons.feature.listing.metadata.model;

import com.payu.threedsbase.constants.APIConstants;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/RequestContextMetadata;", "Ljava/io/Serializable;", "requestId", "", "requestSource", APIConstants.PAYMENT_API_META_DATA, "", "highPriorityMetaData", "Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/HighPriorityMetaData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/HighPriorityMetaData;)V", "getRequestId", "()Ljava/lang/String;", "getRequestSource", "getMetaData", "()Ljava/util/Map;", "getHighPriorityMetaData", "()Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/HighPriorityMetaData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RequestContextMetadata implements Serializable {

    @NotNull
    private final HighPriorityMetaData highPriorityMetaData;

    @NotNull
    private final Map<String, String> metaData;

    @NotNull
    private final String requestId;
    private final String requestSource;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RequestContextMetadata(String str, String str2, Map map, HighPriorityMetaData highPriorityMetaData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? new LinkedHashMap() : map, (i2 & 8) != 0 ? new HighPriorityMetaData(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : highPriorityMetaData);
    }

    @NotNull
    public final HighPriorityMetaData getHighPriorityMetaData() {
        return this.highPriorityMetaData;
    }

    @NotNull
    public final Map<String, String> getMetaData() {
        return this.metaData;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRequestSource() {
        return this.requestSource;
    }

    public RequestContextMetadata(@NotNull String str, String str2, @NotNull Map<String, String> map, @NotNull HighPriorityMetaData highPriorityMetaData) {
        str.getClass();
        map.getClass();
        highPriorityMetaData.getClass();
        this.requestId = str;
        this.requestSource = str2;
        this.metaData = map;
        this.highPriorityMetaData = highPriorityMetaData;
    }
}
