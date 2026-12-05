package androidx.compose.foundation.layout;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3627a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3635j;

    public /* synthetic */ r0(androidx.compose.ui.q qVar, g gVar, j jVar, androidx.compose.ui.f fVar, int i2, int i3, androidx.compose.runtime.internal.f fVar2, int i4, int i5) {
        this.f3627a = 0;
        this.b = qVar;
        this.f3632g = gVar;
        this.f3633h = jVar;
        this.f3634i = fVar;
        this.f3628c = i2;
        this.f3629d = i3;
        this.f3635j = fVar2;
        this.f3630e = i4;
        this.f3631f = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f3627a;
        int i3 = this.f3630e;
        Object obj3 = this.f3635j;
        Object obj4 = this.f3634i;
        Object obj5 = this.f3633h;
        Object obj6 = this.f3632g;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                z2.c(this.b, (g) obj6, (j) obj5, (androidx.compose.ui.f) obj4, this.f3628c, this.f3629d, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, iT, this.f3631f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                com.google.android.play.core.splitinstall.l.b((androidx.compose.ui.text.h) obj6, (TextStyleV2) obj5, (TextColor) obj4, this.b, this.f3628c, this.f3629d, (androidx.compose.ui.text.style.j) obj3, (androidx.compose.runtime.m) obj, iT2, this.f3631f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                com.facebook.appevents.codeless.i.d((String) obj6, (TextStyleV2) obj5, (TextColor) obj4, this.b, this.f3628c, this.f3629d, (androidx.compose.ui.text.style.k) obj3, (androidx.compose.runtime.m) obj, iT3, this.f3631f);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r0(CharSequence charSequence, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.q qVar, int i2, int i3, Object obj, int i4, int i5, int i6) {
        this.f3627a = i6;
        this.f3632g = charSequence;
        this.f3633h = textStyleV2;
        this.f3634i = textColor;
        this.b = qVar;
        this.f3628c = i2;
        this.f3629d = i3;
        this.f3635j = obj;
        this.f3630e = i4;
        this.f3631f = i5;
    }
}
