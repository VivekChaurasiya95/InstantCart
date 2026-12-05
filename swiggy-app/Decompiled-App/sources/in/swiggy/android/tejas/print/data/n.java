package in.swiggy.android.tejas.print.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends w {

    @NotNull
    private final String description;

    @NotNull
    private final String id;

    @NotNull
    private final f selectionOption;

    @NotNull
    private final String title;

    public n(String str, String str2, String str3, f fVar) {
        fVar.getClass();
        this.id = str;
        this.title = str2;
        this.description = str3;
        this.selectionOption = fVar;
    }

    public final String a() {
        return this.description;
    }

    public final String b() {
        return this.id;
    }

    public final f c() {
        return this.selectionOption;
    }

    public final String d() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.id, nVar.id) && Intrinsics.e(this.title, nVar.title) && Intrinsics.e(this.description, nVar.description) && Intrinsics.e(this.selectionOption, nVar.selectionOption);
    }

    public final int hashCode() {
        return this.selectionOption.hashCode() + defpackage.w.b(defpackage.w.b(this.id.hashCode() * 31, 31, this.title), 31, this.description);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.description;
        f fVar = this.selectionOption;
        StringBuilder sbW = defpackage.w.w("InlineConfig(id=", str, ", title=", str2, ", description=");
        sbW.append(str3);
        sbW.append(", selectionOption=");
        sbW.append(fVar);
        sbW.append(")");
        return sbW.toString();
    }
}
