package in.swiggy.android.tejas.print.data;

import androidx.appcompat.widget.a1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends w {

    @NotNull
    private final String id;

    @NotNull
    private final List<z> option;

    @NotNull
    private final String title;

    public y(String str, String str2, ArrayList arrayList) {
        this.id = str;
        this.title = str2;
        this.option = arrayList;
    }

    public final String a() {
        return this.id;
    }

    public final List b() {
        return this.option;
    }

    public final String c() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.id, yVar.id) && Intrinsics.e(this.title, yVar.title) && Intrinsics.e(this.option, yVar.option);
    }

    public final int hashCode() {
        return this.option.hashCode() + defpackage.w.b(this.id.hashCode() * 31, 31, this.title);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        return a1.m(defpackage.w.w("SelectionGroupConfig(id=", str, ", title=", str2, ", option="), this.option, ")");
    }
}
