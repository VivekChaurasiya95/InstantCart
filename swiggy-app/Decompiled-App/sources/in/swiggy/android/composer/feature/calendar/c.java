package in.swiggy.android.composer.feature.calendar;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import androidx.transition.h;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.compose.utils.f;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.staggered.grid.compose.kit.i;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37829a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f37832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f37833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f37834g;

    public /* synthetic */ c(int i2, List list, int i3, Function2 function2, q qVar, int i4) {
        this.f37830c = i2;
        this.f37833f = list;
        this.f37831d = i3;
        this.f37834g = function2;
        this.b = qVar;
        this.f37832e = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37829a;
        int i3 = this.f37832e;
        Object obj3 = this.f37834g;
        Object obj4 = this.f37833f;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(i3 | 1);
                int i4 = this.f37830c;
                int i5 = this.f37831d;
                h.d(i4, (List) obj4, i5, (Function2) obj3, (q) obj5, (m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = j.t(this.f37831d | 1);
                int i6 = this.f37830c;
                in.swiggy.android.composer.feature.shoppingList.ui.b.a((q) obj5, i6, (String) obj4, (Function0) obj3, (m) obj, iT2, this.f37832e);
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.dls.compose.textview.a) obj4).a((TextStyleV2) obj3, (TextColor) obj5, this.f37830c, this.f37831d, (m) obj, j.t(i3 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT3 = j.t(i3 | 1);
                int i7 = this.f37830c;
                int i8 = this.f37831d;
                f.a((String) obj4, (in.swiggy.android.dls.imageloading.a) obj3, i7, i8, (q) obj5, (m) obj, iT3);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iT4 = j.t(i3 | 1);
                int i9 = this.f37830c;
                int i10 = this.f37831d;
                h.j((i) obj4, i9, i10, (BusinessLine) obj3, (ThemeColorMode) obj5, (m) obj, iT4);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT5 = j.t(i3 | 1);
                int i11 = this.f37830c;
                int i12 = this.f37831d;
                in.swiggy.dls.do_component_kit.categoryChipsWidget.d.c((q) obj5, (List) obj4, i11, i12, (androidx.compose.runtime.internal.f) obj3, (m) obj, iT5);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(q qVar, int i2, String str, Function0 function0, int i3, int i4) {
        this.b = qVar;
        this.f37830c = i2;
        this.f37833f = str;
        this.f37834g = function0;
        this.f37831d = i3;
        this.f37832e = i4;
    }

    public /* synthetic */ c(q qVar, List list, int i2, int i3, androidx.compose.runtime.internal.f fVar, int i4) {
        this.b = qVar;
        this.f37833f = list;
        this.f37830c = i2;
        this.f37831d = i3;
        this.f37834g = fVar;
        this.f37832e = i4;
    }

    public /* synthetic */ c(in.swiggy.android.dls.compose.textview.a aVar, TextStyleV2 textStyleV2, TextColor textColor, int i2, int i3, int i4) {
        this.f37833f = aVar;
        this.f37834g = textStyleV2;
        this.b = textColor;
        this.f37830c = i2;
        this.f37831d = i3;
        this.f37832e = i4;
    }

    public /* synthetic */ c(i iVar, int i2, int i3, BusinessLine businessLine, ThemeColorMode themeColorMode, int i4) {
        this.f37833f = iVar;
        this.f37830c = i2;
        this.f37831d = i3;
        this.f37834g = businessLine;
        this.b = themeColorMode;
        this.f37832e = i4;
    }

    public /* synthetic */ c(String str, in.swiggy.android.dls.imageloading.a aVar, int i2, int i3, q qVar, int i4) {
        this.f37833f = str;
        this.f37834g = aVar;
        this.f37830c = i2;
        this.f37831d = i3;
        this.b = qVar;
        this.f37832e = i4;
    }
}
