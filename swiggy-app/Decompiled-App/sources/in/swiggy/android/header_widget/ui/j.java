package in.swiggy.android.header_widget.ui;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51893a = 0;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f51894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f51896e;

    public /* synthetic */ j(Drawable drawable, float f2, long j2, androidx.compose.ui.graphics.a0 a0Var, int i2) {
        this.f51895d = drawable;
        this.b = f2;
        this.f51894c = j2;
        this.f51896e = a0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51893a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                q.g((Drawable) this.f51895d, this.b, this.f51894c, (androidx.compose.ui.graphics.a0) this.f51896e, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.widget.menu.filter.badge.compose.p.a((in.swiggy.android.widget.menu.filter.badge.compose.kit.l) this.f51895d, (Function0) this.f51896e, this.b, this.f51894c, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j(in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar, Function0 function0, float f2, long j2, int i2) {
        this.f51895d = lVar;
        this.f51896e = function0;
        this.b = f2;
        this.f51894c = j2;
    }
}
