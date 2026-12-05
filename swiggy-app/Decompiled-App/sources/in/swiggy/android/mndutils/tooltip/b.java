package in.swiggy.android.mndutils.tooltip;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f57459a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f57460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f57461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f57462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f57463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f57464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f57465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f57466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f57467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ToolTipType f57468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f57469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f57470m;
    public final Function0 n;
    public final boolean o;
    public q p;
    public boolean q;

    public b(Function0 function0, String str, float f2, float f3, SharedPreferences sharedPreferences, j jVar, BusinessLine businessLine, Function1 function1, float f4, ToolTipType toolTipType, in.swiggy.android.dodineoutwidgets.viewmodels.offers.b bVar, boolean z, int i2) {
        float f5 = (i2 & 512) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f4;
        ToolTipType toolTipType2 = (i2 & 1024) != 0 ? ToolTipType.DINECASH : toolTipType;
        in.swiggy.android.menupage.viewmodel.q qVar = new in.swiggy.android.menupage.viewmodel.q(7);
        in.swiggy.android.lottieloader.b bVar2 = new in.swiggy.android.lottieloader.b(23);
        Function0 bVar3 = (i2 & 8192) != 0 ? new in.swiggy.android.cappingsdk.periodic.module.b(15) : bVar;
        boolean z2 = (i2 & 16384) != 0 ? true : z;
        str.getClass();
        sharedPreferences.getClass();
        businessLine.getClass();
        toolTipType2.getClass();
        this.f57459a = function0;
        this.b = str;
        this.f57460c = f2;
        this.f57461d = f3;
        this.f57462e = sharedPreferences;
        this.f57463f = jVar;
        this.f57464g = businessLine;
        this.f57465h = function1;
        this.f57466i = true;
        this.f57467j = f5;
        this.f57468k = toolTipType2;
        this.f57469l = qVar;
        this.f57470m = bVar2;
        this.n = bVar3;
        this.o = z2;
    }

    public final void a(int i2, Function0 function0) {
        if (this.q || i2 < 80 || ((Boolean) this.n.invoke()).booleanValue()) {
            return;
        }
        q qVar = this.p;
        if (qVar != null) {
            n.h(qVar, null);
        }
        q qVarA = n.a(o0.f88175a);
        this.p = qVarA;
        n.w(qVarA, null, null, new DineCashTooltipHelper$startIdleTimer$1(this, function0, null), 3);
    }
}
