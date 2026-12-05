package androidx.compose.foundation.text;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.h f5006a;
    public final androidx.compose.ui.text.b1 b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5009e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f5011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.text.font.h f5012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f5013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.compose.runtime.internal.b f5014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LayoutDirection f5015k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5007c = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5008d = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5010f = 1;

    public p1(androidx.compose.ui.text.h hVar, androidx.compose.ui.text.b1 b1Var, boolean z, androidx.compose.ui.unit.d dVar, androidx.compose.ui.text.font.h hVar2, List list) {
        this.f5006a = hVar;
        this.b = b1Var;
        this.f5009e = z;
        this.f5011g = dVar;
        this.f5012h = hVar2;
        this.f5013i = list;
    }

    public final void a(LayoutDirection layoutDirection) {
        androidx.compose.runtime.internal.b bVar = this.f5014j;
        if (bVar == null || layoutDirection != this.f5015k || bVar.a()) {
            this.f5015k = layoutDirection;
            bVar = new androidx.compose.runtime.internal.b(this.f5006a, com.facebook.appevents.c.S(this.b, layoutDirection), this.f5013i, this.f5011g, this.f5012h);
        }
        this.f5014j = bVar;
    }
}
