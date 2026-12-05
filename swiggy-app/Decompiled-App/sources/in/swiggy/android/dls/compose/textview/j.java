package in.swiggy.android.dls.compose.textview;

import androidx.compose.material.q5;
import androidx.compose.runtime.i0;
import androidx.compose.ui.text.b1;
import com.facebook.internal.x;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f44603a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextStyleV2 f44604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f44605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f44606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.h f44607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.style.j f44608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f44609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f44610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Map f44611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function1 f44612k;

    public j(b1 b1Var, androidx.compose.ui.q qVar, TextStyleV2 textStyleV2, boolean z, boolean z2, androidx.compose.ui.text.h hVar, androidx.compose.ui.text.style.j jVar, int i2, int i3, Map map, Function1 function1) {
        this.f44603a = b1Var;
        this.b = qVar;
        this.f44604c = textStyleV2;
        this.f44605d = z;
        this.f44606e = z2;
        this.f44607f = hVar;
        this.f44608g = jVar;
        this.f44609h = i2;
        this.f44610i = i3;
        this.f44611j = map;
        this.f44612k = function1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:11:0x0071  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextStyleV2 textStyleV2;
        androidx.compose.ui.q qVar;
        b1 b1Var;
        boolean z;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var = (i0) mVar;
            if (i0Var.I()) {
                i0Var.c0();
            } else {
                textStyleV2 = this.f44604c;
                qVar = this.b;
                b1Var = this.f44603a;
                z = this.f44605d;
                if (b1Var != null) {
                    i0 i0Var2 = (i0) mVar;
                    i0Var2.j0(559322285);
                    q5.c(this.f44607f, x.m(qVar, textStyleV2, z), 0L, 0L, null, 0L, this.f44608g, 0L, this.f44609h, false, this.f44610i, 0, this.f44611j, this.f44612k, x.P(b1Var, this.f44606e, z, i0Var2, 0), i0Var2, 0, 0, 22012);
                    i0Var2.s(false);
                } else {
                    i0 i0Var3 = (i0) mVar;
                    i0Var3.j0(559717225);
                    q5.c(this.f44607f, x.m(qVar, textStyleV2, z), 0L, 0L, null, 0L, this.f44608g, 0L, this.f44609h, false, this.f44610i, 0, this.f44611j, this.f44612k, null, i0Var3, 0, 0, 153084);
                    i0Var3.s(false);
                }
            }
        } else {
            textStyleV2 = this.f44604c;
            qVar = this.b;
            b1Var = this.f44603a;
            z = this.f44605d;
            if (b1Var != null) {
                i0 i0Var4 = (i0) mVar;
                i0Var4.j0(559322285);
                q5.c(this.f44607f, x.m(qVar, textStyleV2, z), 0L, 0L, null, 0L, this.f44608g, 0L, this.f44609h, false, this.f44610i, 0, this.f44611j, this.f44612k, x.P(b1Var, this.f44606e, z, i0Var4, 0), i0Var4, 0, 0, 22012);
                i0Var4.s(false);
            } else {
                i0 i0Var5 = (i0) mVar;
                i0Var5.j0(559717225);
                q5.c(this.f44607f, x.m(qVar, textStyleV2, z), 0L, 0L, null, 0L, this.f44608g, 0L, this.f44609h, false, this.f44610i, 0, this.f44611j, this.f44612k, null, i0Var5, 0, 0, 153084);
                i0Var5.s(false);
            }
        }
        return Unit.f87273a;
    }
}
