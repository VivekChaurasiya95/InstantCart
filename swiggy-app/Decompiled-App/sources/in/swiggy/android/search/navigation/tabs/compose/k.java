package in.swiggy.android.search.navigation.tabs.compose;

import androidx.compose.foundation.l2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.q;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63417a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f63419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f63420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f63421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f63422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f63423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f63424i;

    public /* synthetic */ k(p pVar, l2 l2Var, y2 y2Var, int i2, int i3, Map map, Function1 function1, int i4) {
        this.f63420e = pVar;
        this.f63421f = l2Var;
        this.f63422g = y2Var;
        this.b = i2;
        this.f63418c = i3;
        this.f63423h = map;
        this.f63424i = function1;
        this.f63419d = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f63417a;
        int i3 = this.f63419d;
        Object obj3 = this.f63424i;
        Object obj4 = this.f63423h;
        Object obj5 = this.f63422g;
        Object obj6 = this.f63421f;
        Object obj7 = this.f63420e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                o.a((p) obj7, (l2) obj6, (y2) obj5, this.b, this.f63418c, (Map) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                com.google.android.play.core.splitinstall.l.c((String) obj7, (TextStyleV2) obj6, (TextColor) obj5, (q) obj4, this.b, this.f63418c, (androidx.compose.ui.text.style.k) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k(String str, TextStyleV2 textStyleV2, TextColor textColor, q qVar, int i2, int i3, androidx.compose.ui.text.style.k kVar, int i4) {
        this.f63420e = str;
        this.f63421f = textStyleV2;
        this.f63422g = textColor;
        this.f63423h = qVar;
        this.b = i2;
        this.f63418c = i3;
        this.f63424i = kVar;
        this.f63419d = i4;
    }
}
