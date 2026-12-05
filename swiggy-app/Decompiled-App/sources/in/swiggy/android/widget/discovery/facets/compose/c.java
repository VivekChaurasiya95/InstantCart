package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.text.h1;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70540a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f70541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f70542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f70543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f70544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f70545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f70546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f70547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f70548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f70549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function0 f70550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f70551m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;

    public /* synthetic */ c(DiscoveryFacetsRowType discoveryFacetsRowType, int i2, d0 d0Var, in.swiggy.android.widget.discovery.facets.compose.kit.i iVar, p0 p0Var, List list, t tVar, Function1 function1, boolean z, boolean z2, Function0 function0, Function2 function2, int i3, int i4, int i5) {
        this.f70540a = i5;
        this.b = discoveryFacetsRowType;
        this.f70541c = i2;
        this.f70542d = d0Var;
        this.f70543e = iVar;
        this.f70544f = p0Var;
        this.f70545g = list;
        this.f70546h = tVar;
        this.f70547i = function1;
        this.f70548j = z;
        this.f70549k = z2;
        this.f70550l = function0;
        this.f70551m = function2;
        this.n = i3;
        this.o = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70540a;
        int i3 = this.o;
        int i4 = this.n;
        kotlin.f fVar = this.f70551m;
        Object obj3 = this.f70546h;
        Object obj4 = this.f70545g;
        Object obj5 = this.f70544f;
        Object obj6 = this.f70543e;
        Object obj7 = this.f70542d;
        Object obj8 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i4 | 1);
                int iT2 = androidx.compose.runtime.j.t(i3);
                q.h((DiscoveryFacetsRowType) obj8, this.f70541c, (d0) obj7, (in.swiggy.android.widget.discovery.facets.compose.kit.i) obj6, (p0) obj5, (List) obj4, (t) obj3, this.f70547i, this.f70548j, this.f70549k, this.f70550l, (Function2) fVar, (androidx.compose.runtime.m) obj, iT, iT2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i4 | 1);
                int iT4 = androidx.compose.runtime.j.t(i3);
                q.h((DiscoveryFacetsRowType) obj8, this.f70541c, (d0) obj7, (in.swiggy.android.widget.discovery.facets.compose.kit.i) obj6, (p0) obj5, (List) obj4, (t) obj3, this.f70547i, this.f70548j, this.f70549k, this.f70550l, (Function2) fVar, (androidx.compose.runtime.m) obj, iT3, iT4);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT5 = androidx.compose.runtime.j.t(this.f70541c | 1);
                int iT6 = androidx.compose.runtime.j.t(i4);
                in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.f.b((String) obj8, this.f70547i, (androidx.compose.ui.q) obj7, (String) obj6, (String) obj5, this.f70548j, (h1) obj4, this.f70550l, this.f70549k, (kotlin.jvm.functions.c) obj3, (kotlin.jvm.functions.c) fVar, (androidx.compose.runtime.m) obj, iT5, iT6, this.o);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(String str, Function1 function1, androidx.compose.ui.q qVar, String str2, String str3, boolean z, h1 h1Var, Function0 function0, boolean z2, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, int i2, int i3, int i4) {
        this.f70540a = 2;
        this.b = str;
        this.f70547i = function1;
        this.f70542d = qVar;
        this.f70543e = str2;
        this.f70544f = str3;
        this.f70548j = z;
        this.f70545g = h1Var;
        this.f70550l = function0;
        this.f70549k = z2;
        this.f70546h = cVar;
        this.f70551m = cVar2;
        this.f70541c = i2;
        this.n = i3;
        this.o = i4;
    }
}
