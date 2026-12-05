package in.swiggy.android.tejas.feature.print;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final b instaPrintPreview;
    private final double lat;
    private final double lng;
    private final Integer offset = 0;

    @NotNull
    private final String pageName = "print_preview";

    @NotNull
    private String podId;

    public d(b bVar, double d2, double d3, String str) {
        this.instaPrintPreview = bVar;
        this.lat = d2;
        this.lng = d3;
        this.podId = str;
    }

    public final b a() {
        return this.instaPrintPreview;
    }

    public final double b() {
        return this.lat;
    }

    public final double c() {
        return this.lng;
    }

    public final String d() {
        return this.pageName;
    }

    public final String e() {
        return this.podId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.instaPrintPreview, dVar.instaPrintPreview) && Double.compare(this.lat, dVar.lat) == 0 && Double.compare(this.lng, dVar.lng) == 0 && Intrinsics.e(this.offset, dVar.offset) && Intrinsics.e(this.pageName, dVar.pageName) && Intrinsics.e(this.podId, dVar.podId);
    }

    public final int hashCode() {
        int iB = a1.b(this.lng, a1.b(this.lat, this.instaPrintPreview.hashCode() * 31, 31), 31);
        Integer num = this.offset;
        return this.podId.hashCode() + w.b((iB + (num == null ? 0 : num.hashCode())) * 31, 31, this.pageName);
    }

    public final String toString() {
        b bVar = this.instaPrintPreview;
        double d2 = this.lat;
        double d3 = this.lng;
        Integer num = this.offset;
        String str = this.pageName;
        String str2 = this.podId;
        StringBuilder sb = new StringBuilder("PrintPreviewRequestBody(instaPrintPreview=");
        sb.append(bVar);
        sb.append(", lat=");
        sb.append(d2);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", lng=", d3, ", offset=");
        a1.y(num, ", pageName=", str, ", podId=", sb);
        return l.v(sb, str2, ")");
    }
}
