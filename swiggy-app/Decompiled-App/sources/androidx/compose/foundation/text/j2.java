package androidx.compose.foundation.text;

import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutDirection f4873a;
    public androidx.compose.ui.unit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.text.font.h f4874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.text.b1 f4875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4877f = androidx.compose.runtime.t.p(Boolean.TRUE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4878g;

    public j2(LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar, androidx.compose.ui.text.font.h hVar, androidx.compose.ui.text.b1 b1Var, Object obj) {
        this.f4873a = layoutDirection;
        this.b = dVar;
        this.f4874c = hVar;
        this.f4875d = b1Var;
        this.f4876e = obj;
        this.f4878g = u1.a(this.f4875d, this.b, this.f4874c, u1.f5252a, 1);
    }

    public static void a(j2 j2Var, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar, androidx.compose.ui.text.b1 b1Var, int i2) {
        if ((i2 & 1) != 0) {
            layoutDirection = j2Var.f4873a;
        }
        if ((i2 & 2) != 0) {
            dVar = j2Var.b;
        }
        androidx.compose.ui.text.font.h hVar = j2Var.f4874c;
        if ((i2 & 8) != 0) {
            b1Var = j2Var.f4875d;
        }
        Object obj = j2Var.f4876e;
        LayoutDirection layoutDirection2 = j2Var.f4873a;
        androidx.compose.runtime.h1 h1Var = j2Var.f4877f;
        if (layoutDirection == layoutDirection2 && Intrinsics.e(dVar, j2Var.b) && Intrinsics.e(hVar, j2Var.f4874c) && Intrinsics.e(b1Var, j2Var.f4875d)) {
            if (Intrinsics.e(obj, j2Var.f4876e)) {
                return;
            }
            j2Var.f4876e = obj;
            ((w2) h1Var).setValue(Boolean.TRUE);
            return;
        }
        j2Var.f4873a = layoutDirection;
        j2Var.b = dVar;
        j2Var.f4874c = hVar;
        j2Var.f4875d = b1Var;
        ((w2) h1Var).setValue(Boolean.TRUE);
    }
}
