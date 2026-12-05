package in.swiggy.android.tejas.feature.menu.cartreject.model;

import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final TextMessage primaryMessage;
    private final TextMessage secondaryMessage;

    public c(TextMessage textMessage, TextMessage textMessage2) {
        this.primaryMessage = textMessage;
        this.secondaryMessage = textMessage2;
    }

    public final TextMessage a() {
        return this.primaryMessage;
    }

    public final TextMessage b() {
        return this.secondaryMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.primaryMessage, cVar.primaryMessage) && Intrinsics.e(this.secondaryMessage, cVar.secondaryMessage);
    }

    public final int hashCode() {
        TextMessage textMessage = this.primaryMessage;
        int iHashCode = (textMessage == null ? 0 : textMessage.hashCode()) * 31;
        TextMessage textMessage2 = this.secondaryMessage;
        return iHashCode + (textMessage2 != null ? textMessage2.hashCode() : 0);
    }

    public final String toString() {
        return "PopUpMessage(primaryMessage=" + this.primaryMessage + ", secondaryMessage=" + this.secondaryMessage + ")";
    }

    public c() {
        this(null, null);
    }
}
