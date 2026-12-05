package in.swiggy.android.tejas.print.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u {

    @NotNull
    private final List<x> documents;

    public u(List list) {
        list.getClass();
        this.documents = list;
    }

    public final List a() {
        return this.documents;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Intrinsics.e(this.documents, ((u) obj).documents);
    }

    public final int hashCode() {
        return this.documents.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("PrintPreviewCard(documents=", ")", this.documents);
    }
}
