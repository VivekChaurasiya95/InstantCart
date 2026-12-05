package in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel;

import com.swiggy.gandalf.widgets.v2.CardList;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final CardList cardList;

    @NotNull
    private final String requestId;

    @NotNull
    private final String source;

    public e(String str, String str2, CardList cardList) {
        str.getClass();
        str2.getClass();
        cardList.getClass();
        this.requestId = str;
        this.source = str2;
        this.cardList = cardList;
    }

    public final CardList a() {
        return this.cardList;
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
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.requestId, eVar.requestId) && Intrinsics.e(this.source, eVar.source) && Intrinsics.e(this.cardList, eVar.cardList);
    }

    public final int hashCode() {
        return this.cardList.hashCode() + w.b(this.requestId.hashCode() * 31, 31, this.source);
    }

    public final String toString() {
        String str = this.requestId;
        String str2 = this.source;
        CardList cardList = this.cardList;
        StringBuilder sbW = w.w("ClusterWidgetResponse(requestId=", str, ", source=", str2, ", cardList=");
        sbW.append(cardList);
        sbW.append(")");
        return sbW.toString();
    }
}
