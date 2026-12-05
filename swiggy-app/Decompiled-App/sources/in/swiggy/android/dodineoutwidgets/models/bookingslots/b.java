package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInfoV2 f46629a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46631d;

    public b(TextInfoV2 textInfoV2, boolean z, String str) {
        textInfoV2.getClass();
        this.f46629a = textInfoV2;
        this.b = z;
        this.f46630c = str;
        String title = textInfoV2.getTitle();
        this.f46631d = title == null ? "" : title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f46629a, bVar.f46629a) && this.b == bVar.b && Intrinsics.e(this.f46630c, bVar.f46630c);
    }

    public final int hashCode() {
        int iC = w.c(this.f46629a.hashCode() * 31, 31, this.b);
        String str = this.f46630c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DineoutBookingSlotTextUI(textInfo=");
        sb.append(this.f46629a);
        sb.append(", strikeThrough=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        return l.v(sb, this.f46630c, ")");
    }
}
