package in.swiggy.android.dochatbot.model;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45534a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MessageType f45535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f45536d;

    public b(String str, String str2, MessageType messageType, List list) {
        str2.getClass();
        messageType.getClass();
        list.getClass();
        this.f45534a = str;
        this.b = str2;
        this.f45535c = messageType;
        this.f45536d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f45534a.equals(bVar.f45534a) && Intrinsics.e(this.b, bVar.b) && this.f45535c == bVar.f45535c && Intrinsics.e(this.f45536d, bVar.f45536d);
    }

    public final int hashCode() {
        return this.f45536d.hashCode() + ((this.f45535c.hashCode() + w.b(this.f45534a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BotTyping(text=", this.f45534a, ", imageId=", this.b, ", messageType=");
        sbW.append(this.f45535c);
        sbW.append(", sourceImageId=");
        sbW.append(this.f45536d);
        sbW.append(")");
        return sbW.toString();
    }
}
