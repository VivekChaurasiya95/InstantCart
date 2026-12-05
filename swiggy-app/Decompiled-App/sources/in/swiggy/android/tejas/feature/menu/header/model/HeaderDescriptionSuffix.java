package in.swiggy.android.tejas.feature.menu.header.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/header/model/HeaderDescriptionSuffix;", "Ljava/io/Serializable;", "", "displayText", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "offerIds", "Ljava/util/List;", "b", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HeaderDescriptionSuffix implements Serializable {
    private final String displayText;
    private final List<String> offerIds;

    public HeaderDescriptionSuffix(String str, ArrayList arrayList) {
        this.displayText = str;
        this.offerIds = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getOfferIds() {
        return this.offerIds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderDescriptionSuffix)) {
            return false;
        }
        HeaderDescriptionSuffix headerDescriptionSuffix = (HeaderDescriptionSuffix) obj;
        return Intrinsics.e(this.displayText, headerDescriptionSuffix.displayText) && Intrinsics.e(this.offerIds, headerDescriptionSuffix.offerIds);
    }

    public final int hashCode() {
        String str = this.displayText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.offerIds;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return androidx.activity.a.j("HeaderDescriptionSuffix(displayText=", this.displayText, ", offerIds=", this.offerIds, ")");
    }

    public HeaderDescriptionSuffix() {
        this(null, null);
    }
}
