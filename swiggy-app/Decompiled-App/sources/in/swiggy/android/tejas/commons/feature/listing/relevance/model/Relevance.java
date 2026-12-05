package in.swiggy.android.tejas.commons.feature.listing.relevance.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/relevance/model/Relevance;", "Ljava/io/Serializable;", "type", "Lin/swiggy/android/tejas/commons/feature/listing/relevance/model/RelevanceType;", "sectionId", "", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/relevance/model/RelevanceType;Ljava/lang/String;)V", "getType", "()Lin/swiggy/android/tejas/commons/feature/listing/relevance/model/RelevanceType;", "getSectionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Relevance implements Serializable {
    private final String sectionId;

    @NotNull
    private final RelevanceType type;

    public Relevance(@NotNull RelevanceType relevanceType, String str) {
        relevanceType.getClass();
        this.type = relevanceType;
        this.sectionId = str;
    }

    public static /* synthetic */ Relevance copy$default(Relevance relevance, RelevanceType relevanceType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            relevanceType = relevance.type;
        }
        if ((i2 & 2) != 0) {
            str = relevance.sectionId;
        }
        return relevance.copy(relevanceType, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RelevanceType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSectionId() {
        return this.sectionId;
    }

    @NotNull
    public final Relevance copy(@NotNull RelevanceType type, String sectionId) {
        type.getClass();
        return new Relevance(type, sectionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Relevance)) {
            return false;
        }
        Relevance relevance = (Relevance) other;
        return this.type == relevance.type && Intrinsics.e(this.sectionId, relevance.sectionId);
    }

    public final String getSectionId() {
        return this.sectionId;
    }

    @NotNull
    public final RelevanceType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.sectionId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "Relevance(type=" + this.type + ", sectionId=" + this.sectionId + ")";
    }

    public /* synthetic */ Relevance(RelevanceType relevanceType, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(relevanceType, (i2 & 2) != 0 ? null : str);
    }
}
