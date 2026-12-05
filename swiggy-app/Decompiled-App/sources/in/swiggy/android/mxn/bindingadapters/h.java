package in.swiggy.android.mxn.bindingadapters;

import android.view.View;
import in.swiggy.android.mxn.views.CurvedPlateauView;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements androidx.dynamicanimation.animation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58321a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pair f58322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.apputils.interfaces.f f58323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f58324e;

    public /* synthetic */ h(View view, Pair pair, in.swiggy.android.apputils.interfaces.f fVar, Ref$BooleanRef ref$BooleanRef, int i2) {
        this.f58321a = i2;
        this.b = view;
        this.f58322c = pair;
        this.f58323d = fVar;
        this.f58324e = ref$BooleanRef;
    }

    @Override // androidx.dynamicanimation.animation.e
    public final void a(boolean z) {
        int i2 = this.f58321a;
        Ref$BooleanRef ref$BooleanRef = this.f58324e;
        in.swiggy.android.apputils.interfaces.f fVar = this.f58323d;
        Pair pair = this.f58322c;
        View view = this.b;
        switch (i2) {
            case 0:
                if (z) {
                    ((CurvedPlateauView) view).setUpdateXPosition(((Number) pair.b).floatValue());
                } else {
                    fVar.v1();
                }
                if (!ref$BooleanRef.f87424a) {
                    fVar.Q1();
                }
                ((CurvedPlateauView) view).setTag(null);
                break;
            default:
                if (z) {
                    view.setX(((Number) pair.b).floatValue());
                } else {
                    fVar.v1();
                }
                if (!ref$BooleanRef.f87424a) {
                    fVar.Q1();
                }
                view.setTag(null);
                break;
        }
    }
}
