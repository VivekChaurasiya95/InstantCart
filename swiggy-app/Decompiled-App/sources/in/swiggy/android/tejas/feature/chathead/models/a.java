package in.swiggy.android.tejas.feature.chathead.models;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/chathead/models/a;", "", "Lin/swiggy/android/tejas/feature/chathead/models/d;", "meta", "Lin/swiggy/android/tejas/feature/chathead/models/d;", "b", "()Lin/swiggy/android/tejas/feature/chathead/models/d;", "", "Lin/swiggy/android/tejas/feature/chathead/models/c;", "conversations", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("conversations")
    private final List<c> conversations;

    @SerializedName("meta")
    private final d meta;

    public a() {
        ArrayList arrayList = new ArrayList();
        this.meta = null;
        this.conversations = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getConversations() {
        return this.conversations;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getMeta() {
        return this.meta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.meta, aVar.meta) && Intrinsics.e(this.conversations, aVar.conversations);
    }

    public final int hashCode() {
        d dVar = this.meta;
        int iHashCode = (dVar == null ? 0 : dVar.hashCode()) * 31;
        List<c> list = this.conversations;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "Aggregation(meta=" + this.meta + ", conversations=" + this.conversations + ")";
    }
}
