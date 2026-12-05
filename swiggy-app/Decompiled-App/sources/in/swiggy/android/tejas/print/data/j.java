package in.swiggy.android.tejas.print.data;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    @NotNull
    private final List<p> files;

    public j(ArrayList arrayList) {
        this.files = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.files, ((j) obj).files);
    }

    public final int hashCode() {
        return this.files.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("GeneratePreSignedURLRequest(files=", ")", this.files);
    }
}
