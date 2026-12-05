package androidx.compose.foundation.text.contextmenu.data;

import android.view.textclassifier.TextClassification;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends b {
    public final TextClassification b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4593c;

    public h(Object obj, TextClassification textClassification, int i2) {
        super(obj);
        this.b = textClassification;
        this.f4593c = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuRemoteActionItem(key=");
        sb.append(this.f4585a);
        sb.append(", textClassification=");
        sb.append(this.b);
        sb.append(", index=");
        return w.o(sb, this.f4593c, ')');
    }
}
