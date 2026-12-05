package in.swiggy.android.tejas.feature.order.history.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final b ctaMeta;
    private final boolean isEnabled;

    @NotNull
    private final String link;
    private final int priority;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String superScriptText;

    @NotNull
    private final String title;

    @NotNull
    private final PastOrderCTAEnum type;

    public a(PastOrderCTAEnum pastOrderCTAEnum, int i2, String str, String str2, String str3, boolean z, String str4, b bVar) {
        pastOrderCTAEnum.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.type = pastOrderCTAEnum;
        this.priority = i2;
        this.title = str;
        this.subtitle = str2;
        this.superScriptText = str3;
        this.isEnabled = z;
        this.link = str4;
        this.ctaMeta = bVar;
    }

    public final b a() {
        return this.ctaMeta;
    }

    public final String b() {
        return this.superScriptText;
    }

    public final PastOrderCTAEnum c() {
        return this.type;
    }

    public final boolean d() {
        return this.isEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.type, aVar.type) && this.priority == aVar.priority && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subtitle, aVar.subtitle) && Intrinsics.e(this.superScriptText, aVar.superScriptText) && this.isEnabled == aVar.isEnabled && Intrinsics.e(this.link, aVar.link) && Intrinsics.e(this.ctaMeta, aVar.ctaMeta);
    }

    public final int hashCode() {
        int iB = w.b(w.c(w.b(w.b(w.b(l.b(this.priority, this.type.hashCode() * 31, 31), 31, this.title), 31, this.subtitle), 31, this.superScriptText), 31, this.isEnabled), 31, this.link);
        b bVar = this.ctaMeta;
        return iB + (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        PastOrderCTAEnum pastOrderCTAEnum = this.type;
        int i2 = this.priority;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.superScriptText;
        boolean z = this.isEnabled;
        String str4 = this.link;
        b bVar = this.ctaMeta;
        StringBuilder sb = new StringBuilder("Actions(type=");
        sb.append(pastOrderCTAEnum);
        sb.append(", priority=");
        sb.append(i2);
        sb.append(", title=");
        androidx.compose.ui.unit.a.z(sb, str, ", subtitle=", str2, ", superScriptText=");
        androidx.compose.ui.unit.a.A(sb, str3, ", isEnabled=", z, ", link=");
        sb.append(str4);
        sb.append(", ctaMeta=");
        sb.append(bVar);
        sb.append(")");
        return sb.toString();
    }
}
