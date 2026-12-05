package in.swiggy.android.tejas.im.reels;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String iconUrl;

    @NotNull
    private final String subtitleColor;

    @NotNull
    private final List<String> subtitles;

    @NotNull
    private final String title;

    @NotNull
    private final String titleColor;

    public c(String str, String str2, String str3, List list, String str4) {
        list.getClass();
        this.title = str;
        this.titleColor = str2;
        this.subtitles = list;
        this.subtitleColor = str3;
        this.iconUrl = str4;
    }

    public final String a() {
        return this.iconUrl;
    }

    public final String b() {
        return this.subtitleColor;
    }

    public final List c() {
        return this.subtitles;
    }

    public final String d() {
        return this.title;
    }

    public final String e() {
        return this.titleColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.titleColor, cVar.titleColor) && Intrinsics.e(this.subtitles, cVar.subtitles) && Intrinsics.e(this.subtitleColor, cVar.subtitleColor) && Intrinsics.e(this.iconUrl, cVar.iconUrl);
    }

    public final int hashCode() {
        return this.iconUrl.hashCode() + w.b(l.d(w.b(this.title.hashCode() * 31, 31, this.titleColor), 31, this.subtitles), 31, this.subtitleColor);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.titleColor;
        List<String> list = this.subtitles;
        String str3 = this.subtitleColor;
        String str4 = this.iconUrl;
        StringBuilder sbW = w.w("ReelHeader(title=", str, ", titleColor=", str2, ", subtitles=");
        androidx.activity.a.B(sbW, list, ", subtitleColor=", str3, ", iconUrl=");
        return l.v(sbW, str4, ")");
    }
}
