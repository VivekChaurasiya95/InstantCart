package androidx.compose.foundation.text.contextmenu.data;

import defpackage.w;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends b {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f4588d;

    public d(Object obj, String str, int i2, Function1 function1) {
        super(obj);
        this.b = str;
        this.f4587c = i2;
        this.f4588d = function1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.f4585a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return w.o(sb, this.f4587c, ')');
    }
}
