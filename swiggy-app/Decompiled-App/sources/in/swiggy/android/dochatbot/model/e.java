package in.swiggy.android.dochatbot.model;

import kotlinx.serialization.g;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45539a;
    public final MessageType b;

    public e(String str, MessageType messageType) {
        messageType.getClass();
        this.f45539a = str;
        this.b = messageType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f45539a.equals(eVar.f45539a) && this.b == eVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45539a.hashCode() * 31);
    }

    public final String toString() {
        return "BotTextItem(text=" + this.f45539a + ", messageType=" + this.b + ")";
    }
}
