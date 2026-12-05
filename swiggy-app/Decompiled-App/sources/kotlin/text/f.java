package kotlin.text;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f87551a = new e(null);
    public static final f b;

    static {
        f fVar = new f();
        if (!in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.h("  ") && !in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.h("") && !in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.h("")) {
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.h("");
        }
        b = fVar;
    }

    public final void a(StringBuilder sb, String str) {
        androidx.compose.ui.unit.a.y(sb, str, "bytesPerLine = ", Integer.MAX_VALUE, ",");
        sb.append('\n');
        sb.append(str);
        sb.append("bytesPerGroup = ");
        sb.append(Integer.MAX_VALUE);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("groupSeparator = \"");
        sb.append("  ");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSeparator = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        androidx.compose.ui.unit.a.z(sb, str, "bytePrefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSuffix = \"");
        sb.append("");
        sb.append("\"");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BytesHexFormat(\n");
        a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
