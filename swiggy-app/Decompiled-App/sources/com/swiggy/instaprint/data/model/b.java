package com.swiggy.instaprint.data.model;

import com.google.gson.annotations.SerializedName;
import in.juspay.airborne.ota.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/swiggy/instaprint/data/model/b;", "", "", "Lcom/swiggy/instaprint/data/model/a;", "a", "Ljava/util/List;", "getDocs", "()Ljava/util/List;", "docs", "", "b", "Z", "getThumbnailsRequired", "()Z", "thumbnailsRequired", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("docs")
    @NotNull
    private final List<a> docs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("thumbnailsRequired")
    private final boolean thumbnailsRequired;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.docs, bVar.docs) && this.thumbnailsRequired == bVar.thumbnailsRequired;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.thumbnailsRequired) + (this.docs.hashCode() * 31);
    }

    public final String toString() {
        return "InstaprintPrintPreview(docs=" + this.docs + ", thumbnailsRequired=" + this.thumbnailsRequired + ")";
    }
}
