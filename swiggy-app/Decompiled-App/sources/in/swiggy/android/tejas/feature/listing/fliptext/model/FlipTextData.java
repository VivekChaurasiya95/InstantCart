package in.swiggy.android.tejas.feature.listing.fliptext.model;

import in.swiggy.android.tejas.feature.home.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/fliptext/model/FlipTextData;", "Ljava/io/Serializable;", "", "creativeId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/home/b;", "cardMessages", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FlipTextData implements Serializable {

    @NotNull
    private final List<b> cardMessages;

    @NotNull
    private final String creativeId;

    public FlipTextData(String str, ArrayList arrayList) {
        str.getClass();
        this.creativeId = str;
        this.cardMessages = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCardMessages() {
        return this.cardMessages;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlipTextData)) {
            return false;
        }
        FlipTextData flipTextData = (FlipTextData) obj;
        return Intrinsics.e(this.creativeId, flipTextData.creativeId) && Intrinsics.e(this.cardMessages, flipTextData.cardMessages);
    }

    public final int hashCode() {
        return this.cardMessages.hashCode() + (this.creativeId.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("FlipTextData(creativeId=", this.creativeId, ", cardMessages=", this.cardMessages, ")");
    }
}
