package androidx.compose.ui.window;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f8831a;
    public final /* synthetic */ LayoutDirection b;

    public e(q qVar, LayoutDirection layoutDirection) {
        this.f8831a = qVar;
        this.b = layoutDirection;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        this.f8831a.setParentLayoutDirection(this.b);
        return b1Var.c0(0, 0, p0.c(), AndroidPopup_androidKt$Popup$8$1$1.b);
    }
}
