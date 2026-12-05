package androidx.compose.foundation.text.contextmenu.internal;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4648a;
    public final /* synthetic */ Drawable b;

    public /* synthetic */ v(Drawable drawable, int i2) {
        this.f4648a = i2;
        this.b = drawable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4648a;
        Drawable drawable = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                androidx.compose.ui.graphics.y yVarK = dVar.x0().k();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar.h())));
                drawable.draw(androidx.compose.ui.graphics.d.a(yVarK));
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                if (drawable != null) {
                    drawable.setBounds(0, 0, kotlin.math.c.b(Float.intBitsToFloat((int) (dVar2.h() >> 32))), kotlin.math.c.b(Float.intBitsToFloat((int) (4294967295L & dVar2.h()))));
                    drawable.draw(androidx.compose.ui.graphics.d.a(dVar2.x0().k()));
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar3.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar3.h())));
                drawable.draw(androidx.compose.ui.graphics.d.a(dVar3.x0().k()));
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar4.getClass();
                if (drawable != null) {
                    drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar4.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar4.h())));
                    drawable.draw(androidx.compose.ui.graphics.d.a(dVar4.x0().k()));
                }
                return Unit.f87273a;
            case 4:
                androidx.compose.ui.draw.d dVar5 = (androidx.compose.ui.draw.d) obj;
                dVar5.getClass();
                if (drawable != null) {
                    drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar5.f6924a.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar5.f6924a.h())));
                }
                return dVar5.a(new v(drawable, 5));
            default:
                androidx.compose.ui.graphics.drawscope.d dVar6 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar6.getClass();
                if (drawable != null) {
                    drawable.draw(androidx.compose.ui.graphics.d.a(dVar6.x0().k()));
                }
                return Unit.f87273a;
        }
    }
}
