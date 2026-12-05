package androidx.compose.foundation.text.contextmenu.internal;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4629a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4630c;

    public /* synthetic */ m(androidx.compose.foundation.text.contextmenu.data.g gVar, androidx.compose.foundation.text.contextmenu.data.c cVar, int i2) {
        this.b = gVar;
        this.f4630c = cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f4629a;
        Object obj3 = this.b;
        Object obj4 = this.f4630c;
        switch (i2) {
            case 0:
                androidx.compose.foundation.text.contextmenu.provider.e eVar = (androidx.compose.foundation.text.contextmenu.provider.e) obj4;
                androidx.compose.foundation.text.contextmenu.data.g gVar = (androidx.compose.foundation.text.contextmenu.data.g) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zG = i0Var.g(eVar);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = androidx.compose.runtime.t.h(new DefaultTextContextMenuDropdownProvider_androidKt$OpenContextMenu$2$data$2$1(0, eVar, androidx.compose.foundation.text.contextmenu.provider.e.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0));
                        i0Var.t0(objU);
                    }
                    o.a(gVar, (androidx.compose.foundation.text.contextmenu.data.c) ((y2) objU).getValue(), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                o.a((androidx.compose.foundation.text.contextmenu.data.g) obj3, (androidx.compose.foundation.text.contextmenu.data.c) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                ((x) obj4).d((Drawable) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m(x xVar, Drawable drawable, int i2) {
        this.f4630c = xVar;
        this.b = drawable;
    }

    public /* synthetic */ m(androidx.compose.foundation.text.contextmenu.provider.e eVar, androidx.compose.foundation.text.contextmenu.data.g gVar) {
        this.f4630c = eVar;
        this.b = gVar;
    }
}
