package in.swiggy.android.dls.compose.superbutton;

import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.widget.rig.compose.t0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44498a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44501e;

    public /* synthetic */ f0(int i2, in.swiggy.android.widget.grid.compose.b bVar, androidx.compose.ui.q qVar, int i3, int i4) {
        this.f44498a = 3;
        this.b = i2;
        this.f44500d = bVar;
        this.f44501e = qVar;
        this.f44499c = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44498a;
        int i3 = this.f44499c;
        int i4 = this.b;
        Object obj3 = this.f44501e;
        Object obj4 = this.f44500d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                coil3.network.g.c((y) obj4, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i3);
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.dls.compose.theme.j.a((DlsTextV2RenderingMode) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i3);
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodigitalmenu.ui.compose.b.b((DoTextInfoV2) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(65);
                in.swiggy.android.widget.grid.compose.f.a(this.b, (in.swiggy.android.widget.grid.compose.b) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT, this.f44499c);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(49);
                t0.u((in.swiggy.android.widget.rig.compose.kit.e) obj4, this.b, (String) obj3, (androidx.compose.runtime.m) obj, iT2, this.f44499c);
                break;
            default:
                ((Integer) obj2).getClass();
                k.a.b((in.swiggy.dls.componentkit.menuitem.dishtagitem.d) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1), i3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f0(int i2, int i3, int i4, Object obj, Object obj2) {
        this.f44498a = i4;
        this.f44500d = obj;
        this.f44501e = obj2;
        this.b = i2;
        this.f44499c = i3;
    }

    public /* synthetic */ f0(in.swiggy.android.widget.rig.compose.kit.e eVar, int i2, String str, int i3, int i4) {
        this.f44498a = 4;
        this.f44500d = eVar;
        this.b = i2;
        this.f44501e = str;
        this.f44499c = i4;
    }
}
