package in.swiggy.android.irctc.fragment;

import android.view.View;
import android.view.ViewStub;
import in.swiggy.android.databinding.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55287a;
    public final /* synthetic */ IrctcFragment b;

    public /* synthetic */ a(IrctcFragment irctcFragment, int i2) {
        this.f55287a = i2;
        this.b = irctcFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewStub viewStub;
        ViewStub viewStub2;
        int i2 = this.f55287a;
        View viewInflate = null;
        IrctcFragment irctcFragment = this.b;
        Boolean bool = (Boolean) obj;
        switch (i2) {
            case 0:
                int i3 = IrctcFragment.c1;
                d dVar = (d) irctcFragment.u1();
                bool.getClass();
                dVar.J4(bool.booleanValue());
                return Unit.f87273a;
            case 1:
                boolean zBooleanValue = bool.booleanValue();
                int i4 = IrctcFragment.c1;
                androidx.compose.runtime.internal.b bVar = ((h0) irctcFragment.t1()).z.w;
                bVar.getClass();
                try {
                    if (bVar.m()) {
                        viewInflate = (View) bVar.f6553c;
                    } else if (zBooleanValue && (viewStub = (ViewStub) bVar.f6552a) != null) {
                        viewInflate = viewStub.inflate();
                    }
                    break;
                } catch (Exception unused) {
                }
                if (viewInflate != null) {
                    in.swiggy.android.feature.logout.a.c(viewInflate);
                }
                return viewInflate;
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                int i5 = IrctcFragment.c1;
                androidx.compose.runtime.internal.b bVar2 = ((h0) irctcFragment.t1()).z.y;
                bVar2.getClass();
                try {
                    if (bVar2.m()) {
                        viewInflate = (View) bVar2.f6553c;
                    } else if (zBooleanValue2 && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                        viewInflate = viewStub2.inflate();
                    }
                    break;
                } catch (Exception unused2) {
                }
                if (viewInflate != null) {
                    in.swiggy.android.feature.logout.a.c(viewInflate);
                }
                return viewInflate;
        }
    }
}
