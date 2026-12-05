package in.swiggy.android.dls.icon.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.nudge.callout.compose.NudgeCallOutStyle;
import in.swiggy.android.nudge.callout.compose.c;
import in.swiggy.dls.common_component_kit.model.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45159a = 0;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f45160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f45161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f45162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f45163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f45164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Enum f45165h;

    public /* synthetic */ a(b bVar, String str, q qVar, IconColor iconColor, boolean z, int i2, int i3) {
        this.f45163f = bVar;
        this.f45164g = str;
        this.b = qVar;
        this.f45165h = iconColor;
        this.f45160c = z;
        this.f45161d = i2;
        this.f45162e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f45159a) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.a((b) this.f45163f, (String) this.f45164g, this.b, (IconColor) this.f45165h, this.f45160c, (m) obj, j.t(this.f45161d | 1), this.f45162e);
                break;
            default:
                ((Integer) obj2).getClass();
                c.a((k) this.f45163f, this.b, (NudgeCallOutStyle) this.f45164g, (ThemeColorMode) this.f45165h, this.f45160c, (m) obj, j.t(this.f45161d | 1), this.f45162e);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(k kVar, q qVar, NudgeCallOutStyle nudgeCallOutStyle, ThemeColorMode themeColorMode, boolean z, int i2, int i3) {
        this.f45163f = kVar;
        this.b = qVar;
        this.f45164g = nudgeCallOutStyle;
        this.f45165h = themeColorMode;
        this.f45160c = z;
        this.f45161d = i2;
        this.f45162e = i3;
    }
}
