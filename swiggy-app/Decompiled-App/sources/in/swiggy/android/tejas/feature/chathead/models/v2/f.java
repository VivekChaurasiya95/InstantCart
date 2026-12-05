package in.swiggy.android.tejas.feature.chathead.models.v2;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e(0);
    private final String avatarUrl;
    private final String conversationId;
    private final String deepLink;
    private final String description;
    private final g lastMessage;
    private final String messagePriority;
    private final String orderType;
    private final String title;
    private final Integer unreadCount;

    public /* synthetic */ f(int i2, String str, String str2, String str3, String str4, g gVar, String str5, Integer num, String str6, String str7) {
        if (255 != (i2 & 255)) {
            a2.b(i2, 255, d.INSTANCE.getDescriptor());
            throw null;
        }
        this.avatarUrl = str;
        this.conversationId = str2;
        this.deepLink = str3;
        this.description = str4;
        this.lastMessage = gVar;
        this.title = str5;
        this.unreadCount = num;
        this.orderType = str6;
        if ((i2 & 256) == 0) {
            this.messagePriority = null;
        } else {
            this.messagePriority = str7;
        }
    }

    public static f a(f fVar) {
        return new f(fVar.avatarUrl, fVar.conversationId, fVar.deepLink, fVar.description, fVar.lastMessage, fVar.title, fVar.orderType, fVar.messagePriority);
    }

    public static final /* synthetic */ void k(f fVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, fVar.avatarUrl);
        bVar.i(serialDescriptor, 1, z1Var, fVar.conversationId);
        bVar.i(serialDescriptor, 2, z1Var, fVar.deepLink);
        bVar.i(serialDescriptor, 3, z1Var, fVar.description);
        bVar.i(serialDescriptor, 4, g.a.INSTANCE, fVar.lastMessage);
        bVar.i(serialDescriptor, 5, z1Var, fVar.title);
        bVar.i(serialDescriptor, 6, o0.f88561a, fVar.unreadCount);
        bVar.i(serialDescriptor, 7, z1Var, fVar.orderType);
        if (!bVar.o(serialDescriptor) && fVar.messagePriority == null) {
            return;
        }
        bVar.i(serialDescriptor, 8, z1Var, fVar.messagePriority);
    }

    public final String b() {
        return this.avatarUrl;
    }

    public final String c() {
        return this.conversationId;
    }

    public final String d() {
        return this.deepLink;
    }

    public final String e() {
        return this.description;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.avatarUrl, fVar.avatarUrl) && Intrinsics.e(this.conversationId, fVar.conversationId) && Intrinsics.e(this.deepLink, fVar.deepLink) && Intrinsics.e(this.description, fVar.description) && Intrinsics.e(this.lastMessage, fVar.lastMessage) && Intrinsics.e(this.title, fVar.title) && Intrinsics.e(this.unreadCount, fVar.unreadCount) && Intrinsics.e(this.orderType, fVar.orderType) && Intrinsics.e(this.messagePriority, fVar.messagePriority);
    }

    public final g f() {
        return this.lastMessage;
    }

    public final String g() {
        return this.messagePriority;
    }

    public final String h() {
        return this.orderType;
    }

    public final int hashCode() {
        String str = this.avatarUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.conversationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deepLink;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        g gVar = this.lastMessage;
        int iHashCode5 = (iHashCode4 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.unreadCount;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.orderType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.messagePriority;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String i() {
        return this.title;
    }

    public final Integer j() {
        return this.unreadCount;
    }

    public final String toString() {
        String str = this.avatarUrl;
        String str2 = this.conversationId;
        String str3 = this.deepLink;
        String str4 = this.description;
        g gVar = this.lastMessage;
        String str5 = this.title;
        Integer num = this.unreadCount;
        String str6 = this.orderType;
        String str7 = this.messagePriority;
        StringBuilder sbW = w.w("ConversationV2(avatarUrl=", str, ", conversationId=", str2, ", deepLink=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", description=", str4, ", lastMessage=");
        sbW.append(gVar);
        sbW.append(", title=");
        sbW.append(str5);
        sbW.append(", unreadCount=");
        a1.y(num, ", orderType=", str6, ", messagePriority=", sbW);
        return l.v(sbW, str7, ")");
    }

    public f(String str, String str2, String str3, String str4, g gVar, String str5, String str6, String str7) {
        this.avatarUrl = str;
        this.conversationId = str2;
        this.deepLink = str3;
        this.description = str4;
        this.lastMessage = gVar;
        this.title = str5;
        this.unreadCount = 0;
        this.orderType = str6;
        this.messagePriority = str7;
    }
}
