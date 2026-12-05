package in.swiggy.android.tejas.feature.listing;

import com.swiggy.gandalf.widgets.v2.GroupedCard;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final GroupedCard groupedCard;

    @NotNull
    private final String requestId;

    @NotNull
    private final String source;

    public c(String str, String str2, GroupedCard groupedCard) {
        str.getClass();
        str2.getClass();
        groupedCard.getClass();
        this.requestId = str;
        this.source = str2;
        this.groupedCard = groupedCard;
    }

    public final GroupedCard a() {
        return this.groupedCard;
    }

    public final String b() {
        return this.requestId;
    }

    public final String c() {
        return this.source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.requestId, cVar.requestId) && Intrinsics.e(this.source, cVar.source) && Intrinsics.e(this.groupedCard, cVar.groupedCard);
    }

    public final int hashCode() {
        return this.groupedCard.hashCode() + w.b(this.requestId.hashCode() * 31, 31, this.source);
    }

    public final String toString() {
        String str = this.requestId;
        String str2 = this.source;
        GroupedCard groupedCard = this.groupedCard;
        StringBuilder sbW = w.w("GroupedCardResponse(requestId=", str, ", source=", str2, ", groupedCard=");
        sbW.append(groupedCard);
        sbW.append(")");
        return sbW.toString();
    }
}
