package in.swiggy.android.tejas.feature.listing.aisuggestions.model;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final LabelEntity header;

    @NotNull
    private final String id;

    @NotNull
    private final List<a> suggestions;

    public b(String str, LabelEntity labelEntity, ArrayList arrayList) {
        str.getClass();
        this.id = str;
        this.header = labelEntity;
        this.suggestions = arrayList;
    }

    public final LabelEntity a() {
        return this.header;
    }

    public final List b() {
        return this.suggestions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.id, bVar.id) && Intrinsics.e(this.header, bVar.header) && Intrinsics.e(this.suggestions, bVar.suggestions);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        LabelEntity labelEntity = this.header;
        return this.suggestions.hashCode() + ((iHashCode + (labelEntity == null ? 0 : labelEntity.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.id;
        LabelEntity labelEntity = this.header;
        List<a> list = this.suggestions;
        StringBuilder sb = new StringBuilder("AiSuggestionsData(id=");
        sb.append(str);
        sb.append(", header=");
        sb.append(labelEntity);
        sb.append(", suggestions=");
        return a1.m(sb, list, ")");
    }
}
