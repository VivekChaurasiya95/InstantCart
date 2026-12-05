package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import androidx.compose.ui.q;
import in.swiggy.android.compose.screen.host.Header;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33264a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f33265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f33268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f33269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Serializable f33270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f33271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f33272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f33273k;

    public /* synthetic */ f(Header header, boolean z, List list, boolean z2, String str, int i2, String str2, Function1 function1, Function1 function2, Function0 function0, int i3) {
        this.f33268f = header;
        this.b = z;
        this.f33269g = list;
        this.f33265c = z2;
        this.f33266d = str;
        this.f33267e = i2;
        this.f33270h = str2;
        this.f33271i = function1;
        this.f33272j = function2;
        this.f33273k = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33264a;
        Object obj3 = this.f33273k;
        Object obj4 = this.f33272j;
        Object obj5 = this.f33271i;
        Serializable serializable = this.f33270h;
        Object obj6 = this.f33268f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                n.l((Header) obj6, this.b, this.f33269g, this.f33265c, this.f33266d, this.f33267e, (String) serializable, (Function1) obj5, (Function1) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(this.f33267e | 1);
                in.swiggy.android.widget.horizontal.menu.item.compose.f.k((w) obj6, this.b, this.f33265c, (ArrayList) this.f33269g, this.f33266d, (ArrayList) serializable, (in.swiggy.android.widget.horizontal.menu.item.compose.kit.m) obj5, (p0) obj4, (q) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(w wVar, boolean z, boolean z2, ArrayList arrayList, String str, ArrayList arrayList2, in.swiggy.android.widget.horizontal.menu.item.compose.kit.m mVar, p0 p0Var, q qVar, int i2) {
        this.f33268f = wVar;
        this.b = z;
        this.f33265c = z2;
        this.f33269g = arrayList;
        this.f33266d = str;
        this.f33270h = arrayList2;
        this.f33271i = mVar;
        this.f33272j = p0Var;
        this.f33273k = qVar;
        this.f33267e = i2;
    }
}
