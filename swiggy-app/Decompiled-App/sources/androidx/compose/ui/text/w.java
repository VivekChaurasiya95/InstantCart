package androidx.compose.ui.text;

import android.graphics.Matrix;
import android.graphics.Path;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8681a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8683d;

    public /* synthetic */ w(Object obj, int i2, int i3, int i4) {
        this.f8681a = i4;
        this.f8683d = obj;
        this.b = i2;
        this.f8682c = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f8681a;
        int i3 = this.f8682c;
        int i4 = this.b;
        Object obj2 = this.f8683d;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.l lVar = (androidx.compose.ui.graphics.l) obj2;
                z zVar = (z) obj;
                a aVar = zVar.f8709a;
                int iD = zVar.d(i4);
                int iD2 = zVar.d(i3);
                CharSequence charSequence = aVar.f8304e;
                if (iD < 0 || iD > iD2 || iD2 > charSequence.length()) {
                    StringBuilder sbU = defpackage.w.u("start(", ") or end(", iD, iD2, ") is out of range [0..");
                    sbU.append(charSequence.length());
                    sbU.append("], or start > end!");
                    androidx.compose.ui.text.internal.a.a(sbU.toString());
                }
                Path path = new Path();
                androidx.compose.ui.text.android.n nVar = aVar.f8303d;
                nVar.f8332f.getSelectionPath(iD, iD2, path);
                int i5 = nVar.f8334h;
                if (i5 != 0 && !path.isEmpty()) {
                    path.offset(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i5);
                }
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(zVar.f8713f)) & 4294967295L);
                Matrix matrix = new Matrix();
                matrix.setTranslate(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                path.transform(matrix);
                lVar.f7125a.addPath(path, Float.intBitsToFloat((int) (0 >> 32)), Float.intBitsToFloat((int) (0 & 4294967295L)));
                break;
            default:
                View view = (View) obj2;
                if (((Boolean) obj).booleanValue()) {
                    i3 = i4;
                }
                view.setBackgroundResource(i3);
                break;
        }
        return Unit.f87273a;
    }
}
