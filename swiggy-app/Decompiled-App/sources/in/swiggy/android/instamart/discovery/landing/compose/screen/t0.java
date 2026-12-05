package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53888a = 0;
    public final /* synthetic */ TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextColor f53889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f53890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f53891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f53892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f53893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f53894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f53895i;

    public /* synthetic */ t0(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, androidx.compose.ui.q qVar, TextColor textColor, TextStyleV2 textStyleV2, boolean z, boolean z2, int i2, int i3) {
        this.f53895i = aVar;
        this.f53892f = qVar;
        this.f53889c = textColor;
        this.b = textStyleV2;
        this.f53890d = z;
        this.f53891e = z2;
        this.f53893g = i2;
        this.f53894h = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f53888a) {
            case 0:
                ((Integer) obj2).getClass();
                v0.c((in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a) this.f53895i, this.f53892f, this.f53889c, this.b, this.f53890d, this.f53891e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f53893g | 1), this.f53894h);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.g((in.swiggy.android.widget.menu.combo.item.compose.kit.k) this.f53895i, this.b, this.f53889c, this.f53890d, this.f53891e, this.f53892f, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f53893g | 1), this.f53894h);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ t0(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, TextStyleV2 textStyleV2, TextColor textColor, boolean z, boolean z2, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f53895i = kVar;
        this.b = textStyleV2;
        this.f53889c = textColor;
        this.f53890d = z;
        this.f53891e = z2;
        this.f53892f = qVar;
        this.f53893g = i2;
        this.f53894h = i3;
    }
}
