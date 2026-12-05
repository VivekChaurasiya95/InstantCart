package in.swiggy.android.dls.compose.textview;

import androidx.compose.material.q5;
import androidx.compose.runtime.i0;
import androidx.compose.ui.text.b1;
import com.facebook.internal.x;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f44613a;
    public final /* synthetic */ TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f44614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f44615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f44616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f44617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.style.k f44618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.style.j f44619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f44620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f44621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function1 f44622k;

    public k(androidx.compose.ui.q qVar, TextStyleV2 textStyleV2, boolean z, b1 b1Var, boolean z2, String str, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.text.style.j jVar, int i2, int i3, Function1 function1) {
        this.f44613a = qVar;
        this.b = textStyleV2;
        this.f44614c = z;
        this.f44615d = b1Var;
        this.f44616e = z2;
        this.f44617f = str;
        this.f44618g = kVar;
        this.f44619h = jVar;
        this.f44620i = i2;
        this.f44621j = i3;
        this.f44622k = function1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var = (i0) mVar;
            if (i0Var.I()) {
                i0Var.c0();
            } else {
                androidx.compose.ui.q qVar = this.f44613a;
                TextStyleV2 textStyleV2 = this.b;
                boolean z = this.f44614c;
                q5.b(this.f44617f, x.m(qVar, textStyleV2, z), 0L, 0L, null, null, 0L, this.f44618g, this.f44619h, 0L, this.f44620i, false, this.f44621j, 0, this.f44622k, x.P(this.f44615d, this.f44616e, z, mVar, 0), mVar, 0, 0, 21756);
            }
        } else {
            androidx.compose.ui.q qVar2 = this.f44613a;
            TextStyleV2 textStyleV3 = this.b;
            boolean z2 = this.f44614c;
            q5.b(this.f44617f, x.m(qVar2, textStyleV3, z2), 0L, 0L, null, null, 0L, this.f44618g, this.f44619h, 0L, this.f44620i, false, this.f44621j, 0, this.f44622k, x.P(this.f44615d, this.f44616e, z2, mVar, 0), mVar, 0, 0, 21756);
        }
        return Unit.f87273a;
    }
}
