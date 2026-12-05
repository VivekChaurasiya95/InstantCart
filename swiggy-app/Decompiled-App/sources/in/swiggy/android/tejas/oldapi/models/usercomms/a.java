package in.swiggy.android.tejas.oldapi.models.usercomms;

import androidx.camera.camera2.internal.l;
import androidx.core.app.e1;
import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String conversationId;
    private final boolean isSenderDe;
    private e1 sender;

    @NotNull
    private final String text;
    private final long timestamp;

    public a(String str, String str2, String str3, boolean z) {
        e1 e1Var = new e1();
        e1Var.f9609a = str2;
        e1Var.b = null;
        e1Var.f9610c = null;
        e1Var.f9611d = null;
        e1Var.f9612e = false;
        e1Var.f9613f = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.text = str;
        this.sender = e1Var;
        this.conversationId = str3;
        this.timestamp = jCurrentTimeMillis;
        this.isSenderDe = z;
    }

    public final e1 a() {
        return this.sender;
    }

    public final String b() {
        return this.text;
    }

    public final long c() {
        return this.timestamp;
    }

    public final boolean d() {
        return this.isSenderDe;
    }

    public final void e() {
        this.sender = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.sender, aVar.sender) && Intrinsics.e(this.conversationId, aVar.conversationId) && this.timestamp == aVar.timestamp && this.isSenderDe == aVar.isSenderDe;
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        e1 e1Var = this.sender;
        return Boolean.hashCode(this.isSenderDe) + l.c(w.b((iHashCode + (e1Var == null ? 0 : e1Var.hashCode())) * 31, 31, this.conversationId), 31, this.timestamp);
    }

    public final String toString() {
        String str = this.text;
        e1 e1Var = this.sender;
        String str2 = this.conversationId;
        long j2 = this.timestamp;
        boolean z = this.isSenderDe;
        StringBuilder sb = new StringBuilder("ChatMessage(text=");
        sb.append(str);
        sb.append(", sender=");
        sb.append(e1Var);
        sb.append(", conversationId=");
        k.r(j2, str2, ", timestamp=", sb);
        return com.airbnb.lottie.compose.a.q(sb, ", isSenderDe=", z, ")");
    }
}
