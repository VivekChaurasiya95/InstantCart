package in.swiggy.android.widget.primary.filters.compose;

import androidx.compose.ui.n;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.dish.compose.t;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76284a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f76285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f76286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f76287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f76288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f76289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f76290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f76291i;

    public /* synthetic */ c(String str, List list, boolean z, String str2, BusinessLine businessLine, float f2, Function0 function0, int i2) {
        this.f76284a = 2;
        this.b = str;
        this.f76285c = list;
        this.f76290h = z;
        this.f76287e = str2;
        this.f76288f = businessLine;
        this.f76289g = f2;
        this.f76286d = function0;
        this.f76291i = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76284a;
        int i3 = this.f76291i;
        Object obj3 = this.f76288f;
        Object obj4 = this.f76287e;
        Object obj5 = this.f76285c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                l.h((in.swiggy.android.widget.primary.filters.compose.kit.l) obj6, (Function1) obj5, this.f76286d, (Function1) obj4, (Function1) obj3, n.b, this.f76289g, this.f76290h, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                l.i((in.swiggy.android.widget.primary.filters.compose.kit.l) obj6, (Function1) obj5, this.f76286d, (Function1) obj4, (Function1) obj3, this.f76289g, this.f76290h, (androidx.compose.runtime.m) obj, iT2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(i3 | 1);
                t.v((String) obj6, (List) obj5, this.f76290h, (String) obj4, (BusinessLine) obj3, this.f76289g, this.f76286d, (androidx.compose.runtime.m) obj, iT3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(in.swiggy.android.widget.primary.filters.compose.kit.l lVar, Function1 function1, Function0 function0, Function1 function2, Function1 function3, float f2, boolean z, int i2, int i3) {
        this.f76284a = i3;
        this.b = lVar;
        this.f76285c = function1;
        this.f76286d = function0;
        this.f76287e = function2;
        this.f76288f = function3;
        this.f76289g = f2;
        this.f76290h = z;
        this.f76291i = i2;
    }
}
