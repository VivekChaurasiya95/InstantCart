package in.swiggy.android.dochatbot.model;

import kotlinx.serialization.g;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageType f45533a;

    public a(MessageType messageType) {
        messageType.getClass();
        this.f45533a = messageType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f45533a == ((a) obj).f45533a;
    }

    public final int hashCode() {
        return this.f45533a.hashCode();
    }

    public final String toString() {
        return "BotThinking(messageType=" + this.f45533a + ")";
    }
}
