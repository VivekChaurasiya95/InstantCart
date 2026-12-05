package in.swiggy.android.compose.search.screen;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f37428a;
    public final /* synthetic */ Ref$FloatRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$FloatRef f37429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f37430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f37431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f37432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f37433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f37434h;

    public u(Ref$ObjectRef ref$ObjectRef, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, float f2, h1 h1Var, float f3, h1 h1Var2, int i2) {
        this.f37428a = ref$ObjectRef;
        this.b = ref$FloatRef;
        this.f37429c = ref$FloatRef2;
        this.f37430d = f2;
        this.f37431e = h1Var;
        this.f37432f = f3;
        this.f37433g = h1Var2;
        this.f37434h = i2;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        c cVar = (c) obj;
        Ref$ObjectRef ref$ObjectRef = this.f37428a;
        c cVar2 = (c) ref$ObjectRef.f87429a;
        ref$ObjectRef.f87429a = cVar;
        Float fA = cVar2 != null ? cVar.a(cVar2) : null;
        if (fA == null) {
            return Unit.f87273a;
        }
        float fFloatValue = fA.floatValue();
        h1 h1Var = this.f37431e;
        Ref$FloatRef ref$FloatRef = this.f37429c;
        Ref$FloatRef ref$FloatRef2 = this.b;
        if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            ref$FloatRef2.f87426a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float fFloatValue2 = fA.floatValue() + ref$FloatRef.f87426a;
            float f2 = this.f37430d;
            if (fFloatValue2 > f2) {
                fFloatValue2 = f2;
            }
            ref$FloatRef.f87426a = fFloatValue2;
            if (fFloatValue2 >= f2) {
                h1Var.setValue(Boolean.FALSE);
            }
        } else if (fA.floatValue() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            ref$FloatRef.f87426a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float fFloatValue3 = ref$FloatRef2.f87426a - fA.floatValue();
            float f3 = this.f37432f;
            if (fFloatValue3 > f3) {
                fFloatValue3 = f3;
            }
            ref$FloatRef2.f87426a = fFloatValue3;
            if (fFloatValue3 >= f3) {
                h1Var.setValue(Boolean.TRUE);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(cVar.f37289a > 0 || cVar.b > this.f37434h);
        h1 h1Var2 = this.f37433g;
        h1Var2.setValue(boolValueOf);
        if (!((Boolean) h1Var2.getValue()).booleanValue()) {
            ref$FloatRef2.f87426a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            ref$FloatRef.f87426a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            h1Var.setValue(Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}
