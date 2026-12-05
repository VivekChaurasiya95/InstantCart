package in.swiggy.android.dls.filterchip.inline;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45123a;
    public final /* synthetic */ View b;

    public /* synthetic */ j(View view, int i2) {
        this.f45123a = i2;
        this.b = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f45123a;
        View view2 = this.b;
        switch (i2) {
            case 0:
                final CompactInlineChip compactInlineChip = (CompactInlineChip) view2;
                compactInlineChip.f45087f = true;
                long jC = kotlin.math.c.c(280.0d);
                compactInlineChip.toggle();
                Function0 function0 = compactInlineChip.f45085d;
                if (function0 != null) {
                    function0.invoke();
                }
                compactInlineChip.f45083a.f45001a.postDelayed(new Runnable() { // from class: in.swiggy.android.dls.filterchip.inline.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        compactInlineChip.f45087f = false;
                    }
                }, jC);
                break;
            default:
                int i3 = InlineChip.I;
                ((InlineChip) view2).performClick();
                break;
        }
    }
}
