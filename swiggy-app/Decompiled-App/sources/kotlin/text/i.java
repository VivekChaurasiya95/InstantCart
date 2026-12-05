package kotlin.text;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    @NotNull
    public static final h b = new h(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f87552c = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87553a = true;

    public i() {
        if (in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.h("")) {
            return;
        }
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.h("");
    }

    public final void a(StringBuilder sb, String str) {
        androidx.compose.ui.unit.a.z(sb, str, "prefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("suffix = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("removeLeadingZeros = ");
        sb.append(false);
        sb.append(',');
        sb.append('\n');
        sb.append(str);
        sb.append("minLength = ");
        sb.append(1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NumberHexFormat(\n");
        a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
