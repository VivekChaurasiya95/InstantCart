package in.swiggy.android.tejas.commons.feature.listing.metadata.model;

import in.juspay.hyper.constants.LogCategory;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J5\u0010\r\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/metadata/model/HighPriorityMetaData;", "Ljava/io/Serializable;", LogCategory.CONTEXT, "", "", "extraParams", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getContext", "()Ljava/util/Map;", "getExtraParams", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HighPriorityMetaData implements Serializable {

    @NotNull
    private final Map<String, String> context;

    @NotNull
    private final Map<String, String> extraParams;

    public /* synthetic */ HighPriorityMetaData(Map map, Map map2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new LinkedHashMap() : map, (i2 & 2) != 0 ? new LinkedHashMap() : map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HighPriorityMetaData copy$default(HighPriorityMetaData highPriorityMetaData, Map map, Map map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = highPriorityMetaData.context;
        }
        if ((i2 & 2) != 0) {
            map2 = highPriorityMetaData.extraParams;
        }
        return highPriorityMetaData.copy(map, map2);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.context;
    }

    @NotNull
    public final Map<String, String> component2() {
        return this.extraParams;
    }

    @NotNull
    public final HighPriorityMetaData copy(@NotNull Map<String, String> context, @NotNull Map<String, String> extraParams) {
        context.getClass();
        extraParams.getClass();
        return new HighPriorityMetaData(context, extraParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HighPriorityMetaData)) {
            return false;
        }
        HighPriorityMetaData highPriorityMetaData = (HighPriorityMetaData) other;
        return Intrinsics.e(this.context, highPriorityMetaData.context) && Intrinsics.e(this.extraParams, highPriorityMetaData.extraParams);
    }

    @NotNull
    public final Map<String, String> getContext() {
        return this.context;
    }

    @NotNull
    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public int hashCode() {
        return this.extraParams.hashCode() + (this.context.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "HighPriorityMetaData(context=" + this.context + ", extraParams=" + this.extraParams + ")";
    }

    public HighPriorityMetaData(@NotNull Map<String, String> map, @NotNull Map<String, String> map2) {
        map.getClass();
        map2.getClass();
        this.context = map;
        this.extraParams = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HighPriorityMetaData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
