package in.swiggy.android.tejas.feature.print;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private List<a> docs;
    private boolean thumbnailsRequired;

    public b(ArrayList arrayList, boolean z) {
        this.docs = arrayList;
        this.thumbnailsRequired = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.docs, bVar.docs) && this.thumbnailsRequired == bVar.thumbnailsRequired;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.thumbnailsRequired) + (this.docs.hashCode() * 31);
    }

    public final String toString() {
        return "InstaPrintPreview(docs=" + this.docs + ", thumbnailsRequired=" + this.thumbnailsRequired + ")";
    }
}
