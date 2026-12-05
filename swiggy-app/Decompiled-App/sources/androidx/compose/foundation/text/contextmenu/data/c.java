package androidx.compose.foundation.text.contextmenu.data;

import defpackage.w;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final c b = new c(EmptyList.f87280a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4586a;

    public c(List list) {
        this.f4586a = list;
    }

    public final String toString() {
        return w.e(')', "TextContextMenuData(components=", androidx.compose.ui.util.a.b(this.f4586a, "\n\t", null, 56));
    }
}
